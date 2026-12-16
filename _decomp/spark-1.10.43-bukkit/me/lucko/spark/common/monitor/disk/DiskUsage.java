// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.disk;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.file.FileStore;

public enum DiskUsage
{
    private static final FileStore FILE_STORE;
    
    public static long getUsed() {
        if (DiskUsage.FILE_STORE == null) {
            return 0L;
        }
        try {
            final long total = DiskUsage.FILE_STORE.getTotalSpace();
            return total - DiskUsage.FILE_STORE.getUsableSpace();
        }
        catch (final IOException e) {
            return 0L;
        }
    }
    
    public static long getTotal() {
        if (DiskUsage.FILE_STORE == null) {
            return 0L;
        }
        try {
            return DiskUsage.FILE_STORE.getTotalSpace();
        }
        catch (final IOException e) {
            return 0L;
        }
    }
    
    static {
        FileStore fileStore = null;
        try {
            fileStore = Files.getFileStore(Paths.get(".", new String[0]));
        }
        catch (final IOException ex) {}
        FILE_STORE = fileStore;
    }
}
