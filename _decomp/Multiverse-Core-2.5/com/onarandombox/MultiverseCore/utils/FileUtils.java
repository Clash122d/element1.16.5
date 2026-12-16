// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import java.util.logging.Logger;
import java.io.IOException;
import com.dumptruckman.minecraft.util.Logging;
import java.io.File;

public class FileUtils
{
    private static final int COPY_BLOCK_SIZE = 1024;
    
    protected FileUtils() {
        throw new UnsupportedOperationException();
    }
    
    public static boolean deleteFolder(final File file) {
        try {
            org.apache.commons.io.FileUtils.deleteDirectory(file);
            return true;
        }
        catch (final IOException e) {
            Logging.warning(e.getMessage(), new Object[0]);
            return false;
        }
    }
    
    public static boolean deleteFolderContents(final File file) {
        try {
            org.apache.commons.io.FileUtils.cleanDirectory(file);
            return true;
        }
        catch (final IOException e) {
            Logging.warning(e.getMessage(), new Object[0]);
            return false;
        }
    }
    
    public static boolean copyFolder(final File source, final File target, final Logger log) {
        try {
            org.apache.commons.io.FileUtils.copyDirectory(source, target);
            return true;
        }
        catch (final IOException e) {
            log.warning(e.getMessage());
            return false;
        }
    }
}
