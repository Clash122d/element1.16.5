// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import java.util.Arrays;

public enum ValueType permits ValueType$1, ValueType$2
{
    ARGUMENTS {
        @Override
        String resolve(final String keyName, final Object[] args) {
            if (args.length == 0) {
                throw new IllegalArgumentException("invalid size, must be > 0");
            }
            return keyName + Arrays.hashCode(args);
        }
    }, 
    DEFAULT {
        @Override
        String resolve(final String keyName, final Object[] args) {
            return keyName;
        }
    };
    
    abstract String resolve(final String p0, final Object[] p1);
}
