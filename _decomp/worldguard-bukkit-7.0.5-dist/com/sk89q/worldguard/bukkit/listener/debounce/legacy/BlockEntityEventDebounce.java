// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce.legacy;

import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.Cancellable;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;

public class BlockEntityEventDebounce extends AbstractEventDebounce<Key>
{
    public BlockEntityEventDebounce(final int debounceTime) {
        super(debounceTime);
    }
    
    public <T extends Event & Cancellable> void debounce(final Block block, final Entity entity, final Cancellable originalEvent, final T firedEvent) {
        super.debounce(new Key(block, entity), originalEvent, firedEvent);
    }
    
    protected static class Key
    {
        private final Block block;
        private final Material blockMaterial;
        private final Entity entity;
        
        private Key(final Block block, final Entity entity) {
            this.block = block;
            this.blockMaterial = block.getType();
            this.entity = entity;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Key key = (Key)o;
            return this.block.equals(key.block) && this.blockMaterial == key.blockMaterial && this.entity.equals(key.entity);
        }
        
        @Override
        public int hashCode() {
            int result = this.block.hashCode();
            result = 31 * result + this.blockMaterial.hashCode();
            result = 31 * result + this.entity.hashCode();
            return result;
        }
    }
}
