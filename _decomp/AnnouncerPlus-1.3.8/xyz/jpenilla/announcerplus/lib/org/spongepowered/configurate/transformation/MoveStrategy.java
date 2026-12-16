// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.transformation;

import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;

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
