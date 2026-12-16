// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.ArchiveEntry;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.compress.archivers.zip.ZipArchiveOutputStream;

class OpcZipArchiveOutputStream extends ZipArchiveOutputStream
{
    private final OpcOutputStream out;
    
    OpcZipArchiveOutputStream(final OutputStream out) {
        super(out);
        this.out = new OpcOutputStream(out);
    }
    
    @Override
    public void setLevel(final int level) {
        this.out.setLevel(level);
    }
    
    @Override
    public void putArchiveEntry(final ArchiveEntry archiveEntry) throws IOException {
        this.out.putNextEntry(archiveEntry.getName());
    }
    
    @Override
    public void closeArchiveEntry() throws IOException {
        this.out.closeEntry();
    }
    
    @Override
    public void finish() throws IOException {
        this.out.finish();
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.out.write(b, off, len);
    }
    
    @Override
    public void close() throws IOException {
        this.out.close();
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.out.write(b);
    }
    
    @Override
    public void flush() throws IOException {
        this.out.flush();
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.out.write(b);
    }
}
