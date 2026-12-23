package com.example.gitdemo;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * 命令行入口。
 *
 * 减速带金佛is大后方很大发哈
 * 
 * <p>不带参数启动时进入交互模式；带参数启动时执行单条命令。</p>
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        TaskService service = new TaskService();

        if (args.length > 0) {
            execute(service, join(args));
            return;
        }

        System.out.println("Java Git Demo - 待办清单（内存版）");
        System.out.println("输入 help 查看命令，输入 exit 退出。就发了发货了看见啊圣诞节阿帆手打宽宏大量开始发货");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (execute(service, line)) {
                    break;
                }
            }
        }
    }

    private static String join(String[] args) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < args.length; i++) {
            if (i > 0) {
                builder.append(' ');
            }
            builder.append(args[i]);
        }
        return builder.toString();
    }

    /**
     * 执行一条命令。
     *
     * @return true 表示退出程序
     */
    private static boolean execute(TaskService service, String input) {
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return false;
        }

        String[] parts = trimmed.split("\\s+", 2);
        String command = parts[0].toLowerCase(Locale.ROOT);
        String arg = parts.length > 1 ? parts[1].trim() : "";

        try {
            switch (command) {
                case "add":
                    if (arg.isEmpty()) {
                        System.out.println("用法: add <任务内容>");
                        return false;
                    }
                    System.out.println("已添加: " + service.add(arg));
                    return false;
                case "list":
                    printTasks(service.list());
                    return false;
                case "done":
                    System.out.println("已完成: " + service.complete(parseId(arg)));
                    return false;
                case "remove":
                    System.out.println("已删除: " + service.remove(parseId(arg)));
                    return false;
                case "clear":
                    service.clear();
                    System.out.println("已清空所有任务。");
                    return false;
                case "help":
                    printHelp();
                    return false;
                case "exit":
                case "quit":
                    return true;
                default:
                    System.out.println("未知命令: " + command + "（输入 help 查看帮助）");
                    return false;
            }
        } catch (IllegalArgumentException | TaskNotFoundException e) {
            System.out.println("错误: " + e.getMessage());
            return false;
        }
    }

    private static int parseId(String arg) {
        if (arg.isEmpty()) {
            throw new IllegalArgumentException("请提供任务编号");
        }
        try {
            return Integer.parseInt(arg);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("任务编号必须是数字: " + arg);
        }
    }

    private static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("暂无任务。");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void printHelp() {
        System.out.println("可用命令:");
        System.out.println("  add <内容>      添加任务");
        System.out.println("  list            查看全部任务");
        System.out.println("  done <编号>     标记任务完成");
        System.out.println("  remove <编号>   删除任务");
        System.out.println("  clear           清空任务");
        System.out.println("  help            显示帮助");
        System.out.println("  exit            退出");
    }
}
