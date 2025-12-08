package academy.maze.generators;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class PrimGenerator implements Generator {
    @Override
    public Maze generate(int width, int height) {
        if (width < 3 || height < 3) {
            throw new IllegalArgumentException("Ширина и высота должны быть не менее 3");
        }

        CellType[][] cells = new CellType[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                cells[i][j] = CellType.WALL;
            }
        }

        int startX = 2 * ThreadLocalRandom.current().nextInt((width - 1) / 2) + 1;
        int startY = 2 * ThreadLocalRandom.current().nextInt((height - 1) / 2) + 1;
        cells[startY][startX] = CellType.PATH;

        List<Point> frontier = new ArrayList<>();
        addFrontier(new Point(startX, startY), frontier, cells, width, height);

        while (!frontier.isEmpty()) {
            Point current = frontier.remove(ThreadLocalRandom.current().nextInt(frontier.size()));

            List<Point> neighbors = getNeighbors(current, cells, width, height);
            if (!neighbors.isEmpty()) {
                Point neighbor = neighbors.get(ThreadLocalRandom.current().nextInt(neighbors.size()));

                int wallX = (current.x() + neighbor.x()) >>> 1;
                int wallY = (current.y() + neighbor.y()) >>> 1;
                cells[wallY][wallX] = CellType.PATH;

                cells[current.y()][current.x()] = CellType.PATH;

                addFrontier(current, frontier, cells, width, height);
            }
        }

        return new Maze(cells);
    }

    private void addFrontier(Point p, List<Point> frontier, CellType[][] grid, int width, int height) {
        if (p.y() - 2 > 0 && grid[p.y() - 2][p.x()] == CellType.WALL) {
            frontier.add(new Point(p.x(), p.y() - 2));
        }
        if (p.y() + 2 < height - 1 && grid[p.y() + 2][p.x()] == CellType.WALL) {
            frontier.add(new Point(p.x(), p.y() + 2));
        }
        if (p.x() - 2 > 0 && grid[p.y()][p.x() - 2] == CellType.WALL) {
            frontier.add(new Point(p.x() - 2, p.y()));
        }
        if (p.x() + 2 < width - 1 && grid[p.y()][p.x() + 2] == CellType.WALL) {
            frontier.add(new Point(p.x() + 2, p.y()));
        }
    }

    private List<Point> getNeighbors(Point p, CellType[][] grid, int width, int height) {
        List<Point> neighbors = new ArrayList<>();
        if (p.y() - 2 > 0 && grid[p.y() - 2][p.x()] == CellType.PATH) {
            neighbors.add(new Point(p.x(), p.y() - 2));
        }
        if (p.y() + 2 < height - 1 && grid[p.y() + 2][p.x()] == CellType.PATH) {
            neighbors.add(new Point(p.x(), p.y() + 2));
        }
        if (p.x() - 2 > 0 && grid[p.y()][p.x() - 2] == CellType.PATH) {
            neighbors.add(new Point(p.x() - 2, p.y()));
        }
        if (p.x() + 2 < width - 1 && grid[p.y()][p.x() + 2] == CellType.PATH) {
            neighbors.add(new Point(p.x() + 2, p.y()));
        }
        return neighbors;
    }
}
