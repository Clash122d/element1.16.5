// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagByte extends TagBase
{
    byte data;
    
    protected TagByte() {
    }
    
    public TagByte(final byte data) {
        this.data = data;
    }
    
    public TagByte(final int data) {
        this.data = (byte)data;
    }
    
    public TagByte(final boolean data) {
        this.data = (byte)(data ? 1 : 0);
    }
    
    public byte getByteData() {
        return this.data;
    }
    
    public boolean getBooleanData() {
        return this.data != 0;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readByte();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "b: " + this.data);
    }
    
    @Override
    public TagByte clone() {
        return new TagByte(this.data);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.data;
    }
    
    @Override
    public boolean equals(final Object o, final boolean strict) {
        final boolean result = super.equals(o, strict);
        if (!result || strict) {
            return result;
        }
        final TagBase base = (TagBase)o;
        final int valA = this.getByteData();
        switch (base.getTagType()) {
            case Byte: {
                final double valB = ((TagByte)base).getByteData();
                return valA == valB;
            }
            case Int: {
                final double valB = ((TagInt)base).getIntData();
                return valA == valB;
            }
            case Double: {
                final double valB = (int)((TagDouble)base).getDoubleData();
                return valA == valB;
            }
            case Float: {
                final double valB = ((TagFloat)base).getFloatData();
                return valA == valB;
            }
            case String: {
                try {
                    final double valB = Double.parseDouble(((TagString)base).getStringData());
                    return valA == valB;
                }
                catch (final Throwable e) {
                    return false;
                }
                break;
            }
        }
        return false;
    }
}
