// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagByte")
public interface NBTTagByte extends Shadow, NBTBase, NBTNumber
{
    default NBTTagByte create(final byte data) {
        return ShadowFactory.global().constructShadow(NBTTagByte.class, data);
    }
}
