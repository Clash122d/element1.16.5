// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.util.Arrays;
import java.io.IOException;
import java.io.InputStream;

public class ASCII85InputStream extends InputStream implements ASCII85Constants
{
    private InputStream in;
    private boolean eodReached;
    private int[] b;
    private int bSize;
    private int bIndex;
    
    public ASCII85InputStream(final InputStream in) {
        this.b = new int[4];
        this.in = in;
    }
    
    @Override
    public int read() throws IOException {
        if (this.bIndex >= this.bSize) {
            if (this.eodReached) {
                return -1;
            }
            this.readNextTuple();
            if (this.bSize == 0) {
                if (!this.eodReached) {
                    throw new IllegalStateException("Internal error");
                }
                return -1;
            }
        }
        int result = this.b[this.bIndex];
        result = ((result < 0) ? (256 + result) : result);
        ++this.bIndex;
        return result;
    }
    
    private int filteredRead() throws IOException {
        while (true) {
            final int buf = this.in.read();
            switch (buf) {
                case 0:
                case 9:
                case 10:
                case 12:
                case 13:
                case 32: {
                    continue;
                }
                case 122:
                case 126: {
                    return buf;
                }
                default: {
                    if (buf >= 33 && buf <= 117) {
                        return buf;
                    }
                    throw new IOException("Illegal character detected: " + buf);
                }
            }
        }
    }
    
    private void handleEOD() throws IOException {
        final int buf = this.in.read();
        if (buf != ASCII85InputStream.EOD[1]) {
            throw new IOException("'>' expected after '~' (EOD)");
        }
        this.eodReached = true;
        this.bSize = 0;
        this.bIndex = 0;
    }
    
    private void readNextTuple() throws IOException {
        long tuple = 0L;
        int buf = this.filteredRead();
        if (buf == 122) {
            Arrays.fill(this.b, 0);
            this.bSize = 4;
            this.bIndex = 0;
        }
        else if (buf == ASCII85InputStream.EOD[0]) {
            this.handleEOD();
        }
        else {
            int cIndex = 0;
            tuple = (buf - 33) * ASCII85InputStream.POW85[cIndex];
            ++cIndex;
            while (cIndex < 5) {
                buf = this.filteredRead();
                if (buf == ASCII85InputStream.EOD[0]) {
                    this.handleEOD();
                    break;
                }
                if (buf == 122) {
                    throw new IOException("Illegal 'z' within tuple");
                }
                tuple += (buf - 33) * ASCII85InputStream.POW85[cIndex];
                ++cIndex;
            }
            final int cSize = cIndex;
            if (cSize == 1) {
                throw new IOException("Only one character in tuple");
            }
            while (cIndex < 5) {
                tuple += ASCII85InputStream.POW85[cIndex - 1];
                ++cIndex;
            }
            if (tuple > 4294967295L) {
                throw new IOException("Illegal tuple (> 2^32 - 1)");
            }
            this.b[0] = (byte)(tuple >> 24 & 0xFFL);
            this.b[1] = (byte)(tuple >> 16 & 0xFFL);
            this.b[2] = (byte)(tuple >> 8 & 0xFFL);
            this.b[3] = (byte)(tuple & 0xFFL);
            this.bSize = cSize - 1;
            this.bIndex = 0;
        }
    }
}
