// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.brigadier;

public interface ImmutableStringReader
{
    String getString();
    
    int getRemainingLength();
    
    int getTotalLength();
    
    int getCursor();
    
    String getRead();
    
    String getRemaining();
    
    boolean canRead(final int p0);
    
    boolean canRead();
    
    char peek();
    
    char peek(final int p0);
}
