// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public abstract class TagBase implements Cloneable
{
    public abstract Object getData();
    
    public abstract TagBase clone();
    
    protected abstract void load(final DataInput p0, final int p1) throws IOException;
    
    protected abstract void write(final DataOutput p0) throws IOException;
    
    protected abstract void print(final PrintStream p0, final int p1);
    
    public void print() {
        this.print(System.out, 0);
    }
    
    protected String getPrintIndentation(final int indentation) {
        return new String(new char[indentation]).replace("\u0000", " ");
    }
    
    public void print(PrintStream stream) {
        if (stream == null) {
            stream = System.out;
        }
        this.print(stream, 0);
    }
    
    public int getTagTypeId() {
        return this.getTagType().getTypeId();
    }
    
    public TagType getTagType() {
        return TagType.getTypeByClass(this.getClass());
    }
    
    @Override
    public String toString() {
        return this.getTagType().name() + " -> " + this.getData().toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof TagBase)) {
            return false;
        }
        final TagBase tagBase = (TagBase)o;
        return tagBase.getTagTypeId() == this.getTagTypeId() && this.getData().equals(tagBase.getData());
    }
    
    public boolean equals(final Object o, final boolean strict) {
        if (strict) {
            return this.equals(o);
        }
        return o instanceof TagBase;
    }
    
    @Override
    public int hashCode() {
        return TagType.getTypeByClass(this.getClass()).getTypeId();
    }
}
