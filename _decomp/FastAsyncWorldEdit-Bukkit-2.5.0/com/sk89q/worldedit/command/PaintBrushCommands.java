// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import org.enginehub.piston.inject.Key;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.command.factory.ReplaceFactory;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.command.util.CommandPermissions;
import com.sk89q.worldedit.command.factory.ItemUseFactory;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.command.factory.TreeGeneratorFactory;
import org.enginehub.piston.annotation.param.Arg;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.factory.Paint;
import com.sk89q.worldedit.regions.factory.RegionFactory;
import java.util.Objects;
import com.sk89q.worldedit.function.RegionFunction;
import com.sk89q.worldedit.function.Contextual;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.CommandParameters;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import org.enginehub.piston.part.SubCommandPart;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.CommandPart;
import java.util.Set;
import com.sk89q.worldedit.command.util.PermissionCondition;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.gen.CommandRegistration;
import org.enginehub.piston.Command;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.internal.command.CommandRegistrationHandler;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.CommandManagerService;
import org.enginehub.piston.part.CommandArgument;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.annotation.CommandContainer;

@CommandContainer(superTypes = { CommandPermissionsConditionGenerator.Registration.class })
public class PaintBrushCommands
{
    private static final CommandArgument REGION_FACTORY;
    private static final CommandArgument RADIUS;
    private static final CommandArgument DENSITY;
    
    public static void register(final CommandManagerService service, final CommandManager commandManager, final CommandRegistrationHandler registration) {
        commandManager.register("paint", builder -> {
            builder.description(Caption.of("worldedit.brush.paint.description", new Object[0]));
            builder.action(Command.Action.NULL_ACTION);
            final CommandManager manager = service.newCommandManager();
            registration.register(manager, PaintBrushCommandsRegistration.builder(), new PaintBrushCommands());
            builder.condition(new PermissionCondition((Set<String>)ImmutableSet.of((Object)"worldedit.brush.paint")));
            builder.addParts(PaintBrushCommands.REGION_FACTORY, PaintBrushCommands.RADIUS, PaintBrushCommands.DENSITY);
            builder.addPart(SubCommandPart.builder(TranslatableComponent.of("type"), Caption.of("worldedit.brush.paint.type", new Object[0])).withCommands((Collection<Command>)manager.getAllCommands().collect((Collector<? super Command, ?, List<? super Command>>)Collectors.toList())).required().build());
        });
    }
    
    private void setPaintBrush(final CommandParameters parameters, final Player player, final LocalSession localSession, final Contextual<? extends RegionFunction> generatorFactory) throws WorldEditException {
        final double radius = Objects.requireNonNull((Double)PaintBrushCommands.RADIUS.value(parameters).asSingle((Class<T>)Double.TYPE));
        final double density = Objects.requireNonNull((Double)PaintBrushCommands.DENSITY.value(parameters).asSingle((Class<T>)Double.TYPE)) / 100.0;
        final RegionFactory regionFactory = PaintBrushCommands.REGION_FACTORY.value(parameters).asSingle(RegionFactory.class);
        BrushCommands.setOperationBasedBrush(player, localSession, radius, new Paint(generatorFactory, density), regionFactory, "worldedit.brush.paint");
    }
    
    @org.enginehub.piston.annotation.Command(name = "forest", desc = "Plant trees")
    public void forest(final CommandParameters parameters, final Player player, final LocalSession localSession, @Arg(desc = "The type of tree to plant") final TreeGenerator.TreeType type) throws WorldEditException {
        this.setPaintBrush(parameters, player, localSession, new TreeGeneratorFactory(type));
    }
    
    @org.enginehub.piston.annotation.Command(name = "item", desc = "Use an item")
    @CommandPermissions({ "worldedit.brush.item" })
    public void item(final CommandParameters parameters, final Player player, final LocalSession localSession, @Arg(desc = "The type of item to use") final BaseItem item, @com.sk89q.worldedit.internal.annotation.Direction(includeDiagonals = true) @Arg(desc = "The direction in which the item will be applied", def = { "up" }) final Direction direction) throws WorldEditException {
        player.print(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append("WARNING: ")).append(Caption.of("worldedit.brush.paint.item.warning", new Object[0]))).build());
        this.setPaintBrush(parameters, player, localSession, new ItemUseFactory(item, direction));
    }
    
    @org.enginehub.piston.annotation.Command(name = "set", desc = "Place a block")
    public void set(final CommandParameters parameters, final Player player, final LocalSession localSession, @Arg(desc = "The pattern of blocks to use") final Pattern pattern) throws WorldEditException {
        this.setPaintBrush(parameters, player, localSession, new ReplaceFactory(pattern));
    }
    
    static {
        REGION_FACTORY = CommandParts.arg(TranslatableComponent.of("shape"), Caption.of("worldedit.brush.paint.shape", new Object[0])).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)Key.of(RegionFactory.class))).build();
        RADIUS = CommandParts.arg(TranslatableComponent.of("radius"), Caption.of("worldedit.brush.paint.size", new Object[0])).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)Key.of(Double.TYPE))).build();
        DENSITY = CommandParts.arg(TranslatableComponent.of("density"), Caption.of("worldedit.brush.paint.density", new Object[0])).defaultsTo((Iterable<String>)ImmutableList.of((Object)"20")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)Key.of(Double.TYPE))).build();
    }
}
