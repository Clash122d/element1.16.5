// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.shadows.nbt;

import me.lucko.shadow.ShadowFactory;
import me.lucko.shadow.bukkit.NmsClassTarget;
import me.lucko.shadow.Shadow;

@NmsClassTarget("NBTTagFloat")
public interface NBTTagFloat extends Shadow, NBTBase, NBTNumber
{
    default NBTTagFloat create(final float data) {
        return ShadowFactory.global().constructShadow(NBTTagFloat.class, data);
    }
}
