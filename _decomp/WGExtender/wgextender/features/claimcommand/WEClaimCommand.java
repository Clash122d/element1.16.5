// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.claimcommand;

import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.regions.CuboidRegion;
import wgextender.utils.WEUtils;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.bukkit.BukkitWorldConfiguration;
import org.bukkit.ChatColor;
import com.sk89q.worldguard.protection.util.DomainInputResolver;
import com.sk89q.worldguard.commands.task.RegionAdder;
import com.sk89q.minecraft.util.commands.CommandPermissionsException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import wgextender.utils.WGRegionUtils;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.minecraft.util.commands.CommandException;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public class WEClaimCommand
{
    protected static void claim(final String id, final CommandSender sender) throws CommandException {
        if (!(sender instanceof Player)) {
            throw new CommandException("\u042d\u0442\u0430 \u043a\u043e\u043c\u0430\u043d\u0434\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u0438\u0433\u0440\u043e\u043a\u043e\u0432");
        }
        if (id.equalsIgnoreCase("__global__")) {
            throw new CommandException("\u041d\u0435\u043b\u044c\u0437\u044f \u0437\u0430\u043f\u0440\u0438\u0432\u0430\u0442\u0438\u0442\u044c __global__.");
        }
        if (!ProtectedRegion.isValidId(id)) {
            throw new CommandException("\u0418\u043c\u044f \u0440\u0435\u0433\u0438\u043e\u043d\u0430 '" + id + "' \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u0442 \u0437\u0430\u043f\u0440\u0435\u0449\u0451\u043d\u043d\u044b\u0435 \u0441\u0438\u043c\u0432\u043e\u043b\u044b.");
        }
        final Player player = (Player)sender;
        final BukkitWorldConfiguration wcfg = WGRegionUtils.getWorldConfig(player);
        if (wcfg.maxClaimVolume >= Integer.MAX_VALUE) {
            throw new CommandException("The maximum claim volume get in the configuration is higher than is supported. Currently, it must be 2147483647 or smaller. Please contact a server administrator.");
        }
        final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(player);
        final RegionPermissionModel permModel = new RegionPermissionModel((Actor)localPlayer);
        if (!permModel.mayClaim()) {
            throw new CommandPermissionsException();
        }
        final RegionManager manager = WGRegionUtils.getRegionManager(player.getWorld());
        if (manager.hasRegion(id)) {
            throw new CommandException("\u0420\u0435\u0433\u0438\u043e\u043d \u0441 \u0442\u0430\u043a\u0438\u043c \u0438\u043c\u0435\u043d\u0435\u043c \u0443\u0436\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442, \u0432\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u0434\u0440\u0443\u0433\u043e\u0435.");
        }
        final ProtectedRegion region = createProtectedRegionFromSelection(player, id);
        if (!permModel.mayClaimRegionsUnbounded()) {
            final int maxRegionCount = wcfg.getMaxRegionCount(localPlayer);
            if (maxRegionCount >= 0 && manager.getRegionCountOfPlayer(localPlayer) >= maxRegionCount) {
                throw new CommandException("\u0423 \u0432\u0430\u0441 \u0441\u043b\u0438\u0448\u043a\u043e\u043c \u043c\u043d\u043e\u0433\u043e \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432, \u0443\u0434\u0430\u043b\u0438\u0442\u0435 \u043e\u0434\u0438\u043d \u0438\u0437 \u043d\u0438\u0445 \u043f\u0435\u0440\u0435\u0434 \u0442\u0435\u043c \u043a\u0430\u043a \u0437\u0430\u043f\u0440\u0438\u0432\u0430\u0442\u0438\u0442\u044c \u043d\u043e\u0432\u044b\u0439.");
            }
            if (region.volume() > wcfg.maxClaimVolume) {
                throw new CommandException("\u0420\u0430\u0437\u043c\u0435\u0440 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0441\u043b\u0438\u0448\u043a\u043e\u043c \u0431\u043e\u043b\u044c\u0448\u043e\u0439. \u041c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u0439 \u0440\u0430\u0437\u043c\u0435\u0440: " + wcfg.maxClaimVolume + ", \u0432\u0430\u0448 \u0440\u0430\u0437\u043c\u0435\u0440: " + region.volume());
            }
        }
        final ApplicableRegionSet regions = manager.getApplicableRegions(region);
        if (regions.size() > 0) {
            if (!regions.isOwnerOfAll(localPlayer)) {
                throw new CommandException("\u042d\u0442\u043e \u0440\u0435\u0433\u0438\u043e\u043d \u043f\u0435\u0440\u0435\u043a\u0440\u044b\u0432\u0430\u0435\u0442 \u0447\u0443\u0436\u043e\u0439 \u0440\u0435\u0433\u0438\u043e\u043d.");
            }
        }
        else if (wcfg.claimOnlyInsideExistingRegions) {
            throw new CommandException("\u0412\u044b \u043c\u043e\u0436\u0435\u0442\u0435 \u043f\u0440\u0438\u0432\u0430\u0442\u0438\u0442\u044c \u0442\u043e\u043b\u044c\u043a\u043e \u0432\u043d\u0443\u0442\u0440\u0438 \u0441\u0432\u043e\u0438\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432.");
        }
        final RegionAdder task = new RegionAdder(manager, region);
        task.setLocatorPolicy(DomainInputResolver.UserLocatorPolicy.UUID_ONLY);
        task.setOwnersInput(new String[] { player.getName() });
        try {
            task.call();
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + "\u0412\u044b \u0437\u0430\u043f\u0440\u0438\u0432\u0430\u0442\u0438\u043b\u0438 \u0440\u0435\u0433\u0438\u043e\u043d " + id);
        }
        catch (final Exception e) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + "\u041f\u0440\u043e\u0438\u0437\u043e\u0448\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u043f\u0440\u0438\u0432\u0430\u0442\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 " + id);
            e.printStackTrace();
        }
    }
    
    private static ProtectedRegion createProtectedRegionFromSelection(final Player player, final String id) throws CommandException {
        try {
            final Region selection = WEUtils.getSelection(player);
            if (selection instanceof CuboidRegion) {
                return (ProtectedRegion)new ProtectedCuboidRegion(id, selection.getMinimumPoint(), selection.getMaximumPoint());
            }
            throw new CommandException("\u0412\u044b \u043c\u043e\u0436\u0435\u0442\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0442\u043e\u043b\u044c\u043a\u043e \u043a\u0443\u0431\u0438\u0447\u0435\u0441\u043a\u043a\u0443\u044e \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u044e.");
        }
        catch (final IncompleteRegionException e) {
            throw new CommandException("\u0421\u043d\u0430\u0447\u0430\u043b\u0430 \u0432\u044b\u0434\u0435\u043b\u0438\u0442\u0435 \u0442\u0435\u0440\u0440\u0438\u0442\u043e\u0440\u0438\u044e. \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 WorldEdit \u0434\u043b\u044f \u0432\u044b\u0434\u0435\u043b\u0435\u043d\u0438\u044f (wiki: http://wiki.sk89q.com/wiki/WorldEdit).");
        }
    }
}
