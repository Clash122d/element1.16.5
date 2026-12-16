// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import io.github.gonalez.znpcs.utility.Utils;

public enum NamingType permits NamingType$1
{
    DEFAULT {
        @Override
        public String resolve(final NPC npc) {
            return Utils.randomString(6);
        }
    };
    
    private static final int FIXED_LENGTH = 6;
    
    public abstract String resolve(final NPC p0);
}
