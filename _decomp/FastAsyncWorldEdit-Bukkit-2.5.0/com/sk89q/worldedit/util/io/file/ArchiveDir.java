// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io.file;

import java.nio.file.Path;
import java.io.Closeable;

public interface ArchiveDir extends Closeable
{
    Path getPath();
}
