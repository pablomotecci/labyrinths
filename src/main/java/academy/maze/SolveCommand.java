package academy.maze;

import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import academy.maze.solvers.AStarSolver;
import academy.maze.solvers.DijkstraSolver;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "solve", description = "Solve a maze with specified algorithm and points.")
public class SolveCommand implements Runnable {

    @Option(names = "--file", description = "Path to the file with the maze", required = true)
    private File mazeFile;

    @Option(names = "--start", description = "Start coordinates in x,y format (for example: 1,1)", required = true)
    private String startParam;

    @Option(names = "--end", description = "Finish coordinates in x,y format (for example: 1,1)", required = true)
    private String endParam;

    @Option(names = "--algorithm", description = "Search algorithm (A* or Dijkstra)", defaultValue = "dijkstra")
    private String algorithm;

    @Option(names = "--output", description = "File to save the result to (optional)")
    private File outputFile;

    @Override
    public void run() {
        try {
            MazeParser parser = new MazeParser();
            Maze maze = parser.readFromFile(mazeFile.toPath());

            Point start = parsePoint(startParam);
            Point end = parsePoint(endParam);

            // System.out.println("Лабиринт загружен (" + maze.cells()[0].length + "x" + maze.cells().length + ").");
            // System.out.println("Поиск пути от " + start + " до " + end + "...");

            Solver solver;
            if ("astar".equalsIgnoreCase(algorithm)) {
                solver = new AStarSolver();
                // System.out.println("Алгоритм: A* (A-Star)");
            } else {
                // System.out.println("Алгоритм: Дейкстра");
                solver = new DijkstraSolver();
            }

            Path path = solver.solve(maze, start, end);

            MazeRenderer renderer = new MazeRenderer();

            if (outputFile != null) {
                File parentDir = outputFile.getParentFile();
                if (parentDir != null && !parentDir.exists() && !parentDir.mkdirs()) {
                    throw new IOException("Could not create directory: " + parentDir);
                }
                try (var writer = java.nio.file.Files.newBufferedWriter(outputFile.toPath())) {
                    renderer.render(maze, writer, path);
                    // System.out.println("Результат сохранен в файл: " + outputFile.getAbsolutePath());
                }
            } else {
                StringWriter writer = new StringWriter();
                renderer.render(maze, writer, path);
                System.out.println(writer);
            }

        } catch (java.io.IOException | RuntimeException e) {
            System.err.println(e.getMessage());
            // System.err.println("Произошла ошибка: " + e.getMessage());
        }
    }

    private Point parsePoint(String param) {
        try {
            String[] parts = param.split(",");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid point format: " + param + ", expected format: x,y");
            }

            int x = Integer.parseInt(parts[0].trim());
            int y = Integer.parseInt(parts[1].trim());
            return new Point(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid point format: " + param + ", expected format: x,y");
        }
    }
}
