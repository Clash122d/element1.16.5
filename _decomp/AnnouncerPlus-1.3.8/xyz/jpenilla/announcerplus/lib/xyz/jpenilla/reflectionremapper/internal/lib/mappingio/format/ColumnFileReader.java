// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper.internal.lib.mappingio.format.tiny.Tiny2Util;
import org.jetbrains.annotations.Nullable;
import java.io.IOException;
import java.io.Reader;
import org.jetbrains.annotations.ApiStatus;
import java.io.Closeable;

@ApiStatus.Internal
public final class ColumnFileReader implements Closeable
{
    private final Reader reader;
    private final char columnSeparator;
    private char[] buffer;
    private int bufferPos;
    private int bufferLimit;
    private int mark;
    private int lineNumber;
    private boolean eol;
    private boolean eof;
    private int markedLineNumber;
    private boolean markedEol;
    private boolean markedEof;
    
    public ColumnFileReader(final Reader reader, final char columnSeparator) {
        this.buffer = new char[16384];
        this.mark = -1;
        this.lineNumber = 1;
        this.reader = reader;
        this.columnSeparator = columnSeparator;
    }
    
    @Override
    public void close() throws IOException {
        this.reader.close();
    }
    
    public boolean nextCol(final String expect) throws IOException {
        if (this.eol) {
            return false;
        }
        final int len = expect.length();
        if (!this.fillBuffer(len)) {
            return false;
        }
        for (int i = 0; i < len; ++i) {
            if (this.buffer[this.bufferPos + i] != expect.charAt(i)) {
                return false;
            }
        }
        char trailing = '\0';
        if (this.fillBuffer(len + 1) && (trailing = this.buffer[this.bufferPos + len]) != this.columnSeparator && trailing != '\n' && trailing != '\r') {
            return false;
        }
        this.bufferPos += expect.length();
        if (trailing == this.columnSeparator) {
            ++this.bufferPos;
        }
        else {
            this.eol = true;
        }
        return true;
    }
    
    @Nullable
    public String nextCol() throws IOException {
        return this.nextCol(false);
    }
    
    @Nullable
    public String nextEscapedCol() throws IOException {
        return this.nextCol(true);
    }
    
    @Nullable
    public String nextCol(final boolean unescape) throws IOException {
        if (this.eol) {
            return null;
        }
        int end = this.bufferPos;
        int firstEscaped = -1;
        int start;
        while (true) {
            if (end < this.bufferLimit) {
                final char c = this.buffer[end];
                if (c == this.columnSeparator || c == '\n' || c == '\r') {
                    start = this.bufferPos;
                    this.bufferPos = end;
                    if (c == this.columnSeparator) {
                        ++this.bufferPos;
                        break;
                    }
                    this.eol = true;
                    break;
                }
                else {
                    if (unescape && c == '\\' && firstEscaped < 0) {
                        firstEscaped = this.bufferPos;
                    }
                    ++end;
                }
            }
            else {
                final int oldStart = this.bufferPos;
                final boolean filled = this.fillBuffer(end - this.bufferPos + 1);
                final int posShift = this.bufferPos - oldStart;
                assert posShift <= 0;
                end += posShift;
                if (firstEscaped >= 0) {
                    firstEscaped += posShift;
                }
                if (!filled) {
                    start = this.bufferPos;
                    this.bufferPos = end;
                    this.eol = true;
                    break;
                }
                continue;
            }
        }
        final int len = end - start;
        if (len == 0) {
            return "";
        }
        if (firstEscaped >= 0) {
            return Tiny2Util.unescape(String.valueOf(this.buffer, start, len));
        }
        return String.valueOf(this.buffer, start, len);
    }
    
    @Nullable
    public String nextCols(final boolean unescape) throws IOException {
        if (this.eol) {
            return null;
        }
        int end = this.bufferPos;
        int firstEscaped = -1;
        while (true) {
            if (end < this.bufferLimit) {
                final char c = this.buffer[end];
                if (c == '\n') {
                    break;
                }
                if (c == '\r') {
                    break;
                }
                if (unescape && c == '\\' && firstEscaped < 0) {
                    firstEscaped = this.bufferPos;
                }
                ++end;
            }
            else {
                final int oldStart = this.bufferPos;
                final boolean filled = this.fillBuffer(end - this.bufferPos + 1);
                final int posShift = this.bufferPos - oldStart;
                assert posShift <= 0;
                end += posShift;
                if (firstEscaped >= 0) {
                    firstEscaped += posShift;
                }
                if (!filled) {
                    break;
                }
                continue;
            }
        }
        final int start = this.bufferPos;
        this.bufferPos = end;
        this.eol = true;
        final int len = end - start;
        if (len == 0) {
            return "";
        }
        if (firstEscaped >= 0) {
            return Tiny2Util.unescape(String.valueOf(this.buffer, start, len));
        }
        return String.valueOf(this.buffer, start, len);
    }
    
    public int nextIntCol() throws IOException {
        final String str = this.nextCol(false);
        try {
            return (str != null) ? Integer.parseInt(str) : -1;
        }
        catch (final NumberFormatException e) {
            throw new IOException("invalid number in line " + this.lineNumber + ": " + str);
        }
    }
    
    public boolean nextLine(final int indent) throws IOException {
        Label_0089: {
            while (true) {
                if (this.bufferPos < this.bufferLimit) {
                    char c = this.buffer[this.bufferPos];
                    if (c == '\n') {
                        if (indent != 0) {
                            break Label_0089;
                        }
                        if (!this.fillBuffer(2)) {
                            break;
                        }
                        c = this.buffer[this.bufferPos + 1];
                        if (c != '\n' && c != '\r') {
                            break Label_0089;
                        }
                        ++this.bufferPos;
                        ++this.lineNumber;
                    }
                    else {
                        ++this.bufferPos;
                    }
                }
                else {
                    if (!this.fillBuffer(1)) {
                        break;
                    }
                    continue;
                }
            }
            return false;
        }
        if (!this.fillBuffer(indent + 1)) {
            return false;
        }
        for (int i = 1; i <= indent; ++i) {
            if (this.buffer[this.bufferPos + i] != '\t') {
                return false;
            }
        }
        this.bufferPos += indent + 1;
        ++this.lineNumber;
        this.eol = false;
        return true;
    }
    
    public boolean hasExtraIndents() throws IOException {
        return this.fillBuffer(1) && this.buffer[this.bufferPos] == '\t';
    }
    
    public int getLineNumber() {
        return this.lineNumber;
    }
    
    public boolean isAtEof() {
        return this.eof;
    }
    
    public void mark() {
        if (this.bufferPos > 0) {
            final int available = this.bufferLimit - this.bufferPos;
            System.arraycopy(this.buffer, this.bufferPos, this.buffer, 0, available);
            this.bufferPos = 0;
            this.bufferLimit = available;
            this.markedLineNumber = this.lineNumber;
            this.markedEol = this.eol;
            this.markedEof = this.eof;
        }
        this.mark = this.bufferPos;
    }
    
    public void reset() {
        if (this.mark < 0) {
            throw new IllegalStateException("not marked");
        }
        this.bufferPos = this.mark;
        this.lineNumber = this.markedLineNumber;
        this.eol = this.markedEol;
        this.eof = this.markedEof;
    }
    
    private boolean fillBuffer(final int count) throws IOException {
        final int available = this.bufferLimit - this.bufferPos;
        final int req = count - available;
        if (req <= 0) {
            return true;
        }
        if (this.bufferPos + count > this.buffer.length) {
            if (this.mark >= 0) {
                this.buffer = Arrays.copyOf(this.buffer, Math.max(this.bufferPos + count, this.buffer.length * 2));
            }
            else {
                if (count > this.buffer.length) {
                    final char[] newBuffer = new char[Math.max(count, this.buffer.length * 2)];
                    System.arraycopy(this.buffer, this.bufferPos, newBuffer, 0, available);
                    this.buffer = newBuffer;
                }
                else {
                    System.arraycopy(this.buffer, this.bufferPos, this.buffer, 0, available);
                }
                this.bufferPos = 0;
                this.bufferLimit = available;
            }
        }
        final int reqLimit = this.bufferLimit + req;
        do {
            final int read = this.reader.read(this.buffer, this.bufferLimit, this.buffer.length - this.bufferLimit);
            if (read < 0) {
                final boolean b = true;
                this.eol = b;
                this.eof = b;
                return false;
            }
            this.bufferLimit += read;
        } while (this.bufferLimit < reqLimit);
        return true;
    }
}
