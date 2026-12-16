// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagInt extends TagBase
{
    int data;
    
    protected TagInt() {
    }
    
    public TagInt(final int data) {
        this.data = data;
    }
    
    public TagInt(final short data) {
        this.data = data;
    }
    
    public int getIntData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readInt();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeInt(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "i: " + this.data);
    }
    
    @Override
    public TagInt clone() {
        return new TagInt(this.data);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.data;
    }
}
