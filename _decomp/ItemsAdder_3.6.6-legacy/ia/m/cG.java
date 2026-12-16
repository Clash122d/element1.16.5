// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.GameMode;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.Event$Result;
import org.bukkit.event.player.PlayerInteractEvent;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.events.ListenerPriority;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;

public class cg implements U
{
    public static PacketAdapter ou;
    cf ov;
    
    public cg(final cf ov) {
        this.ov = ov;
    }
    
    public void register(final Plugin plugin) {
        sf.a((Listener)this, plugin);
        ms.a((PacketListener)(cg.ou = new ch(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).listenerPriority(ListenerPriority.MONITOR).types(new PacketType[] { PacketType$Play$Client.USE_ENTITY }))));
    }
    
    @Override
    public void T() {
        ms.b((PacketListener)cg.ou);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void a(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.useInteractedBlock() == Event$Result.DENY) {
            return;
        }
        if (rm.o(playerInteractEvent)) {
            return;
        }
        if (playerInteractEvent.getAction() != Action.LEFT_CLICK_BLOCK) {
            return;
        }
        if (playerInteractEvent.getClickedBlock().getType() != Material.BARRIER) {
            return;
        }
        if (!rs.a(playerInteractEvent.getClickedBlock(), playerInteractEvent.getPlayer())) {
            return;
        }
        final Entity b = ra.b(playerInteractEvent.getClickedBlock(), EntityType.ARMOR_STAND);
        if (b == null) {
            return;
        }
        if (bx.k(b)) {
            return;
        }
        G.k().bi.a(b, playerInteractEvent.getPlayer(), true);
        V.U().b(b);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void a(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        if (blockBreakEvent.getPlayer().getGameMode() != GameMode.CREATIVE) {
            return;
        }
        if (blockBreakEvent.getBlock().getType() != Material.BARRIER) {
            return;
        }
        final Entity b = ra.b(blockBreakEvent.getBlock(), EntityType.ARMOR_STAND);
        if (b == null) {
            return;
        }
        if (bx.k(b)) {
            return;
        }
        G.k().bi.a(b, blockBreakEvent.getPlayer(), true);
        V.U().b(b);
    }
}
