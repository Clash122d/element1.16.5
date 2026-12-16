// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class TagCompound extends TagBase
{
    Map<String, TagBase> data;
    
    public TagCompound() {
        this.data = new HashMap<String, TagBase>();
    }
    
    public TagCompound(final Map<String, TagBase> data) {
        this.data = new HashMap<String, TagBase>();
        if (data != null) {
            this.data.putAll(data);
        }
    }
    
    public Map<String, TagBase> getCompoundData() {
        return this.data;
    }
    
    public <T extends TagBase> T getAs(final String key, final Class<T> clazz) {
        if (this.containsKeyAs(key, clazz)) {
            return clazz.cast(this.data.get(key));
        }
        return null;
    }
    
    public void put(final String key, final TagBase tag) {
        this.data.put(key, tag);
    }
    
    public void remove(final String key) {
        this.data.remove(key);
    }
    
    public <T extends TagBase> T get(final String key) {
        return (T)this.data.get(key);
    }
    
    public <T extends TagBase> boolean containsKeyAs(final String key, final Class<T> clazz) {
        return this.containsKey(key) && this.data.get(key).getClass().equals(clazz);
    }
    
    public boolean containsKey(final String key) {
        return this.data.containsKey(key);
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    public TagCompound clone() {
        final Map<String, TagBase> newData = new HashMap<String, TagBase>();
        for (final String key : this.data.keySet()) {
            newData.put(key, this.data.get(key).clone());
        }
        return new TagCompound(newData);
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.data.clear();
        byte tagTypeId;
        while ((tagTypeId = dataInput.readByte()) != 0) {
            final String key = dataInput.readUTF();
            final TagType type = TagType.getTypeById(tagTypeId);
            final TagBase newTag = type.createNewTag();
            newTag.load(dataInput, depth + 1);
            this.data.put(key, newTag);
        }
    }
    
    private static void writeKey(final String key, final TagBase tag, final DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(tag.getTagTypeId());
        if (tag.getTagTypeId() == 0) {
            return;
        }
        dataOutput.writeUTF(key);
        tag.write(dataOutput);
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        for (final String str : this.data.keySet()) {
            final TagBase tag = this.data.get(str);
            writeKey(str, tag, dataOutput);
        }
        dataOutput.writeByte(0);
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "C: size -> " + this.data.size());
        for (final String key : this.data.keySet()) {
            stream.print(this.getPrintIndentation(indentation + 2) + key + " -> ");
            this.data.get(key).print(stream, indentation + 4);
        }
    }
    
    @Override
    public String toString() {
        return this.getTagType().name() + " -> size: " + this.data.size() + ", keyset: " + this.data.keySet();
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.data.hashCode();
    }
}
