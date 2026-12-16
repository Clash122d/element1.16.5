// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.io.Reader;
import com.twelvemonkeys.lang.Validate;
import java.io.StringReader;

public class StringArrayReader extends StringReader
{
    private StringReader current;
    private String[] strings;
    protected final Object finalLock;
    private int currentSting;
    private int markedString;
    private long mark;
    private long next;
    
    public StringArrayReader(final String[] array) {
        super("");
        Validate.notNull(array, "strings");
        this.lock = array;
        this.finalLock = array;
        this.strings = array.clone();
        this.nextReader();
    }
    
    protected final Reader nextReader() {
        if (this.currentSting >= this.strings.length) {
            this.current = new EmptyReader();
        }
        else {
            this.current = new StringReader(this.strings[this.currentSting++]);
        }
        this.next = 0L;
        return this.current;
    }
    
    protected final void ensureOpen() throws IOException {
        if (this.strings == null) {
            throw new IOException("Stream closed");
        }
    }
    
    @Override
    public void close() {
        super.close();
        this.strings = null;
        this.current.close();
    }
    
    @Override
    public void mark(final int readAheadLimit) throws IOException {
        if (readAheadLimit < 0) {
            throw new IllegalArgumentException("Read limit < 0");
        }
        synchronized (this.finalLock) {
            this.ensureOpen();
            this.mark = this.next;
            this.markedString = this.currentSting;
            this.current.mark(readAheadLimit);
        }
    }
    
    @Override
    public void reset() throws IOException {
        synchronized (this.finalLock) {
            this.ensureOpen();
            if (this.currentSting != this.markedString) {
                this.currentSting = this.markedString - 1;
                this.nextReader();
                this.current.skip(this.mark);
            }
            else {
                this.current.reset();
            }
            this.next = this.mark;
        }
    }
    
    @Override
    public boolean markSupported() {
        return true;
    }
    
    @Override
    public int read() throws IOException {
        synchronized (this.finalLock) {
            final int read = this.current.read();
            if (read < 0 && this.currentSting < this.strings.length) {
                this.nextReader();
                return this.read();
            }
            ++this.next;
            return read;
        }
    }
    
    @Override
    public int read(final char[] cbuf, final int off, final int len) throws IOException {
        synchronized (this.finalLock) {
            final int read = this.current.read(cbuf, off, len);
            if (read < 0 && this.currentSting < this.strings.length) {
                this.nextReader();
                return this.read(cbuf, off, len);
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
            if (skip == 0L && this.currentSting < this.strings.length) {
                this.nextReader();
                return this.skip(n);
            }
            this.next += skip;
            return skip;
        }
    }
}
