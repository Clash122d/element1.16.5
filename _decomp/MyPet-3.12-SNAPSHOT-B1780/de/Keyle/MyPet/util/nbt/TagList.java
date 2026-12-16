// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nbt;

import java.io.PrintStream;
import java.io.DataOutput;
import java.io.IOException;
import java.io.DataInput;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class TagList extends TagBase
{
    List<TagBase> data;
    TagType type;
    
    public TagList() {
        this.data = new ArrayList<TagBase>();
    }
    
    public TagList(final List<? extends TagBase> data) {
        this.data = new ArrayList<TagBase>();
        if (data != null) {
            this.data.addAll(data);
        }
    }
    
    public TagType getType() {
        if (this.data.isEmpty()) {
            return TagType.End;
        }
        return TagType.getTypeByClass(this.data.get(0).getClass());
    }
    
    public boolean isEmpty() {
        return this.data.isEmpty();
    }
    
    public int size() {
        return this.data.size();
    }
    
    public void addTag(final TagBase tag) {
        if (!this.data.isEmpty() && tag.getTagTypeId() != this.getType().getTypeId()) {
            return;
        }
        this.data.add(tag);
    }
    
    public <T extends TagBase> T getTagAs(final int index, final Class<? extends T> clazz) {
        return (T)clazz.cast(this.data.get(index));
    }
    
    public <T extends TagBase> T getTag(final int index) {
        return (T)this.data.get(index);
    }
    
    public void removeTag(final int index) {
        this.data.remove(index);
    }
    
    public void removeTag(final TagBase tag) {
        this.data.remove(tag);
    }
    
    public List<TagBase> getReadOnlyList() {
        return Collections.unmodifiableList((List<? extends TagBase>)this.data);
    }
    
    public <T extends TagBase> List<T> getListAs(final Class<? extends T> clazz) {
        final List<T> newList = new ArrayList<T>();
        for (final TagBase tag : this.data) {
            if (clazz.isInstance(tag)) {
                newList.add((T)clazz.cast(tag));
            }
        }
        return newList;
    }
    
    @Override
    public Object getData() {
        return this.data;
    }
    
    @Override
    protected void load(final DataInput dataInput, final int depth) throws IOException {
        this.type = TagType.getTypeById(dataInput.readByte());
        for (int length = dataInput.readInt(), i = 0; i < length; ++i) {
            final TagBase newTag = this.type.createNewTag();
            if (newTag != null) {
                newTag.load(dataInput, depth + 1);
                this.data.add(newTag);
            }
        }
    }
    
    @Override
    protected void write(final DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.getType().getTypeId());
        dataOutput.writeInt(this.data.size());
        for (final TagBase tag : this.data) {
            tag.write(dataOutput);
        }
    }
    
    @Override
    protected void print(final PrintStream stream, final int indentation) {
        stream.println(this.getPrintIndentation(indentation) + "L: size -> " + this.data.size() + ", type -> " + this.getType().name());
        if (this.data.size() > 0) {
            stream.println(this.getPrintIndentation(indentation + 2) + "[");
        }
        for (final TagBase tag : this.data) {
            tag.print(stream, indentation + 2);
        }
        if (this.data.size() > 0) {
            stream.println(this.getPrintIndentation(indentation + 2) + "]");
        }
    }
    
    @Override
    public String toString() {
        return this.getTagType().name() + " -> size: " + this.data.size();
    }
    
    @Override
    public TagList clone() {
        final List<TagBase> newData = new ArrayList<TagBase>();
        for (final TagBase tag : this.data) {
            newData.add(tag.clone());
        }
        return new TagList(newData);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode() ^ this.data.hashCode();
    }
}
