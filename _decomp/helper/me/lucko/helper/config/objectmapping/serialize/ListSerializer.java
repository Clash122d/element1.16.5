// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.Iterator;
import me.lucko.helper.config.util.CheckedConsumer;
import java.util.ArrayList;
import java.lang.reflect.Type;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import java.lang.reflect.ParameterizedType;
import com.google.common.reflect.TypeToken;
import java.util.List;

class ListSerializer extends AbstractListChildSerializer<List<?>>
{
    @Override
    TypeToken<?> getElementType(final TypeToken<?> containerType) throws ObjectMappingException {
        if (!(containerType.getType() instanceof ParameterizedType)) {
            throw new ObjectMappingException("Raw types are not supported for collections");
        }
        return (TypeToken<?>)containerType.resolveType((Type)List.class.getTypeParameters()[0]);
    }
    
    @Override
    List<?> createNew(final int length, final TypeToken<?> elementType) {
        return new ArrayList<Object>(length);
    }
    
    @Override
    void forEachElement(final List<?> collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException {
        for (final Object el : collection) {
            action.accept(el);
        }
    }
    
    @Override
    void deserializeSingle(final int index, final List<?> collection, final Object deserialized) {
        collection.add(deserialized);
    }
}
