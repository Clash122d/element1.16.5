// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.BufferedReader;
import com.twelvemonkeys.util.StringTokenIterator;
import java.io.Reader;
import java.io.IOException;
import java.io.File;

final class UnixFileSystem extends FileSystem
{
    @Override
    long getFreeSpace(final File file) {
        try {
            return this.getNumber(file, 3);
        }
        catch (final IOException ex) {
            return 0L;
        }
    }
    
    @Override
    long getTotalSpace(final File file) {
        try {
            return this.getNumber(file, 5);
        }
        catch (final IOException ex) {
            return 0L;
        }
    }
    
    private long getNumber(final File file, final int n) throws IOException {
        final BufferedReader exec = FileSystem.exec(new String[] { "df", "-k", file.getAbsolutePath() });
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
            String nextToken = null;
            final StringTokenIterator stringTokenIterator = new StringTokenIterator(s, " ", -1);
            for (int n2 = 0; n2 < n && stringTokenIterator.hasNext(); ++n2) {
                nextToken = stringTokenIterator.nextToken();
            }
            if (nextToken != null) {
                try {
                    return Long.parseLong(nextToken) * 1024L;
                }
                catch (final NumberFormatException ex) {}
            }
        }
        return 0L;
    }
    
    @Override
    String getName() {
        return "Unix";
    }
}
