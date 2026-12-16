// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.regex.PatternSyntaxException;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.util.regex.Pattern;

class PatternSerializer implements TypeSerializer<Pattern>
{
    @Override
    public Pattern deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        try {
            return Pattern.compile(value.getString());
        }
        catch (final PatternSyntaxException ex) {
            throw new ObjectMappingException(ex);
        }
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Pattern obj, final ConfigurationNode value) throws ObjectMappingException {
        value.setValue(obj.pattern());
    }
}
