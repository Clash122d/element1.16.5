// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfwriter;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class COSStandardOutputStream extends FilterOutputStream
{
    public static final byte[] CRLF;
    public static final byte[] LF;
    public static final byte[] EOL;
    private long position;
    private boolean onNewLine;
    
    public COSStandardOutputStream(final OutputStream out) {
        super(out);
        this.position = 0L;
        this.onNewLine = false;
    }
    
    @Deprecated
    public COSStandardOutputStream(final OutputStream out, final int position) {
        super(out);
        this.position = 0L;
        this.onNewLine = false;
        this.position = position;
    }
    
    public COSStandardOutputStream(final OutputStream out, final long position) {
        super(out);
        this.position = 0L;
        this.onNewLine = false;
        this.position = position;
    }
    
    public long getPos() {
        return this.position;
    }
    
    public boolean isOnNewLine() {
        return this.onNewLine;
    }
    
    public void setOnNewLine(final boolean newOnNewLine) {
        this.onNewLine = newOnNewLine;
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.setOnNewLine(false);
        this.out.write(b, off, len);
        this.position += len;
    }
    
    @Override
    public void write(final int b) throws IOException {
        this.setOnNewLine(false);
        this.out.write(b);
        ++this.position;
    }
    
    public void writeCRLF() throws IOException {
        this.write(COSStandardOutputStream.CRLF);
    }
    
    public void writeEOL() throws IOException {
        if (!this.isOnNewLine()) {
            this.write(COSStandardOutputStream.EOL);
            this.setOnNewLine(true);
        }
    }
    
    public void writeLF() throws IOException {
        this.write(COSStandardOutputStream.LF);
    }
    
    static {
        CRLF = new byte[] { 13, 10 };
        LF = new byte[] { 10 };
        EOL = new byte[] { 10 };
    }
}
