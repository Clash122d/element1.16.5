// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.transformation;

import com.earth2me.essentials.libs.configurate.ConfigurationNode;

public enum MoveStrategy
{
    MERGE {
        @Override
        public <T extends ConfigurationNode> void move(final T source, final T target) {
            target.mergeFrom(source);
        }
    }, 
    OVERWRITE {
        @Override
        public <T extends ConfigurationNode> void move(final T source, final T target) {
            target.from(source);
        }
    };
    
    public abstract <T extends ConfigurationNode> void move(final T source, final T target);
}
