// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.serialize;

import java.util.function.Predicate;
import java.util.regex.PatternSyntaxException;
import java.lang.reflect.AnnotatedType;
import java.util.regex.Pattern;

final class PatternSerializer extends Annotated<Pattern>
{
    PatternSerializer() {
        super(Pattern.class);
    }
    
    @Override
    public Pattern deserialize(final AnnotatedType type, final Object obj) throws SerializationException {
        try {
            final PatternFlags flags = type.getAnnotation(PatternFlags.class);
            if (flags != null) {
                return Pattern.compile(obj.toString(), flags.value());
            }
            return Pattern.compile(obj.toString());
        }
        catch (final PatternSyntaxException ex) {
            throw new SerializationException(ex);
        }
    }
    
    public Object serialize(final AnnotatedType type, final Pattern item, final Predicate<Class<?>> typeSupported) {
        return item.pattern();
    }
}
