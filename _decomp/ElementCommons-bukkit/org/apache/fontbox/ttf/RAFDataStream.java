// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import java.io.RandomAccessFile;

class RAFDataStream extends TTFDataStream
{
    private RandomAccessFile raf;
    private File ttfFile;
    private static final int BUFFERSIZE = 16384;
    
    RAFDataStream(final String name, final String mode) throws IOException {
        this(new File(name), mode);
    }
    
    RAFDataStream(final File file, final String mode) throws IOException {
        this.raf = null;
        this.ttfFile = null;
        this.raf = new BufferedRandomAccessFile(file, mode, 16384);
        this.ttfFile = file;
    }
    
    @Override
    public short readSignedShort() throws IOException {
        return this.raf.readShort();
    }
    
    @Override
    public long getCurrentPosition() throws IOException {
        return this.raf.getFilePointer();
    }
    
    @Override
    public void close() throws IOException {
        if (this.raf != null) {
            this.raf.close();
            this.raf = null;
        }
    }
    
    @Override
    public int read() throws IOException {
        return this.raf.read();
    }
    
    @Override
    public int readUnsignedShort() throws IOException {
        return this.raf.readUnsignedShort();
    }
    
    @Override
    public long readLong() throws IOException {
        return this.raf.readLong();
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        this.raf.seek(pos);
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        return this.raf.read(b, off, len);
    }
    
    @Override
    public InputStream getOriginalData() throws IOException {
        return new FileInputStream(this.ttfFile);
    }
    
    @Override
    public long getOriginalDataSize() {
        return this.ttfFile.length();
    }
}
