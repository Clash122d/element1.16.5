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

@NmsClassTarget("NBTTagByteArray")
public interface NBTTagByteArray extends Shadow, NBTBase
{
    default NBTTagByteArray create(final byte[] data) {
        return ShadowFactory.global().constructShadow(NBTTagByteArray.class, data);
    }
    
    default NBTTagByteArray create(final List<Byte> data) {
        return ShadowFactory.global().constructShadow(NBTTagByteArray.class, data);
    }
    
    @ObfuscatedTarget({ @Mapping(value = "c", version = PackageVersion.v1_12_R1), @Mapping(value = "c", version = PackageVersion.v1_8_R3) })
    byte[] getByteArray();
}
