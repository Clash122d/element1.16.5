// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagLong extends TagBase
{
    long data;
    
    protected TagLong() {
    }
    
    public TagLong(final long data) {
        this.data = data;
    }
    
    public TagLong(final int data) {
        this.data = data;
    }
    
    public long getLongData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readLong();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeLong(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "l: " + this.data);
    }
    
    @Override
    public TagLong clone() {
        return new TagLong(this.data);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ (int)(this.data ^ this.data >>> 32);
    }
}
