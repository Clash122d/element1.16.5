// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.net.URISyntaxException;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.net.URI;

class URISerializer implements TypeSerializer<URI>
{
    @Override
    public URI deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        final String plainUri = value.getString();
        if (plainUri == null) {
            throw new ObjectMappingException("No value present in node " + value);
        }
        URI uri;
        try {
            uri = new URI(plainUri);
        }
        catch (final URISyntaxException e) {
            throw new ObjectMappingException("Invalid URI string provided for " + value.getKey() + ": got " + plainUri);
        }
        return uri;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final URI obj, final ConfigurationNode value) throws ObjectMappingException {
        value.setValue(obj.toString());
    }
}
