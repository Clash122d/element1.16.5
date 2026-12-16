// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;
import java.lang.reflect.ParameterizedType;
import java.util.LinkedHashSet;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import java.util.Set;

final class SetSerializer extends AbstractListChildSerializer<Set<?>>
{
    static boolean accepts(final Type type) {
        final Class<?> erased = GenericTypeReflector.erase(type);
        return Set.class.isAssignableFrom(erased) && (erased.isAssignableFrom(EnumSet.class) || erased.isAssignableFrom(LinkedHashSet.class));
    }
    
    @Override
    protected Type elementType(final Type containerType) throws SerializationException {
        if (!(containerType instanceof ParameterizedType)) {
            throw new SerializationException("Raw types are not supported for collections");
        }
        return ((ParameterizedType)containerType).getActualTypeArguments()[0];
    }
    
    @Override
    protected Set<?> createNew(final int length, final Type elementType) {
        final Class<?> erased = GenericTypeReflector.erase(elementType);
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
