// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;

public interface NBTComponent<C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> extends BuildableComponent<C, B>
{
    String nbtPath();
    
    @Contract(pure = true)
    C nbtPath(final String nbtPath);
    
    boolean interpret();
    
    @Contract(pure = true)
    C interpret(final boolean interpret);
}
