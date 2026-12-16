// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.EnumLookup;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;

final class EnumValueSerializer extends ScalarSerializer<Enum<?>>
{
    EnumValueSerializer() {
        super(new TypeToken<Enum<?>>() {});
    }
    
    @Override
    public Enum<?> deserialize(final Type type, final Object obj) throws SerializationException {
        final String enumConstant = obj.toString();
        final Enum<?> ret = EnumLookup.lookupEnum(GenericTypeReflector.erase(type).asSubclass(Enum.class), enumConstant);
        if (ret == null) {
            throw new SerializationException(type, "Invalid enum constant provided, expected a value of enum, got " + enumConstant);
        }
        return ret;
    }
    
    public Object serialize(final Enum<?> item, final Predicate<Class<?>> typeSupported) {
        return item.name();
    }
}
