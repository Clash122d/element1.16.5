// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.wrappers.EnumWrappers$ItemSlot;
import com.comphenix.protocol.events.PacketContainer;
import org.bukkit.block.BlockFace;
import org.bukkit.Location;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.entity.Player;

public interface mT
{
    mU a(final Player p0, final EquipmentSlot p1, final Location p2, final BlockFace p3);
    
    void aW(final Player p0);
    
    int aX(final Player p0);
    
    void a(final PacketContainer p0, final EnumWrappers$ItemSlot p1, final ItemStack p2);
    
    void g(final Player p0, final Entity p1);
    
    void h(final Player p0, final Entity p1);
    
    default void a(final Player player, final Entity entity, final Vector vector) {
        if (sf.a((Event)new PlayerInteractAtEntityEvent(player, entity, vector, EquipmentSlot.HAND))) {
            this.h(player, entity);
        }
    }
    
    default void i(final Player player, final Entity entity) {
        if (sf.a((Event)new PlayerInteractEntityEvent(player, entity, EquipmentSlot.HAND))) {
            this.h(player, entity);
        }
    }
    
    Object a(final PotionEffectType p0);
    
    void a(final Player p0, final Location p1, final Location p2);
    
    default void a(final Player player, @NotNull final Collection<String> collection) {
    }
    
    default void b(final Player player, @NotNull final Collection<String> collection) {
    }
    
    void ba(final Player p0);
    
    void bb(final Player p0);
}
