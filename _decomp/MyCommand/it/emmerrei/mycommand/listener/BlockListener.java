// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.block.Block;
import java.io.IOException;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class BlockListener implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        BlockListener.log = Logger.getLogger("Minecraft");
    }
    
    public BlockListener(final Main plugin) {
        BlockListener.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (!Main.FIX_FOR_VERY_OLDS_VERSION && event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final Player player = event.getPlayer();
        if ((event.getAction() == Action.LEFT_CLICK_BLOCK || event.getAction() == Action.RIGHT_CLICK_BLOCK || event.getAction() == Action.PHYSICAL) && ((BlockListener.plugin.InteractItemsLeftClick.contains(event.getClickedBlock().getType()) && event.getAction() == Action.LEFT_CLICK_BLOCK) || (BlockListener.plugin.InteractItemsRightClick.contains(event.getClickedBlock().getType()) && event.getAction() == Action.RIGHT_CLICK_BLOCK) || (BlockListener.plugin.InteractItemsPhysical.contains(event.getClickedBlock().getType()) && event.getAction() == Action.PHYSICAL))) {
            final String name = event.getClickedBlock().getType().name();
            final Location loc = event.getClickedBlock().getLocation();
            final String x = Integer.toString(loc.getBlockX());
            final String y = Integer.toString(loc.getBlockY());
            final String z = Integer.toString(loc.getBlockZ());
            final String world = event.getClickedBlock().getLocation().getWorld().getName();
            if (BlockListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                if (!BlockListener.plugin.checkPermissions(player, "mycommand.block.all.use") && !BlockListener.plugin.checkPermissions(player, "mycommand.block." + name + ".use")) {
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                    if (BlockListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event")) {
                        final boolean cancel = BlockListener.plugin.blockdatabase.getBoolean("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event");
                        if (cancel) {
                            event.setCancelled(true);
                        }
                    }
                    return;
                }
                if (SignAndBlockCooldowns.inOnBlockCooldown.contains(player)) {
                    player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.BLOCK_DELAY, SignAndBlockCooldowns.BLOCK_SEC));
                    if (BlockListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event")) {
                        final boolean cancel = BlockListener.plugin.blockdatabase.getBoolean("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event");
                        if (cancel) {
                            event.setCancelled(true);
                        }
                    }
                    return;
                }
                if (SignAndBlockCooldowns.BLOCK_SEC != 0) {
                    SignAndBlockCooldowns.AddBlockCooldown(player);
                }
                ExecuteByType Type = ExecuteByType.PLAYER;
                if (BlockListener.plugin.blockdatabase.getString("block." + world + ".x" + x + "y" + y + "z" + z + ".launchby").equalsIgnoreCase("console")) {
                    Type = ExecuteByType.CONSOLE;
                }
                List<String> commands = new ArrayList<String>();
                if (event.getAction() == Action.LEFT_CLICK_BLOCK) {
                    commands = BlockListener.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command_left_click");
                }
                else {
                    commands = BlockListener.plugin.blockdatabase.getStringList("block." + world + ".x" + x + "y" + y + "z" + z + ".command");
                }
                EventCommandExecuter.Execute(player, commands, Type, EventCommandExecuter.RunningFromEvent.BLOCKSET);
                if (BlockListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event")) {
                    final boolean cancel2 = BlockListener.plugin.blockdatabase.getBoolean("block." + world + ".x" + x + "y" + y + "z" + z + ".cancel_event");
                    if (cancel2) {
                        event.setCancelled(true);
                    }
                }
            }
        }
    }
    
    @EventHandler
    public void onBlockBreak(final BlockBreakEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final Block block = event.getBlock();
        if (BlockListener.plugin.InteractItemsPhysical.contains(block.getType()) || BlockListener.plugin.InteractItemsRightClick.contains(block.getType()) || BlockListener.plugin.InteractItemsLeftClick.contains(block.getType())) {
            final Location loc = block.getLocation();
            final String x = Integer.toString(loc.getBlockX());
            final String y = Integer.toString(loc.getBlockY());
            final String z = Integer.toString(loc.getBlockZ());
            final String world = block.getLocation().getWorld().getName();
            if (BlockListener.plugin.blockdatabase.isSet("block." + world + ".x" + x + "y" + y + "z" + z)) {
                if (BlockListener.plugin.checkPermissions(player, "mycommand.block.break")) {
                    BlockListener.plugin.blockdatabase.set("block." + world + ".x" + x + "y" + y + "z" + z, (Object)null);
                    try {
                        BlockListener.plugin.blockdatabase.save(BlockListener.plugin.blockFile);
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
