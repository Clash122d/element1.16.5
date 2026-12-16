// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import java.util.List;
import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagIntArray")
public interface NBTTagIntArray extends Shadow, NBTBase
{
    default NBTTagIntArray create(final int[] data) {
        return ShadowFactory.global().constructShadow(NBTTagIntArray.class, data);
    }
    
    default NBTTagIntArray create(final List<Integer> data) {
        return ShadowFactory.global().constructShadow(NBTTagIntArray.class, data);
    }
    
    @ObfuscatedTarget({ @Mapping(value = "d", version = PackageVersion.v1_12_R1), @Mapping(value = "c", version = PackageVersion.v1_8_R3) })
    int[] getIntArray();
}
