// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.util.Locale;
import java.lang.reflect.Type;

final class BooleanSerializer extends ScalarSerializer<Boolean>
{
    BooleanSerializer() {
        super(Boolean.class);
    }
    
    @Override
    public Boolean deserialize(final Type type, final Object value) throws SerializationException {
        if (value instanceof Number) {
            return !value.equals(0);
        }
        final String potential = value.toString().toLowerCase(Locale.ROOT);
        if (potential.equals("true") || potential.equals("t") || potential.equals("yes") || potential.equals("y") || potential.equals("1")) {
            return true;
        }
        if (potential.equals("false") || potential.equals("f") || potential.equals("no") || potential.equals("n") || potential.equals("0")) {
            return false;
        }
        throw new CoercionFailedException(type, value, "boolean");
    }
    
    public Object serialize(final Boolean item, final Predicate<Class<?>> typeSupported) {
        if (typeSupported.test(Integer.class)) {
            return ((boolean)item) ? 1 : 0;
        }
        return item.toString();
    }
}
