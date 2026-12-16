// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.utils;

import java.io.IOException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.Optional;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.io.Writer;

public class DumperBus extends Writer
{
    private final ExecutorService executor;
    private final BlockingQueue<Optional<String>> lineQueue;
    private final Dumper source;
    private StringBuffer lineBuffer;
    
    public DumperBus(final Dumper source, final int capacity) {
        this.executor = Executors.newSingleThreadExecutor();
        Validate.notNull(source, "Source not provided");
        this.source = source;
        this.lineQueue = new ArrayBlockingQueue<Optional<String>>(capacity, true);
    }
    
    public DumperBus(final Dumper source) {
        this(source, 100);
    }
    
    public void dump() throws IOException {
        this.lineBuffer = new StringBuffer();
        this.runThread(() -> {
            try {
                this.source.dump(this);
            }
            finally {
                this.close();
            }
        });
    }
    
    @Override
    public void write(final char[] str, final int offset, int len) throws IOException {
        synchronized (this.lock) {
            int last = offset + len - 1;
            if (last >= offset && last < str.length && str[last] == '\n') {
                --last;
                --len;
                if (last >= offset && str[last] == '\r') {
                    --len;
                }
                if (len > 0) {
                    this.lineBuffer.append(str, offset, len);
                }
                this.flush();
            }
            else {
                this.lineBuffer.append(str, offset, len);
            }
        }
    }
    
    @Override
    public void flush() throws IOException {
        if (this.lineBuffer.length() > 0) {
            this.append(this.lineBuffer.toString());
        }
        this.lineBuffer.setLength(0);
    }
    
    private void append(final String line) throws IOException {
        try {
            this.lineQueue.put(Optional.ofNullable(line));
        }
        catch (final InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        catch (final Exception e2) {
            throw new IOException(e2);
        }
    }
    
    public String await() throws IOException {
        try {
            if (this.lineQueue.isEmpty() && this.isClosed()) {
                return null;
            }
            return this.lineQueue.take().orElse(null);
        }
        catch (final InterruptedException e) {
            return null;
        }
        catch (final Exception e2) {
            throw new IOException(e2);
        }
    }
    
    @Override
    public void close() throws IOException {
        if (!this.isClosed()) {
            this.flush();
            this.lineBuffer = null;
            this.append(null);
        }
        this.executor.shutdown();
    }
    
    protected boolean isClosed() {
        return this.lineBuffer == null;
    }
    
    public Dumper source() {
        return this.source;
    }
    
    protected void runThread(final Task task) throws IOException {
        try {
            this.executor.submit(() -> {
                task.run();
                return null;
            });
        }
        catch (final Exception e) {
            throw new IOException(e);
        }
    }
    
    @FunctionalInterface
    private interface Task
    {
        void run() throws Exception;
    }
    
    @FunctionalInterface
    public interface Dumper
    {
        void dump(final Writer p0) throws IOException;
    }
}
