// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Arrays;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Reader;
import java.io.Closeable;

public class ScriptReader implements Closeable
{
    private final Reader reader;
    private char[] buffer;
    private int bufferPos;
    private int bufferStart;
    private int bufferEnd;
    private boolean endOfFile;
    private boolean insideRemark;
    private boolean blockRemark;
    private boolean skipRemarks;
    private int remarkStart;
    
    public ScriptReader(final Reader reader) {
        this.bufferStart = -1;
        this.reader = reader;
        this.buffer = new char[8192];
    }
    
    @Override
    public void close() {
        try {
            this.reader.close();
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    public String readStatement() {
        if (this.endOfFile) {
            return null;
        }
        try {
            return this.readStatementLoop();
        }
        catch (final IOException ex) {
            throw DbException.convertIOException(ex, null);
        }
    }
    
    private String readStatementLoop() throws IOException {
        this.bufferStart = this.bufferPos;
        int i = this.read();
    Label_0013:
        while (true) {
            while (i >= 0) {
                if (i == 59) {
                    return new String(this.buffer, this.bufferStart, this.bufferPos - 1 - this.bufferStart);
                }
                switch (i) {
                    case 36: {
                        i = this.read();
                        if (i == 36 && (this.bufferPos - this.bufferStart < 3 || this.buffer[this.bufferPos - 3] <= ' ')) {
                            while (true) {
                                final int read = this.read();
                                if (read < 0) {
                                    break;
                                }
                                if (read != 36) {
                                    continue;
                                }
                                final int read2 = this.read();
                                if (read2 < 0) {
                                    break;
                                }
                                if (read2 == 36) {
                                    break;
                                }
                            }
                            i = this.read();
                            continue;
                        }
                        continue;
                    }
                    case 39: {
                        int j;
                        do {
                            j = this.read();
                            if (j < 0) {
                                break;
                            }
                        } while (j != 39);
                        i = this.read();
                        continue;
                    }
                    case 34: {
                        int k;
                        do {
                            k = this.read();
                            if (k < 0) {
                                break;
                            }
                        } while (k != 34);
                        i = this.read();
                        continue;
                    }
                    case 47: {
                        i = this.read();
                        if (i == 42) {
                            this.startRemark(true);
                            int n = 1;
                            while (true) {
                                final int read3 = this.read();
                                if (read3 < 0) {
                                    break;
                                }
                                if (read3 == 42) {
                                    final int read4 = this.read();
                                    if (read4 < 0) {
                                        this.clearRemark();
                                        break;
                                    }
                                    if (read4 == 47 && --n == 0) {
                                        this.endRemark();
                                        break;
                                    }
                                    continue;
                                }
                                else {
                                    if (read3 != 47) {
                                        continue;
                                    }
                                    final int read5 = this.read();
                                    if (read5 < 0) {
                                        this.clearRemark();
                                        break;
                                    }
                                    if (read5 != 42) {
                                        continue;
                                    }
                                    ++n;
                                }
                            }
                            i = this.read();
                            continue;
                        }
                        if (i == 47) {
                            this.startRemark(false);
                            while (true) {
                                int read6;
                                do {
                                    read6 = this.read();
                                    if (read6 < 0) {
                                        this.clearRemark();
                                        i = this.read();
                                        continue Label_0013;
                                    }
                                } while (read6 != 13 && read6 != 10);
                                this.endRemark();
                                continue;
                            }
                        }
                        continue;
                    }
                    case 45: {
                        i = this.read();
                        if (i == 45) {
                            this.startRemark(false);
                            while (true) {
                                int read7;
                                do {
                                    read7 = this.read();
                                    if (read7 < 0) {
                                        this.clearRemark();
                                        i = this.read();
                                        continue Label_0013;
                                    }
                                } while (read7 != 13 && read7 != 10);
                                this.endRemark();
                                continue;
                            }
                        }
                        continue;
                    }
                    default: {
                        i = this.read();
                        continue;
                    }
                }
            }
            break;
        }
        this.endOfFile = true;
        if (this.bufferPos - 1 == this.bufferStart) {
            return null;
        }
        return new String(this.buffer, this.bufferStart, this.bufferPos - 1 - this.bufferStart);
    }
    
    private void startRemark(final boolean blockRemark) {
        this.blockRemark = blockRemark;
        this.remarkStart = this.bufferPos - 2;
        this.insideRemark = true;
    }
    
    private void endRemark() {
        this.clearRemark();
        this.insideRemark = false;
    }
    
    private void clearRemark() {
        if (this.skipRemarks) {
            Arrays.fill(this.buffer, this.remarkStart, this.bufferPos, ' ');
        }
    }
    
    private int read() throws IOException {
        if (this.bufferPos >= this.bufferEnd) {
            return this.readBuffer();
        }
        return this.buffer[this.bufferPos++];
    }
    
    private int readBuffer() throws IOException {
        if (this.endOfFile) {
            return -1;
        }
        final int bufferPos = this.bufferPos - this.bufferStart;
        if (bufferPos > 0) {
            final char[] buffer = this.buffer;
            if (bufferPos + 4096 > buffer.length) {
                if (buffer.length >= 1073741823) {
                    throw new IOException("Error in parsing script, statement size exceeds 1G, first 80 characters of statement looks like: " + new String(this.buffer, this.bufferStart, 80));
                }
                this.buffer = new char[buffer.length * 2];
            }
            System.arraycopy(buffer, this.bufferStart, this.buffer, 0, bufferPos);
        }
        this.remarkStart -= this.bufferStart;
        this.bufferStart = 0;
        this.bufferPos = bufferPos;
        final int read = this.reader.read(this.buffer, bufferPos, 4096);
        if (read == -1) {
            this.bufferEnd = -1024;
            this.endOfFile = true;
            ++this.bufferPos;
            return -1;
        }
        this.bufferEnd = bufferPos + read;
        return this.buffer[this.bufferPos++];
    }
    
    public boolean isInsideRemark() {
        return this.insideRemark;
    }
    
    public boolean isBlockRemark() {
        return this.blockRemark;
    }
    
    public void setSkipRemarks(final boolean skipRemarks) {
        this.skipRemarks = skipRemarks;
    }
}
