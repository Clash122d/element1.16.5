// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import org.bukkit.potion.PotionEffectType;
import java.util.Iterator;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagCompound;
import java.util.List;
import com.saicone.rtag.util.ServerInstance;
import java.util.Map;
import com.saicone.rtag.item.ItemMirror;

public class IEffectMirror implements ItemMirror
{
    private static final Map<Integer, String> ALIASES;
    private final String fromId;
    private final String toId;
    private final String fromDuration;
    private final String toDuration;
    
    public IEffectMirror() {
        this(ServerInstance.VERSION);
    }
    
    public IEffectMirror(final float version) {
        if (version >= 20.02) {
            this.fromId = "EffectId";
            this.toId = "id";
            this.fromDuration = "EffectDuration";
            this.toDuration = "duration";
        }
        else {
            this.fromId = "id";
            this.toId = "EffectId";
            this.fromDuration = "duration";
            this.toDuration = "EffectDuration";
        }
    }
    
    public IEffectMirror(final String fromId, final String toId, final String fromDuration, final String toDuration) {
        this.fromId = fromId;
        this.toId = toId;
        this.fromDuration = fromDuration;
        this.toDuration = toDuration;
    }
    
    @Override
    public float getMinVersion() {
        return 14.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from <= 20.01f && to >= 20.02f && id.equals("minecraft:suspicious_stew")) {
            this.processEffects(components, "Effects", "effects", true);
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (to <= 20.01f && from >= 20.02f && id.equals("minecraft:suspicious_stew")) {
            this.processEffects(components, "effects", "Effects", false);
        }
    }
    
    public void processEffects(final Object tag, final String fromKey, final String toKey, final boolean useKey) {
        List<Object> effects;
        try {
            effects = (List)TagCompound.remove(tag, fromKey);
        }
        catch (final ClassCastException e) {
            e.printStackTrace();
            return;
        }
        if (effects == null) {
            return;
        }
        for (Object effect : effects) {
            if (!TagCompound.isTagCompound(effect)) {
                continue;
            }
            final Map<String, Object> map = TagCompound.getValue(effect);
            Object id = TagBase.getValue(map.remove(this.fromId));
            if (id != null) {
                if (useKey) {
                    if (id instanceof Number) {
                        id = "minecraft:" + this.getEffectKey(((Number)id).intValue());
                    }
                }
                else if (id instanceof String) {
                    id = this.getEffectId((String)id).byteValue();
                }
                map.put(this.toId, TagBase.newTag(id));
            }
            final Object duration = map.remove(this.fromDuration);
            if (duration == null) {
                continue;
            }
            map.put(this.toDuration, duration);
        }
        TagCompound.set(tag, toKey, effects);
    }
    
    public String getEffectKey(final int id) {
        final PotionEffectType type = PotionEffectType.getById(id);
        if (type != null) {
            return type.getName().toLowerCase();
        }
        return IEffectMirror.ALIASES.getOrDefault(id, "speed");
    }
    
    public Integer getEffectId(final String key) {
        final String name = key.replace("minecraft:", "");
        final PotionEffectType type = PotionEffectType.getByName(name);
        if (type != null) {
            return type.getId();
        }
        for (final Map.Entry<Integer, String> entry : IEffectMirror.ALIASES.entrySet()) {
            if (entry.getValue().equals(name)) {
                return entry.getKey();
            }
        }
        return 1;
    }
    
    static {
        ALIASES = Map.of(24, "glowing", 25, "levitation", 26, "luck", 27, "unluck", 28, "slow_falling", 29, "conduit_power", 30, "dolphins_grace", 31, "bad_omen", 32, "hero_of_the_village", 33, "darkness");
    }
}
