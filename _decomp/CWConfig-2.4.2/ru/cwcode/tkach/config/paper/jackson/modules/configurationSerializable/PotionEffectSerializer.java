// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitable;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper;
import org.bukkit.potion.PotionEffectType;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.potion.PotionEffect;

public class PotionEffectSerializer extends ConfigurationSerializableSerializer<PotionEffect>
{
    @Override
    protected Map<String, Object> preprocessMap(final Map<String, Object> immutableMap) {
        final LinkedHashMap<String, Object> map = new LinkedHashMap<String, Object>(immutableMap);
        map.put("effect", PotionEffectType.getById((int)map.get("effect")).getName());
        return map;
    }
    
    @Override
    public void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper visitor, final JavaType typeHint) throws JsonMappingException {
        final JsonObjectFormatVisitor objectVisitor = visitor.expectObjectFormat(typeHint);
        objectVisitor.property("effect", visitor.getProvider().findValueSerializer(String.class), typeHint);
        objectVisitor.property("duration", visitor.getProvider().findValueSerializer(Integer.class), typeHint);
        objectVisitor.property("amplifier", visitor.getProvider().findValueSerializer(Integer.class), typeHint);
        objectVisitor.property("ambient", visitor.getProvider().findValueSerializer(Boolean.class), typeHint);
        objectVisitor.property("has-particles", visitor.getProvider().findValueSerializer(Boolean.class), typeHint);
        objectVisitor.property("has-icon", visitor.getProvider().findValueSerializer(Boolean.class), typeHint);
    }
}
