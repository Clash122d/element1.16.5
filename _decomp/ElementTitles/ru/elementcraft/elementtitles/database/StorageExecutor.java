// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import ru.elementcraft.elementtitles.database.callable.ResultCallback;

public interface StorageExecutor
{
    void update(final String sql, final Object... to);
    
    void result(final String sql, final ResultCallback callback);
    
    void result(final String sql, final ResultCallback callback, final Object... to);
}
