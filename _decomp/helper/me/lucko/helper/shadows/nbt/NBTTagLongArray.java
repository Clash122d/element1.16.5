// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.bukkit.PackageVersion;
import me.lucko.shadow.bukkit.Mapping;
import me.lucko.shadow.bukkit.ObfuscatedTarget;
import me.lucko.shadow.Field;
import java.util.List;
import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagLongArray")
public interface NBTTagLongArray extends Shadow, NBTBase
{
    default NBTTagLongArray create(final long[] data) {
        return ShadowFactory.global().constructShadow(NBTTagLongArray.class, data);
    }
    
    default NBTTagLongArray create(final List<Long> data) {
        return ShadowFactory.global().constructShadow(NBTTagLongArray.class, data);
    }
    
    @Field
    @ObfuscatedTarget({ @Mapping(value = "b", version = PackageVersion.v1_12_R1) })
    long[] getLongArray();
}
