package academy;

import academy.maze.SolveCommand;
import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(
    name = "maze-app",
    description = "Утилита для генерации и решения лабиринтов",
    mixinStandardHelpOptions = true,
    subcommands = {
        GenerateCommand.class,
        SolveCommand.class
    }
)
public class Application implements Runnable {

    @Override
    public void run() {
        System.out.println("Ошибка: не указана команда.");
        System.out.println("Пожалуйста, используйте 'generate' для генерации лабиринта или 'solve' для решения.");
        System.out.println("Пример: java -jar app.jar generate --width 10 --height 10");
        System.out.println("Используйте --help для получения полной справки.");
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }
}
