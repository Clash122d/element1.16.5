// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.utils;

import java.nio.file.Path;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.CopyOption;
import java.io.FileInputStream;
import java.io.File;
import java.util.Comparator;

public class FileUtils
{
    public static final Comparator<File> BY_NUMBER_THAN_STRING;
    private static final ClassLoader NULL_CLASSLOADER;
    
    public static void removeFolderRecursively(final File folder) {
        if (folder.exists()) {
            final File[] listFiles;
            final File[] files = listFiles = folder.listFiles();
            for (final File file : listFiles) {
                if (file.isDirectory()) {
                    removeFolderRecursively(file);
                }
                else if (!file.delete()) {
                    file.deleteOnExit();
                }
            }
            if (!folder.delete()) {
                folder.deleteOnExit();
            }
        }
    }
    
    public static long copy(final File from, final File to) throws IOException {
        final FileInputStream stream = new FileInputStream(from);
        final long result = Files.copy(stream, to.toPath(), new CopyOption[0]);
        stream.close();
        return result;
    }
    
    public static long copy(final InputStream from, final File to) throws IOException {
        return Files.copy(from, to.toPath(), new CopyOption[0]);
    }
    
    public static void copyZipEntry(final File zipFile, final String fileName, final File outputFile) throws IOException {
        try (final FileSystem fileSystem = FileSystems.newFileSystem(zipFile.toPath(), FileUtils.NULL_CLASSLOADER)) {
            final Path fileToExtract = fileSystem.getPath(fileName, new String[0]);
            Files.copy(fileToExtract, outputFile.toPath(), new CopyOption[0]);
        }
    }
    
    static {
        BY_NUMBER_THAN_STRING = ((file1, file2) -> {
            final String name1 = file1.getName();
            final String name2 = file2.getName();
            boolean isNumber1 = false;
            boolean isNumber2 = false;
            int value1 = 0;
            int value2 = 0;
            if (name1.matches("[0-9]+")) {
                isNumber1 = true;
                value1 = Integer.parseInt(name1);
            }
            if (name2.matches("[0-9]+")) {
                isNumber2 = true;
                value2 = Integer.parseInt(name2);
            }
            if (isNumber1 && isNumber2) {
                return Integer.compare(value1, value2);
            }
            else if (!isNumber1 && !isNumber2) {
                return name1.compareTo(name2);
            }
            else if (!isNumber2) {
                return -1;
            }
            else {
                return 1;
            }
        });
        NULL_CLASSLOADER = null;
    }
}
