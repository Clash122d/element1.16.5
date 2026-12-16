// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;

public class TagString extends TagBase
{
    String data;
    
    protected TagString() {
    }
    
    public TagString(final String data) {
        this.data = data;
    }
    
    public String getStringData() {
        return this.data;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data = dataInput.readUTF();
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeUTF(this.data);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "S: \"" + this.data + "\"");
    }
    
    @Override
    public TagString clone() {
        return new TagString(this.data);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.data.hashCode();
    }
}
