// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import org.enginehub.piston.CommandParameters;
import com.sk89q.worldedit.command.util.Logging;
import com.sk89q.worldedit.WorldEditException;
import java.util.Iterator;
import com.sk89q.worldedit.internal.annotation.MultiDirection;
import java.util.List;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.RegionOperationException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.internal.command.CommandUtil;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.LocalSession;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.SubCommandPart;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.Set;
import com.sk89q.worldedit.command.util.PermissionCondition;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.Command;
import org.enginehub.piston.gen.CommandRegistration;
import org.enginehub.piston.CommandManagerService;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.internal.command.CommandRegistrationHandler;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer
public class ExpandCommands
{
    public static void register(final CommandRegistrationHandler registration, final CommandManager commandManager, final CommandManagerService commandManagerService) {
        final CommandManager collect = commandManagerService.newCommandManager();
        registration.register(collect, ExpandCommandsRegistration.builder(), new ExpandCommands());
        final Command expandBaseCommand = collect.getCommand("/expand").orElseThrow(() -> new IllegalStateException("No /expand command"));
        commandManager.register("/expand", command -> {
            command.condition(new PermissionCondition((Set<String>)ImmutableSet.of((Object)"worldedit.selection.expand")));
            command.addPart(SubCommandPart.builder(Caption.of("vert", new Object[0]), TextComponent.of("Vertical expansion sub-command")).withCommands((Collection<Command>)ImmutableSet.of((Object)createVertCommand(commandManager))).optional().build());
            command.addParts((Iterable<CommandPart>)expandBaseCommand.getParts());
            command.action(expandBaseCommand.getAction());
            command.description(expandBaseCommand.getDescription());
        });
    }
    
    private static Command createVertCommand(final CommandManager commandManager) {
        return commandManager.newCommand("vert").description(Caption.of("worldedit.expand.description.vert", new Object[0])).action(parameters -> {
            expandVert(CommandUtil.requireIV((Key<LocalSession>)Key.of((Class<T>)LocalSession.class), "localSession", parameters), CommandUtil.requireIV((Key<Actor>)Key.of((Class<T>)Actor.class), "actor", parameters), CommandUtil.requireIV((Key<World>)Key.of((Class<T>)World.class), "world", parameters));
            return 1;
        }).build();
    }
    
    private static void expandVert(final LocalSession session, final Actor actor, final World world) throws IncompleteRegionException {
        final Region region = session.getSelection(world);
        final int height = world.getMaxY() - world.getMinY();
        try {
            final long oldSize = region.getVolume();
            region.expand(BlockVector3.at(0, height, 0), BlockVector3.at(0, -height, 0));
            session.getRegionSelector(world).learnChanges();
            final long newSize = region.getVolume();
            session.getRegionSelector(world).explainRegionAdjust(actor, session);
            final long changeSize = newSize - oldSize;
            actor.print(Caption.of("worldedit.expand.expanded.vert", TextComponent.of(changeSize)));
        }
        catch (final RegionOperationException e) {
            actor.printError(TextComponent.of(e.getMessage()));
        }
    }
    
    @org.enginehub.piston.annotation.Command(name = "/expand", desc = "Expand the selection area")
    @Logging(Logging.LogMode.REGION)
    public void expand(final Actor actor, final World world, final LocalSession session, @Arg(desc = "Amount to expand the selection by, can be `vert` to expand to the whole vertical column") final int amount, @Arg(desc = "Amount to expand the selection by in the other direction", def = { "0" }) final int reverseAmount, @MultiDirection @Arg(desc = "Direction to expand", def = { "me" }) final List<BlockVector3> direction) throws WorldEditException {
        final Region region = session.getSelection(world);
        final long oldSize = region.getVolume();
        if (reverseAmount == 0) {
            for (final BlockVector3 dir : direction) {
                region.expand(dir.multiply(amount));
            }
        }
        else {
            for (final BlockVector3 dir : direction) {
                region.expand(dir.multiply(amount), dir.multiply(-reverseAmount));
            }
        }
        session.getRegionSelector(world).learnChanges();
        final long newSize = region.getVolume();
        session.getRegionSelector(world).explainRegionAdjust(actor, session);
        final long changeSize = newSize - oldSize;
        actor.print(Caption.of("worldedit.expand.expanded", TextComponent.of(changeSize)));
    }
}
