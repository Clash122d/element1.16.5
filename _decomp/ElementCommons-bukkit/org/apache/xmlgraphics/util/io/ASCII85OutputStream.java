// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class ASCII85OutputStream extends FilterOutputStream implements ASCII85Constants, Finalizable
{
    private static final boolean DEBUG = false;
    private int pos;
    private long buffer;
    private int posinline;
    private int bw;
    
    public ASCII85OutputStream(final OutputStream out) {
        super(out);
    }
    
    @Override
    public void write(final int b) throws IOException {
        if (this.pos == 0) {
            this.buffer += ((long)(b << 24) & 0xFF000000L);
        }
        else if (this.pos == 1) {
            this.buffer += ((long)(b << 16) & 0xFF0000L);
        }
        else if (this.pos == 2) {
            this.buffer += ((long)(b << 8) & 0xFF00L);
        }
        else {
            this.buffer += ((long)b & 0xFFL);
        }
        ++this.pos;
        if (this.pos > 3) {
            this.checkedWrite(this.convertWord(this.buffer));
            this.buffer = 0L;
            this.pos = 0;
        }
    }
    
    private void checkedWrite(final byte[] buf) throws IOException {
        this.checkedWrite(buf, buf.length, false);
    }
    
    private void checkedWrite(final byte[] buf, final boolean nosplit) throws IOException {
        this.checkedWrite(buf, buf.length, nosplit);
    }
    
    private void checkedWrite(final byte[] buf, final int len) throws IOException {
        this.checkedWrite(buf, len, false);
    }
    
    private void checkedWrite(final byte[] buf, final int len, final boolean nosplit) throws IOException {
        if (this.posinline + len > 80) {
            final int firstpart = nosplit ? 0 : (len - (this.posinline + len - 80));
            if (firstpart > 0) {
                this.out.write(buf, 0, firstpart);
            }
            this.out.write(10);
            ++this.bw;
            final int rest = len - firstpart;
            if (rest > 0) {
                this.out.write(buf, firstpart, rest);
            }
            this.posinline = rest;
        }
        else {
            this.out.write(buf, 0, len);
            this.posinline += len;
        }
        this.bw += len;
    }
    
    private byte[] convertWord(long word) {
        word &= -1L;
        if (word == 0L) {
            return ASCII85OutputStream.ZERO_ARRAY;
        }
        if (word < 0L) {
            word = -word;
        }
        final byte c1 = (byte)(word / ASCII85OutputStream.POW85[0] & 0xFFL);
        final byte c2 = (byte)((word - c1 * ASCII85OutputStream.POW85[0]) / ASCII85OutputStream.POW85[1] & 0xFFL);
        final byte c3 = (byte)((word - c1 * ASCII85OutputStream.POW85[0] - c2 * ASCII85OutputStream.POW85[1]) / ASCII85OutputStream.POW85[2] & 0xFFL);
        final byte c4 = (byte)((word - c1 * ASCII85OutputStream.POW85[0] - c2 * ASCII85OutputStream.POW85[1] - c3 * ASCII85OutputStream.POW85[2]) / ASCII85OutputStream.POW85[3] & 0xFFL);
        final byte c5 = (byte)(word - c1 * ASCII85OutputStream.POW85[0] - c2 * ASCII85OutputStream.POW85[1] - c3 * ASCII85OutputStream.POW85[2] - c4 * ASCII85OutputStream.POW85[3] & 0xFFL);
        final byte[] ret = { (byte)(c1 + 33), (byte)(c2 + 33), (byte)(c3 + 33), (byte)(c4 + 33), (byte)(c5 + 33) };
        return ret;
    }
    
    @Override
    public void finalizeStream() throws IOException {
        if (this.pos > 0) {
            final int rest = this.pos;
            byte[] conv;
            if (this.buffer != 0L) {
                conv = this.convertWord(this.buffer);
            }
            else {
                conv = new byte[5];
                for (int j = 0; j < 5; ++j) {
                    conv[j] = 33;
                }
            }
            this.checkedWrite(conv, rest + 1);
        }
        this.checkedWrite(ASCII85OutputStream.EOD, true);
        this.flush();
        if (this.out instanceof Finalizable) {
            ((Finalizable)this.out).finalizeStream();
        }
    }
    
    @Override
    public void close() throws IOException {
        this.finalizeStream();
        super.close();
    }
}
