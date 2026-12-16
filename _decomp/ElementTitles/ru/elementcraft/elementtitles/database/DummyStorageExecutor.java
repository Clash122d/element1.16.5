// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import ru.elementcraft.elementtitles.database.callable.ResultCallback;

@Deprecated
public class DummyStorageExecutor implements StorageExecutor
{
    @Override
    public void update(final String sql, final Object... to) {
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback) {
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback, final Object... to) {
    }
}
