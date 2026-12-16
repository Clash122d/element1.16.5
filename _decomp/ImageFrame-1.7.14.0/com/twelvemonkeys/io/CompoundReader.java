// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.util.ArrayList;
import com.twelvemonkeys.lang.Validate;
import java.util.Iterator;
import java.util.List;
import java.io.Reader;

public class CompoundReader extends Reader
{
    private Reader current;
    private List<Reader> readers;
    protected final Object finalLock;
    protected final boolean markSupported;
    private int currentReader;
    private int markedReader;
    private long mark;
    private long next;
    
    public CompoundReader(final Iterator<Reader> finalLock) {
        super(Validate.notNull(finalLock, "readers"));
        this.finalLock = finalLock;
        this.readers = new ArrayList<Reader>();
        boolean markSupported = true;
        while (finalLock.hasNext()) {
            final Reader reader = finalLock.next();
            if (reader == null) {
                throw new NullPointerException("readers cannot contain null-elements");
            }
            this.readers.add(reader);
            markSupported = (markSupported && reader.markSupported());
        }
        this.markSupported = markSupported;
        this.current = this.nextReader();
    }
    
    protected final Reader nextReader() {
        if (this.currentReader >= this.readers.size()) {
            this.current = new EmptyReader();
        }
        else {
            this.current = this.readers.get(this.currentReader++);
        }
        this.next = 0L;
        return this.current;
    }
    
    protected final void ensureOpen() throws IOException {
        if (this.readers == null) {
            throw new IOException("Stream closed");
        }
    }
    
    @Override
    public void close() throws IOException {
        final Iterator<Reader> iterator = this.readers.iterator();
        while (iterator.hasNext()) {
            iterator.next().close();
        }
        this.readers = null;
    }
    
    @Override
    public void mark(final int readAheadLimit) throws IOException {
        if (readAheadLimit < 0) {
            throw new IllegalArgumentException("Read limit < 0");
        }
        synchronized (this.finalLock) {
            this.ensureOpen();
            this.mark = this.next;
            this.markedReader = this.currentReader;
            this.current.mark(readAheadLimit);
        }
    }
    
    @Override
    public void reset() throws IOException {
        synchronized (this.finalLock) {
            this.ensureOpen();
            if (this.currentReader != this.markedReader) {
                for (int i = this.currentReader; i >= this.markedReader; --i) {
                    this.readers.get(i).reset();
                }
                this.currentReader = this.markedReader - 1;
                this.nextReader();
            }
            this.current.reset();
            this.next = this.mark;
        }
    }
    
    @Override
    public boolean markSupported() {
        return this.markSupported;
    }
    
    @Override
    public int read() throws IOException {
        synchronized (this.finalLock) {
            final int read = this.current.read();
            if (read < 0 && this.currentReader < this.readers.size()) {
                this.nextReader();
                return this.read();
            }
            ++this.next;
            return read;
        }
    }
    
    @Override
    public int read(final char[] array, final int n, final int n2) throws IOException {
        synchronized (this.finalLock) {
            final int read = this.current.read(array, n, n2);
            if (read < 0 && this.currentReader < this.readers.size()) {
                this.nextReader();
                return this.read(array, n, n2);
            }
            this.next += read;
            return read;
        }
    }
    
    @Override
    public boolean ready() throws IOException {
        return this.current.ready();
    }
    
    @Override
    public long skip(final long n) throws IOException {
        synchronized (this.finalLock) {
            final long skip = this.current.skip(n);
            if (skip == 0L && this.currentReader < this.readers.size()) {
                this.nextReader();
                return this.skip(n);
            }
            this.next += skip;
            return skip;
        }
    }
}
