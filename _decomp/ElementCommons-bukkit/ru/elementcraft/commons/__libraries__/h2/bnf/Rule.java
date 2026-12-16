// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import java.util.HashMap;

public interface Rule
{
    void setLinks(final HashMap<String, RuleHead> p0);
    
    boolean autoComplete(final Sentence p0);
    
    void accept(final BnfVisitor p0);
}
