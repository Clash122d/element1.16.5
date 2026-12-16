// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Task implements Runnable
{
    private static final AtomicInteger counter;
    public volatile boolean stop;
    private volatile Object result;
    private volatile boolean finished;
    private Thread thread;
    private volatile Exception ex;
    
    public abstract void call() throws Exception;
    
    @Override
    public void run() {
        try {
            this.call();
        }
        catch (final Exception ex) {
            this.ex = ex;
        }
        this.finished = true;
    }
    
    public Task execute() {
        return this.execute(this.getClass().getName() + ":" + Task.counter.getAndIncrement());
    }
    
    public Task execute(final String name) {
        (this.thread = new Thread(this, name)).setDaemon(true);
        this.thread.start();
        return this;
    }
    
    public Object get() {
        final Exception exception = this.getException();
        if (exception != null) {
            throw new RuntimeException(exception);
        }
        return this.result;
    }
    
    public boolean isFinished() {
        return this.finished;
    }
    
    public Exception getException() {
        this.join();
        if (this.ex != null) {
            return this.ex;
        }
        return null;
    }
    
    public void join() {
        this.stop = true;
        if (this.thread == null) {
            throw new IllegalStateException("Thread not started");
        }
        try {
            this.thread.join();
        }
        catch (final InterruptedException ex) {}
    }
    
    static {
        counter = new AtomicInteger();
    }
}
