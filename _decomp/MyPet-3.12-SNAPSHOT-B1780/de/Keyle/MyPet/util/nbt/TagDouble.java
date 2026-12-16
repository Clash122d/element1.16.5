// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagDouble extends TagBase
{
    double data;
    
    protected TagDouble() {
    }
    
    public TagDouble(final double data) {
        this.data = data;
    }
    
    public TagDouble(final float data) {
        this.data = data;
    }
    
    public double getDoubleData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readDouble();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeDouble(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "d: " + this.data);
    }
    
    @Override
    public TagDouble clone() {
        return new TagDouble(this.data);
    }
    
    @Override
    public int hashCode() {
        final long longBits = Double.doubleToLongBits(this.data);
        return super.hashCode() ^ (int)(longBits ^ longBits >>> 32);
    }
}
