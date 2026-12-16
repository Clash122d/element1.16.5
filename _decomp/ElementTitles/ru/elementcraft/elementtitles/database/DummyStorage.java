// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

@Deprecated
public class DummyStorage implements Storage
{
    @Override
    public boolean isClosed() {
        return false;
    }
    
    @Override
    public StorageExecutor executor() {
        return new DummyStorageExecutor();
    }
    
    @Override
    public StorageExecutor asyncExecutor() {
        return new DummyStorageExecutor();
    }
    
    @Override
    public void close() throws Exception {
    }
}
