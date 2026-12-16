// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

class CharSerializer implements TypeSerializer<Character>
{
    @Override
    public Character deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        if (value.isList() || value.isMap()) {
            return null;
        }
        final Object val = value.getValue();
        if (val instanceof String) {
            final String strVal = (String)val;
            if (strVal.length() == 1) {
                return strVal.charAt(0);
            }
        }
        else {
            if (val instanceof Character) {
                return (Character)val;
            }
            if (val instanceof Number) {
                return (char)((Number)val).shortValue();
            }
        }
        return null;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Character obj, final ConfigurationNode value) throws ObjectMappingException {
        if (value.getOptions().acceptsType(Character.TYPE)) {
            value.setValue(obj);
        }
        else {
            value.setValue((obj == null) ? null : obj.toString());
        }
    }
}
