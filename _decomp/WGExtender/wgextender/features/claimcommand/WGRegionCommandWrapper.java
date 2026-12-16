// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.claimcommand;

import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.extension.platform.Actor;
import wgextender.utils.WGRegionUtils;
import org.bukkit.ChatColor;
import wgextender.utils.WEUtils;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import wgextender.utils.CommandUtils;
import wgextender.Config;
import org.bukkit.command.Command;

public class WGRegionCommandWrapper extends Command
{
    protected final Config config;
    protected final Command originalcommand;
    private final BlockLimits blocklimits;
    
    protected WGRegionCommandWrapper(final Config config, final Command originalcommand) {
        super(originalcommand.getName(), originalcommand.getDescription(), originalcommand.getUsage(), originalcommand.getAliases());
        this.blocklimits = new BlockLimits();
        this.config = config;
        this.originalcommand = originalcommand;
    }
    
    public static void inject(final Config config) throws IllegalAccessException {
        final WGRegionCommandWrapper wrapper = new WGRegionCommandWrapper(config, CommandUtils.getCommands().get("region"));
        CommandUtils.replaceComamnd(wrapper.originalcommand, wrapper);
    }
    
    public static void uninject() throws IllegalAccessException {
        final WGRegionCommandWrapper wrapper = CommandUtils.getCommands().get("region");
        CommandUtils.replaceComamnd(wrapper, wrapper.originalcommand);
    }
    
    public boolean execute(final CommandSender sender, final String label, final String[] args) {
        if (!(sender instanceof Player) || args.length < 2 || !args[0].equalsIgnoreCase("claim")) {
            return this.originalcommand.execute(sender, label, args);
        }
        final Player player = (Player)sender;
        final String regionname = args[1];
        if (this.config.claimExpandSelectionVertical) {
            final boolean result = WEUtils.expandVert((Player)sender);
            if (result) {
                player.sendMessage(String.valueOf(ChatColor.YELLOW) + "\u0420\u0435\u0433\u0438\u043e\u043d \u0430\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0440\u0430\u0441\u0448\u0438\u0440\u0435\u043d \u043f\u043e \u0432\u0435\u0440\u0442\u0438\u043a\u0430\u043b\u0438");
            }
        }
        final BlockLimits.ProcessedClaimInfo info = this.blocklimits.processClaimInfo(this.config, player);
        if (!info.isClaimAllowed()) {
            player.sendMessage(String.valueOf(ChatColor.RED) + "\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0437\u0430\u043f\u0440\u0438\u0432\u0430\u0442\u0438\u0442\u044c \u0442\u0430\u043a\u043e\u0439 \u0431\u043e\u043b\u044c\u0448\u043e\u0439 \u0440\u0435\u0433\u0438\u043e\u043d");
            if (!info.getMaxSize().equals("-1")) {
                player.sendMessage(String.valueOf(ChatColor.RED) + "\u0412\u0430\u0448 \u043b\u0438\u043c\u0438\u0442: " + info.getMaxSize() + ", \u0432\u044b \u043f\u043e\u043f\u044b\u0442\u0430\u043b\u0438\u0441\u044c \u0437\u0430\u043f\u0440\u0438\u0432\u0430\u0442\u0438\u0442\u044c: " + info.getClaimedSize());
            }
            return true;
        }
        final boolean hasRegion = AutoFlags.hasRegion(player.getWorld(), regionname);
        try {
            WEClaimCommand.claim(regionname, sender);
            if (!hasRegion && this.config.claimAutoFlagsEnabled) {
                AutoFlags.setFlagsForRegion((Actor)WGRegionUtils.wrapPlayer(player), player.getWorld(), this.config, regionname);
            }
        }
        catch (final CommandException ex) {
            sender.sendMessage(String.valueOf(ChatColor.RED) + ex.getMessage());
        }
        return true;
    }
}
