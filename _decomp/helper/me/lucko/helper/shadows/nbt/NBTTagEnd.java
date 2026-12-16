// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagEnd")
public interface NBTTagEnd extends Shadow, NBTBase
{
    default NBTTagEnd create() {
        return ShadowFactory.global().constructShadow(NBTTagEnd.class, new Object[0]);
    }
}
