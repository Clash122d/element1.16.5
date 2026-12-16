// 
// Decompiled by Procyon v0.6.0
// 

package com.saicone.rtag.item.mirror;

import java.util.Collections;
import java.util.HashMap;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import java.util.Iterator;
import com.saicone.rtag.tag.TagBase;
import com.saicone.rtag.tag.TagList;
import com.saicone.rtag.tag.TagCompound;
import java.util.Map;
import com.saicone.rtag.item.ItemMirror;

public class IAttributeMirror implements ItemMirror
{
    private static final String PREFIX = "minecraft:";
    private static final Map<String, String> NEW_NAMES;
    private static final Map<String, String> OLD_NAMES;
    
    @Override
    public float getDeprecationVersion() {
        return 16.0f;
    }
    
    @Override
    public void upgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (to >= 16.0f && from < 16.0f) {
            this.rename(components, IAttributeMirror.NEW_NAMES);
        }
    }
    
    @Override
    public void downgrade(final Object compound, final String id, final Object components, final float from, final float to) {
        if (from >= 16.0f && to < 16.0f && id.equals("minecraft:player_head")) {
            this.rename(components, IAttributeMirror.OLD_NAMES);
        }
    }
    
    protected void rename(final Object compound, final Map<String, String> names) {
        final Object modifiers = TagCompound.get(compound, "AttributeModifiers");
        if (modifiers == null) {
            return;
        }
        for (final Object modifier : TagList.getValue(modifiers)) {
            final Map<String, Object> map = TagCompound.getValue(modifier);
            final Object name = map.remove("AttributeName");
            if (name != null) {
                map.put("type", TagBase.newTag(rename((String)TagBase.getValue(name), nameValue -> names.getOrDefault(nameValue, nameValue))));
            }
        }
    }
    
    @NotNull
    public static String rename(@NotNull final String type, @NotNull final Function<String, String> function) {
        final boolean starts = type.startsWith("minecraft:");
        final String renamed = function.apply(starts ? type.substring("minecraft:".length()) : type);
        return starts ? ("minecraft:" + renamed) : renamed;
    }
    
    static {
        final Map<String, String> names = new HashMap<String, String>();
        names.put("generic.maxHealth", "generic.max_health");
        names.put("zombie.spawnReinforcements", "zombie.spawn_reinforcements");
        names.put("horse.jumpStrength", "horse.jump_strength");
        names.put("generic.followRange", "generic.follow_range");
        names.put("generic.knockbackResistance", "generic.knockback_resistance");
        names.put("generic.movementSpeed", "generic.movement_speed");
        names.put("generic.flyingSpeed", "generic.flying_speed");
        names.put("generic.attackDamage", "generic.attack_damage");
        names.put("generic.attackKnockback", "generic.attack_knockback");
        names.put("generic.attackSpeed", "generic.attack_speed");
        names.put("generic.armorToughness", "generic.armor_toughness");
        final Map<String, String> oldNames = new HashMap<String, String>();
        for (final Map.Entry<String, String> entry : names.entrySet()) {
            oldNames.put(entry.getValue(), entry.getKey());
        }
        NEW_NAMES = Collections.unmodifiableMap((Map<? extends String, ? extends String>)names);
        OLD_NAMES = Collections.unmodifiableMap((Map<? extends String, ? extends String>)oldNames);
    }
}
