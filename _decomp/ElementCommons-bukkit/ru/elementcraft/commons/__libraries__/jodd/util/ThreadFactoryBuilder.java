// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.Executors;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;

public class ThreadFactoryBuilder
{
    private String nameFormat;
    private Boolean daemonThread;
    private Integer priority;
    private Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
    private ThreadFactory backingThreadFactory;
    
    public ThreadFactoryBuilder() {
        this.uncaughtExceptionHandler = null;
        this.backingThreadFactory = null;
    }
    
    public static ThreadFactoryBuilder create() {
        return new ThreadFactoryBuilder();
    }
    
    public ThreadFactoryBuilder withNameFormat(final String nameFormat) {
        this.nameFormat = nameFormat;
        return this;
    }
    
    public ThreadFactoryBuilder withDaemon(final boolean daemon) {
        this.daemonThread = daemon;
        return this;
    }
    
    public ThreadFactoryBuilder withPriority(final int priority) {
        this.priority = priority;
        return this;
    }
    
    public ThreadFactoryBuilder withUncaughtExceptionHandler(final Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.uncaughtExceptionHandler = Objects.requireNonNull(uncaughtExceptionHandler);
        return this;
    }
    
    public ThreadFactoryBuilder withBackingThreadFactory(final ThreadFactory backingThreadFactory) {
        this.backingThreadFactory = Objects.requireNonNull(backingThreadFactory);
        return this;
    }
    
    public ThreadFactory get() {
        return get(this);
    }
    
    private static ThreadFactory get(final ThreadFactoryBuilder builder) {
        final String nameFormat = builder.nameFormat;
        final Boolean daemon = builder.daemonThread;
        final Integer priority = builder.priority;
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = builder.uncaughtExceptionHandler;
        final ThreadFactory backingThreadFactory = (builder.backingThreadFactory != null) ? builder.backingThreadFactory : Executors.defaultThreadFactory();
        final AtomicLong count = (nameFormat != null) ? new AtomicLong(0L) : null;
        return runnable -> {
            final Thread thread = backingThreadFactory.newThread(runnable);
            if (nameFormat != null) {
                final String name = String.format(nameFormat, count.getAndIncrement());
                thread.setName(name);
            }
            if (daemon != null) {
                thread.setDaemon(daemon);
            }
            if (priority != null) {
                thread.setPriority(priority);
            }
            if (uncaughtExceptionHandler != null) {
                thread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return thread;
        };
    }
}
