// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.atn;

import com.sk89q.worldedit.antlr4.runtime.misc.AbstractEqualityComparator;
import com.sk89q.worldedit.antlr4.runtime.misc.ObjectEqualityComparator;

public class OrderedATNConfigSet extends ATNConfigSet
{
    public OrderedATNConfigSet() {
        this.configLookup = new LexerConfigHashSet();
    }
    
    public static class LexerConfigHashSet extends AbstractConfigHashSet
    {
        public LexerConfigHashSet() {
            super(ObjectEqualityComparator.INSTANCE);
        }
    }
}
