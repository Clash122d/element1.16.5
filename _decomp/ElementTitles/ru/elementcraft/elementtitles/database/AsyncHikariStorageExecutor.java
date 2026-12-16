// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.database;

import ru.elementcraft.elementtitles.database.callable.ResultCallback;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

public class AsyncHikariStorageExecutor extends HikariStorageExecutor
{
    private final ExecutorService executorService;
    
    AsyncHikariStorageExecutor(final int threads, final HikariStorage storage) {
        super(storage);
        this.executorService = Executors.newFixedThreadPool(threads, Thread::new);
    }
    
    @Override
    public void update(final String sql, final Object... to) {
        this.executorService.execute(() -> super.update(sql, to));
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback) {
        this.executorService.execute(() -> super.result(sql, callback));
    }
    
    @Override
    public void result(final String sql, final ResultCallback callback, final Object... to) {
        this.executorService.execute(() -> super.result(sql, callback, to));
    }
}
