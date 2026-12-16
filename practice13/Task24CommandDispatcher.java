package semester1.practice13;

import java.util.HashMap;

interface Command {
    void execute();
}

class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Доступні команди: /help, /status, /version");
    }
}

class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Статус системи: працює нормально");
    }
}

class VersionCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Версія застосунку: 1.0.0");
    }
}

public class Task24CommandDispatcher {
    public static void main(String[] args) {
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Невідома команда: " + name);
            }
        }
    }
}
