// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.ir;

import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.Label;

public interface BreakableNode extends LexicalContextNode, JoinPredecessor, Labels
{
    Node ensureUniqueLabels(final LexicalContext lc);
    
    boolean isBreakableWithoutLabel();
    
    Label getBreakLabel();
}
