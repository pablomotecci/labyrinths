package academy.maze.solvers;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public abstract class AbstractSolver implements Solver {

    @Override
    public abstract Path solve(Maze maze, Point start, Point end);

    protected Path reconstructPath(Map<Point, Point> cameFrom, Point current) {
        List<Point> path = new ArrayList<>();
        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
    }

    protected List<Point> getNeighbors(Maze maze, Point p) {
        List<Point> neighbors = new ArrayList<>();
        int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
        for (int[] d : directions) {
            Point next = new Point(p.x() + d[0], p.y() + d[1]);
            if (isValid(maze, next)) {
                neighbors.add(next);
            }
        }
        return neighbors;
    }

    protected boolean isValid(Maze maze, Point p) {
        CellType[][] cells = maze.cells();
        return p.y() >= 0
                && p.y() < cells.length
                && p.x() >= 0
                && p.x() < cells[0].length
                && cells[p.y()][p.x()] != CellType.WALL;
    }
}
