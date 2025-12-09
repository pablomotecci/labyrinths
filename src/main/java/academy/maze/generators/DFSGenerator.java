package academy.maze.generators;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class DFSGenerator extends AbstractGenerator {
    @Override
    public Maze generate(int width, int height) {
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width and height must be at least 1");
        }

        CellType[][] cells;

        if (width < 3 || height < 3) {
            cells = new CellType[height][width];
            for (int i = 0; i < height; i++) {
                Arrays.fill(cells[i], CellType.PATH);
            }
        } else {
            cells = createGrid(height, width);
            Deque<Point> deque = new ArrayDeque<>();

            int startX = 2 * ThreadLocalRandom.current().nextInt((width - 1) / 2) + 1;
            int startY = 2 * ThreadLocalRandom.current().nextInt((height - 1) / 2) + 1;
            Point startPoint = new Point(startX, startY);
            cells[startPoint.y()][startPoint.x()] = CellType.PATH;
            deque.push(startPoint);

            while (!deque.isEmpty()) {
                Point current = deque.peek();
                List<Point> neighbors = getUnvisitedNeighbors(current, cells, width, height);

                if (!neighbors.isEmpty()) {
                    Point next = neighbors.get(ThreadLocalRandom.current().nextInt(neighbors.size()));
                    int wallX = (current.x() + next.x()) >>> 1;
                    int wallY = (current.y() + next.y()) >>> 1;
                    cells[wallY][wallX] = CellType.PATH;
                    cells[next.y()][next.x()] = CellType.PATH;
                    deque.push(next);
                } else {
                    deque.pop();
                }
            }
        }
        return new Maze(cells);
    }

    private List<Point> getUnvisitedNeighbors(Point p, CellType[][] grid, int width, int height) {
        List<Point> neighbors = new ArrayList<>();
        int[][] directions = {{0, -2}, {0, 2}, {-2, 0}, {2, 0}};
        for (int[] d : directions) {
            int nx = p.x() + d[0];
            int ny = p.y() + d[1];
            if (nx > 0 && nx < width - 1 && ny > 0 && ny < height - 1 && grid[ny][nx] == CellType.WALL) {
                neighbors.add(new Point(nx, ny));
            }
        }
        return neighbors;
    }
}
