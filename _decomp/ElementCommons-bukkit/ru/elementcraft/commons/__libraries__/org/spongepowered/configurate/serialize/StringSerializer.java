// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.lang.reflect.Type;

final class StringSerializer extends ScalarSerializer<String>
{
    StringSerializer() {
        super(String.class);
    }
    
    @Override
    public String deserialize(final Type type, final Object obj) {
        return obj.toString();
    }
    
    public Object serialize(final String item, final Predicate<Class<?>> typeSupported) {
        return item;
    }
}
