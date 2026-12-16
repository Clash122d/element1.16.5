// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.commands.region;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.domains.DefaultDomain;
import com.sk89q.minecraft.util.commands.Command;
import com.sk89q.minecraft.util.commands.CommandException;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverter;
import java.util.function.Consumer;
import java.util.concurrent.Callable;
import com.sk89q.worldedit.command.util.AsyncCommandBuilder;
import com.sk89q.worldguard.protection.util.DomainInputResolver;
import com.sk89q.minecraft.util.commands.CommandPermissionsException;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.minecraft.util.commands.CommandContext;
import com.sk89q.worldguard.WorldGuard;

public class MemberCommands extends RegionCommandsBase
{
    private final WorldGuard worldGuard;
    
    public MemberCommands(final WorldGuard worldGuard) {
        this.worldGuard = worldGuard;
    }
    
    @Command(aliases = { "addmember", "addmember", "addmem", "am" }, usage = "<id> <members...>", flags = "nw:", desc = "Add a member to a region", min = 2)
    public void addMember(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final String id = args.getString(0);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion region = RegionCommandsBase.checkExistingRegion(manager, id, true);
        if (!RegionCommandsBase.getPermissionModel(sender).mayAddMembers(region)) {
            throw new CommandPermissionsException();
        }
        final DomainInputResolver resolver = new DomainInputResolver(WorldGuard.getInstance().getProfileService(), args.getParsedPaddedSlice(1, 0));
        resolver.setLocatorPolicy(args.hasFlag('n') ? DomainInputResolver.UserLocatorPolicy.NAME_ONLY : DomainInputResolver.UserLocatorPolicy.UUID_ONLY);
        final String description = String.format("Adding members to the region '%s' on '%s'", region.getId(), world.getName());
        AsyncCommandBuilder.wrap((Callable)resolver, sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).onSuccess(String.format("\u0420\u0435\u0433\u0438\u043e\u043d '%s' \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d \u0441 \u043d\u043e\u0432\u044b\u043c\u0438 \u0443\u0447\u0430\u0441\u0442\u043d\u0438\u043a\u0430\u043c\u0438.", region.getId()), (Consumer)region.getMembers()::addAll).onFailure("Failed to add new members", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
    
    @Command(aliases = { "addowner", "addowner", "ao" }, usage = "<id> <owners...>", flags = "nw:", desc = "Add an owner to a region", min = 2)
    public void addOwner(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final String id = args.getString(0);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion region = RegionCommandsBase.checkExistingRegion(manager, id, true);
        if (!RegionCommandsBase.getPermissionModel(sender).mayAddOwners(region)) {
            throw new CommandPermissionsException();
        }
        final DomainInputResolver resolver = new DomainInputResolver(WorldGuard.getInstance().getProfileService(), args.getParsedPaddedSlice(1, 0));
        resolver.setLocatorPolicy(args.hasFlag('n') ? DomainInputResolver.UserLocatorPolicy.NAME_ONLY : DomainInputResolver.UserLocatorPolicy.UUID_ONLY);
        final String description = String.format("Adding owners to the region '%s' on '%s'", region.getId(), world.getName());
        AsyncCommandBuilder.wrap((Callable)checkedAddOwners(sender, manager, region, world, resolver), sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).onSuccess(String.format("\u0420\u0435\u0433\u0438\u043e\u043d '%s' \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d \u0441 \u043d\u043e\u0432\u044b\u043c\u0438 \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u0430\u043c\u0438.", region.getId()), (Consumer)region.getOwners()::addAll).onFailure("Failed to add new owners", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
    
    private static Callable<DefaultDomain> checkedAddOwners(final Actor sender, final RegionManager manager, final ProtectedRegion region, final World world, final DomainInputResolver resolver) {
        return () -> {
            final DefaultDomain owners = resolver.call();
            if (sender instanceof LocalPlayer) {
                final LocalPlayer player = (LocalPlayer)sender;
                if (owners.contains(player) && !sender.hasPermission("worldguard.region.unlimited")) {
                    final int maxRegionCount = WorldGuard.getInstance().getPlatform().getGlobalStateManager().get(world).getMaxRegionCount(player);
                    if (maxRegionCount >= 0 && manager.getRegionCountOfPlayer(player) >= maxRegionCount) {
                        throw new CommandException("\u0412\u044b \u0443\u0436\u0435 \u0432\u043b\u0430\u0434\u0435\u0435\u0442\u0435 \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e \u0440\u0430\u0437\u0440\u0435\u0448\u0435\u043d\u043d\u044b\u043c \u043a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u043e\u0432.");
                    }
                }
            }
            if (region.getOwners().size() == 0) {
                boolean anyOwners = false;
                ProtectedRegion parent = region;
                while (true) {
                    do {
                        parent.getParent();
                        final ProtectedRegion protectedRegion;
                        if ((parent = protectedRegion) != null) {
                            continue;
                        }
                        else if (!anyOwners) {
                            sender.checkPermission("worldguard.region.addowner.unclaimed." + region.getId().toLowerCase());
                            return owners;
                        }
                        else {
                            return owners;
                        }
                    } while (parent.getOwners().size() <= 0);
                    anyOwners = true;
                    continue;
                }
            }
            return owners;
        };
    }
    
    @Command(aliases = { "removemember", "remmember", "removemem", "remmem", "rm" }, usage = "<id> <owners...>", flags = "naw:", desc = "Remove an owner to a region", min = 1)
    public void removeMember(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final String id = args.getString(0);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion region = RegionCommandsBase.checkExistingRegion(manager, id, true);
        if (!RegionCommandsBase.getPermissionModel(sender).mayRemoveMembers(region)) {
            throw new CommandPermissionsException();
        }
        Callable<DefaultDomain> callable;
        if (args.hasFlag('a')) {
            callable = region::getMembers;
        }
        else {
            if (args.argsLength() < 2) {
                throw new CommandException("List some names to remove, or use -a to remove all.");
            }
            final DomainInputResolver resolver = new DomainInputResolver(WorldGuard.getInstance().getProfileService(), args.getParsedPaddedSlice(1, 0));
            resolver.setLocatorPolicy(args.hasFlag('n') ? DomainInputResolver.UserLocatorPolicy.NAME_ONLY : DomainInputResolver.UserLocatorPolicy.UUID_AND_NAME);
            callable = resolver;
        }
        final String description = String.format("Removing members from the region '%s' on '%s'", region.getId(), world.getName());
        AsyncCommandBuilder.wrap((Callable)callable, sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).sendMessageAfterDelay("(Please wait... querying player names...)").onSuccess(String.format("\u0420\u0435\u0433\u0438\u043e\u043d '%s' \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d \u0443\u0447\u0430\u0441\u0442\u043d\u0438\u043a\u0438 \u0443\u0434\u0430\u043b\u0435\u043d\u044b.", region.getId()), (Consumer)region.getMembers()::removeAll).onFailure("Failed to remove members", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
    
    @Command(aliases = { "removeowner", "remowner", "ro" }, usage = "<id> <owners...>", flags = "naw:", desc = "Remove an owner to a region", min = 1)
    public void removeOwner(final CommandContext args, final Actor sender) throws CommandException {
        RegionCommandsBase.warnAboutSaveFailures(sender);
        final World world = RegionCommandsBase.checkWorld(args, sender, 'w');
        final String id = args.getString(0);
        final RegionManager manager = RegionCommandsBase.checkRegionManager(world);
        final ProtectedRegion region = RegionCommandsBase.checkExistingRegion(manager, id, true);
        if (!RegionCommandsBase.getPermissionModel(sender).mayRemoveOwners(region)) {
            throw new CommandPermissionsException();
        }
        Callable<DefaultDomain> callable;
        if (args.hasFlag('a')) {
            callable = region::getOwners;
        }
        else {
            if (args.argsLength() < 2) {
                throw new CommandException("List some names to remove, or use -a to remove all.");
            }
            final DomainInputResolver resolver = new DomainInputResolver(WorldGuard.getInstance().getProfileService(), args.getParsedPaddedSlice(1, 0));
            resolver.setLocatorPolicy(args.hasFlag('n') ? DomainInputResolver.UserLocatorPolicy.NAME_ONLY : DomainInputResolver.UserLocatorPolicy.UUID_AND_NAME);
            callable = resolver;
        }
        final String description = String.format("Removing owners from the region '%s' on '%s'", region.getId(), world.getName());
        AsyncCommandBuilder.wrap((Callable)callable, sender).registerWithSupervisor(this.worldGuard.getSupervisor(), description).sendMessageAfterDelay("(Please wait... querying player names...)").onSuccess(String.format("\u0420\u0435\u0433\u0438\u043e\u043d '%s' \u043e\u0431\u043d\u043e\u0432\u043b\u0435\u043d \u0432\u043b\u0430\u0434\u0435\u043b\u044c\u0446\u044b \u0443\u0434\u0430\u043b\u0435\u043d\u044b.", region.getId()), (Consumer)region.getOwners()::removeAll).onFailure("Failed to remove owners", (ExceptionConverter)this.worldGuard.getExceptionConverter()).buildAndExec(this.worldGuard.getExecutorService());
    }
}
