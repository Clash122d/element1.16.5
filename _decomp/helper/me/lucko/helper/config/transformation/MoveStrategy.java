// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import me.lucko.helper.config.ConfigurationNode;

public enum MoveStrategy
{
    MERGE {
        @Override
        public void move(final ConfigurationNode source, final ConfigurationNode target) {
            target.mergeValuesFrom(source);
        }
    }, 
    OVERWRITE {
        @Override
        public void move(final ConfigurationNode source, final ConfigurationNode target) {
            target.setValue(source);
        }
    };
    
    public abstract void move(final ConfigurationNode source, final ConfigurationNode target);
}
