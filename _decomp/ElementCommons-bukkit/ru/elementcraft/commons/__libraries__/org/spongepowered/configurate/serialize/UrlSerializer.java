// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.net.MalformedURLException;
import java.lang.reflect.Type;
import java.net.URL;

final class UrlSerializer extends ScalarSerializer<URL>
{
    UrlSerializer() {
        super(URL.class);
    }
    
    @Override
    public URL deserialize(final Type type, final Object obj) throws SerializationException {
        final String plainUri = obj.toString();
        try {
            return new URL(plainUri);
        }
        catch (final MalformedURLException e) {
            throw new CoercionFailedException(obj, "URL");
        }
    }
    
    public Object serialize(final URL item, final Predicate<Class<?>> typeSupported) {
        return item.toString();
    }
}
