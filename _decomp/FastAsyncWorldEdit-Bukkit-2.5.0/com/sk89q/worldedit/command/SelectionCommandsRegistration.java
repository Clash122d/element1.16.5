// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.MultiDirection;
import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import java.util.List;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.argument.SelectorChoice;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class SelectionCommandsRegistration implements CommandRegistration<SelectionCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<BlockVector3> blockVector3_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<BlockVector3> blockVector3_multiDirection_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<SelectorChoice> selectorChoice_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Player> player_Key;
    private static final Key<EditSession> editSession_Key;
    private CommandManager commandManager;
    private SelectionCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument coordinatesPart;
    private final CommandArgument coordinatesPart2;
    private final CommandArgument coordinatesPart3;
    private final NoArgCommandFlag expandSelectionPart;
    private final NoArgCommandFlag useChunkCoordinatesPart;
    private final NoArgCommandFlag navWandPart;
    private final CommandArgument amountPart;
    private final CommandArgument reverseAmountPart;
    private final CommandArgument directionPart;
    private final CommandArgument amountPart2;
    private final CommandArgument amountPart3;
    private final NoArgCommandFlag onlyHorizontalPart;
    private final NoArgCommandFlag onlyVerticalPart;
    private final CommandArgument amountPart4;
    private final NoArgCommandFlag onlyHorizontalPart2;
    private final NoArgCommandFlag onlyVerticalPart2;
    private final NoArgCommandFlag clipboardInfoPart;
    private final CommandArgument maskPart;
    private final NoArgCommandFlag clipboardDistrPart;
    private final NoArgCommandFlag separateStatesPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument selectorPart;
    private final NoArgCommandFlag setDefaultSelectorPart;
    
    private SelectionCommandsRegistration() {
        this.coordinatesPart = CommandParts.arg(TranslatableComponent.of("coordinates"), TextComponent.of("Coordinates to set position 1 to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.blockVector3_Key)).build();
        this.coordinatesPart2 = CommandParts.arg(TranslatableComponent.of("coordinates"), TextComponent.of("Coordinates to set position 2 to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.blockVector3_Key)).build();
        this.coordinatesPart3 = CommandParts.arg(TranslatableComponent.of("coordinates"), TextComponent.of("The chunk to select")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.blockVector3_Key)).build();
        this.expandSelectionPart = CommandParts.flag('s', TextComponent.of("Expand your selection to encompass all chunks that are part of it")).build();
        this.useChunkCoordinatesPart = CommandParts.flag('c', TextComponent.of("Use chunk coordinates instead of block coordinates")).build();
        this.navWandPart = CommandParts.flag('n', TextComponent.of("Get a navigation wand")).build();
        this.amountPart = CommandParts.arg(TranslatableComponent.of("amount"), TextComponent.of("Amount to contract the selection by")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.reverseAmountPart = CommandParts.arg(TranslatableComponent.of("reverseAmount"), TextComponent.of("Amount to contract the selection by in the other direction")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("Direction to contract")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"me")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.blockVector3_multiDirection_Key)).build();
        this.amountPart2 = CommandParts.arg(TranslatableComponent.of("amount"), TextComponent.of("Amount to shift the selection by")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.amountPart3 = CommandParts.arg(TranslatableComponent.of("amount"), TextComponent.of("Amount to expand the selection by in all directions")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.onlyHorizontalPart = CommandParts.flag('h', TextComponent.of("Only expand horizontally")).build();
        this.onlyVerticalPart = CommandParts.flag('v', TextComponent.of("Only expand vertically")).build();
        this.amountPart4 = CommandParts.arg(TranslatableComponent.of("amount"), TextComponent.of("Amount to contract the selection by in all directions")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.onlyHorizontalPart2 = CommandParts.flag('h', TextComponent.of("Only contract horizontally")).build();
        this.onlyVerticalPart2 = CommandParts.flag('v', TextComponent.of("Only contract vertically")).build();
        this.clipboardInfoPart = CommandParts.flag('c', TextComponent.of("Get clipboard info instead")).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask of blocks to match")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.mask_Key)).build();
        this.clipboardDistrPart = CommandParts.flag('c', TextComponent.of("Get the distribution of the clipboard instead")).build();
        this.separateStatesPart = CommandParts.flag('d', TextComponent.of("Separate blocks by state")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("Gets page from a previous distribution.")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.integer_Key)).build();
        this.selectorPart = CommandParts.arg(TranslatableComponent.of("selector"), TextComponent.of("Selector to switch to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SelectionCommandsRegistration.selectorChoice_Key)).build();
        this.setDefaultSelectorPart = CommandParts.flag('d', TextComponent.of("Set default selector")).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static SelectionCommandsRegistration builder() {
        return new SelectionCommandsRegistration();
    }
    
    @Override
    public SelectionCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public SelectionCommandsRegistration containerInstance(final SelectionCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public SelectionCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public SelectionCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/pos1", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/1"));
            b.description(TextComponent.of("Set position 1"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.coordinatesPart));
            b.action(this::cmd$_pos1);
            final Method commandMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "pos1", Actor.class, World.class, LocalSession.class, BlockVector3.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/pos2", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/2"));
            b.description(TextComponent.of("Set position 2"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.coordinatesPart2));
            b.action(this::cmd$_pos2);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "pos2", Actor.class, World.class, LocalSession.class, BlockVector3.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/hpos1", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set position 1 to targeted block"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_hpos1);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "hpos1", Player.class, LocalSession.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("/hpos2", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set position 2 to targeted block"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_hpos2);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "hpos2", Player.class, LocalSession.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("/chunk", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set the selection to your current chunk."));
            b.footer(TextComponent.of("""
                                      This command selects 256-block-tall areas,
                                      which can be specified by the y-coordinate.
                                      E.g. -c x,1,z will select from y=256 to y=511."""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.coordinatesPart3, (Object)this.expandSelectionPart, (Object)this.useChunkCoordinatesPart));
            b.action(this::cmd$_chunk);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "chunk", Actor.class, World.class, LocalSession.class, BlockVector3.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/wand", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Get the wand object"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.navWandPart));
            b.action(this::cmd$_wand);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "wand", Player.class, LocalSession.class, Boolean.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("toggleeditwand", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/toggleeditwand"));
            b.description(TextComponent.of("Remind the user that the wand is now a tool and can be unbound with /tool none."));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$toggleeditwand);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "toggleWand", Player.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("/contract", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Contract the selection area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.amountPart, (Object)this.reverseAmountPart, (Object)this.directionPart));
            b.action(this::cmd$_contract);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "contract", Actor.class, World.class, LocalSession.class, Integer.TYPE, Integer.TYPE, List.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("/shift", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Shift the selection area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.amountPart2, (Object)this.directionPart));
            b.action(this::cmd$_shift);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "shift", Actor.class, World.class, LocalSession.class, Integer.TYPE, List.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("/outset", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Outset the selection area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.amountPart3, (Object)this.onlyHorizontalPart, (Object)this.onlyVerticalPart));
            b.action(this::cmd$_outset);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "outset", Actor.class, World.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("/inset", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Inset the selection area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.amountPart4, (Object)this.onlyHorizontalPart2, (Object)this.onlyVerticalPart2));
            b.action(this::cmd$_inset);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "inset", Actor.class, World.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("/size", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Get information about the selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.clipboardInfoPart));
            b.action(this::cmd$_size);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "size", Actor.class, World.class, LocalSession.class, Boolean.TYPE);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("/count", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Counts the number of blocks matching a mask"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart));
            b.action(this::cmd$_count);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "count", Actor.class, World.class, LocalSession.class, EditSession.class, Mask.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("/distr", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Get the distribution of blocks in the selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.clipboardDistrPart, (Object)this.separateStatesPart, (Object)this.pagePart));
            b.action(this::cmd$_distr);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "distr", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Integer.class);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("/sel", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)";", (Object)"/desel", (Object)"/deselect"));
            b.description(TextComponent.of("Choose a region selector"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.selectorPart, (Object)this.setDefaultSelectorPart));
            b.action(this::cmd$_sel);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(SelectionCommands.class, "select", Actor.class, World.class, LocalSession.class, SelectorChoice.class, Boolean.TYPE);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
        });
    }
    
    private int cmd$_pos1(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "pos1", Actor.class, World.class, LocalSession.class, BlockVector3.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.pos1(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$coordinates(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_pos2(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "pos2", Actor.class, World.class, LocalSession.class, BlockVector3.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.pos2(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$coordinates2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_hpos1(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "hpos1", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.hpos1(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_hpos2(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "hpos2", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.hpos2(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_chunk(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "chunk", Actor.class, World.class, LocalSession.class, BlockVector3.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.chunk(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$coordinates3(parameters), this.extract$expandSelection(parameters), this.extract$useChunkCoordinates(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_wand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "wand", Player.class, LocalSession.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.wand(this.extract$player(parameters), this.extract$session(parameters), this.extract$navWand(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$toggleeditwand(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "toggleWand", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.toggleWand(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_contract(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "contract", Actor.class, World.class, LocalSession.class, Integer.TYPE, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.contract(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$amount(parameters), this.extract$reverseAmount(parameters), this.extract$direction(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_shift(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "shift", Actor.class, World.class, LocalSession.class, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.shift(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$amount2(parameters), this.extract$direction(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_outset(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "outset", Actor.class, World.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.outset(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$amount3(parameters), this.extract$onlyHorizontal(parameters), this.extract$onlyVertical(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_inset(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "inset", Actor.class, World.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.inset(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$amount4(parameters), this.extract$onlyHorizontal2(parameters), this.extract$onlyVertical2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_size(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "size", Actor.class, World.class, LocalSession.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.size(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$clipboardInfo(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_count(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "count", Actor.class, World.class, LocalSession.class, EditSession.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.count(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$mask(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_distr(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "distr", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.distr(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$clipboardDistr(parameters), this.extract$separateStates(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_sel(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SelectionCommands.class, "select", Actor.class, World.class, LocalSession.class, SelectorChoice.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.select(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$selector(parameters), this.extract$setDefaultSelector(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SelectionCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)SelectionCommandsRegistration.actor_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SelectionCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)SelectionCommandsRegistration.world_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SelectionCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)SelectionCommandsRegistration.localSession_Key));
    }
    
    private BlockVector3 extract$coordinates(final CommandParameters parameters) {
        return this.coordinatesPart.value(parameters).asSingle(SelectionCommandsRegistration.blockVector3_Key);
    }
    
    private BlockVector3 extract$coordinates2(final CommandParameters parameters) {
        return this.coordinatesPart2.value(parameters).asSingle(SelectionCommandsRegistration.blockVector3_Key);
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SelectionCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)SelectionCommandsRegistration.player_Key));
    }
    
    private BlockVector3 extract$coordinates3(final CommandParameters parameters) {
        return this.coordinatesPart3.value(parameters).asSingle(SelectionCommandsRegistration.blockVector3_Key);
    }
    
    private boolean extract$expandSelection(final CommandParameters parameters) {
        return this.expandSelectionPart.in(parameters);
    }
    
    private boolean extract$useChunkCoordinates(final CommandParameters parameters) {
        return this.useChunkCoordinatesPart.in(parameters);
    }
    
    private boolean extract$navWand(final CommandParameters parameters) {
        return this.navWandPart.in(parameters);
    }
    
    private int extract$amount(final CommandParameters parameters) {
        return this.amountPart.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private int extract$reverseAmount(final CommandParameters parameters) {
        return this.reverseAmountPart.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private List<BlockVector3> extract$direction(final CommandParameters parameters) {
        return (List<BlockVector3>)this.directionPart.value(parameters).asMultiple(SelectionCommandsRegistration.blockVector3_multiDirection_Key);
    }
    
    private int extract$amount2(final CommandParameters parameters) {
        return this.amountPart2.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private int extract$amount3(final CommandParameters parameters) {
        return this.amountPart3.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private boolean extract$onlyHorizontal(final CommandParameters parameters) {
        return this.onlyHorizontalPart.in(parameters);
    }
    
    private boolean extract$onlyVertical(final CommandParameters parameters) {
        return this.onlyVerticalPart.in(parameters);
    }
    
    private int extract$amount4(final CommandParameters parameters) {
        return this.amountPart4.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private boolean extract$onlyHorizontal2(final CommandParameters parameters) {
        return this.onlyHorizontalPart2.in(parameters);
    }
    
    private boolean extract$onlyVertical2(final CommandParameters parameters) {
        return this.onlyVerticalPart2.in(parameters);
    }
    
    private boolean extract$clipboardInfo(final CommandParameters parameters) {
        return this.clipboardInfoPart.in(parameters);
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SelectionCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)SelectionCommandsRegistration.editSession_Key));
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(SelectionCommandsRegistration.mask_Key);
    }
    
    private boolean extract$clipboardDistr(final CommandParameters parameters) {
        return this.clipboardDistrPart.in(parameters);
    }
    
    private boolean extract$separateStates(final CommandParameters parameters) {
        return this.separateStatesPart.in(parameters);
    }
    
    private Integer extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(SelectionCommandsRegistration.integer_Key);
    }
    
    private SelectorChoice extract$selector(final CommandParameters parameters) {
        return this.selectorPart.value(parameters).asSingle(SelectionCommandsRegistration.selectorChoice_Key);
    }
    
    private boolean extract$setDefaultSelector(final CommandParameters parameters) {
        return this.setDefaultSelectorPart.in(parameters);
    }
    
    static {
        blockVector3_Key = Key.of(BlockVector3.class);
        integer_Key = Key.of(Integer.class);
        blockVector3_multiDirection_Key = Key.of(BlockVector3.class, MultiDirection.class);
        mask_Key = Key.of(Mask.class);
        selectorChoice_Key = Key.of(SelectorChoice.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
        player_Key = Key.of(Player.class);
        editSession_Key = Key.of(EditSession.class);
    }
}
