// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.regexp;

import java.io.IOException;
import java.io.InputStream;

public final class StreamCharacterIterator implements CharacterIterator
{
    private final InputStream is;
    private final StringBuffer buff;
    private boolean closed;
    
    public StreamCharacterIterator(final InputStream is) {
        this.is = is;
        this.buff = new StringBuffer(512);
        this.closed = false;
    }
    
    public char charAt(final int index) {
        try {
            this.ensure(index);
            return this.buff.charAt(index);
        }
        catch (final IOException ex) {
            throw new StringIndexOutOfBoundsException(ex.getMessage());
        }
    }
    
    private void ensure(final int n) throws IOException {
        if (this.closed) {
            return;
        }
        if (n < this.buff.length()) {
            return;
        }
        this.read(n + 1 - this.buff.length());
    }
    
    public boolean isEnd(final int n) {
        if (this.buff.length() > n) {
            return false;
        }
        try {
            this.ensure(n);
            return this.buff.length() <= n;
        }
        catch (final IOException ex) {
            throw new StringIndexOutOfBoundsException(ex.getMessage());
        }
    }
    
    private int read(final int n) throws IOException {
        if (this.closed) {
            return 0;
        }
        int n2 = n;
        while (--n2 >= 0) {
            final int read = this.is.read();
            if (read < 0) {
                this.closed = true;
                break;
            }
            this.buff.append((char)read);
        }
        return n - n2;
    }
    
    private void readAll() throws IOException {
        while (!this.closed) {
            this.read(1000);
        }
    }
    
    public String substring(final int beginIndex) {
        try {
            this.readAll();
            return this.buff.toString().substring(beginIndex);
        }
        catch (final IOException ex) {
            throw new StringIndexOutOfBoundsException(ex.getMessage());
        }
    }
    
    public String substring(final int beginIndex, final int endIndex) {
        try {
            this.ensure(beginIndex + endIndex);
            return this.buff.toString().substring(beginIndex, endIndex);
        }
        catch (final IOException ex) {
            throw new StringIndexOutOfBoundsException(ex.getMessage());
        }
    }
}
