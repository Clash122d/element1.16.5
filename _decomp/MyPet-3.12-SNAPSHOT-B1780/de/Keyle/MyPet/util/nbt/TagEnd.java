// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

class TagEnd extends TagBase
{
    @Override
    public Object getData() {
        return null;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println("-- End --");
    }
    
    @Override
    public TagEnd clone() {
        return new TagEnd();
    }
}
