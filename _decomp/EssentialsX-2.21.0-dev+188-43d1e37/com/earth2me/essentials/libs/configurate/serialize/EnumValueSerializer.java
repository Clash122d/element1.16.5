// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.util.function.Predicate;
import com.earth2me.essentials.libs.configurate.util.EnumLookup;
import com.earth2me.essentials.libs.geantyref.GenericTypeReflector;
import java.lang.reflect.Type;
import com.earth2me.essentials.libs.geantyref.TypeToken;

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
