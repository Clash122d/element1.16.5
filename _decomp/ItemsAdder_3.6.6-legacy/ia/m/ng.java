// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.block.Furnace;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.LinkedList;
import org.bukkit.NamespacedKey;
import java.util.Collection;

public interface nG
{
    void register();
    
    void unregister();
    
    LinkedList b(final Collection<NamespacedKey> p0);
    
    Object b(final NamespacedKey p0);
    
    Object c(final NamespacedKey p0);
    
    void b(final Player p0, final List p1);
    
    void la();
    
    default void a(final Furnace furnace) {
    }
}
