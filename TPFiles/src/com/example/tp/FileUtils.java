package com.example.tp;

import java.io.File;

public class FileUtils {

    public static void deleteIfExists(String path) {
        File f = new File(path);
        if (f.exists()) {
            f.delete();
        }
    }

    public static long size(String path) {
        File f = new File(path);
        return f.exists() ? f.length() : -1;
    }

    public static boolean exists(String path) {
        return new File(path).exists();
    }
}
