// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.lang.reflect.Type;
import java.util.function.Predicate;
import java.util.function.BiFunction;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;

final class FunctionScalarSerializer<T> extends ScalarSerializer<T>
{
    private final CheckedFunction<Object, T, SerializationException> deserializer;
    private final BiFunction<T, Predicate<Class<?>>, Object> serializer;
    
    FunctionScalarSerializer(final Type type, final CheckedFunction<Object, T, SerializationException> deserializer, final BiFunction<T, Predicate<Class<?>>, Object> serializer) {
        super(type);
        this.deserializer = deserializer;
        this.serializer = serializer;
    }
    
    @Override
    public T deserialize(final Type type, final Object obj) throws SerializationException {
        try {
            return this.deserializer.apply(obj);
        }
        catch (final SerializationException ex) {
            ex.initType(type);
            throw ex;
        }
    }
    
    public Object serialize(final T item, final Predicate<Class<?>> typeSupported) {
        return this.serializer.apply(item, typeSupported);
    }
}
