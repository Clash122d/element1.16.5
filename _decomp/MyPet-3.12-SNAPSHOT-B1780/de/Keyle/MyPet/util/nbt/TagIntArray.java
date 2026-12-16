// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.util.Arrays;
import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagIntArray extends TagBase
{
    int[] data;
    
    protected TagIntArray() {
    }
    
    public TagIntArray(final int[] data) {
        this.data = data;
    }
    
    public int[] getIntArrayData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        final int length = dataInput.readInt();
        this.data = new int[length];
        for (int i = 0; i < length; ++i) {
            this.data[i] = dataInput.readInt();
        }
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.data.length);
        for (final int value : this.data) {
            dataOutput.writeInt(value);
        }
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "I[]: " + Arrays.toString(this.data));
    }
    
    @Override
    public String toString() {
        return this.getTagType().name() + " -> size: " + this.data.length + ", " + Arrays.toString(this.data);
    }
    
    @Override
    public TagIntArray clone() {
        return new TagIntArray(Arrays.copyOf(this.data, this.data.length));
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ Arrays.hashCode(this.data);
    }
}
