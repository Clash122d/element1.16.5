// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.lang.annotation.Annotation;
import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import java.util.List;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.blocks.BaseItem;
import com.sk89q.worldedit.util.TreeGenerator;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class PaintBrushCommandsRegistration implements CommandRegistration<PaintBrushCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<TreeGenerator.TreeType> treeType_Key;
    private static final Key<BaseItem> baseItem_Key;
    private static final Key<Direction> direction_directionIncludeDiagonalstrue_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private PaintBrushCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument typePart;
    private final CommandArgument itemPart;
    private final CommandArgument directionPart;
    private final CommandArgument patternPart;
    
    private PaintBrushCommandsRegistration() {
        this.typePart = CommandParts.arg(TranslatableComponent.of("type"), TextComponent.of("The type of tree to plant")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)PaintBrushCommandsRegistration.treeType_Key)).build();
        this.itemPart = CommandParts.arg(TranslatableComponent.of("item"), TextComponent.of("The type of item to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)PaintBrushCommandsRegistration.baseItem_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("The direction in which the item will be applied")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"up")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)PaintBrushCommandsRegistration.direction_directionIncludeDiagonalstrue_Key)).build();
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)PaintBrushCommandsRegistration.pattern_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static PaintBrushCommandsRegistration builder() {
        return new PaintBrushCommandsRegistration();
    }
    
    @Override
    public PaintBrushCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public PaintBrushCommandsRegistration containerInstance(final PaintBrushCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public PaintBrushCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public PaintBrushCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("forest", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Plant trees"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.typePart));
            b.action(this::cmd$forest);
            return;
        });
        this.commandManager.register("item", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Use an item"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.itemPart, (Object)this.directionPart));
            b.action(this::cmd$item);
            final Method commandMethod = RegistrationUtil.getCommandMethod(PaintBrushCommands.class, "item", CommandParameters.class, Player.class, LocalSession.class, BaseItem.class, Direction.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("set", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Place a block"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$set);
        });
    }
    
    private int cmd$forest(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(PaintBrushCommands.class, "forest", CommandParameters.class, Player.class, LocalSession.class, TreeGenerator.TreeType.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.forest(this.extract$parameters(parameters), this.extract$player(parameters), this.extract$localSession(parameters), this.extract$type(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$item(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(PaintBrushCommands.class, "item", CommandParameters.class, Player.class, LocalSession.class, BaseItem.class, Direction.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.item(this.extract$parameters(parameters), this.extract$player(parameters), this.extract$localSession(parameters), this.extract$item(parameters), this.extract$direction(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$set(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(PaintBrushCommands.class, "set", CommandParameters.class, Player.class, LocalSession.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.set(this.extract$parameters(parameters), this.extract$player(parameters), this.extract$localSession(parameters), this.extract$pattern(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private CommandParameters extract$parameters(final CommandParameters parameters) {
        return parameters;
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(PaintBrushCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)PaintBrushCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$localSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(PaintBrushCommandsRegistration.localSession_Key, "localSession", (Optional<LocalSession>)parameters.injectedValue((Key<T>)PaintBrushCommandsRegistration.localSession_Key));
    }
    
    private TreeGenerator.TreeType extract$type(final CommandParameters parameters) {
        return this.typePart.value(parameters).asSingle(PaintBrushCommandsRegistration.treeType_Key);
    }
    
    private BaseItem extract$item(final CommandParameters parameters) {
        return this.itemPart.value(parameters).asSingle(PaintBrushCommandsRegistration.baseItem_Key);
    }
    
    private Direction extract$direction(final CommandParameters parameters) {
        return this.directionPart.value(parameters).asSingle(PaintBrushCommandsRegistration.direction_directionIncludeDiagonalstrue_Key);
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(PaintBrushCommandsRegistration.pattern_Key);
    }
    
    static {
        treeType_Key = Key.of(TreeGenerator.TreeType.class);
        baseItem_Key = Key.of(BaseItem.class);
        direction_directionIncludeDiagonalstrue_Key = Key.of(Direction.class, new Object() {
            Annotation a(@com.sk89q.worldedit.internal.annotation.Direction(includeDiagonals = true) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        pattern_Key = Key.of(Pattern.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
