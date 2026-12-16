// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.helper.nbt.NBTTagType;
import java.io.DataInput;
import java.io.IOException;
import java.io.DataOutput;
import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import me.lucko.shadow.Field;
import me.lucko.shadow.Static;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTBase")
public interface NBTBase extends Shadow
{
    @Static
    @Field
    @ObfuscatedTarget({ @Mapping(value = "a", version = PackageVersion.v1_12_R1), @Mapping(value = "a", version = PackageVersion.v1_8_R3) })
    String[] getTypes();
    
    @ObfuscatedTarget({ @Mapping(value = "write", version = PackageVersion.v1_12_R1), @Mapping(value = "write", version = PackageVersion.v1_8_R3) })
    void write(final DataOutput p0) throws IOException;
    
    @ObfuscatedTarget({ @Mapping(value = "load", version = PackageVersion.v1_12_R1), @Mapping(value = "load", version = PackageVersion.v1_8_R3) })
    void load(final DataInput p0, final int p1, final NBTReadLimiter p2) throws IOException;
    
    @ObfuscatedTarget({ @Mapping(value = "getTypeId", version = PackageVersion.v1_12_R1), @Mapping(value = "getTypeId", version = PackageVersion.v1_8_R3) })
    byte getTypeId();
    
    default NBTTagType getType() {
        return NBTTagType.of(this.getTypeId());
    }
    
    @ObfuscatedTarget({ @Mapping(value = "clone", version = PackageVersion.v1_12_R1), @Mapping(value = "clone", version = PackageVersion.v1_8_R3) })
    NBTBase copy();
    
    @ObfuscatedTarget({ @Mapping(value = "isEmpty", version = PackageVersion.v1_12_R1), @Mapping(value = "isEmpty", version = PackageVersion.v1_8_R3) })
    boolean hasNoTags();
}
