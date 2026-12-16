// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.util.regex.PatternSyntaxException;
import java.lang.reflect.Type;
import java.util.regex.Pattern;

final class PatternSerializer extends ScalarSerializer<Pattern>
{
    PatternSerializer() {
        super(Pattern.class);
    }
    
    @Override
    public Pattern deserialize(final Type type, final Object obj) throws SerializationException {
        try {
            return Pattern.compile(obj.toString());
        }
        catch (final PatternSyntaxException ex) {
            throw new SerializationException(ex);
        }
    }
    
    public Object serialize(final Pattern item, final Predicate<Class<?>> typeSupported) {
        return item.pattern();
    }
}
