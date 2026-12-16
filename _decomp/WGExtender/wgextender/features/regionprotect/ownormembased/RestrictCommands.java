// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.ownormembased;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import wgextender.utils.WGRegionUtils;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import java.util.Arrays;
import wgextender.utils.CommandUtils;
import java.util.ArrayList;
import java.util.regex.Pattern;
import wgextender.WGExtender;
import org.bukkit.Bukkit;
import wgextender.Config;
import org.bukkit.event.Listener;

public class RestrictCommands implements Listener
{
    protected final Config config;
    protected volatile String[] restrictedCommands;
    
    public RestrictCommands(final Config config) {
        this.config = config;
        this.restrictedCommands = config.restrictedCommandsInRegion.toArray(new String[config.restrictedCommandsInRegion.size()]);
        Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)WGExtender.getInstance(), (Runnable)new Runnable() {
            private final Pattern whitespacesplit = Pattern.compile("\\s+");
            
            @Override
            public void run() {
                if (!config.restrictCommandsInRegionEnabled) {
                    return;
                }
                final ArrayList<String> computedRestrictedCommands = new ArrayList<String>();
                for (final String restrictedCommand : config.restrictedCommandsInRegion) {
                    final String[] split = this.whitespacesplit.split(restrictedCommand);
                    for (final String alias : CommandUtils.getCommandAliases(split[0])) {
                        computedRestrictedCommands.add(RestrictCommands.join(alias, (String[])((split.length > 1) ? ((String[])Arrays.copyOfRange(split, 1, split.length)) : null), " "));
                    }
                }
                RestrictCommands.this.restrictedCommands = computedRestrictedCommands.toArray(new String[computedRestrictedCommands.size()]);
            }
        }, 1L, 100L);
    }
    
    protected static String join(final String firstElement, final String[] args, final String delimiter) {
        if (args == null || args.length == 0) {
            return firstElement;
        }
        final StringBuilder sb = new StringBuilder(50);
        sb.append(firstElement);
        for (int i = 0; i < args.length; ++i) {
            sb.append(delimiter);
            sb.append(args[i]);
        }
        return sb.toString();
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        if (!this.config.restrictCommandsInRegionEnabled) {
            return;
        }
        final Player player = event.getPlayer();
        if (WGRegionUtils.canBypassProtection(player)) {
            return;
        }
        if (WGRegionUtils.isInWGRegion(player.getLocation()) && !WGRegionUtils.canBuild(player, player.getLocation())) {
            String message = event.getMessage();
            message = message.replaceFirst("/", "").toLowerCase();
            for (String rcommand : this.restrictedCommands) {
                if (message.startsWith(rcommand) && (message.length() == rcommand.length() || message.charAt(rcommand.length()) == ' ')) {
                    event.setCancelled(true);
                    player.sendMessage(String.valueOf(ChatColor.RED) + "\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u044d\u0442\u0443 \u043a\u043e\u043c\u0430\u043d\u0434\u0443 \u043d\u0430 \u0447\u0443\u0436\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u0435");
                    return;
                }
            }
        }
    }
}
