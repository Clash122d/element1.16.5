// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.net.MalformedURLException;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.net.URL;

class URLSerializer implements TypeSerializer<URL>
{
    @Override
    public URL deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        final String plainUrl = value.getString();
        if (plainUrl == null) {
            throw new ObjectMappingException("No value present in node " + value);
        }
        URL url;
        try {
            url = new URL(plainUrl);
        }
        catch (final MalformedURLException e) {
            throw new ObjectMappingException("Invalid URL string provided for " + value.getKey() + ": got " + plainUrl);
        }
        return url;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final URL obj, final ConfigurationNode value) throws ObjectMappingException {
        value.setValue(obj.toString());
    }
}
