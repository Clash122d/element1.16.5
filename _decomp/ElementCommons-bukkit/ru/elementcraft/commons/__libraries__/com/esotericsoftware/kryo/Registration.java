// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.minlog.Log;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util.Util;
import ru.elementcraft.commons.__libraries__.org.objenesis.instantiator.ObjectInstantiator;

public class Registration
{
    private final Class type;
    private final boolean typeNameAscii;
    private final int id;
    private Serializer serializer;
    private ObjectInstantiator instantiator;
    
    public Registration(final Class type, final Serializer serializer, final int id) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.type = type;
        this.serializer = serializer;
        this.id = id;
        this.typeNameAscii = Util.isAscii(type.getName());
    }
    
    public Class getType() {
        return this.type;
    }
    
    public boolean isTypeNameAscii() {
        return this.typeNameAscii;
    }
    
    public int getId() {
        return this.id;
    }
    
    public Serializer getSerializer() {
        return this.serializer;
    }
    
    public void setSerializer(final Serializer serializer) {
        if (serializer == null) {
            throw new IllegalArgumentException("serializer cannot be null.");
        }
        this.serializer = serializer;
        if (Log.TRACE) {
            Log.trace("kryo", "Update registered serializer: " + this.type.getName() + " (" + serializer.getClass().getName() + ")");
        }
    }
    
    public ObjectInstantiator getInstantiator() {
        return this.instantiator;
    }
    
    public void setInstantiator(final ObjectInstantiator instantiator) {
        if (instantiator == null) {
            throw new IllegalArgumentException("instantiator cannot be null.");
        }
        this.instantiator = instantiator;
    }
    
    @Override
    public String toString() {
        return "[" + this.id + ", " + Util.className(this.type) + "]";
    }
}
