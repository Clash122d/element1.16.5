// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.util.Arrays;
import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagByteArray extends TagBase
{
    byte[] data;
    
    protected TagByteArray() {
    }
    
    public TagByteArray(final byte[] data) {
        this.data = data;
    }
    
    public byte[] getByteArrayData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        dataInput.readFully(this.data = new byte[dataInput.readInt()]);
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.data.length);
        dataOutput.write(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "b[]: " + Arrays.toString(this.data));
    }
    
    @Override
    public String toString() {
        return this.getTagType().name() + " -> size: " + this.data.length + ", " + Arrays.toString(this.data);
    }
    
    @Override
    public TagByteArray clone() {
        return new TagByteArray(Arrays.copyOf(this.data, this.data.length));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ Arrays.hashCode(this.data);
    }
}
