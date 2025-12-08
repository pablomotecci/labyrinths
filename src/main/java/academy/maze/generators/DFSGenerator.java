package academy.maze.generators;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;

public class DFSGenerator implements Generator {
    @Override
    public Maze generate(int width, int height) {
        if (width < 3 || height < 3) {
            throw new IllegalArgumentException("Ширина и высота лабиринта должны быть не менее 3");
        }
        CellType[][] cells = new CellType[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                cells[i][j] = CellType.WALL;
            }
        }
        Random rand = new Random();

        int startX = 2 * rand.nextInt((width - 1) / 2) + 1;
        int startY = 2 * rand.nextInt((height - 1) / 2) + 1;
        Point startPoint = new Point(startX, startY);
        cells[startPoint.y()][startPoint.x()] = CellType.PATH;
        Deque<Point> deque = new ArrayDeque<>();
        deque.push(startPoint);

        while (!deque.isEmpty()) {
            Point current = deque.peek();
            List<Point> neighbors = new ArrayList<>();

            int nextX = current.x();
            int nextY = current.y() - 2;

            if (nextY > 0 && cells[nextY][nextX] == CellType.WALL) {
                neighbors.add(new Point(nextX, nextY));
            }

            nextY = current.y() + 2;

            if (nextY < height - 1 && cells[nextY][nextX] == CellType.WALL) {
                neighbors.add(new Point(nextX, nextY));
            }

            nextX = current.x() - 2;
            nextY = current.y();

            if (nextX > 0 && cells[nextY][nextX] == CellType.WALL) {
                neighbors.add(new Point(nextX, nextY));
            }

            nextX = current.x() + 2;

            if (nextX < width - 1 && cells[nextY][nextX] == CellType.WALL) {
                neighbors.add(new Point(nextX, nextY));
            }

            if (!neighbors.isEmpty()) {
                Point next = neighbors.get(rand.nextInt(neighbors.size()));

                int wallX = (current.x() + next.x()) / 2;
                int wallY = (current.y() + next.y()) / 2;

                cells[wallY][wallX] = CellType.PATH;
                cells[next.y()][next.x()] = CellType.PATH;

                deque.push(next);
            } else {
                deque.pop();
            }
        }

        return new Maze(cells);
    }
}
