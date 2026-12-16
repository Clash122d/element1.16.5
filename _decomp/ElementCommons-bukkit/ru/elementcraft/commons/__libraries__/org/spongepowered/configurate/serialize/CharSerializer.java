// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.lang.reflect.Type;

final class CharSerializer extends ScalarSerializer<Character>
{
    CharSerializer() {
        super(Character.class);
    }
    
    @Override
    public Character deserialize(final Type type, final Object val) throws SerializationException {
        if (val instanceof String) {
            final String strVal = (String)val;
            if (strVal.length() == 1) {
                return strVal.charAt(0);
            }
            throw new SerializationException(type, "Only single character expected, but received " + strVal);
        }
        else {
            if (val instanceof Number) {
                return (char)((Number)val).shortValue();
            }
            throw new CoercionFailedException(type, val, "char");
        }
    }
    
    public Object serialize(final Character item, final Predicate<Class<?>> typeSupported) {
        if (typeSupported.test(Character.TYPE)) {
            return item;
        }
        return item.toString();
    }
}
