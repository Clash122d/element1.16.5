// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import net.jpountz.lz4.LZ4BlockInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import net.jpountz.lz4.LZ4BlockOutputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.File;
import com.fastasyncworldedit.core.internal.io.FaweInputStream;
import java.io.IOException;
import com.fastasyncworldedit.core.internal.io.FaweOutputStream;

public interface StreamChange
{
    void flushChanges(final FaweOutputStream out) throws IOException;
    
    void undoChanges(final FaweInputStream in) throws IOException;
    
    void redoChanges(final FaweInputStream in) throws IOException;
    
    default void flushChanges(final File file) throws IOException {
        try (final BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(file));
             final LZ4BlockOutputStream compressed = new LZ4BlockOutputStream(out);
             final FaweOutputStream fos = new FaweOutputStream(compressed)) {
            this.flushChanges(fos);
        }
    }
    
    default void undoChanges(final File file) throws IOException {
        try (final BufferedInputStream in = new BufferedInputStream(new FileInputStream(file));
             final LZ4BlockInputStream compressed = new LZ4BlockInputStream(in);
             final FaweInputStream fis = new FaweInputStream(compressed)) {
            this.undoChanges(fis);
        }
    }
    
    default void redoChanges(final File file) throws IOException {
        try (final BufferedInputStream in = new BufferedInputStream(new FileInputStream(file));
             final LZ4BlockInputStream compressed = new LZ4BlockInputStream(in);
             final FaweInputStream fis = new FaweInputStream(compressed)) {
            this.redoChanges(fis);
        }
    }
}
