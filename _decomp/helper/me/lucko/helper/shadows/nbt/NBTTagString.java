// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagString")
public interface NBTTagString extends Shadow, NBTBase
{
    default NBTTagString create(final String data) {
        return ShadowFactory.global().constructShadow(NBTTagString.class, data);
    }
    
    @ObfuscatedTarget({ @Mapping(value = "getString", version = PackageVersion.v1_12_R1), @Mapping(value = "a_", version = PackageVersion.v1_8_R3) })
    String getString();
}
