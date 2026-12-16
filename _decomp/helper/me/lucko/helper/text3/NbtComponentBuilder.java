// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3;

public interface NbtComponentBuilder<C extends NbtComponent<C, B>, B extends NbtComponentBuilder<C, B>> extends ComponentBuilder<C, B>
{
    B nbtPath(final String nbtPath);
    
    B interpret(final boolean interpret);
}
