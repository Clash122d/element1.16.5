// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.jackson.modules.configurationSerializable;

import org.bukkit.potion.PotionEffectType;
import java.util.Map;
import org.bukkit.potion.PotionEffect;

public class PotionEffectDeserializer extends ConfigurationSerializableDeserializer<PotionEffect>
{
    public PotionEffectDeserializer() {
        super(PotionEffect.class);
    }
    
    @Override
    protected void preprocessMap(final Map<String, Object> map) {
        final String effect = map.get("effect");
        map.put("effect", PotionEffectType.getByName(effect).getId());
    }
}
