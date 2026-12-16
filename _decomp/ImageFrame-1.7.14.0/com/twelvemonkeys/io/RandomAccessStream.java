// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.io.EOFException;
import java.io.DataOutput;
import java.io.DataInput;

public abstract class RandomAccessStream implements Seekable, DataInput, DataOutput
{
    SeekableInputStream inputView;
    SeekableOutputStream outputView;
    
    public RandomAccessStream() {
        this.inputView = null;
        this.outputView = null;
    }
    
    public int read() throws IOException {
        try {
            return this.readByte() & 0xFF;
        }
        catch (final EOFException ex) {
            return -1;
        }
    }
    
    public int read(final byte[] array, final int n, final int n2) throws IOException {
        if (array == null) {
            throw new NullPointerException("bytes == null");
        }
        if (n < 0 || n > array.length || n2 < 0 || n + n2 > array.length || n + n2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (n2 == 0) {
            return 0;
        }
        final int read = this.read();
        if (read == -1) {
            return -1;
        }
        array[n] = (byte)read;
        int i = 1;
        try {
            while (i < n2) {
                final int read2 = this.read();
                if (read2 == -1) {
                    break;
                }
                array[n + i] = (byte)read2;
                ++i;
            }
        }
        catch (final IOException ex) {}
        return i;
    }
    
    public final int read(final byte[] array) throws IOException {
        return this.read(array, 0, (array != null) ? array.length : 1);
    }
    
    public final SeekableInputStream asInputStream() {
        if (this.inputView == null) {
            this.inputView = new InputStreamView(this);
        }
        return this.inputView;
    }
    
    public final SeekableOutputStream asOutputStream() {
        if (this.outputView == null) {
            this.outputView = new OutputStreamView(this);
        }
        return this.outputView;
    }
    
    static final class InputStreamView extends SeekableInputStream
    {
        private final RandomAccessStream mStream;
        
        public InputStreamView(final RandomAccessStream mStream) {
            if (mStream == null) {
                throw new IllegalArgumentException("stream == null");
            }
            this.mStream = mStream;
        }
        
        @Override
        public boolean isCached() {
            return this.mStream.isCached();
        }
        
        @Override
        public boolean isCachedFile() {
            return this.mStream.isCachedFile();
        }
        
        @Override
        public boolean isCachedMemory() {
            return this.mStream.isCachedMemory();
        }
        
        @Override
        protected void closeImpl() throws IOException {
            this.mStream.close();
        }
        
        @Override
        protected void flushBeforeImpl(final long n) throws IOException {
            this.mStream.flushBefore(n);
        }
        
        @Override
        protected void seekImpl(final long n) throws IOException {
            this.mStream.seek(n);
        }
        
        @Override
        public int read() throws IOException {
            return this.mStream.read();
        }
        
        @Override
        public int read(final byte[] array, final int n, final int n2) throws IOException {
            return this.mStream.read(array, n, n2);
        }
    }
    
    static final class OutputStreamView extends SeekableOutputStream
    {
        private final RandomAccessStream mStream;
        
        public OutputStreamView(final RandomAccessStream mStream) {
            if (mStream == null) {
                throw new IllegalArgumentException("stream == null");
            }
            this.mStream = mStream;
        }
        
        @Override
        public boolean isCached() {
            return this.mStream.isCached();
        }
        
        @Override
        public boolean isCachedFile() {
            return this.mStream.isCachedFile();
        }
        
        @Override
        public boolean isCachedMemory() {
            return this.mStream.isCachedMemory();
        }
        
        @Override
        protected void closeImpl() throws IOException {
            this.mStream.close();
        }
        
        @Override
        protected void flushBeforeImpl(final long n) throws IOException {
            this.mStream.flushBefore(n);
        }
        
        @Override
        protected void seekImpl(final long n) throws IOException {
            this.mStream.seek(n);
        }
        
        @Override
        public void write(final int n) throws IOException {
            this.mStream.write(n);
        }
        
        @Override
        public void write(final byte[] array, final int n, final int n2) throws IOException {
            this.mStream.write(array, n, n2);
        }
    }
}
