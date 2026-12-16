// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

public interface Storage extends AutoCloseable
{
    boolean isClosed();
    
    StorageExecutor executor();
    
    StorageExecutor asyncExecutor();
}
