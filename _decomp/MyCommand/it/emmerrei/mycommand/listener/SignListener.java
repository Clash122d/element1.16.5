// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import java.util.List;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.ChatColor;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class SignListener implements Listener
{
    static Main plugin;
    static Logger log;
    static ChatColor Red;
    static ChatColor Gold;
    static ChatColor Green;
    
    static {
        SignListener.log = Logger.getLogger("Minecraft");
        SignListener.Red = ChatColor.RED;
        SignListener.Gold = ChatColor.GOLD;
        SignListener.Green = ChatColor.GREEN;
    }
    
    public SignListener(final Main plugin) {
        SignListener.plugin = plugin;
    }
    
    @EventHandler
    public void onSignChange(final SignChangeEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        if (event.getLine(0).equalsIgnoreCase(Main.SIGN_HEADER) && SignListener.plugin.checkPermissions(player, "mycommand.sign.create")) {
            if (event.getLine(1).isEmpty() && event.getLine(2).isEmpty() && event.getLine(3).isEmpty()) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.SIGN_EMPTY);
                return;
            }
            event.setLine(0, SignListener.Green + Main.SIGN_HEADER);
            for (int i = 1; i < event.getLines().length; ++i) {
                final String s = event.getLine(i);
                event.setLine(i, s);
            }
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.SIGN_CREATED);
        }
    }
    
    @EventHandler
    public void onBlockBreak(final BlockBreakEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final Block block = event.getBlock();
        final BlockState stateBlock = block.getState();
        if (block.getState() instanceof Sign) {
            final Sign sign = (Sign)stateBlock;
            if (sign.getLine(0).equalsIgnoreCase(SignListener.Green + Main.SIGN_HEADER)) {
                if (SignListener.plugin.checkPermissions(player, "mycommand.sign.break")) {
                    player.sendMessage(SignListener.Gold + Language.CHAT_PREFIX + SignListener.Red + Language.SIGN_REMOVED);
                    return;
                }
                player.sendMessage(SignListener.Gold + Language.CHAT_PREFIX + SignListener.Red + Language.NO_PERMISSIONS);
                event.setCancelled(true);
            }
        }
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            final Player player = event.getPlayer();
            final Block targetBlock = event.getClickedBlock();
            final BlockState stateBlock = targetBlock.getState();
            if (targetBlock.getState() instanceof Sign) {
                final Sign sign = (Sign)stateBlock;
                if (sign.getLine(0).equalsIgnoreCase(SignListener.Green + Main.SIGN_HEADER)) {
                    if (!SignListener.plugin.checkPermissions(player, "mycommand.sign.use")) {
                        player.sendMessage(SignListener.Gold + Language.CHAT_PREFIX + SignListener.Red + Language.NO_PERMISSIONS);
                        event.setCancelled(true);
                        return;
                    }
                    if (SignAndBlockCooldowns.inOnSignCooldown.contains(player)) {
                        player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.BLOCK_DELAY, SignAndBlockCooldowns.SIGN_SEC));
                        return;
                    }
                    if (SignAndBlockCooldowns.SIGN_SEC != 0) {
                        SignAndBlockCooldowns.AddSignsCooldown(player);
                    }
                    sign.getLine(1).isEmpty();
                    for (int i = 1; i < sign.getLines().length; ++i) {
                        if (!sign.getLine(i).isEmpty()) {
                            final String s = sign.getLine(i);
                            if (s.startsWith("/")) {
                                player.chat(s);
                            }
                            else {
                                final List<String> Commands = SignListener.plugin.SignsDBConfig.getStringList(String.valueOf(s) + ".commands");
                                EventCommandExecuter.Execute(player, Commands, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.BLOCKSET);
                            }
                        }
                    }
                }
            }
        }
    }
}
