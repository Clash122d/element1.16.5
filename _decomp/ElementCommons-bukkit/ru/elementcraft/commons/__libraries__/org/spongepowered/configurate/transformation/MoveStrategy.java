// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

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
