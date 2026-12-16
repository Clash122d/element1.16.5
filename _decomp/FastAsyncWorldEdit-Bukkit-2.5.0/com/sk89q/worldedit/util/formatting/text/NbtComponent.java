// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

public interface NbtComponent<C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> extends BuildableComponent<C, B>
{
    String nbtPath();
    
    C nbtPath(final String nbtPath);
    
    boolean interpret();
    
    C interpret(final boolean interpret);
}
