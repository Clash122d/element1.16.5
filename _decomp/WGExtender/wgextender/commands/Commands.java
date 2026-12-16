// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.commands;

import com.sk89q.worldguard.protection.flags.EnumFlag;
import com.sk89q.worldguard.protection.flags.BooleanFlag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import wgextender.utils.Transform;
import wgextender.utils.StringUtils;
import java.util.Collections;
import com.sk89q.worldguard.domains.DefaultDomain;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import com.sk89q.worldguard.protection.flags.Flag;
import org.bukkit.World;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.bukkit.BukkitCommandSender;
import com.sk89q.worldedit.extension.platform.Actor;
import wgextender.features.claimcommand.AutoFlags;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import java.util.Arrays;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.WorldGuard;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.regions.Region;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import wgextender.utils.WGRegionUtils;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import wgextender.utils.WEUtils;
import java.util.List;
import org.bukkit.entity.Player;
import wgextender.Config;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public class Commands implements CommandExecutor, TabCompleter
{
    protected final Config config;
    
    public Commands(final Config config) {
        this.config = config;
    }
    
    protected static List<String> getRegionsInPlayerSelection(final Player player) throws IncompleteRegionException {
        final Region psel = WEUtils.getSelection(player);
        final ProtectedRegion fakerg = (ProtectedRegion)new ProtectedCuboidRegion("wgexfakerg", psel.getMaximumPoint(), psel.getMinimumPoint());
        final ApplicableRegionSet ars = WGRegionUtils.getRegionManager(player.getWorld()).getApplicableRegions(fakerg);
        return StreamSupport.stream((Spliterator<Object>)ars.spliterator(), false).map((Function<? super Object, ?>)ProtectedRegion::getId).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public boolean onCommand(final CommandSender sender, final Command arg1, final String label, final String[] args) {
        if (!sender.hasPermission("wgextender.admin")) {
            sender.sendMessage(String.valueOf(ChatColor.RED) + "\u041d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u043f\u0440\u0430\u0432");
            return true;
        }
        if (args.length >= 1) {
            final String lowerCase = args[0].toLowerCase();
            switch (lowerCase) {
                case "help": {
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "wgex reload - \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0437\u0438\u0442\u044c \u043a\u043e\u043d\u0444\u0438\u0433");
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "wgex search - \u0438\u0449\u0435\u0442 \u0440\u0435\u0433\u0438\u043e\u043d\u044b \u0432 \u0432\u044b\u0434\u0435\u043b\u0435\u043d\u043d\u043e\u0439 \u043e\u0431\u043b\u0430\u0441\u0442\u0438");
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "wgex setflag {world} {flag} {value}  - \u0443\u0441\u0442\u0430\u043d\u0430\u0432\u043b\u0438\u0432\u0430\u0435\u0442 \u0444\u043b\u0430\u0433 {flag} \u0441\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435\u043c {value} \u043d\u0430 \u0432\u0441\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u044b \u0432 \u043c\u0438\u0440\u0435 {world}");
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "wgex removeowner {name} - \u0443\u0434\u0430\u043b\u044f\u0435\u0442 \u0438\u0433\u0440\u043e\u043a\u0430 \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u043e\u0432 \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u0435\u0432 \u0432\u0441\u0435\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432");
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "wgex removemember {name} - \u0443\u0434\u0430\u043b\u044f\u0435\u0442 \u0438\u0433\u0440\u043e\u043a\u0430 \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u043e\u0432 \u0447\u043b\u0435\u043d\u043e\u0432 \u0432\u0441\u0435\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432");
                    return true;
                }
                case "reload": {
                    this.config.loadConfig();
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u041a\u043e\u043d\u0444\u0438\u0433 \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d");
                    return true;
                }
                case "search": {
                    if (sender instanceof final Player player) {
                        try {
                            final List<String> regions = getRegionsInPlayerSelection(player);
                            if (regions.isEmpty()) {
                                sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0420\u0435\u0433\u0438\u043e\u043d\u043e\u0432 \u043f\u0435\u0440\u0435\u0441\u0435\u043a\u0430\u044e\u0449\u0438\u0445\u0441\u044f \u0441 \u0432\u044b\u0434\u0435\u043b\u0435\u043d\u043d\u043e\u0439 \u0437\u043e\u043d\u043e\u0439 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u043e");
                            }
                            else {
                                sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u041d\u0430\u0439\u0434\u0435\u043d\u044b \u0440\u0435\u0433\u0438\u043e\u043d\u044b \u043f\u0435\u0440\u0435\u0441\u0435\u043a\u0430\u044e\u0449\u0438\u0435\u0441\u044f \u0441 \u0432\u044b\u0434\u0435\u043b\u0435\u043d\u043d\u043e\u0439 \u0437\u043e\u043d\u043e\u0439: " + String.valueOf(regions));
                            }
                        }
                        catch (final IncompleteRegionException e) {
                            sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0421\u043d\u0430\u0447\u0430\u043b\u0430 \u0432\u044b\u0434\u0435\u043b\u0438\u0442\u0435 \u0437\u043e\u043d\u0443 \u043f\u043e\u0438\u0441\u043a\u0430");
                        }
                        return true;
                    }
                    return false;
                }
                case "setflag": {
                    if (args.length < 4) {
                        return false;
                    }
                    final World world = Bukkit.getWorld(args[1]);
                    if (world != null) {
                        final Flag<?> flag = (Flag<?>)Flags.fuzzyMatchFlag(WorldGuard.getInstance().getFlagRegistry(), args[2]);
                        if (flag != null) {
                            try {
                                final String value = String.join(" ", (CharSequence[])Arrays.copyOfRange(args, 3, args.length));
                                for (final ProtectedRegion region : WGRegionUtils.getRegionManager(world).getRegions().values()) {
                                    if (region instanceof GlobalProtectedRegion) {
                                        continue;
                                    }
                                    if (sender instanceof final Player player2) {
                                        AutoFlags.setFlag((Actor)WGRegionUtils.wrapPlayer(player2), world, region, flag, value);
                                    }
                                    else {
                                        AutoFlags.setFlag((Actor)new BukkitCommandSender(WEUtils.getWorldEditPlugin(), sender), world, region, flag, value);
                                    }
                                }
                                sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0424\u043b\u0430\u0433\u0438 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u044b");
                            }
                            catch (final CommandException e2) {
                                sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u041d\u0435\u043f\u0440\u0430\u0432\u0438\u043b\u044c\u043d\u044b\u0439 \u0444\u043e\u0440\u043c\u0430\u0442 \u0444\u043b\u0430\u0433\u0430 " + flag.getName() + ": " + e2.getMessage());
                            }
                        }
                        else {
                            sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0424\u043b\u0430\u0433 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d");
                        }
                    }
                    else {
                        sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u041c\u0438\u0440 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d");
                    }
                    return true;
                }
                case "removeowner": {
                    if (args.length != 2) {
                        return false;
                    }
                    final OfflinePlayer oplayer = Bukkit.getOfflinePlayer(args[1]);
                    final String name = oplayer.getName();
                    final UUID uuid = oplayer.getUniqueId();
                    for (final RegionManager manager : WGRegionUtils.getRegionContainer().getLoaded()) {
                        for (final ProtectedRegion region2 : manager.getRegions().values()) {
                            final DefaultDomain owners = region2.getOwners();
                            owners.removePlayer(uuid);
                            owners.removePlayer(name.toLowerCase());
                            region2.setOwners(owners);
                        }
                    }
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0418\u0433\u0440\u043e\u043a \u0443\u0434\u0430\u043b\u0451\u043d \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u043e\u0432 \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u0435\u0432 \u0432\u0441\u0435\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432");
                    return true;
                }
                case "removemember": {
                    if (args.length != 2) {
                        return false;
                    }
                    final OfflinePlayer oplayer = Bukkit.getOfflinePlayer(args[1]);
                    final String name = oplayer.getName();
                    final UUID uuid = oplayer.getUniqueId();
                    for (final RegionManager manager : WGRegionUtils.getRegionContainer().getLoaded()) {
                        for (final ProtectedRegion region2 : manager.getRegions().values()) {
                            final DefaultDomain owners = region2.getMembers();
                            owners.removePlayer(uuid);
                            owners.removePlayer(name.toLowerCase());
                            region2.setMembers(owners);
                        }
                    }
                    sender.sendMessage(String.valueOf(ChatColor.BLUE) + "\u0418\u0433\u0440\u043e\u043a \u0443\u0434\u0430\u043b\u0451\u043d \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u043e\u0432 \u0447\u043b\u0435\u043d\u043e\u0432 \u0432\u0441\u0435\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432");
                    return true;
                }
            }
        }
        return false;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (!sender.hasPermission("wgextender.admin")) {
            return Collections.emptyList();
        }
        if (args.length == 1) {
            return StringUtils.filterStartsWith(args[0], (sender instanceof Player) ? new String[] { "help", "reload", "search", "setflag", "removeowner", "removemember" } : new String[] { "help", "reload", "setflag", "removeowner", "removemember" });
        }
        if (args.length >= 2) {
            final String lowerCase = args[0].toLowerCase();
            switch (lowerCase) {
                case "help":
                case "reload":
                case "search": {
                    return Collections.emptyList();
                }
                case "setflag": {
                    switch (args.length) {
                        case 2: {
                            return StringUtils.filterStartsWith(args[1], Transform.toList(Bukkit.getWorlds(), World::getName));
                        }
                        case 3: {
                            return StringUtils.filterStartsWith(args[2], Transform.toList((Iterable<Object>)WorldGuard.getInstance().getFlagRegistry(), Flag::getName));
                        }
                        case 4: {
                            final Flag<?> flag = (Flag<?>)Flags.fuzzyMatchFlag(WorldGuard.getInstance().getFlagRegistry(), args[2]);
                            if (flag instanceof StateFlag) {
                                return StringUtils.filterStartsWith(args[3], Transform.toList(StateFlag.State.values(), Enum::toString));
                            }
                            if (flag instanceof BooleanFlag) {
                                return StringUtils.filterStartsWith(args[3], new String[] { "true", "false" });
                            }
                            if (flag instanceof final EnumFlag enumFlag) {
                                try {
                                    return StringUtils.filterStartsWith(args[3], Transform.toList(enumFlag.getEnumClass().getEnumConstants(), Enum::toString));
                                }
                                catch (final Exception ex) {}
                                break;
                            }
                            break;
                        }
                    }
                    return Collections.emptyList();
                }
            }
        }
        return Collections.emptyList();
    }
}
