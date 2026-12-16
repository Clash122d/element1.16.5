// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.util.CheckedConsumer;
import java.util.ArrayList;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import com.earth2me.essentials.libs.geantyref.TypeToken;
import java.util.List;

final class ListSerializer extends AbstractListChildSerializer<List<?>>
{
    static final TypeToken<List<?>> TYPE;
    
    @Override
    protected AnnotatedType elementType(final AnnotatedType containerType) throws SerializationException {
        if (!(containerType instanceof AnnotatedParameterizedType)) {
            throw new SerializationException(containerType, "Raw types are not supported for collections");
        }
        return ((AnnotatedParameterizedType)containerType).getAnnotatedActualTypeArguments()[0];
    }
    
    @Override
    protected List<?> createNew(final int length, final AnnotatedType elementType) {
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
