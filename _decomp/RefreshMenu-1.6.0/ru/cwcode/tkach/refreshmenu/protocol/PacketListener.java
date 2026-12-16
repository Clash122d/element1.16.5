// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.protocol;

import org.bukkit.Material;
import org.bukkit.inventory.InventoryView;
import java.util.Iterator;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryType;
import ru.cwcode.tkach.refreshmenu.inventory.view.ExtendedView;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.cwutils.protocol.Packet;
import com.comphenix.protocol.events.InternalStructure;
import java.util.Map;
import ru.cwcode.cwutils.server.PaperServerUtils;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import org.bukkit.inventory.InventoryHolder;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ExtendedViewDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.plugin.Plugin;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import org.bukkit.inventory.ItemStack;

public class PacketListener
{
    private static final ItemStack AIR;
    
    public PacketListener() {
        ProtocolLibrary.getProtocolManager().addPacketListener((com.comphenix.protocol.events.PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Server.WINDOW_ITEMS }) {
            public void onPacketSending(final PacketEvent event) {
                final Integer windowID = (Integer)event.getPacket().getIntegers().read(0);
                if (windowID < 1) {
                    return;
                }
                final InventoryHolder holder = event.getPlayer().getOpenInventory().getTopInventory().getHolder();
                if (!(holder instanceof View)) {
                    return;
                }
                final View openedView = (View)holder;
                final ViewDrawer drawer = openedView.getDrawer();
                if (drawer instanceof final ExtendedViewDrawer extendedViewDrawer) {
                    final List<ItemStack> itemStacks = (List<ItemStack>)event.getPacket().getItemListModifier().read(0);
                    final ItemStack[] playerInventoryBuffer = extendedViewDrawer.getPlayerInventoryBuffer();
                    final int topInventorySize = extendedViewDrawer.getTopInventorySize();
                    int c = 0;
                    for (int slot = topInventorySize; slot < itemStacks.size(); ++slot) {
                        final ItemStack element = playerInventoryBuffer[c++];
                        itemStacks.set(slot, (element == null) ? PacketListener.AIR : element);
                    }
                    event.getPacket().getItemListModifier().write(0, (Object)itemStacks);
                }
            }
        });
        ProtocolLibrary.getProtocolManager().addPacketListener((com.comphenix.protocol.events.PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Server.OPEN_WINDOW }) {
            public void onPacketSending(final PacketEvent event) {
                final Player player = event.getPlayer();
                final Integer windowID = (Integer)event.getPacket().getIntegers().read(0);
                final Object type = event.getPacket().getModifier().read(1);
                OpenedWindowService.handleOpen(player, windowID, type);
            }
        });
        ProtocolLibrary.getProtocolManager().addPacketListener((com.comphenix.protocol.events.PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Client.CLOSE_WINDOW }) {
            public void onPacketReceiving(final PacketEvent event) {
                final Player player = event.getPlayer();
                final Integer windowID = (Integer)event.getPacket().getIntegers().read(0);
                OpenedWindowService.handleClose(player, windowID);
            }
        });
        ProtocolLibrary.getProtocolManager().addPacketListener((com.comphenix.protocol.events.PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Server.SET_SLOT }) {
            public void onPacketSending(final PacketEvent event) {
                if ((int)event.getPacket().getIntegers().read(0) < 1) {
                    return;
                }
                final InventoryHolder holder = event.getPlayer().getOpenInventory().getTopInventory().getHolder();
                if (!(holder instanceof View)) {
                    return;
                }
                final View openedView = (View)holder;
                final ViewDrawer drawer = openedView.getDrawer();
                if (drawer instanceof final ExtendedViewDrawer extendedViewDrawer) {
                    final int topInventorySize = extendedViewDrawer.getTopInventorySize();
                    Integer slot;
                    if (PaperServerUtils.isVersionGreater_1_16_5()) {
                        slot = (Integer)event.getPacket().getIntegers().read(2);
                    }
                    else {
                        slot = (Integer)event.getPacket().getIntegers().read(1);
                    }
                    if (slot > topInventorySize - 1) {
                        final int playerInvSlot = slot - topInventorySize;
                        final ItemStack element = extendedViewDrawer.getPlayerInventoryBuffer()[playerInvSlot];
                        event.getPacket().getItemModifier().write(0, (Object)((element == null) ? PacketListener.AIR : element));
                    }
                }
            }
        });
        ProtocolLibrary.getProtocolManager().addPacketListener((com.comphenix.protocol.events.PacketListener)new PacketAdapter(ProtocolLibrary.getPlugin(), new PacketType[] { PacketType.Play.Client.WINDOW_CLICK }) {
            public void onPacketReceiving(final PacketEvent event) {
                final Integer windowId = (Integer)event.getPacket().getIntegers().read(0);
                if (windowId < 1) {
                    return;
                }
                final Player player = event.getPlayer();
                InventoryHolder holder;
                try {
                    holder = player.getOpenInventory().getTopInventory().getHolder();
                }
                catch (final RuntimeException e) {
                    return;
                }
                if (!(holder instanceof View)) {
                    return;
                }
                final View openedView = (View)holder;
                final ViewDrawer drawer = openedView.getDrawer();
                if (drawer instanceof final ExtendedViewDrawer extendedViewDrawer) {
                    final int topInventorySize = extendedViewDrawer.getTopInventorySize();
                    Integer clickedSlot;
                    if (PaperServerUtils.isVersionGreater("1.18.1")) {
                        clickedSlot = (Integer)event.getPacket().getIntegers().read(2);
                    }
                    else {
                        clickedSlot = (Integer)event.getPacket().getIntegers().read(1);
                    }
                    final ItemStack[] playerInventoryBuffer = extendedViewDrawer.getPlayerInventoryBuffer();
                    if (clickedSlot > topInventorySize - 1) {
                        if (PaperServerUtils.isVersionGreater("1.16.5")) {
                            final Map<Integer, Object> handle = (Map<Integer, Object>)((InternalStructure)event.getPacket().getStructures().read(2)).getHandle();
                            for (final Integer slot : handle.keySet()) {
                                if (slot <= topInventorySize - 1) {
                                    continue;
                                }
                                Packet.setSlot(player, (int)slot, playerInventoryBuffer[slot - topInventorySize], (int)windowId);
                            }
                        }
                        Packet.setSlot(player, -1, PacketListener.AIR, -1);
                        Packet.setSlot(player, (int)clickedSlot, playerInventoryBuffer[clickedSlot - topInventorySize], (int)windowId);
                        Integer button;
                        if (PaperServerUtils.isVersionGreater("1.17")) {
                            button = (Integer)event.getPacket().getIntegers().read(3);
                        }
                        else {
                            button = (Integer)event.getPacket().getIntegers().read(2);
                        }
                        final ClickType click = (button == 0) ? ClickType.LEFT : ClickType.RIGHT;
                        final InventoryView openInventory = player.getOpenInventory();
                        final InventoryHolder holder2 = openInventory.getTopInventory().getHolder();
                        if (holder2 instanceof ExtendedView) {
                            final ExtendedView<?> extendedView = (ExtendedView<?>)holder2;
                            extendedView.onOwnInventoryClick(new InventoryClickEvent(openInventory, InventoryType.SlotType.CONTAINER, (int)clickedSlot, click, InventoryAction.PICKUP_ALL));
                        }
                        event.setCancelled(true);
                    }
                }
            }
        });
    }
    
    static {
        AIR = new ItemStack(Material.AIR);
    }
}
