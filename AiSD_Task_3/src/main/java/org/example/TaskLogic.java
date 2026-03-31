package org.example;

import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class TaskLogic {

    static List<String> solve(String extension, String rootPath, boolean useStack, boolean useCustom) {
        if (useStack && useCustom)  return solveCustomStack(extension, rootPath);
        if (useStack && !useCustom) return solveStandardStack(extension, rootPath);
        if (!useStack && useCustom) return solveCustomQueue(extension, rootPath);
        return solveStandardQueue(extension, rootPath);
    }

    private static List<String> solveCustomStack(String extension, String rootPath) {
        List<String> result = new ArrayList<>();
        File root = new File(rootPath);

        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Папка не найдена: " + rootPath);
            return result;
        }

        Deque<File> stack = new SimpleDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            File current = stack.pop();

            File[] entries = current.listFiles();
            if (entries == null) continue;

            for (File entry : entries) {
                if (entry.isDirectory()) {
                    stack.push(entry);
                } else if (entry.getName().endsWith("." + extension)) {
                    result.add(entry.getAbsolutePath());
                }
            }
        }

        return result;
    }

    private static List<String> solveStandardStack(String extension, String rootPath) {
        List<String> result = new ArrayList<>();
        File root = new File(rootPath);

        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Папка не найдена: " + rootPath);
            return result;
        }

        Deque<File> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            File current = stack.pop();

            File[] entries = current.listFiles();
            if (entries == null) continue;

            for (File entry : entries) {
                if (entry.isDirectory()) {
                    stack.push(entry);
                } else if (entry.getName().endsWith("." + extension)) {
                    result.add(entry.getAbsolutePath());
                }
            }
        }

        return result;
    }

    private static List<String> solveCustomQueue(String extension, String rootPath) {
        List<String> result = new ArrayList<>();
        File root = new File(rootPath);

        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Папка не найдена: " + rootPath);
            return result;
        }

        Deque<File> queue = new SimpleDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            File current = queue.poll();

            File[] entries = current.listFiles();
            if (entries == null) continue;

            for (File entry : entries) {
                if (entry.isDirectory()) {
                    queue.add(entry);
                } else if (entry.getName().endsWith("." + extension)) {
                    result.add(entry.getAbsolutePath());
                }
            }
        }

        return result;
    }

    private static List<String> solveStandardQueue(String extension, String rootPath) {
        List<String> result = new ArrayList<>();
        File root = new File(rootPath);

        if (!root.exists() || !root.isDirectory()) {
            System.out.println("Папка не найдена: " + rootPath);
            return result;
        }

        Deque<File> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            File current = queue.poll();

            File[] entries = current.listFiles();
            if (entries == null) continue;

            for (File entry : entries) {
                if (entry.isDirectory()) {
                    queue.add(entry);
                } else if (entry.getName().endsWith("." + extension)) {
                    result.add(entry.getAbsolutePath());
                }
            }
        }

        return result;
    }
}