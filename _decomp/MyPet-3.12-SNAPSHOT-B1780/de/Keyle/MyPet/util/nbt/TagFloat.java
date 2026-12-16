// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagFloat extends TagBase
{
    float data;
    
    protected TagFloat() {
    }
    
    public TagFloat(final float data) {
        this.data = data;
    }
    
    public TagFloat(final double data) {
        this.data = (float)data;
    }
    
    public float getFloatData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readFloat();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeFloat(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "f: " + this.data);
    }
    
    @Override
    public TagFloat clone() {
        return new TagFloat(this.data);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ Float.floatToIntBits(this.data);
    }
}
