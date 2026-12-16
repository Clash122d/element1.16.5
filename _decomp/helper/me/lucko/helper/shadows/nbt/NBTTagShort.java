// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagShort")
public interface NBTTagShort extends Shadow, NBTBase, NBTNumber
{
    default NBTTagShort create(final short data) {
        return ShadowFactory.global().constructShadow(NBTTagShort.class, data);
    }
}
