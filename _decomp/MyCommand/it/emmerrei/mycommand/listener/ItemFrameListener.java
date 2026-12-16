// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import java.io.IOException;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import java.util.List;
import java.util.ArrayList;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.entity.ItemFrame;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class ItemFrameListener implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        ItemFrameListener.log = Logger.getLogger("Minecraft");
    }
    
    public ItemFrameListener(final Main plugin) {
        ItemFrameListener.plugin = plugin;
    }
    
    @EventHandler
    public void onDamage(final EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof ItemFrame) {
            final ItemFrame item = (ItemFrame)e.getEntity();
            if (ItemFrameListener.plugin.InteractItemsRightClick.contains(item.getItem().getType())) {
                final Location loc = item.getLocation();
                final String x = Integer.toString(loc.getBlockX());
                final String y = Integer.toString(loc.getBlockY());
                final String z = Integer.toString(loc.getBlockZ());
                final String world = item.getLocation().getWorld().getName();
                if (ItemFrameListener.plugin.blockdatabase.isSet("item_frame." + world + ".x" + x + "y" + y + "z" + z) && e.getDamager() instanceof Player) {
                    final Player player = (Player)e.getDamager();
                    if (!ItemFrameListener.plugin.checkPermissions(player, "mycommand.itemframe.break")) {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                        e.setCancelled(true);
                    }
                    else {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cRemoved item from active ItemFrame");
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void ItemFrame_Interaction(final PlayerInteractEntityEvent event) {
        if (event.getRightClicked() instanceof ItemFrame) {
            final ItemFrame item = (ItemFrame)event.getRightClicked();
            if (ItemFrameListener.plugin.InteractItemsRightClick.contains(item.getItem().getType())) {
                final Player player = event.getPlayer();
                final String name = item.getItem().getType().name();
                final Location loc = item.getLocation();
                final String x = Integer.toString(loc.getBlockX());
                final String y = Integer.toString(loc.getBlockY());
                final String z = Integer.toString(loc.getBlockZ());
                final String world = item.getLocation().getWorld().getName();
                if (ItemFrameListener.plugin.blockdatabase.isSet("item_frame." + world + ".x" + x + "y" + y + "z" + z)) {
                    event.setCancelled(true);
                    if (!ItemFrameListener.plugin.checkPermissions(player, "mycommand.block.all.use") && !ItemFrameListener.plugin.checkPermissions(player, "mycommand.block." + name + ".use")) {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                        return;
                    }
                    if (SignAndBlockCooldowns.inOnBlockCooldown.contains(player)) {
                        player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.BLOCK_DELAY, SignAndBlockCooldowns.BLOCK_SEC));
                        return;
                    }
                    if (SignAndBlockCooldowns.BLOCK_SEC != 0) {
                        SignAndBlockCooldowns.AddBlockCooldown(player);
                    }
                    ExecuteByType Type = ExecuteByType.PLAYER;
                    if (ItemFrameListener.plugin.blockdatabase.getString("item_frame." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console")) {
                        Type = ExecuteByType.CONSOLE;
                    }
                    List<String> commands = new ArrayList<String>();
                    commands = ItemFrameListener.plugin.blockdatabase.getStringList("item_frame." + world + ".x" + x + "y" + y + "z" + z + ".command");
                    if (commands.isEmpty()) {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing is set up to run here.");
                    }
                    else {
                        EventCommandExecuter.Execute(player, commands, Type, EventCommandExecuter.RunningFromEvent.ITEMFRAMES);
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void ItemFrame_Break(final HangingBreakByEntityEvent event) {
        if (event.getEntity() instanceof ItemFrame) {
            if (!(event.getRemover() instanceof Player)) {
                return;
            }
            final Player player = (Player)event.getRemover();
            final ItemFrame item = (ItemFrame)event.getEntity();
            final Location loc = item.getLocation();
            final String x = Integer.toString(loc.getBlockX());
            final String y = Integer.toString(loc.getBlockY());
            final String z = Integer.toString(loc.getBlockZ());
            final String world = item.getLocation().getWorld().getName();
            if (ItemFrameListener.plugin.blockdatabase.isSet("item_frame." + world + ".x" + x + "y" + y + "z" + z)) {
                if (ItemFrameListener.plugin.checkPermissions(player, "mycommand.itemframe.break")) {
                    ItemFrameListener.plugin.blockdatabase.set("item_frame." + world + ".x" + x + "y" + y + "z" + z, (Object)null);
                    try {
                        ItemFrameListener.plugin.blockdatabase.save(ItemFrameListener.plugin.blockFile);
                    }
                    catch (final IOException ex) {}
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.BLOCK_REMOVED);
                    return;
                }
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                event.setCancelled(true);
            }
        }
    }
}
