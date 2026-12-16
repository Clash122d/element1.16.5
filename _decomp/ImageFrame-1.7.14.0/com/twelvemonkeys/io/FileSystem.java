// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.File;

abstract class FileSystem
{
    abstract long getFreeSpace(final File p0);
    
    abstract long getTotalSpace(final File p0);
    
    abstract String getName();
    
    static BufferedReader exec(final String[] cmdarray) throws IOException {
        return new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(cmdarray).getInputStream()));
    }
    
    static FileSystem get() {
        final String lowerCase = System.getProperty("os.name").toLowerCase();
        if (lowerCase.contains("windows")) {
            return new Win32FileSystem();
        }
        if (lowerCase.contains("linux") || lowerCase.contains("sun os") || lowerCase.contains("sunos") || lowerCase.contains("solaris") || lowerCase.contains("mpe/ix") || lowerCase.contains("hp-ux") || lowerCase.contains("aix") || lowerCase.contains("freebsd") || lowerCase.contains("irix") || lowerCase.contains("digital unix") || lowerCase.contains("unix") || lowerCase.contains("mac os x")) {
            return new UnixFileSystem();
        }
        return new UnknownFileSystem(lowerCase);
    }
    
    private static class UnknownFileSystem extends FileSystem
    {
        private final String osName;
        
        UnknownFileSystem(final String osName) {
            this.osName = osName;
        }
        
        @Override
        long getFreeSpace(final File file) {
            return 0L;
        }
        
        @Override
        long getTotalSpace(final File file) {
            return 0L;
        }
        
        @Override
        String getName() {
            return "Unknown (" + this.osName + ")";
        }
    }
}
