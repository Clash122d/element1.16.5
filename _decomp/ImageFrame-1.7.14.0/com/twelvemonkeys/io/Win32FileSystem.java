// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.File;

final class Win32FileSystem extends FileSystem
{
    public long getFreeSpace(final File file) {
        try {
            final BufferedReader exec = FileSystem.exec(new String[] { "CMD.EXE", "/C", "DIR", "/-C", file.getAbsolutePath() });
            String s = null;
            try {
                String line;
                while ((line = exec.readLine()) != null) {
                    s = line;
                }
            }
            finally {
                FileUtil.close(exec);
            }
            if (s != null) {
                final int lastIndex = s.lastIndexOf(" bytes free");
                final int lastIndex2 = s.lastIndexOf(32, lastIndex - 1);
                if (lastIndex2 >= 0 && lastIndex >= 0) {
                    try {
                        return Long.parseLong(s.substring(lastIndex2 + 1, lastIndex));
                    }
                    catch (final NumberFormatException ex) {}
                }
            }
        }
        catch (final IOException ex2) {}
        return 0L;
    }
    
    @Override
    long getTotalSpace(final File file) {
        return this.getFreeSpace(file);
    }
    
    @Override
    String getName() {
        return "Win32";
    }
}
