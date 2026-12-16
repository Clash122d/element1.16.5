// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.nbt;

import me.lucko.helper.shadows.nbt.NBTTagCompound;
import me.lucko.helper.shadows.nbt.NBTBase;
import me.lucko.shadow.ShadowFactory;
import me.lucko.helper.shadows.nbt.MojangsonParser;

public final class NBT
{
    private static MojangsonParser parser;
    
    private static MojangsonParser parser() {
        if (NBT.parser == null) {
            return NBT.parser = ShadowFactory.global().staticShadow(MojangsonParser.class);
        }
        return NBT.parser;
    }
    
    public static NBTBase shadow(final Object nbtObject) {
        final NBTBase shadow = ShadowFactory.global().shadow(NBTBase.class, nbtObject);
        final NBTTagType type = shadow.getType();
        final Class<? extends NBTBase> realClass = type.shadowClass();
        return ShadowFactory.global().shadow(realClass, nbtObject);
    }
    
    public static NBTTagCompound parse(final String s) {
        return parser().parse(s);
    }
    
    private NBT() {
    }
    
    static {
        NBT.parser = null;
    }
}
