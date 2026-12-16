// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.io;

import java.io.IOException;
import java.io.PrintStream;
import ru.elementcraft.commons.__libraries__.jodd.util.StringPool;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.InputStream;

public class StreamGobbler extends Thread
{
    protected final InputStream is;
    protected final String prefix;
    protected final OutputStream out;
    protected final Object lock;
    protected boolean end;
    
    public StreamGobbler(final InputStream is) {
        this(is, null, null);
    }
    
    public StreamGobbler(final InputStream is, final OutputStream output) {
        this(is, output, null);
    }
    
    public StreamGobbler(final InputStream is, final OutputStream output, final String prefix) {
        this.lock = new Object();
        this.end = false;
        this.is = is;
        this.prefix = prefix;
        this.out = output;
    }
    
    @Override
    public void run() {
        final InputStreamReader isr = new InputStreamReader(this.is);
        try (final BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (this.out != null) {
                    if (this.prefix != null) {
                        this.out.write(this.prefix.getBytes());
                    }
                    this.out.write(line.getBytes());
                    this.out.write(StringPool.BYTES_NEW_LINE);
                }
            }
        }
        catch (final IOException ioe) {
            if (this.out != null) {
                ioe.printStackTrace(new PrintStream(this.out));
            }
        }
        finally {
            if (this.out != null) {
                try {
                    this.out.flush();
                }
                catch (final IOException ex) {}
            }
        }
        synchronized (this.lock) {
            this.lock.notifyAll();
            this.end = true;
        }
    }
    
    public void waitFor() {
        try {
            synchronized (this.lock) {
                if (!this.end) {
                    this.lock.wait();
                }
            }
        }
        catch (final InterruptedException ignore) {
            Thread.currentThread().interrupt();
        }
    }
}
