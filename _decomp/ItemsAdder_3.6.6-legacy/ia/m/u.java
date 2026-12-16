// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.Listener;

public interface U extends Listener
{
    default boolean a(final U u) {
        if (u != null) {
            u.unregister();
            return true;
        }
        return true;
    }
    
    default void unregister() {
        sf.a((Listener)this);
        rA.m(this.getClass());
    }
    
    default void T() {
    }
}
