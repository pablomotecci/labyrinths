package academy.maze;

import academy.maze.solvers.AStarSolver;
import academy.maze.solvers.DijkstraSolver;
import academy.maze.MazeParser;
import academy.maze.MazeRenderer;
import academy.maze.Solver;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

import java.io.File;
import java.io.FileWriter;
import java.io.StringWriter;

@Command(name = "solve", description = "Решает лабиринт из файла, используя алгоритм Дейкстры или A*")
public class SolveCommand implements Runnable {

    @Option(names = "--file", description = "Путь к файлу с лабиринтом", required = true)
    private File mazeFile;

    @Option(names = "--start", description = "Координаты старта в формате x,y (например: 1,1)", required = true)
    private String startParam;

    @Option(names = "--end", description = "Координаты финиша в формате x,y (например: 10,10)", required = true)
    private String endParam;

    @Option(names = "--algorithm", description = "Алгоритм поиска (astar или dijkstra)", defaultValue = "dijkstra")
    private String algorithm;

    @Option(names = "--output", description = "Файл для сохранения результата (необязательно)")
    private File outputFile;

    @Override
    public void run() {
        try {
            MazeParser parser = new MazeParser();
            Maze maze = parser.readFromFile(mazeFile.toPath());

            Point start = parsePoint(startParam);
            Point end = parsePoint(endParam);

            System.out.println("Лабиринт загружен (" + maze.cells()[0].length + "x" + maze.cells().length + ").");
            System.out.println("Поиск пути от " + start + " до " + end + "...");

            Solver solver;
            if ("astar".equalsIgnoreCase(algorithm)) {
                solver = new AStarSolver();
                System.out.println("Алгоритм: A* (A-Star)");
            } else if ("dijkstra".equalsIgnoreCase(algorithm)) {
                solver = new DijkstraSolver();
                System.out.println("Алгоритм: Дейкстра");
            } else {
                System.err.println("Неизвестный алгоритм. Используется Дейкстра по умолчанию.");
                solver = new DijkstraSolver();
            }

            Path path = solver.solve(maze, start, end);

            if (path.points().length == 0) {
                System.out.println("Маршрут не найден!");
            } else {
                System.out.println("Маршрут найден! Длина пути: " + path.points().length);
            }

            MazeRenderer renderer = new MazeRenderer();

            if (outputFile != null) {
                try (FileWriter writer = new FileWriter(outputFile)) {
                    renderer.render(maze, writer, path);
                    System.out.println("Результат сохранен в файл: " + outputFile.getAbsolutePath());
                }
            } else {
                StringWriter writer = new StringWriter();
                renderer.render(maze, writer, path);
                System.out.println(writer.toString());
            }

        } catch (Exception e) {
            System.err.println("Произошла ошибка: " + e.getMessage());
        }
    }

    private Point parsePoint(String param) {
        try {
            String[] parts = param.split(",");
            if (parts.length != 2) {
                throw new IllegalArgumentException();
            }
            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (Exception e) {
            throw new IllegalArgumentException("Неверный формат координат '" + param + "'. Ожидается формат x,y (например: 1,1)");
        }
    }
}
