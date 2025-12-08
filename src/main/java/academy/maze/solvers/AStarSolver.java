package academy.maze.solvers;

import academy.maze.Solver;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.util.*;

public class AStarSolver implements Solver {

    @Override
    public Path solve(Maze maze, Point start, Point end) {
        if (!isValid(maze, start) || !isValid(maze, end)) {
            return new Path(new Point[0]);
        }

        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.fScore));

        Map<Point, Integer> gScore = new HashMap<>();
        Map<Point, Point> cameFrom = new HashMap<>();

        gScore.put(start, 0);
        pq.add(new Node(start, heuristic(start, end)));
        cameFrom.put(start, null);

        while (!pq.isEmpty()) {
            Point current = pq.poll().point;

            if (current.equals(end)) {
                return reconstructPath(cameFrom, end);
            }

            for (Point neighbor : getNeighbors(maze, current)) {
                int tentativeGScore = gScore.get(current) + 1;

                if (tentativeGScore < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) {
                    cameFrom.put(neighbor, current);
                    gScore.put(neighbor, tentativeGScore);
                    int fScore = tentativeGScore + heuristic(neighbor, end);
                    pq.add(new Node(neighbor, fScore));
                }
            }
        }

        return new Path(new Point[0]);
    }

    private int heuristic(Point a, Point b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    private record Node(Point point, int fScore) {}

    private Path reconstructPath(Map<Point, Point> cameFrom, Point current) {
        List<Point> path = new ArrayList<>();
        while (current != null) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return new Path(path.toArray(new Point[0]));
    }

    private List<Point> getNeighbors(Maze maze, Point p) {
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

    private boolean isValid(Maze maze, Point p) {
        CellType[][] grid = maze.cells();
        return p.y() >= 0
                && p.y() < grid.length
                && p.x() >= 0
                && p.x() < grid[0].length
                && grid[p.y()][p.x()] != CellType.WALL;
    }
}
