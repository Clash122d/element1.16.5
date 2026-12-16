// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display.attribute.parser;

public interface DefaultParser<T>
{
    T parse(final String p0);
    
    Class<T> getParsedType();
}
