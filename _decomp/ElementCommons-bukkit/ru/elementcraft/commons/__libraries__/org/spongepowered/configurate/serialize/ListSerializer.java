// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;
import java.util.ArrayList;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import java.util.List;

final class ListSerializer extends AbstractListChildSerializer<List<?>>
{
    static final TypeToken<List<?>> TYPE;
    
    @Override
    protected Type elementType(final Type containerType) throws SerializationException {
        if (!(containerType instanceof ParameterizedType)) {
            throw new SerializationException(containerType, "Raw types are not supported for collections");
        }
        return ((ParameterizedType)containerType).getActualTypeArguments()[0];
    }
    
    @Override
    protected List<?> createNew(final int length, final Type elementType) {
        return new ArrayList<Object>(length);
    }
    
    @Override
    protected void forEachElement(final List<?> collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
        for (final Object el : collection) {
            action.accept(el);
        }
    }
    
    @Override
    protected void deserializeSingle(final int index, final List<?> collection, final Object deserialized) {
        collection.add(deserialized);
    }
    
    static {
        TYPE = new TypeToken<List<?>>() {};
    }
}
