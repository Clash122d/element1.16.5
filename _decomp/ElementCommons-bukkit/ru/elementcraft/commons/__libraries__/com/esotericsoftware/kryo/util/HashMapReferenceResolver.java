// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.ReferenceResolver;

public class HashMapReferenceResolver implements ReferenceResolver
{
    protected Kryo kryo;
    protected final IdentityHashMap<Object, Integer> writtenObjects;
    protected final ArrayList readObjects;
    
    public HashMapReferenceResolver() {
        this.writtenObjects = new IdentityHashMap<Object, Integer>();
        this.readObjects = new ArrayList();
    }
    
    @Override
    public void setKryo(final Kryo kryo) {
        this.kryo = kryo;
    }
    
    @Override
    public int addWrittenObject(final Object object) {
        final int id = this.writtenObjects.size();
        this.writtenObjects.put(object, id);
        return id;
    }
    
    @Override
    public int getWrittenId(final Object object) {
        final Integer id = this.writtenObjects.get(object);
        if (id == null) {
            return -1;
        }
        return id;
    }
    
    @Override
    public int nextReadId(final Class type) {
        final int id = this.readObjects.size();
        this.readObjects.add(null);
        return id;
    }
    
    @Override
    public void setReadObject(final int id, final Object object) {
        this.readObjects.set(id, object);
    }
    
    @Override
    public Object getReadObject(final Class type, final int id) {
        return this.readObjects.get(id);
    }
    
    @Override
    public void reset() {
        this.readObjects.clear();
        this.writtenObjects.clear();
    }
    
    @Override
    public boolean useReferences(final Class type) {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }
}
