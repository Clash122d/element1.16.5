// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.region;

import com.sk89q.worldguard.protection.flags.InvalidFlagFormat;
import com.sk89q.worldguard.protection.flags.FlagContext;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldguard.protection.util.WorldEditRegionConverter;
import com.sk89q.worldedit.util.formatting.component.ErrorFormat;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import java.util.Set;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.google.common.base.Joiner;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.protection.regions.ProtectedCuboidRegion;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector2;
import java.util.List;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.sk89q.worldedit.regions.Polygonal2DRegion;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.regions.Region;
import java.util.Iterator;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldedit.world.World;
import com.sk89q.minecraft.util.commands.CommandContext;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldedit.extension.platform.Actor;

class RegionCommandsBase
{
    protected RegionCommandsBase() {
    }
    
    protected static RegionPermissionModel getPermissionModel(final Actor sender) {
        return new RegionPermissionModel(sender);
    }
    
    protected static World checkWorld(final CommandContext args, final Actor sender, final char flag) throws CommandException {
        return checkWorld(args, sender, flag, true);
    }
    
    protected static World checkWorld(final CommandContext args, final Actor sender, final char flag, final boolean allowWorldEditOverride) throws CommandException {
        if (args.hasFlag(flag)) {
            return WorldGuard.getInstance().getPlatform().getMatcher().matchWorld(sender, args.getFlag(flag));
        }
        if (allowWorldEditOverride) {
            try {
                final World override = WorldEdit.getInstance().getSessionManager().get((SessionOwner)sender).getWorldOverride();
                if (override != null) {
                    if (sender instanceof LocalPlayer && !override.equals((Object)((LocalPlayer)sender).getWorld())) {
                        sender.printDebug((Component)TextComponent.of("Using //world override for region command: " + override.getName()));
                    }
                    return override;
                }
            }
            catch (final NoSuchMethodError noSuchMethodError) {}
        }
        if (sender instanceof LocalPlayer) {
            return ((LocalPlayer)sender).getWorld();
        }
        throw new CommandException("Please specify the world with -" + flag + " world_name.");
    }
    
    protected static String checkRegionId(final String id, final boolean allowGlobal) throws CommandException {
        if (!ProtectedRegion.isValidId(id)) {
            throw new CommandException("The region name of '" + id + "' contains characters that are not allowed.");
        }
        if (!allowGlobal && id.equalsIgnoreCase("__global__")) {
            throw new CommandException("\u041a \u0441\u043e\u0436\u0430\u043b\u0435\u043d\u0438\u044e, \u0437\u0434\u0435\u0441\u044c \u043d\u0435\u043b\u044c\u0437\u044f \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c __global__.");
        }
        return id;
    }
    
    protected static ProtectedRegion checkExistingRegion(final RegionManager regionManager, final String id, final boolean allowGlobal) throws CommandException {
        checkRegionId(id, allowGlobal);
        ProtectedRegion region = regionManager.getRegion(id);
        if (region != null) {
            return region;
        }
        if (id.equalsIgnoreCase("__global__")) {
            region = new GlobalProtectedRegion(id);
            regionManager.addRegion(region);
            return region;
        }
        throw new CommandException("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u043d\u0430\u0439\u0442\u0438 \u0440\u0435\u0433\u0438\u043e\u043d \u0441 \u0438\u043c\u0435\u043d\u0435\u043c '" + id + "'.");
    }
    
    protected static ProtectedRegion checkRegionStandingIn(final RegionManager regionManager, final LocalPlayer player, final String rgCmd) throws CommandException {
        return checkRegionStandingIn(regionManager, player, false, rgCmd);
    }
    
    protected static ProtectedRegion checkRegionStandingIn(final RegionManager regionManager, final LocalPlayer player, final boolean allowGlobal, final String rgCmd) throws CommandException {
        final ApplicableRegionSet set = regionManager.getApplicableRegions(player.getLocation().toVector().toBlockPoint());
        if (set.size() == 0) {
            if (allowGlobal) {
                final ProtectedRegion global = checkExistingRegion(regionManager, "__global__", true);
                player.printDebug("\u0412\u044b \u043d\u0435 \u043d\u0430\u0445\u043e\u0434\u0438\u0442\u0435\u0441\u044c \u0441\u0435\u0439\u0447\u0430\u0441 \u043d\u0438 \u0432 \u043e\u0434\u043d\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u0435.");
                return global;
            }
            throw new CommandException("\u0412\u044b \u043d\u0435 \u043d\u0430\u0445\u043e\u0434\u0438\u0442\u0435\u0441\u044c \u043d\u0438 \u0432 \u043e\u0434\u043d\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u0435. \u0423\u043a\u0430\u0436\u0438\u0442\u0435 ID, \u0435\u0441\u043b\u0438 \u0445\u043e\u0442\u0438\u0442\u0435 \u0432\u044b\u0431\u0440\u0430\u0442\u044c \u043a\u043e\u043d\u043a\u0440\u0435\u0442\u043d\u044b\u0439 \u0440\u0435\u0433\u0438\u043e\u043d.");
        }
        else {
            if (set.size() > 1) {
                boolean first = true;
                final TextComponent.Builder builder = TextComponent.builder("");
                builder.append((Component)TextComponent.of("\u0422\u0435\u043a\u0443\u0449\u0438\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u044b: ", TextColor.GOLD));
                for (final ProtectedRegion region : set) {
                    if (!first) {
                        builder.append((Component)TextComponent.of(", "));
                    }
                    first = false;
                    TextComponent regionComp = TextComponent.of(region.getId(), TextColor.AQUA);
                    if (rgCmd != null && rgCmd.contains("%id%")) {
                        regionComp = (TextComponent)((TextComponent)regionComp.hoverEvent(HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c \u044d\u0442\u043e\u0442 \u0440\u0435\u0433\u0438\u043e\u043d")))).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, rgCmd.replace("%id%", region.getId())));
                    }
                    builder.append((Component)regionComp);
                }
                player.print((Component)builder.build());
                throw new CommandException("\u0412\u0430\u0448\u0435 \u043c\u0435\u0441\u0442\u043e\u043f\u043e\u043b\u043e\u0436\u0435\u043d\u0438\u0435 \u0437\u0430\u0442\u0440\u0430\u0433\u0438\u0432\u0430\u0435\u0442 \u043d\u0435\u0441\u043a\u043e\u043b\u044c\u043a\u043e \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432 (\u0432\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u043f\u043e\u0436\u0430\u043b\u0443\u0439\u0441\u0442\u0430 \u043e\u0434\u0438\u043d).");
            }
            return set.iterator().next();
        }
    }
    
    protected static Region checkSelection(final Actor actor) throws CommandException {
        final LocalSession localSession = WorldEdit.getInstance().getSessionManager().get((SessionOwner)actor);
        try {
            if (localSession == null || localSession.getSelectionWorld() == null) {
                throw new IncompleteRegionException();
            }
            return localSession.getRegionSelector(localSession.getSelectionWorld()).getRegion();
        }
        catch (final IncompleteRegionException e) {
            throw new CommandException("Please select an area first. Use WorldEdit to make a selection! (see: https://worldedit.enginehub.org/en/latest/usage/regions/selections/).");
        }
    }
    
    protected static void checkRegionDoesNotExist(final RegionManager manager, final String id, final boolean mayRedefine) throws CommandException {
        if (manager.hasRegion(id)) {
            throw new CommandException("A region with that name already exists. Please choose another name." + (mayRedefine ? (" To change the shape, use /region redefine " + id + ".") : ""));
        }
    }
    
    protected static RegionManager checkRegionManager(final World world) throws CommandException {
        if (!WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world).useRegions) {
            throw new CommandException("Region support is disabled in the target world. It can be enabled per-world in WorldGuard's configuration files. However, you may need to restart your server afterwards.");
        }
        final RegionManager manager = WorldGuard.getInstance().getPlatform().getRegionContainer().get(world);
        if (manager == null) {
            throw new CommandException("Region data failed to load for this world. Please ask a server administrator to read the logs to identify the reason.");
        }
        return manager;
    }
    
    protected static ProtectedRegion checkRegionFromSelection(final Actor actor, final String id) throws CommandException {
        final Region selection = checkSelection(actor);
        if (selection instanceof Polygonal2DRegion) {
            final Polygonal2DRegion polySel = (Polygonal2DRegion)selection;
            final int minY = polySel.getMinimumPoint().getBlockY();
            final int maxY = polySel.getMaximumPoint().getBlockY();
            return new ProtectedPolygonalRegion(id, polySel.getPoints(), minY, maxY);
        }
        if (selection instanceof CuboidRegion) {
            final BlockVector3 min = selection.getMinimumPoint();
            final BlockVector3 max = selection.getMaximumPoint();
            return new ProtectedCuboidRegion(id, min, max);
        }
        throw new CommandException("\u041a \u0441\u043e\u0436\u0430\u043b\u0435\u043d\u0438\u044e, \u0434\u043b\u044f \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432 WorldGuard \u043c\u043e\u0436\u043d\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0442\u043e\u043b\u044c\u043a\u043e \u043a\u0443\u0431\u043e\u0438\u0434\u044b \u0438 \u043f\u043e\u043b\u0438\u0433\u043e\u043d\u044b(\u043c\u043d\u043e\u0433\u043e\u0443\u0433\u043e\u043b\u044c\u043d\u0438\u043a\u0438).");
    }
    
    protected static void warnAboutSaveFailures(final Actor sender) {
        final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        final Set<RegionManager> failures = container.getSaveFailures();
        if (!failures.isEmpty()) {
            final String failingList = Joiner.on(", ").join((Iterable)failures.stream().map(regionManager -> "'" + regionManager.getName() + "'").collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            sender.print((Component)TextComponent.of("(Warning: The background saving of region data is failing for these worlds: " + failingList + ". Your changes are getting lost. See the server log for more information.)", TextColor.GOLD));
        }
    }
    
    protected static void warnAboutDimensions(final Actor sender, final ProtectedRegion region) {
        if (region instanceof GlobalProtectedRegion) {
            return;
        }
        final int height = region.getMaximumPoint().getBlockY() - region.getMinimumPoint().getBlockY();
        if (height <= 2) {
            sender.printDebug("(Warning: The height of the region was " + (height + 1) + " block(s).)");
        }
    }
    
    protected static void informNewUser(final Actor sender, final RegionManager manager, final ProtectedRegion region) {
        if (manager.size() <= 2) {
            sender.print(((TextComponent)SubtleFormat.wrap(new String[] { "(This region is NOW PROTECTED from modification from others. Don't want that? Use " }).append((Component)TextComponent.of("/rg flag " + region.getId() + " passthrough allow", TextColor.AQUA))).append((Component)TextComponent.of(")", TextColor.GRAY)));
        }
    }
    
    protected static boolean checkSpawnOverlap(final Actor sender, final World world, final ProtectedRegion region) {
        final ProtectedRegion spawn = WorldGuard.getInstance().getPlatform().getSpawnProtection(world);
        if (spawn != null && !spawn.getIntersectingRegions((Collection<ProtectedRegion>)ImmutableList.of((Object)region)).isEmpty()) {
            sender.print(ErrorFormat.wrap(new String[] { "Warning!" }).append((Component)TextComponent.of(" This region overlaps vanilla's spawn protection. WorldGuard cannot override this, and only server operators will be able to interact with this area.", TextColor.WHITE)));
            return true;
        }
        return false;
    }
    
    protected static void setPlayerSelection(final Actor actor, final ProtectedRegion region, final World world) throws CommandException {
        final LocalSession session = WorldEdit.getInstance().getSessionManager().get((SessionOwner)actor);
        final RegionSelector selector = WorldEditRegionConverter.convertToSelector(region);
        if (selector != null) {
            selector.setWorld(world);
            session.setRegionSelector(world, selector);
            selector.explainRegionAdjust(actor, session);
            actor.print("\u0420\u0435\u0433\u0438\u043e\u043d \u0432\u044b\u0434\u0435\u043b\u0435\u043d \u0432 \u0432\u0438\u0434\u0435 " + region.getType().getName());
            return;
        }
        throw new CommandException("Can't select that region! The region type '" + region.getType().getName() + "' can't be selected.");
    }
    
    protected static <V> V setFlag(final ProtectedRegion region, final Flag<V> flag, final Actor sender, final String value) throws InvalidFlagFormat {
        final V val = flag.parseInput(FlagContext.create().setSender(sender).setInput(value).setObject("region", region).build());
        region.setFlag(flag, val);
        return val;
    }
}
