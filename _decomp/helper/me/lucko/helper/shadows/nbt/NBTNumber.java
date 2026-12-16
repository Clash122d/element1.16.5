// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;

public interface NBTNumber
{
    @ObfuscatedTarget({ @Mapping(value = "d", version = PackageVersion.v1_12_R1), @Mapping(value = "c", version = PackageVersion.v1_8_R3) })
    long asLong();
    
    @ObfuscatedTarget({ @Mapping(value = "e", version = PackageVersion.v1_12_R1), @Mapping(value = "d", version = PackageVersion.v1_8_R3) })
    int asInt();
    
    @ObfuscatedTarget({ @Mapping(value = "f", version = PackageVersion.v1_12_R1), @Mapping(value = "e", version = PackageVersion.v1_8_R3) })
    short asShort();
    
    @ObfuscatedTarget({ @Mapping(value = "g", version = PackageVersion.v1_12_R1), @Mapping(value = "f", version = PackageVersion.v1_8_R3) })
    byte asByte();
    
    @ObfuscatedTarget({ @Mapping(value = "asDouble", version = PackageVersion.v1_12_R1), @Mapping(value = "g", version = PackageVersion.v1_8_R3) })
    double asDouble();
    
    @ObfuscatedTarget({ @Mapping(value = "i", version = PackageVersion.v1_12_R1), @Mapping(value = "h", version = PackageVersion.v1_8_R3) })
    float asFloat();
}
