// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import java.util.Optional;
import me.lucko.helper.config.util.EnumLookup;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

class EnumValueSerializer implements TypeSerializer<Enum<?>>
{
    @Override
    public Enum<?> deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        final String enumConstant = value.getString();
        if (enumConstant == null) {
            throw new ObjectMappingException("No value present in node " + value);
        }
        final Optional<? extends Enum<?>> ret = EnumLookup.lookupEnum(type.getRawType().asSubclass(Enum.class), enumConstant);
        if (!ret.isPresent()) {
            throw new ObjectMappingException("Invalid enum constant provided for " + value.getKey() + ": Expected a value of enum " + type + ", got " + enumConstant);
        }
        return (Enum)ret.get();
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Enum<?> obj, final ConfigurationNode value) throws ObjectMappingException {
        value.setValue((obj == null) ? null : obj.name());
    }
}
