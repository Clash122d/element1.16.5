// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.region;

import com.sk89q.worldedit.util.formatting.text.event.HoverEvent;
import java.util.Collections;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.google.common.collect.Sets;
import com.sk89q.worldedit.util.formatting.text.format.TextDecoration;
import java.util.Set;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.managers.migration.UUIDMigration;
import com.sk89q.worldguard.config.ConfigurationManager;
import com.sk89q.worldguard.protection.managers.migration.MigrationException;
import com.sk89q.worldguard.protection.managers.migration.Migration;
import java.util.logging.Handler;
import java.util.logging.Level;
import com.sk89q.worldguard.util.logging.LoggerToChatHandler;
import com.sk89q.worldguard.protection.managers.migration.DriverMigration;
import com.sk89q.worldguard.protection.managers.storage.RegionDriver;
import com.sk89q.worldguard.util.Enums;
import com.sk89q.worldguard.protection.managers.storage.DriverType;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.commands.task.RegionManagerSaver;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import java.util.ArrayList;
import com.sk89q.worldguard.commands.task.RegionManagerLoader;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldguard.protection.managers.RemovalStrategy;
import com.sk89q.worldguard.commands.task.RegionRemover;
import com.sk89q.worldedit.util.formatting.component.LabelFormat;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import com.sk89q.worldedit.util.formatting.component.ErrorFormat;
import com.sk89q.worldguard.protection.flags.RegionGroupFlag;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import com.sk89q.worldedit.util.formatting.component.SubtleFormat;
import com.sk89q.worldguard.util.profile.cache.ProfileCache;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.InvalidFlagFormat;
import com.sk89q.worldguard.protection.flags.FlagContext;
import com.sk89q.worldguard.protection.flags.RegionGroup;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.commands.task.RegionLister;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.config.WorldConfiguration;
import com.sk89q.worldguard.internal.permission.RegionPermissionModel;
import com.sk89q.worldguard.LocalPlayer;
import java.util.function.Consumer;
import com.sk89q.worldguard.protection.util.DomainInputResolver;
import com.sk89q.worldguard.protection.regions.ProtectedPolygonalRegion;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverter;
import com.sk89q.worldedit.util.formatting.text.Component;
import java.util.concurrent.Callable;
import com.sk89q.worldedit.command.util.AsyncCommandBuilder;
import com.sk89q.worldguard.commands.task.RegionAdder;
import com.sk89q.worldguard.protection.regions.GlobalProtectedRegion;
import com.sk89q.minecraft.util.commands.CommandPermissionsException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldguard.WorldGuard;
import java.util.logging.Logger;

public final class RegionCommands extends RegionCommandsBase
{
    private static final Logger log;
    private final WorldGuard worldGuard;
    private static TextComponent passthroughFlagWarning;
    private static TextComponent buildFlagWarning;
    
    public RegionCommands(final WorldGuard worldGuard) {
        Preconditions.checkNotNull((Object)worldGuard);
        this.worldGuard = worldGuard;
    }
    
    @Command(aliases = { "define", "def", "d", "create" }, usage = "[-w <world>] <id> [<owner1> [<owner2> [<owners...>]]]", flags = "ngw:", desc = "Defines a region", min = 1)
    public void define(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        if (!RegionCommandsBase.getPermissionModel(sender).mayDefine()) {
            throw new CommandPermissionsException();
        }
        final String id = RegionCommandsBase.checkRegionId(args.getString(0), false);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        RegionCommandsBase.checkRegionDoesNotExist(manager, id, true);
        ProtectedRegion region;
        if (args.hasFlag('g')) {
            region = new GlobalProtectedRegion(id);
        }
        else {
            region = RegionCommandsBase.checkRegionFromSelection(sender, id);
        }
        final RegionAdder task = new RegionAdder(manager, region);
        task.addOwnersFromCommand(args, 2);
        final String description = String.format("Adding region '%s'", region.getId());
        AsyncCommandBuilder.wrap((Callable)task, sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).onSuccess((Component)null, t -> {
            sender.print(String.format("A new region has been made named '%s'.", region.getId()));
            RegionCommandsBase.warnAboutDimensions(sender, region);
            RegionCommandsBase.informNewUser(sender, manager, region);
            RegionCommandsBase.checkSpawnOverlap(sender, world, region);
        }).onFailure(String.format("Failed to add the region '%s'", region.getId()), (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
    
    @Command(aliases = { "redefine", "update", "move" }, usage = "[-w <world>] <id>", desc = "Re-defines the shape of a region", flags = "gw:", min = 1, max = 1)
    public void redefine(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final String id = RegionCommandsBase.checkRegionId(args.getString(0), false);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion existing = RegionCommandsBase.checkExistingRegion(manager, id, false);
        if (!RegionCommandsBase.getPermissionModel(sender).mayRedefine(existing)) {
            throw new CommandPermissionsException();
        }
        ProtectedRegion region;
        if (args.hasFlag('g')) {
            region = new GlobalProtectedRegion(id);
        }
        else {
            region = RegionCommandsBase.checkRegionFromSelection(sender, id);
        }
        region.copyFrom(existing);
        final RegionAdder task = new RegionAdder(manager, region);
        final String description = String.format("Updating region '%s'", region.getId());
        AsyncCommandBuilder.wrap((Callable)task, sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).sendMessageAfterDelay("(Please wait... " + description + ")").onSuccess((Component)null, t -> {
            sender.print(String.format("\u0412 \u0440\u0435\u0433\u0438\u043e\u043d '%s' \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d\u0430 \u043d\u043e\u0432\u0430\u044f \u043e\u0431\u043b\u0430\u0441\u0442\u044c.", region.getId()));
            RegionCommandsBase.warnAboutDimensions(sender, region);
            RegionCommandsBase.informNewUser(sender, manager, region);
            RegionCommandsBase.checkSpawnOverlap(sender, world, region);
        }).onFailure(String.format("Failed to update the region '%s'", region.getId()), (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
    
    @Command(aliases = { "claim" }, usage = "<id>", desc = "Claim a region", min = 1, max = 1)
    public void claim(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final LocalPlayer player = this.worldGuard.checkPlayer(sender);
        final RegionPermissionModel permModel = RegionCommandsBase.getPermissionModel((Actor)player);
        if (!permModel.mayClaim()) {
            throw new CommandPermissionsException();
        }
        final String id = RegionCommandsBase.checkRegionId(args.getString(0), false);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(player.getWorld());
        RegionCommandsBase.checkRegionDoesNotExist(manager, id, false);
        final ProtectedRegion region = RegionCommandsBase.checkRegionFromSelection((Actor)player, id);
        final WorldConfiguration wcfg = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(player.getWorld());
        if (!permModel.mayClaimRegionsUnbounded()) {
            final int maxRegionCount = wcfg.getMaxRegionCount(player);
            if (maxRegionCount >= 0 && manager.getRegionCountOfPlayer(player) >= maxRegionCount) {
                throw new CommandException("You own too many regions, delete one first to claim a new one.");
            }
        }
        final ProtectedRegion existing = manager.getRegion(id);
        if (existing != null && !existing.getOwners().contains(player)) {
            throw new CommandException("This region already exists and you don't own it.");
        }
        final ApplicableRegionSet regions = manager.getApplicableRegions(region);
        if (regions.size() > 0) {
            if (!regions.isOwnerOfAll(player)) {
                throw new CommandException("This region overlaps with someone else's region.");
            }
        }
        else if (wcfg.claimOnlyInsideExistingRegions) {
            throw new CommandException("You may only claim regions inside existing regions that you or your group own.");
        }
        if (wcfg.maxClaimVolume >= Integer.MAX_VALUE) {
            throw new CommandException("The maximum claim volume get in the configuration is higher than is supported. Currently, it must be 2147483647 or smaller. Please contact a server administrator.");
        }
        if (!permModel.mayClaimRegionsUnbounded()) {
            if (region instanceof ProtectedPolygonalRegion) {
                throw new CommandException("Polygons are currently not supported for /rg claim.");
            }
            if (region.volume() > wcfg.maxClaimVolume) {
                player.printError("This region is too large to claim.");
                player.printError("Max. volume: " + wcfg.maxClaimVolume + ", your volume: " + region.volume());
                return;
            }
        }
        final RegionAdder task = new RegionAdder(manager, region);
        task.setLocatorPolicy(DomainInputResolver.UserLocatorPolicy.UUID_ONLY);
        task.setOwnersInput(new String[] { player.getName() });
        final String description = String.format("Claiming region '%s'", id);
        AsyncCommandBuilder.wrap((Callable)task, sender).registerWithSupervisor(WorldGuard.getInstance().getSupervisor(), description).sendMessageAfterDelay("(Please wait... " + description + ")").onSuccess((Component)TextComponent.of(String.format("A new region has been claimed named '%s'.", id)), (Consumer)null).onFailure("Failed to claim region", (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
    }
    
    @Command(aliases = { "select", "sel", "s" }, usage = "[-w <world>] [id]", desc = "Load a region as a WorldEdit selection", min = 0, max = 1, flags = "w:")
    public void select(final CommandContext args, final Actor sender) throws CommandException {
        World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        ProtectedRegion existing;
        if (args.argsLength() == 0) {
            final LocalPlayer player = this.worldGuard.checkPlayer(sender);
            if (!player.getWorld().equals((Object)world)) {
                throw new CommandException("Please specify a region name.");
            }
            world = player.getWorld();
            existing = RegionCommandsBase.checkRegionStandingIn(manager, player, "/rg select -w \"" + world.getName() + "\" %id%");
        }
        else {
            existing = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), false);
        }
        if (!RegionCommandsBase.getPermissionModel(sender).maySelect(existing)) {
            throw new CommandPermissionsException();
        }
        RegionCommandsBase.setPlayerSelection(sender, existing, world);
    }
    
    @Command(aliases = { "info", "i" }, usage = "[id]", flags = "usw:", desc = "Get information about a region", min = 0, max = 1)
    public void info(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionPermissionModel permModel = RegionCommandsBase.getPermissionModel(sender);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        ProtectedRegion existing;
        if (args.argsLength() == 0) {
            if (!(sender instanceof LocalPlayer)) {
                throw new CommandException("Please specify the region with /region info -w world_name region_name.");
            }
            existing = RegionCommandsBase.checkRegionStandingIn(manager, (LocalPlayer)sender, true, "/rg info -w \"" + world.getName() + "\" %id%" + (args.hasFlag('u') ? " -u" : "") + (args.hasFlag('s') ? " -s" : ""));
        }
        else {
            existing = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), true);
        }
        if (!permModel.mayLookup(existing)) {
            throw new CommandPermissionsException();
        }
        if (args.hasFlag('s')) {
            if (!permModel.maySelect(existing)) {
                throw new CommandPermissionsException();
            }
            RegionCommandsBase.setPlayerSelection((Actor)this.worldGuard.checkPlayer(sender), existing, world);
        }
        final RegionPrintoutBuilder printout = new RegionPrintoutBuilder(world.getName(), existing, args.hasFlag('u') ? null : WorldGuard.getInstance().getProfileCache(), sender);
        AsyncCommandBuilder.wrap((Callable)printout, sender).registerWithSupervisor(WorldGuard.getInstance().getSupervisor(), "Fetching region info").sendMessageAfterDelay("(Please wait... fetching region information...)").onSuccess((Component)null, component -> {
            sender.print((Component)component);
            RegionCommandsBase.checkSpawnOverlap(sender, world, existing);
        }).onFailure("Failed to fetch region information", (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
    }
    
    @Command(aliases = { "list" }, usage = "[page]", desc = "Get a list of regions", flags = "np:w:", max = 1)
    public void list(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        int page = args.getInteger(0, 1);
        if (page < 1) {
            page = 1;
        }
        String ownedBy;
        if (args.hasFlag('p')) {
            ownedBy = args.getFlag('p');
        }
        else {
            ownedBy = null;
        }
        if (!RegionCommandsBase.getPermissionModel(sender).mayList(ownedBy)) {
            ownedBy = sender.getName();
            if (!RegionCommandsBase.getPermissionModel(sender).mayList(ownedBy)) {
                throw new CommandPermissionsException();
            }
        }
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final RegionLister task = new RegionLister(manager, sender, world.getName());
        task.setPage(page);
        if (ownedBy != null) {
            task.filterOwnedByName(ownedBy, args.hasFlag('n'));
        }
        AsyncCommandBuilder.wrap((Callable)task, sender).registerWithSupervisor(WorldGuard.getInstance().getSupervisor(), "Getting region list").sendMessageAfterDelay("(Please wait... fetching region list...)").onFailure("Failed to fetch region list", (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
    }
    
    @Command(aliases = { "flag", "f" }, usage = "<id> <flag> [-w world] [-g group] [value]", flags = "g:w:eh:", desc = "Set flags", min = 2)
    public void flag(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final String flagName = args.getString(1);
        String value = (args.argsLength() >= 3) ? args.getJoinedStrings(2) : null;
        RegionGroup groupValue = null;
        final FlagRegistry flagRegistry = WorldGuard.getInstance().getFlagRegistry();
        final RegionPermissionModel permModel = RegionCommandsBase.getPermissionModel(sender);
        if (args.hasFlag('e')) {
            if (value != null) {
                throw new CommandException("You cannot use -e(mpty) with a flag value.");
            }
            value = "";
        }
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion existing = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), true);
        if (!permModel.maySetFlag(existing)) {
            throw new CommandPermissionsException();
        }
        final String regionId = existing.getId();
        final Flag<?> foundFlag = Flags.fuzzyMatchFlag(flagRegistry, flagName);
        if (foundFlag == null) {
            AsyncCommandBuilder.wrap((Callable)new FlagListBuilder(flagRegistry, permModel, existing, world, regionId, sender, flagName), sender).registerWithSupervisor(WorldGuard.getInstance().getSupervisor(), "Flag list for invalid flag command.").onSuccess((Component)null, (Consumer)sender::print).onFailure((Component)null, (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
            return;
        }
        if (value != null) {
            if (foundFlag == Flags.BUILD || foundFlag == Flags.BLOCK_BREAK || foundFlag == Flags.BLOCK_PLACE) {
                sender.print((Component)RegionCommands.buildFlagWarning);
                if (!sender.isPlayer()) {
                    sender.printRaw("https://worldguard.enginehub.org/en/latest/regions/flags/#protection-related");
                }
            }
            else if (foundFlag == Flags.PASSTHROUGH) {
                sender.print((Component)RegionCommands.passthroughFlagWarning);
                if (!sender.isPlayer()) {
                    sender.printRaw("https://worldguard.enginehub.org/en/latest/regions/flags/#overrides");
                }
            }
        }
        if (!permModel.maySetFlag(existing, foundFlag, value)) {
            throw new CommandPermissionsException();
        }
        if (args.hasFlag('g')) {
            final String group = args.getFlag('g');
            final RegionGroupFlag groupFlag = foundFlag.getRegionGroupFlag();
            if (groupFlag == null) {
                throw new CommandException("Region flag '" + foundFlag.getName() + "' does not have a group flag!");
            }
            try {
                groupValue = groupFlag.parseInput(FlagContext.create().setSender(sender).setInput(group).setObject("region", existing).build());
            }
            catch (final InvalidFlagFormat e) {
                throw new CommandException(e.getMessage());
            }
        }
        if (value != null) {
            try {
                value = RegionCommandsBase.setFlag(existing, foundFlag, sender, value).toString();
            }
            catch (final InvalidFlagFormat e2) {
                throw new CommandException(e2.getMessage());
            }
            if (!args.hasFlag('h')) {
                sender.print("Region flag " + foundFlag.getName() + " set on '" + regionId + "' to '" + value + "'.");
            }
        }
        else if (!args.hasFlag('g')) {
            existing.setFlag(foundFlag, (Object)null);
            final RegionGroupFlag groupFlag2 = foundFlag.getRegionGroupFlag();
            if (groupFlag2 != null) {
                existing.setFlag(groupFlag2, (Object)null);
            }
            if (!args.hasFlag('h')) {
                sender.print("Region flag " + foundFlag.getName() + " removed from '" + regionId + "'. (Any -g(roups) were also removed.)");
            }
        }
        if (groupValue != null) {
            final RegionGroupFlag groupFlag2 = foundFlag.getRegionGroupFlag();
            if (groupValue == groupFlag2.getDefault()) {
                existing.setFlag(groupFlag2, (Object)null);
                sender.print("Region group flag for '" + foundFlag.getName() + "' reset to default.");
            }
            else {
                existing.setFlag(groupFlag2, groupValue);
                sender.print("Region group flag for '" + foundFlag.getName() + "' set.");
            }
        }
        if (args.hasFlag('h')) {
            final int page = args.getFlagInteger('h');
            sendFlagHelper(sender, world, existing, permModel, page);
        }
        else {
            final RegionPrintoutBuilder printout = new RegionPrintoutBuilder(world.getName(), existing, null, sender);
            printout.append(SubtleFormat.wrap(new String[] { "(Current flags: " }));
            printout.appendFlagsList(false);
            printout.append(SubtleFormat.wrap(new String[] { ")" }));
            printout.send(sender);
            RegionCommandsBase.checkSpawnOverlap(sender, world, existing);
        }
    }
    
    @Command(aliases = { "flags" }, usage = "[-p <page>] [id]", flags = "p:w:", desc = "View region flags", min = 0, max = 2)
    public void flagHelper(final CommandContext args, final Actor sender) throws CommandException {
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        ProtectedRegion region;
        if (args.argsLength() == 0) {
            if (!(sender instanceof LocalPlayer)) {
                throw new CommandException("Please specify the region with /region flags -w world_name region_name.");
            }
            region = RegionCommandsBase.checkRegionStandingIn(manager, (LocalPlayer)sender, true, "/rg flags -w \"" + world.getName() + "\" %id%");
        }
        else {
            region = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), true);
        }
        final RegionPermissionModel perms = RegionCommandsBase.getPermissionModel(sender);
        if (!perms.mayLookup(region)) {
            throw new CommandPermissionsException();
        }
        final int page = args.hasFlag('p') ? args.getFlagInteger('p') : 1;
        sendFlagHelper(sender, world, region, perms, page);
    }
    
    private static void sendFlagHelper(final Actor sender, final World world, final ProtectedRegion region, final RegionPermissionModel perms, final int page) {
        final FlagHelperBox flagHelperBox = new FlagHelperBox(world, region, perms);
        flagHelperBox.setComponentsPerPage(18);
        if (!sender.isPlayer()) {
            flagHelperBox.tryMonoSpacing();
        }
        AsyncCommandBuilder.wrap(() -> {
            if (RegionCommandsBase.checkSpawnOverlap(sender, world, region)) {
                flagHelperBox.setComponentsPerPage(15);
            }
            return flagHelperBox.create(page);
        }, sender).onSuccess((Component)null, (Consumer)sender::print).onFailure("Failed to get region flags", (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
    }
    
    @Command(aliases = { "setpriority", "priority", "pri" }, usage = "<id> <priority>", flags = "w:", desc = "Set the priority of a region", min = 2, max = 2)
    public void setPriority(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final int priority = args.getInteger(1);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion existing = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), false);
        if (!RegionCommandsBase.getPermissionModel(sender).maySetPriority(existing)) {
            throw new CommandPermissionsException();
        }
        existing.setPriority(priority);
        sender.print("\u041f\u0440\u0438\u043e\u0440\u0438\u0442\u0435\u0442 '" + existing.getId() + "' \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d \u043d\u0430 " + priority + " (\u0431\u043e\u043b\u0435\u0435 \u0432\u044b\u0441\u043e\u043a\u0438\u0435 \u0447\u0438\u0441\u043b\u0430 \u0438\u043c\u0435\u044e\u0442 \u043f\u0440\u0435\u0438\u043c\u0443\u0449\u0435\u0441\u0442\u0432\u043e).");
        RegionCommandsBase.checkSpawnOverlap(sender, world, existing);
    }
    
    @Command(aliases = { "setparent", "parent", "par" }, usage = "<id> [parent-id]", flags = "w:", desc = "Set the parent of a region", min = 1, max = 2)
    public void setParent(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion child = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), false);
        ProtectedRegion parent;
        if (args.argsLength() == 2) {
            parent = RegionCommandsBase.checkExistingRegion(manager, args.getString(1), false);
        }
        else {
            parent = null;
        }
        if (!RegionCommandsBase.getPermissionModel(sender).maySetParent(child, parent)) {
            throw new CommandPermissionsException();
        }
        try {
            child.setParent(parent);
        }
        catch (final ProtectedRegion.CircularInheritanceException e) {
            final RegionPrintoutBuilder printout = new RegionPrintoutBuilder(world.getName(), parent, null, sender);
            assert parent != null;
            printout.append(ErrorFormat.wrap(new String[] { "\u0423\u0445 \u0442\u044b! \u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 '", parent.getId(), "' to be the parent of '", child.getId(), "' would cause circular inheritance." })).newline();
            printout.append(SubtleFormat.wrap(new String[] { "(Current inheritance on '", parent.getId(), "':" })).newline();
            printout.appendParentTree(true);
            printout.append(SubtleFormat.wrap(new String[] { ")" }));
            printout.send(sender);
            return;
        }
        final RegionPrintoutBuilder printout2 = new RegionPrintoutBuilder(world.getName(), child, null, sender);
        printout2.append(TextComponent.of("\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u0430 \u043d\u0430\u0441\u043b\u0435\u0434\u0441\u0442\u0432\u0435\u043d\u043d\u043e\u0441\u0442\u044c \u0434\u043b\u044f \u0440\u0435\u0433\u0438\u043e\u043d\u0430 '" + child.getId() + "'.", TextColor.LIGHT_PURPLE));
        if (parent != null) {
            printout2.newline();
            printout2.append(SubtleFormat.wrap(new String[] { "(Current inheritance:" })).newline();
            printout2.appendParentTree(true);
            printout2.append(SubtleFormat.wrap(new String[] { ")" }));
        }
        else {
            printout2.append(LabelFormat.wrap(new String[] { " \u0420\u0435\u0433\u0438\u043e\u043d \u0441\u0435\u0439\u0447\u0430\u0441 \u043f\u0443\u0441\u0442." }));
        }
        printout2.send(sender);
    }
    
    @Command(aliases = { "remove", "delete", "del", "rem" }, usage = "<id>", flags = "fuw:", desc = "Remove a region", min = 1, max = 1)
    public void remove(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final boolean removeChildren = args.hasFlag('f');
        final boolean unsetParent = args.hasFlag('u');
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion existing = RegionCommandsBase.checkExistingRegion(manager, args.getString(0), true);
        if (!RegionCommandsBase.getPermissionModel(sender).mayDelete(existing)) {
            throw new CommandPermissionsException();
        }
        final RegionRemover task = new RegionRemover(manager, existing);
        if (removeChildren && unsetParent) {
            throw new CommandException("You cannot use both -u (unset parent) and -f (remove children) together.");
        }
        if (removeChildren) {
            task.setRemovalStrategy(RemovalStrategy.REMOVE_CHILDREN);
        }
        else if (unsetParent) {
            task.setRemovalStrategy(RemovalStrategy.UNSET_PARENT_IN_CHILDREN);
        }
        final String description = String.format("Removing region '%s' in '%s'", existing.getId(), world.getName());
        AsyncCommandBuilder.wrap((Callable)task, sender).registerWithSupervisor(WorldGuard.getInstance().getSupervisor(), description).sendMessageAfterDelay("Please wait... removing region.").onSuccess((Component)null, removed -> sender.print((Component)TextComponent.of("\u0420\u0435\u0433\u0438\u043e\u043d \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0443\u0434\u0430\u043b\u0435\u043d " + (String)removed.stream().map(ProtectedRegion::getId).collect(Collectors.joining(", ")) + ".", TextColor.LIGHT_PURPLE))).onFailure("Failed to remove region", (ExceptionConverter)WorldGuard.getInstance().getExceptionConverter()).buildAndExec(WorldGuard.getInstance().getExecutorService());
    }
    
    @Command(aliases = { "load", "reload" }, usage = "[world]", desc = "Reload regions from file", flags = "w:")
    public void load(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        World world = null;
        try {
            world = RegionCommandsBase.checkWorld(args, sender, 'w');
        }
        catch (final CommandException ex) {}
        if (!RegionCommandsBase.getPermissionModel(sender).mayForceLoadRegions()) {
            throw new CommandPermissionsException();
        }
        if (world != null) {
            final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
            if (manager == null) {
                throw new CommandException("\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 \u043c\u0435\u043d\u0435\u0434\u0436\u0435\u0440\u0430 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0434\u043b\u044f \u043c\u0438\u0440\u0430 '" + world.getName() + "'.");
            }
            final String description = String.format("Loading region data for '%s'.", world.getName());
            AsyncCommandBuilder.wrap((Callable)new RegionManagerLoader(new RegionManager[] { manager }), sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).sendMessageAfterDelay("Please wait... " + description).onSuccess(String.format("Loaded region data for '%s'", world.getName()), (Consumer)null).onFailure(String.format("Failed to load region data for '%s'", world.getName()), (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
        }
        else {
            final List<RegionManager> managers = new ArrayList<RegionManager>();
            for (final World w : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
                final RegionManager manager2 = WorldGuard.getInstance().getPlatform().getRegionContainer().get(w);
                if (manager2 != null) {
                    managers.add(manager2);
                }
            }
            AsyncCommandBuilder.wrap((Callable)new RegionManagerLoader(managers), sender).registerWithSupervisor(this.worldGuard.getSupervisor(), "Loading regions for all worlds").sendMessageAfterDelay("(Please wait... loading region data for all worlds...)").onSuccess("\u0423\u0441\u043f\u0435\u0448\u043d\u0430\u044f \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u0434\u0430\u043d\u043d\u044b\u0445 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0434\u043b\u044f \u0432\u0441\u0435\u0445 \u043c\u0438\u0440\u043e\u0432.", (Consumer)null).onFailure("Failed to load regions for all worlds", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
        }
    }
    
    @Command(aliases = { "save", "write" }, usage = "[world]", desc = "Re-save regions to file", flags = "w:")
    public void save(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        World world = null;
        try {
            world = RegionCommandsBase.checkWorld(args, sender, 'w');
        }
        catch (final CommandException ex) {}
        if (!RegionCommandsBase.getPermissionModel(sender).mayForceSaveRegions()) {
            throw new CommandPermissionsException();
        }
        if (world != null) {
            final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
            if (manager == null) {
                throw new CommandException("\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 \u043c\u0435\u043d\u0435\u0434\u0436\u0435\u0440\u0430 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0434\u043b\u044f \u043c\u0438\u0440\u0430 '" + world.getName() + "'.");
            }
            final String description = String.format("Saving region data for '%s'.", world.getName());
            AsyncCommandBuilder.wrap((Callable)new RegionManagerSaver(new RegionManager[] { manager }), sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).sendMessageAfterDelay("Please wait... " + description).onSuccess(String.format("Saving region data for '%s'", world.getName()), (Consumer)null).onFailure(String.format("Failed to save region data for '%s'", world.getName()), (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
        }
        else {
            final List<RegionManager> managers = new ArrayList<RegionManager>();
            final RegionContainer regionContainer = this.worldGuard.getPlatform().getRegionContainer();
            for (final World w : WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getWorlds()) {
                final RegionManager manager2 = regionContainer.get(w);
                if (manager2 != null) {
                    managers.add(manager2);
                }
            }
            AsyncCommandBuilder.wrap((Callable)new RegionManagerSaver(managers), sender).registerWithSupervisor(this.worldGuard.getSupervisor(), "Saving regions for all worlds").sendMessageAfterDelay("(Please wait... saving region data for all worlds...)").onSuccess("\u0414\u0430\u043d\u043d\u044b\u0435 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b  \u0434\u043b\u044f \u0432\u0441\u0435\u0445 \u043c\u0438\u0440\u043e\u0432.", (Consumer)null).onFailure("Failed to save regions for all worlds", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
        }
    }
    
    @Command(aliases = { "migratedb" }, usage = "<from> <to>", flags = "y", desc = "Migrate from one Protection Database to another.", min = 2, max = 2)
    public void migrateDB(final CommandContext args, final Actor sender) throws CommandException {
        if (!RegionCommandsBase.getPermissionModel(sender).mayMigrateRegionStore()) {
            throw new CommandPermissionsException();
        }
        final DriverType from = Enums.findFuzzyByValue(DriverType.class, args.getString(0));
        final DriverType to = Enums.findFuzzyByValue(DriverType.class, args.getString(1));
        if (from == null) {
            throw new CommandException("The value of 'from' is not a recognized type of region data database.");
        }
        if (to == null) {
            throw new CommandException("The value of 'to' is not a recognized type of region region data database.");
        }
        if (from == to) {
            throw new CommandException("It is not possible to migrate between the same types of region data databases.");
        }
        if (!args.hasFlag('y')) {
            throw new CommandException("This command is potentially dangerous.\nPlease ensure you have made a backup of your data, and then re-enter the command with -y tacked on at the end to proceed.");
        }
        final ConfigurationManager config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
        final RegionDriver fromDriver = config.regionStoreDriverMap.get(from);
        final RegionDriver toDriver = config.regionStoreDriverMap.get(to);
        if (fromDriver == null) {
            throw new CommandException("The driver specified as 'from' does not seem to be supported in your version of WorldGuard.");
        }
        if (toDriver == null) {
            throw new CommandException("The driver specified as 'to' does not seem to be supported in your version of WorldGuard.");
        }
        final DriverMigration migration = new DriverMigration(fromDriver, toDriver, WorldGuard.getInstance().getFlagRegistry());
        LoggerToChatHandler handler = null;
        Logger minecraftLogger = null;
        if (sender instanceof LocalPlayer) {
            handler = new LoggerToChatHandler(sender);
            handler.setLevel(Level.ALL);
            minecraftLogger = Logger.getLogger("com.sk89q.worldguard");
            minecraftLogger.addHandler(handler);
        }
        try {
            final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            sender.print("Now performing migration... this may take a while.");
            container.migrate(migration);
            sender.print("Migration complete! This only migrated the data. If you already changed your settings to use the target driver, then WorldGuard is now using the new data. If not, you have to adjust your configuration to use the new driver and then restart your server.");
        }
        catch (final MigrationException e) {
            RegionCommands.log.log(Level.WARNING, "Failed to migrate", e);
            throw new CommandException("Error encountered while migrating: " + e.getMessage());
        }
        finally {
            if (minecraftLogger != null) {
                minecraftLogger.removeHandler(handler);
            }
        }
    }
    
    @Command(aliases = { "migrateuuid" }, desc = "Migrate loaded databases to use UUIDs", max = 0)
    public void migrateUuid(final CommandContext args, final Actor sender) throws CommandException {
        if (!RegionCommandsBase.getPermissionModel(sender).mayMigrateRegionNames()) {
            throw new CommandPermissionsException();
        }
        LoggerToChatHandler handler = null;
        Logger minecraftLogger = null;
        if (sender instanceof LocalPlayer) {
            handler = new LoggerToChatHandler(sender);
            handler.setLevel(Level.ALL);
            minecraftLogger = Logger.getLogger("com.sk89q.worldguard");
            minecraftLogger.addHandler(handler);
        }
        try {
            final ConfigurationManager config = WorldGuard.getInstance().getPlatform().getGlobalStateManager();
            final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            final RegionDriver driver = container.getDriver();
            final UUIDMigration migration = new UUIDMigration(driver, WorldGuard.getInstance().getProfileService(), WorldGuard.getInstance().getFlagRegistry());
            migration.setKeepUnresolvedNames(config.keepUnresolvedNames);
            sender.print("Now performing migration... this may take a while.");
            container.migrate(migration);
            sender.print("Migration complete!");
        }
        catch (final MigrationException e) {
            RegionCommands.log.log(Level.WARNING, "Failed to migrate", e);
            throw new CommandException("Error encountered while migrating: " + e.getMessage());
        }
        finally {
            if (minecraftLogger != null) {
                minecraftLogger.removeHandler(handler);
            }
        }
    }
    
    @Command(aliases = { "teleport", "tp" }, usage = "<id>", flags = "sw:", desc = "Teleports you to the location associated with the region.", min = 1, max = 1)
    public void teleport(final CommandContext args, final Actor sender) throws CommandException {
        final LocalPlayer player = this.worldGuard.checkPlayer(sender);
        final World world = RegionCommandsBase.checkWorld(args, (Actor)player, 'w');
        final RegionManager regionManager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion existing = RegionCommandsBase.checkExistingRegion(regionManager, args.getString(0), true);
        if (!RegionCommandsBase.getPermissionModel((Actor)player).mayTeleportTo(existing)) {
            throw new CommandPermissionsException();
        }
        Location teleportLocation;
        if (args.hasFlag('s')) {
            teleportLocation = existing.getFlag(Flags.SPAWN_LOC);
            if (teleportLocation == null) {
                throw new CommandException("The region has no spawn point associated.");
            }
        }
        else {
            teleportLocation = existing.getFlag(Flags.TELE_LOC);
            if (teleportLocation == null) {
                throw new CommandException("The region has no teleport point associated.");
            }
        }
        String message = existing.getFlag(Flags.TELE_MESSAGE);
        if (message == null) {
            message = Flags.TELE_MESSAGE.getDefault();
        }
        player.teleport(teleportLocation, message.replace("%id%", existing.getId()), "Unable to teleport to region '" + existing.getId() + "'.");
    }
    
    @Command(aliases = { "toggle-bypass", "bypass" }, usage = "[on|off]", desc = "Toggle region bypassing, effectively ignoring bypass permissions.")
    public void toggleBypass(final CommandContext args, final Actor sender) throws CommandException {
        final LocalPlayer player = this.worldGuard.checkPlayer(sender);
        if (!player.hasPermission("worldguard.region.toggle-bypass")) {
            throw new CommandPermissionsException();
        }
        final Session session = WorldGuard.getInstance().getPlatform().getSessionManager().get(player);
        boolean shouldEnableBypass;
        if (args.argsLength() > 0) {
            final String arg1 = args.getString(0);
            if (!arg1.equalsIgnoreCase("on") && !arg1.equalsIgnoreCase("off")) {
                throw new CommandException("Allowed optional arguments are: on, off");
            }
            shouldEnableBypass = arg1.equalsIgnoreCase("on");
        }
        else {
            shouldEnableBypass = session.hasBypassDisabled();
        }
        if (shouldEnableBypass) {
            session.setBypassDisabled(false);
            player.print("\u0422\u0435\u043f\u0435\u0440\u044c \u0432\u044b \u043e\u0431\u0445\u043e\u0434\u0438\u0442\u0435 \u0437\u0430\u0449\u0438\u0442\u0443 \u0440\u0435\u0433\u0438\u043e\u043d\u0430 (\u0435\u0441\u043b\u0438 \u0443 \u0432\u0430\u0441 \u0435\u0441\u0442\u044c \u043d\u0430 \u044d\u0442\u043e \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u0438\u0435).");
        }
        else {
            session.setBypassDisabled(true);
            player.print("\u0412\u044b \u0431\u043e\u043b\u044c\u0448\u0435 \u043d\u0435 \u043e\u0431\u0445\u043e\u0434\u0438\u0442\u0435 \u0437\u0430\u0449\u0438\u0442\u0443 \u0440\u0435\u0433\u0438\u043e\u043d\u0430.");
        }
    }
    
    static {
        log = Logger.getLogger(RegionCommands.class.getCanonicalName());
        RegionCommands.passthroughFlagWarning = (TextComponent)((TextComponent)((TextComponent)((TextComponent)TextComponent.empty().append((Component)TextComponent.of("WARNING:", TextColor.RED, (Set)Sets.newHashSet((Object[])new TextDecoration[] { TextDecoration.BOLD })))).append((Component)ErrorFormat.wrap(new String[] { " This flag is unrelated to moving through regions." }))).append((Component)TextComponent.newline())).append(((TextComponent)TextComponent.of("It overrides build checks. If you're unsure what this means, see ").append(TextComponent.of("[this documentation page]", TextColor.AQUA).clickEvent(ClickEvent.of(ClickEvent.Action.OPEN_URL, "https://worldguard.enginehub.org/en/latest/regions/flags/#overrides")))).append((Component)TextComponent.of(" for more info.")));
        RegionCommands.buildFlagWarning = (TextComponent)((TextComponent)((TextComponent)((TextComponent)((TextComponent)((TextComponent)TextComponent.empty().append((Component)TextComponent.of("WARNING:", TextColor.RED, (Set)Sets.newHashSet((Object[])new TextDecoration[] { TextDecoration.BOLD })))).append((Component)ErrorFormat.wrap(new String[] { " \u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u044d\u0442\u043e\u0433\u043e \u0444\u043b\u0430\u0433\u0430 \u043d\u0435 \u0442\u0440\u0435\u0431\u0443\u0435\u0442\u0441\u044f \u0434\u043b\u044f \u0437\u0430\u0449\u0438\u0442\u044b." }))).append((Component)TextComponent.newline())).append((Component)TextComponent.of("\u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u044d\u0442\u043e\u0433\u043e \u0444\u043b\u0430\u0433\u0430 \u043f\u043e\u043b\u043d\u043e\u0441\u0442\u044c\u044e \u043e\u0442\u043c\u0435\u043d\u044f\u0435\u0442 \u0437\u0430\u0449\u0438\u0442\u0443 \u043f\u043e \u0443\u043c\u043e\u043b\u0447\u0430\u043d\u0438\u044e \u0438 \u043f\u0440\u0438\u043c\u0435\u043d\u044f\u0435\u0442\u0441\u044f \u043a \u0443\u0447\u0430\u0441\u0442\u043d\u0438\u043a\u0430\u043c,  \u0438 \u043d\u0435 \u043a \u0443\u0447\u0430\u0441\u0442\u043d\u0438\u043a\u0430\u043c, \u043f\u043e\u0440\u0448\u043d\u044f\u043c, \u0444\u0438\u0437\u0438\u043a\u0435 \u043f\u0435\u0441\u043a\u0430 \u0438 \u0432\u0441\u0435\u043c\u0443 \u043e\u0441\u0442\u0430\u043b\u044c\u043d\u043e\u043c\u0443, \u0447\u0442\u043e \u043c\u043e\u0436\u0435\u0442 \u043c\u043e\u0434\u0438\u0444\u0438\u0446\u0438\u0440\u043e\u0432\u0430\u0442\u044c \u0431\u043b\u043e\u043a\u0438."))).append((Component)TextComponent.newline())).append(((TextComponent)TextComponent.of("Only set this flag if you are sure you know what you are doing. See ").append(TextComponent.of("[this documentation page]", TextColor.AQUA).clickEvent(ClickEvent.of(ClickEvent.Action.OPEN_URL, "https://worldguard.enginehub.org/en/latest/regions/flags/#protection-related")))).append((Component)TextComponent.of(" for more info.")));
    }
    
    private static class FlagListBuilder implements Callable<Component>
    {
        private final FlagRegistry flagRegistry;
        private final RegionPermissionModel permModel;
        private final ProtectedRegion existing;
        private final World world;
        private final String regionId;
        private final Actor sender;
        private final String flagName;
        
        FlagListBuilder(final FlagRegistry flagRegistry, final RegionPermissionModel permModel, final ProtectedRegion existing, final World world, final String regionId, final Actor sender, final String flagName) {
            this.flagRegistry = flagRegistry;
            this.permModel = permModel;
            this.existing = existing;
            this.world = world;
            this.regionId = regionId;
            this.sender = sender;
            this.flagName = flagName;
        }
        
        @Override
        public Component call() {
            final ArrayList<String> flagList = new ArrayList<String>();
            for (final Flag<?> flag : this.flagRegistry) {
                if (!this.permModel.maySetFlag(this.existing, flag)) {
                    continue;
                }
                flagList.add(flag.getName());
            }
            Collections.sort(flagList);
            final TextComponent.Builder builder = TextComponent.builder("Available flags: ");
            final HoverEvent clickToSet = HoverEvent.of(HoverEvent.Action.SHOW_TEXT, (Component)TextComponent.of("\u041d\u0430\u0436\u043c\u0438\u0442\u0435 \u0447\u0442\u043e\u0431\u044b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c"));
            for (int i = 0; i < flagList.size(); ++i) {
                final String flag2 = flagList.get(i);
                builder.append(((TextComponent)TextComponent.of(flag2, (i % 2 == 0) ? TextColor.GRAY : TextColor.WHITE).hoverEvent(clickToSet)).clickEvent(ClickEvent.of(ClickEvent.Action.SUGGEST_COMMAND, "/rg flag -w \"" + this.world.getName() + "\" " + this.regionId + " " + flag2 + " ")));
                if (i < flagList.size() + 1) {
                    builder.append((Component)TextComponent.of(", "));
                }
            }
            final Component ret = ((TextComponent)ErrorFormat.wrap(new String[] { "Unknown flag specified: " + this.flagName }).append((Component)TextComponent.newline())).append((Component)builder.build());
            if (this.sender.isPlayer()) {
                return ret.append(TextComponent.of("Or use the command ", TextColor.LIGHT_PURPLE).append(TextComponent.of("/rg flags " + this.regionId, TextColor.AQUA).clickEvent(ClickEvent.of(ClickEvent.Action.RUN_COMMAND, "/rg flags -w \"" + this.world.getName() + "\" " + this.regionId))));
            }
            return ret;
        }
    }
}
