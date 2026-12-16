// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import me.lucko.shadow.Static;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("MojangsonParser")
public interface MojangsonParser extends Shadow
{
    @Static
    @ObfuscatedTarget({ @Mapping(value = "parse", version = PackageVersion.v1_12_R1), @Mapping(value = "parse", version = PackageVersion.v1_8_R3) })
    NBTTagCompound parse(final String p0);
}
