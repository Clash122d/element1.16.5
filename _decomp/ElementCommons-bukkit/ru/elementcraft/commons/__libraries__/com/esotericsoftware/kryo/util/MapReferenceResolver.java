// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.ReferenceResolver;

public class MapReferenceResolver implements ReferenceResolver
{
    private static final int DEFAULT_CAPACITY = 2048;
    protected Kryo kryo;
    protected final IdentityObjectIntMap<Object> writtenObjects;
    protected final ArrayList<Object> readObjects;
    private final int maximumCapacity;
    
    public MapReferenceResolver() {
        this(2048);
    }
    
    public MapReferenceResolver(final int maximumCapacity) {
        this.writtenObjects = new IdentityObjectIntMap<Object>();
        this.readObjects = new ArrayList<Object>();
        this.maximumCapacity = maximumCapacity;
    }
    
    @Override
    public void setKryo(final Kryo kryo) {
        this.kryo = kryo;
    }
    
    @Override
    public int addWrittenObject(final Object object) {
        final int id = this.writtenObjects.size;
        this.writtenObjects.put(object, id);
        return id;
    }
    
    @Override
    public int getWrittenId(final Object object) {
        return this.writtenObjects.get(object, -1);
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
        final int size = this.readObjects.size();
        this.readObjects.clear();
        if (size > this.maximumCapacity) {
            this.readObjects.trimToSize();
            this.readObjects.ensureCapacity(this.maximumCapacity);
        }
        this.writtenObjects.clear(this.maximumCapacity);
    }
    
    @Override
    public boolean useReferences(final Class type) {
        return !Util.isWrapperClass(type) && !Util.isEnum(type);
    }
}
