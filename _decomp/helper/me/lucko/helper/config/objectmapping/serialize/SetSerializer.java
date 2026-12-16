// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.Iterator;
import me.lucko.helper.config.util.CheckedConsumer;
import java.util.LinkedHashSet;
import java.lang.reflect.Type;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import java.lang.reflect.ParameterizedType;
import com.google.common.reflect.TypeToken;
import java.util.Set;

class SetSerializer extends AbstractListChildSerializer<Set<?>>
{
    @Override
    TypeToken<?> getElementType(final TypeToken<?> containerType) throws ObjectMappingException {
        if (!(containerType.getType() instanceof ParameterizedType)) {
            throw new ObjectMappingException("Raw types are not supported for collections");
        }
        return (TypeToken<?>)containerType.resolveType((Type)Set.class.getTypeParameters()[0]);
    }
    
    @Override
    Set<?> createNew(final int length, final TypeToken<?> elementType) {
        return new LinkedHashSet<Object>(length);
    }
    
    @Override
    void forEachElement(final Set<?> collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
        for (final Object el : collection) {
            action.accept(el);
        }
    }
    
    @Override
    void deserializeSingle(final int index, final Set<?> collection, final Object deserialized) {
        collection.add(deserialized);
    }
}
