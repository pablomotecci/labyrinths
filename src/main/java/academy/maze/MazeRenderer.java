package academy.maze;

import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import academy.maze.dto.Path;
import academy.maze.dto.Point;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MazeRenderer {

    public void render(Maze maze, Writer writer) throws IOException {
        render(maze, writer, null);
    }

    public void render(Maze maze, Writer writer, Path path) throws IOException {

        CellType[][] grid = maze.cells();

        int height = grid.length;
        int width = grid[0].length;


        Set<Point> pathPoints = new HashSet<>();
        Point start = null;
        Point end = null;

        if (path != null && path.points().length > 0) {
            pathPoints.addAll(Arrays.asList(path.points()));
            start = path.points()[0];
            end = path.points()[path.points().length - 1];
        }

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Point p = new Point(j, i);

                if (pathPoints.contains(p)) {
                    if (p.equals(start)) {
                        writer.write("O");
                    } else if (p.equals(end)) {
                        writer.write("X");
                    } else {
                        writer.write(".");
                    }
                } else if (grid[i][j] == CellType.WALL) {
                    writer.write("#");
                } else {
                    writer.write(" ");
                }
            }
            writer.write("\n");
        }
    }
}
