// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.typeserializers;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.text.Text;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.config.objectmapping.serialize.TypeSerializer;

public class ColoredStringTypeSerializer implements TypeSerializer<String>
{
    public static final ColoredStringTypeSerializer INSTANCE;
    
    private ColoredStringTypeSerializer() {
    }
    
    @Override
    public String deserialize(final TypeToken<?> type, final ConfigurationNode node) {
        return Text.colorize(node.getString());
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final String s, final ConfigurationNode node) {
        node.setValue(Text.decolorize(s));
    }
    
    static {
        INSTANCE = new ColoredStringTypeSerializer();
    }
}
