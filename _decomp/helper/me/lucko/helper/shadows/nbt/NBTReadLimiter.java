// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import me.lucko.shadow.Field;
import me.lucko.shadow.Static;
import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTReadLimiter")
public interface NBTReadLimiter extends Shadow
{
    default NBTReadLimiter create(final long max) {
        return ShadowFactory.global().constructShadow(NBTReadLimiter.class, max);
    }
    
    @Static
    @Field
    @ObfuscatedTarget({ @Mapping(value = "a", version = PackageVersion.v1_12_R1), @Mapping(value = "a", version = PackageVersion.v1_8_R3) })
    NBTReadLimiter infinite();
}
