// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service.types;

import java.util.Set;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.service.ServiceContainer;

public interface ShopService extends ServiceContainer
{
    void open(final String p0, final Player p1);
    
    void open(final Player p0);
    
    Set<String> getShopNames();
    
    String getDefaultShopName();
}
