// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagDouble")
public interface NBTTagDouble extends Shadow, NBTBase, NBTNumber
{
    default NBTTagDouble create(final double data) {
        return ShadowFactory.global().constructShadow(NBTTagDouble.class, data);
    }
}
