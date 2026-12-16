// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagLong")
public interface NBTTagLong extends Shadow, NBTBase, NBTNumber
{
    default NBTTagLong create(final long data) {
        return ShadowFactory.global().constructShadow(NBTTagLong.class, data);
    }
}
