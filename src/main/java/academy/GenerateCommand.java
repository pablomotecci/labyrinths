package academy;

import academy.maze.Generator;
import academy.maze.MazeRenderer;
import academy.maze.dto.Maze;
import academy.maze.generators.DFSGenerator;
import academy.maze.generators.PrimGenerator;
import java.io.File;
import java.io.IOException;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "generate", description = "Generate a maze with specified algorithm and dimensions.")
public class GenerateCommand implements Runnable {

    @Option(names = "--width", description = "Maze width", required = true)
    private int width;

    @Option(names = "--height", description = "Maze height", required = true)
    private int height;

    @Option(names = "--output", description = "File for saving the maze")
    private File outputFile;

    @Option(names = "--algorithm", description = "Generation algorithm (DFS or Prim)", defaultValue = "dfs")
    private String algorithm;

    @Override
    public void run() {
        Generator generator;
        if ("prim".equalsIgnoreCase(algorithm)) {
            generator = new PrimGenerator();
            // System.out.println("Используется алгоритм Прима...");
        } else {
            // System.err.println("Используется алгоритм DFS...");
            generator = new DFSGenerator();
        }

        Maze maze = generator.generate(width, height);
        MazeRenderer renderer = new MazeRenderer();
        try {
            if (outputFile != null) {
                File parentDir = outputFile.getParentFile();
                if (parentDir != null && !parentDir.exists() && !parentDir.mkdirs()) {
                    throw new IOException("Не удалось создать директорию: " + parentDir);
                }
                try (var fileWriter = java.nio.file.Files.newBufferedWriter(outputFile.toPath())) {
                    renderer.render(maze, fileWriter);
                    // System.out.println("Лабиринт сохранен в файл: " + outputFile.getAbsolutePath());
                }
            } else {
                var stringWriter = new java.io.StringWriter();
                renderer.render(maze, stringWriter);
                System.out.println(stringWriter);
            }
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
