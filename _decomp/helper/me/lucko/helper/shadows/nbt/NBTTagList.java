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

@NmsClassTarget("NBTTagList")
public interface NBTTagList extends Shadow, NBTBase
{
    default NBTTagList create() {
        return ShadowFactory.global().constructShadow(NBTTagList.class, new Object[0]);
    }
    
    @ObfuscatedTarget({ @Mapping(value = "add", version = PackageVersion.v1_12_R1), @Mapping(value = "add", version = PackageVersion.v1_8_R3) })
    void appendTag(final NBTBase p0);
    
    @ObfuscatedTarget({ @Mapping(value = "a", version = PackageVersion.v1_12_R1), @Mapping(value = "a", version = PackageVersion.v1_8_R3) })
    void setTag(final int p0, final NBTBase p1);
    
    @ObfuscatedTarget({ @Mapping(value = "remove", version = PackageVersion.v1_12_R1), @Mapping(value = "a", version = PackageVersion.v1_8_R3) })
    void removeTag(final int p0);
    
    @ObfuscatedTarget({ @Mapping(value = "i", version = PackageVersion.v1_12_R1), @Mapping(value = "g", version = PackageVersion.v1_8_R3) })
    NBTBase getTag(final int p0);
    
    @ObfuscatedTarget({ @Mapping(value = "get", version = PackageVersion.v1_12_R1), @Mapping(value = "get", version = PackageVersion.v1_8_R3) })
    NBTTagCompound getCompoundTag(final int p0);
    
    @ObfuscatedTarget({ @Mapping(value = "size", version = PackageVersion.v1_12_R1), @Mapping(value = "size", version = PackageVersion.v1_8_R3) })
    int size();
}
