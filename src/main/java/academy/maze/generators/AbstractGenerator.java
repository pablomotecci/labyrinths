package academy.maze.generators;

import academy.maze.Generator;
import academy.maze.dto.CellType;
import academy.maze.dto.Maze;
import java.util.Arrays;

public abstract class AbstractGenerator implements Generator {

    @Override
    public final Maze generate(int width, int height) {
        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Width and height must be at least 1");
        }

        if (width < 3 || height < 3) {
            CellType[][] cells = new CellType[height][width];
            for (int i = 0; i < height; i++) {
                Arrays.fill(cells[i], CellType.PATH);
            }
            return new Maze(cells);
        }

        return generateMaze(width, height);
    }

    protected abstract Maze generateMaze(int width, int height);

    protected CellType[][] createGrid(int height, int width) {
        CellType[][] cells = new CellType[height][width];
        for (int i = 0; i < height; i++) {
            Arrays.fill(cells[i], CellType.WALL);
        }
        return cells;
    }
}
