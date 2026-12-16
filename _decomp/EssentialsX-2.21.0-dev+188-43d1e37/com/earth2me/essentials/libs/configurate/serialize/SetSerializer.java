// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.util.CheckedConsumer;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.util.LinkedHashSet;
import java.util.EnumSet;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import java.util.Set;

final class SetSerializer extends AbstractListChildSerializer<Set<?>>
{
    static boolean accepts(final Type type) {
        final Class<?> erased = GenericTypeReflector.erase(type);
        return Set.class.isAssignableFrom(erased) && (erased.isAssignableFrom(EnumSet.class) || erased.isAssignableFrom(LinkedHashSet.class));
    }
    
    @Override
    protected AnnotatedType elementType(final AnnotatedType containerType) throws SerializationException {
        if (!(containerType instanceof AnnotatedParameterizedType)) {
            throw new SerializationException("Raw types are not supported for collections");
        }
        return ((AnnotatedParameterizedType)containerType).getAnnotatedActualTypeArguments()[0];
    }
    
    @Override
    protected Set<?> createNew(final int length, final AnnotatedType elementType) {
        final Class<?> erased = GenericTypeReflector.erase(elementType.getType());
        if (erased.isEnum()) {
            return EnumSet.noneOf(erased.asSubclass(Enum.class));
        }
        return new LinkedHashSet<Object>(length);
    }
    
    @Override
    protected void forEachElement(final Set<?> collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
        for (final Object el : collection) {
            action.accept(el);
        }
    }
    
    @Override
    protected void deserializeSingle(final int index, final Set<?> collection, final Object deserialized) {
        collection.add(deserialized);
    }
}
