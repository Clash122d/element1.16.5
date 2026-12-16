// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.apache.logging.log4j.LogManager;
import org.bukkit.entity.ChestedHorse;
import main.java.me.dniym.timers.fTimer;
import org.bukkit.entity.Horse;
import com.comphenix.protocol.events.PacketListener;
import org.bukkit.entity.Player;
import main.java.me.dniym.enums.Msg;
import org.bukkit.entity.Entity;
import main.java.me.dniym.utils.Scheduler;
import java.util.Objects;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import main.java.me.dniym.enums.Protections;
import main.java.me.dniym.IllegalStack;
import java.util.UUID;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;
import org.apache.logging.log4j.Logger;

public class pLisbListener
{
    private static final Logger LOGGER;
    Plugin plugin;
    int debug;
    HashMap<UUID, Long> messageDelay;
    
    public pLisbListener(final IllegalStack illegalStack) {
        this.debug = 0;
        this.messageDelay = new HashMap<UUID, Long>();
        this.plugin = (Plugin)illegalStack;
        if (Protections.BlockBadItemsFromCreativeTab.isEnabled()) {
            ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(PacketAdapter.params(this.plugin, new PacketType[] { PacketType.Play.Client.SET_CREATIVE_SLOT }).optionAsync()) {
                public void onPacketReceiving(final PacketEvent event) {
                    if (!Protections.BlockBadItemsFromCreativeTab.isEnabled() || event.getPlayer().isOp() || event.getPlayer().hasPermission("illegalstack.admin")) {
                        return;
                    }
                    try {
                        ItemStack stack = (ItemStack)event.getPacket().getItemModifier().readSafely(0);
                        if (stack != null && stack.hasItemMeta()) {
                            stack = new ItemStack(Material.AIR);
                            final Player player = event.getPlayer();
                            final Plugin plugin = this.plugin;
                            final Player obj = player;
                            Objects.requireNonNull(obj);
                            Scheduler.runTaskLater(plugin, obj::updateInventory, 5L, (Entity)player);
                            event.setCancelled(true);
                            Msg.StaffMsgCreativeBlock.getValue(event.getPlayer().getName());
                        }
                    }
                    catch (final IndexOutOfBoundsException ex) {
                        pLisbListener.LOGGER.error("An error receiving a SET_CREATIVE_SLOT packet has occurred, you are probably using paper and have BlockBadItemsFromCreativeTab turned on.   This setting is needed very rarely, and ONLY if you have regular non-op players with access to /gmc.");
                    }
                }
            });
        }
        if (Protections.DisableChestsOnMobs.isEnabled()) {
            ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new PacketAdapter(PacketAdapter.params(this.plugin, new PacketType[] { PacketType.Play.Client.USE_ENTITY }).optionAsync()) {
                public void onPacketReceiving(final PacketEvent event) {
                    if ((int)event.getPacket().getIntegers().read(0) <= 0) {
                        return;
                    }
                    if (IllegalStack.hasChestedAnimals() && Protections.DisableChestsOnMobs.isEnabled()) {
                        Entity entity;
                        try {
                            entity = (Entity)event.getPacket().getEntityModifier(event.getPlayer().getWorld()).read(0);
                        }
                        catch (final RuntimeException ex) {
                            return;
                        }
                        Scheduler.runTaskLater(this.plugin, () -> {
                            if (entity instanceof Horse && ((Horse)entity).isTamed()) {
                                ItemStack is = event.getPlayer().getInventory().getItemInHand();
                                if (!fListener.is18() && (is == null || is.getType() != Material.CHEST)) {
                                    is = event.getPlayer().getInventory().getItemInOffHand();
                                }
                                if (is != null && is.getType() == Material.CHEST) {
                                    pLisbListener.this.exploitMessage(event.getPlayer(), entity);
                                    event.setCancelled(true);
                                    fTimer.getPunish().put(event.getPlayer(), entity);
                                }
                            }
                            else if (entity instanceof ChestedHorse && ((ChestedHorse)entity).isTamed()) {
                                ItemStack is2 = event.getPlayer().getInventory().getItemInMainHand();
                                if (is2 == null || is2.getType() != Material.CHEST) {
                                    is2 = event.getPlayer().getInventory().getItemInOffHand();
                                }
                                if (is2 != null && is2.getType() == Material.CHEST) {
                                    pLisbListener.this.exploitMessage(event.getPlayer(), entity);
                                    event.setCancelled(true);
                                    ((ChestedHorse)entity).setCarryingChest(true);
                                    ((ChestedHorse)entity).setCarryingChest(false);
                                    fTimer.getPunish().put(event.getPlayer(), entity);
                                }
                            }
                        }, 1L, entity);
                    }
                }
            });
        }
    }
    
    private void exploitMessage(final Player p, final Entity ent) {
        if (!this.messageDelay.containsKey(p.getUniqueId())) {
            this.messageDelay.put(p.getUniqueId(), 0L);
        }
        if (System.currentTimeMillis() > this.messageDelay.get(p.getUniqueId())) {
            p.sendMessage(Msg.PlayerDisabledHorseChestMsg.getValue());
            fListener.getLog().append2(Msg.ChestPrevented.getValue(p, ent));
            this.messageDelay.put(p.getUniqueId(), System.currentTimeMillis() + 2000L);
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + pLisbListener.class.getSimpleName());
    }
}
