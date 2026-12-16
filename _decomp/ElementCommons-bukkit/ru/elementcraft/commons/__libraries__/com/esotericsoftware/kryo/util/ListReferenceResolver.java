// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.ReferenceResolver;

public class ListReferenceResolver implements ReferenceResolver
{
    protected Kryo kryo;
    protected final ArrayList seenObjects;
    
    public ListReferenceResolver() {
        this.seenObjects = new ArrayList();
    }
    
    @Override
    public void setKryo(final Kryo kryo) {
        this.kryo = kryo;
    }
    
    @Override
    public int addWrittenObject(final Object object) {
        final int id = this.seenObjects.size();
        this.seenObjects.add(object);
        return id;
    }
    
    @Override
    public int getWrittenId(final Object object) {
        for (int i = 0, n = this.seenObjects.size(); i < n; ++i) {
            if (this.seenObjects.get(i) == object) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public int nextReadId(final Class type) {
        final int id = this.seenObjects.size();
        this.seenObjects.add(null);
        return id;
    }
    
    @Override
    public void setReadObject(final int id, final Object object) {
        this.seenObjects.set(id, object);
    }
    
    @Override
    public Object getReadObject(final Class type, final int id) {
        return this.seenObjects.get(id);
    }
    
    @Override
    public void reset() {
        this.seenObjects.clear();
    }
    
    @Override
    public boolean useReferences(final Class type) {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }
}
