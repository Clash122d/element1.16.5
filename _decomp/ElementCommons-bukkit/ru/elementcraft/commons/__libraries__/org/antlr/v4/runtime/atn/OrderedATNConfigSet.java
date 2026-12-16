// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.AbstractEqualityComparator;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.ObjectEqualityComparator;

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
