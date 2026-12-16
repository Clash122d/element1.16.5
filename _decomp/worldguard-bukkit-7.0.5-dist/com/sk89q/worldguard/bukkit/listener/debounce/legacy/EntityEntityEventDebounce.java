// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.listener.debounce.legacy;

import org.bukkit.event.Event;
import org.bukkit.event.Cancellable;
import org.bukkit.entity.Entity;

public class EntityEntityEventDebounce extends AbstractEventDebounce<Key>
{
    public EntityEntityEventDebounce(final int debounceTime) {
        super(debounceTime);
    }
    
    public <T extends Event & Cancellable> void debounce(final Entity source, final Entity target, final Cancellable originalEvent, final T firedEvent) {
        super.debounce(new Key(source, target), originalEvent, firedEvent);
    }
    
    protected static class Key
    {
        private final Entity source;
        private final Entity target;
        
        public Key(final Entity source, final Entity target) {
            this.source = source;
            this.target = target;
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
            return this.source.equals(key.source) && this.target.equals(key.target);
        }
        
        @Override
        public int hashCode() {
            int result = this.source.hashCode();
            result = 31 * result + this.target.hashCode();
            return result;
        }
    }
}
