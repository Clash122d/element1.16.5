// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.event.inventory.InventoryType$SlotType;
import org.bukkit.inventory.MerchantInventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import dev.lone.LoneLibs.Events;
import com.comphenix.protocol.PacketType$Play$Client;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.PacketType$Play$Server;
import com.comphenix.protocol.PacketType;
import org.bukkit.plugin.Plugin;
import dev.lone.itemsadder.Main;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import java.util.concurrent.TimeUnit;
import com.google.common.cache.CacheBuilder;
import org.bukkit.entity.Player;
import com.google.common.cache.Cache;
import com.comphenix.protocol.events.PacketAdapter;
import org.bukkit.event.Listener;

public class W implements Listener
{
    PacketAdapter eO;
    PacketAdapter eP;
    Cache<Player, Z> eQ;
    
    public W() {
        this.eQ = (Cache<Player, Z>)CacheBuilder.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
    }
    
    public void register() {
        ms.a((PacketListener)(this.eO = new X(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).types(new PacketType[] { PacketType$Play$Server.OPEN_WINDOW_MERCHANT }))));
        ms.a((PacketListener)(this.eP = new Y(this, new PacketAdapter$AdapterParameteters().plugin((Plugin)Main.iU()).types(new PacketType[] { PacketType$Play$Client.TR_SEL }))));
        Events.register((Plugin)Main.iU(), (Listener)this);
    }
    
    public void unregister() {
        ms.b((PacketListener)this.eO);
        ms.b((PacketListener)this.eP);
        Events.unregister((Listener)this);
    }
    
    private void a(final Player player, final Z z) {
        rA.a(() -> {
            final Inventory et = z2.eT;
            final ItemStack ev = z2.eV;
            final ItemStack ew = z2.eW;
            et.getItem(0);
            final ItemStack itemStack;
            if (!rm.aL(itemStack) && !rm.aL(et.getItem(2))) {
                ev.clone();
                final ItemStack itemStack2;
                itemStack2.setAmount(itemStack.getAmount());
                lW.b(player2, itemStack2, 0);
                if (ew != null) {
                    et.getItem(1);
                    final ItemStack itemStack3;
                    if (!rm.aL(itemStack3)) {
                        ew.clone();
                        final ItemStack itemStack4;
                        itemStack4.setAmount(itemStack3.getAmount());
                        lW.b(player2, itemStack4, 1);
                    }
                }
            }
        }, 3L);
    }
    
    private boolean a(final ItemStack itemStack, final ItemStack itemStack2) {
        if (rm.aL(itemStack) && rm.aL(itemStack2)) {
            return true;
        }
        if (itemStack == null || itemStack2 == null) {
            return false;
        }
        if (itemStack.getAmount() < itemStack2.getAmount()) {
            return false;
        }
        if (!eL.isCustomItem(itemStack) && !eL.isCustomItem(itemStack)) {
            return itemStack.isSimilar(itemStack2);
        }
        return eL.a(itemStack, itemStack2);
    }
    
    @EventHandler
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getClickedInventory() == null) {
            return;
        }
        if (inventoryClickEvent.getView().getTopInventory() instanceof MerchantInventory) {
            if (!(inventoryClickEvent.getWhoClicked() instanceof Player)) {
                return;
            }
            final Player player = (Player)inventoryClickEvent.getWhoClicked();
            final Z z = (Z)this.eQ.getIfPresent((Object)player);
            if (z == null) {
                return;
            }
            if (inventoryClickEvent.getClickedInventory() instanceof MerchantInventory && inventoryClickEvent.getSlotType() == InventoryType$SlotType.RESULT) {
                player.updateInventory();
                final PacketContainer packet = ProtocolLibrary.getProtocolManager().createPacket(PacketType$Play$Client.TR_SEL);
                packet.getIntegers().write(0, (Object)z.eU);
                ms.b(player, packet, false);
            }
            this.a(player, z);
        }
    }
    
    @EventHandler
    private void a(final InventoryCloseEvent inventoryCloseEvent) {
        if (inventoryCloseEvent.getPlayer() instanceof Player) {
            final Player player = (Player)inventoryCloseEvent.getPlayer();
            this.eQ.invalidate((Object)player);
            oV.Oi.invalidate((Object)player);
            oV.lq().bs(player);
        }
    }
}
