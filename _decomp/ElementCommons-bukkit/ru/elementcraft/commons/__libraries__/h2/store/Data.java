// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.util.Bits;

public class Data
{
    private byte[] data;
    private int pos;
    
    private Data(final byte[] data) {
        this.data = data;
    }
    
    public void writeInt(final int n) {
        Bits.writeInt(this.data, this.pos, n);
        this.pos += 4;
    }
    
    public int readInt() {
        final int int1 = Bits.readInt(this.data, this.pos);
        this.pos += 4;
        return int1;
    }
    
    private void writeStringWithoutLength(final char[] array, final int n) {
        int pos = this.pos;
        final byte[] data = this.data;
        for (final char c : array) {
            if (c < '\u0080') {
                data[pos++] = (byte)c;
            }
            else if (c >= '\u0800') {
                data[pos++] = (byte)(0xE0 | c >> 12);
                data[pos++] = (byte)(c >> 6 & 0x3F);
                data[pos++] = (byte)(c & '?');
            }
            else {
                data[pos++] = (byte)(0xC0 | c >> 6);
                data[pos++] = (byte)(c & '?');
            }
        }
        this.pos = pos;
    }
    
    public static Data create(final int n) {
        return new Data(new byte[n]);
    }
    
    public int length() {
        return this.pos;
    }
    
    public byte[] getBytes() {
        return this.data;
    }
    
    public void reset() {
        this.pos = 0;
    }
    
    public void write(final byte[] array, final int n, final int n2) {
        System.arraycopy(array, n, this.data, this.pos, n2);
        this.pos += n2;
    }
    
    public void read(final byte[] array, final int n, final int n2) {
        System.arraycopy(this.data, this.pos, array, n, n2);
        this.pos += n2;
    }
    
    public void setPos(final int pos) {
        this.pos = pos;
    }
    
    public byte readByte() {
        return this.data[this.pos++];
    }
    
    public void checkCapacity(final int n) {
        if (this.pos + n >= this.data.length) {
            this.expand(n);
        }
    }
    
    private void expand(final int n) {
        this.data = Utils.copyBytes(this.data, (this.data.length + n) * 2);
    }
    
    public void fillAligned() {
        final int roundUpInt = MathUtils.roundUpInt(this.pos + 2, 16);
        this.pos = roundUpInt;
        if (this.data.length < roundUpInt) {
            this.checkCapacity(roundUpInt - this.data.length);
        }
    }
    
    public static void copyString(final Reader reader, final OutputStream outputStream) throws IOException {
        final char[] cbuf = new char[4096];
        final Data data = new Data(new byte[12288]);
        while (true) {
            final int read = reader.read(cbuf);
            if (read < 0) {
                break;
            }
            data.writeStringWithoutLength(cbuf, read);
            outputStream.write(data.data, 0, data.pos);
            data.reset();
        }
    }
}
