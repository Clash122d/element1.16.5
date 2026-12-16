// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagInt")
public interface NBTTagInt extends Shadow, NBTBase, NBTNumber
{
    default NBTTagInt create(final int data) {
        return ShadowFactory.global().constructShadow(NBTTagInt.class, data);
    }
}
