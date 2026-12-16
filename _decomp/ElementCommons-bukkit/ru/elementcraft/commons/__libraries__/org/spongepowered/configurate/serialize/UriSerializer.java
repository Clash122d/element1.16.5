// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize;

import java.util.function.Predicate;
import java.net.URISyntaxException;
import java.lang.reflect.Type;
import java.net.URI;

final class UriSerializer extends ScalarSerializer<URI>
{
    UriSerializer() {
        super(URI.class);
    }
    
    @Override
    public URI deserialize(final Type type, final Object obj) throws SerializationException {
        final String plainUri = obj.toString();
        try {
            return new URI(plainUri);
        }
        catch (final URISyntaxException e) {
            throw new CoercionFailedException(obj, "URI");
        }
    }
    
    public Object serialize(final URI item, final Predicate<Class<?>> typeSupported) {
        return item.toString();
    }
}
