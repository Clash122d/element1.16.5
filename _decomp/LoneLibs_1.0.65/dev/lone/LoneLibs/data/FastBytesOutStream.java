// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.data;

import java.io.ByteArrayInputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.DataOutput;
import java.io.ByteArrayOutputStream;

public class FastBytesOutStream extends ByteArrayOutputStream
{
    public FastBytesOutStream() {
    }
    
    public FastBytesOutStream(final int size) {
        super(size);
    }
    
    public byte[] raw() {
        return this.buf;
    }
    
    public void writeAt(final byte[] bytes, final int idx) {
        System.arraycopy(bytes, 0, this.buf, idx, bytes.length);
    }
    
    public void seekAdd(final int i) {
        this.count += i;
    }
    
    public void writeToOther(final DataOutput other) throws IOException {
        other.write(this.raw(), 0, this.size());
    }
    
    public void writeToOther(final OutputStream other) throws IOException {
        other.write(this.raw(), 0, this.size());
    }
    
    public ByteArrayInputStream toInputStream() {
        return new ByteArrayInputStream(this.raw(), 0, this.size());
    }
    
    public FastBytesOutStream overwrite(final byte[] newBytes) {
        System.arraycopy(newBytes, 0, this.buf, 0, newBytes.length);
        return this;
    }
}
