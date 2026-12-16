// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

public interface Flags<T extends LexicalContextNode>
{
    int getFlags();
    
    boolean getFlag(final int flag);
    
    T clearFlag(final LexicalContext lc, final int flag);
    
    T setFlag(final LexicalContext lc, final int flag);
    
    T setFlags(final LexicalContext lc, final int flags);
}
