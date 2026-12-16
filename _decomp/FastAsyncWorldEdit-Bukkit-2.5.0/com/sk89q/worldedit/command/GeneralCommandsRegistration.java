// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import java.io.FileNotFoundException;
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
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.command.util.HookMode;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.util.SideEffect;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class GeneralCommandsRegistration implements CommandRegistration<GeneralCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<SideEffect> sideEffect_Key;
    private static final Key<SideEffect.State> state_Key;
    private static final Key<EditSession.ReorderMode> reorderMode_Key;
    private static final Key<Boolean> boolean_Key;
    private static final Key<World> world_Key;
    private static final Key<HookMode> hookMode_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<String> string_Key;
    private static final Key<ResettableExtent> resettableExtent_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Player> player_Key;
    private static final Key<EditSession> editSession_Key;
    private CommandManager commandManager;
    private GeneralCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument limitPart;
    private final CommandArgument limitPart2;
    private final CommandArgument sideEffectPart;
    private final CommandArgument newStatePart;
    private final NoArgCommandFlag showInfoBoxPart;
    private final CommandArgument reorderModePart;
    private final CommandArgument drawSelectionPart;
    private final CommandArgument worldPart;
    private final CommandArgument hookModePart;
    private final CommandArgument maskPart;
    private final NoArgCommandFlag blocksOnlyPart;
    private final NoArgCommandFlag itemsOnlyPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument queryPart;
    private final CommandArgument argumentsPart;
    private final CommandArgument maskOptPart;
    private final CommandArgument transformPart;
    private final CommandArgument fastModePart;
    
    private GeneralCommandsRegistration() {
        this.limitPart = CommandParts.arg(TranslatableComponent.of("limit"), TextComponent.of("The limit to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.integer_Key)).build();
        this.limitPart2 = CommandParts.arg(TranslatableComponent.of("limit"), TextComponent.of("The timeout time to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.integer_Key)).build();
        this.sideEffectPart = CommandParts.arg(TranslatableComponent.of("sideEffect"), TextComponent.of("The side effect")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.sideEffect_Key)).build();
        this.newStatePart = CommandParts.arg(TranslatableComponent.of("newState"), TextComponent.of("The new side effect state")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.state_Key)).build();
        this.showInfoBoxPart = CommandParts.flag('h', TextComponent.of("Show the info box")).build();
        this.reorderModePart = CommandParts.arg(TranslatableComponent.of("reorderMode"), TextComponent.of("The reorder mode")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.reorderMode_Key)).build();
        this.drawSelectionPart = CommandParts.arg(TranslatableComponent.of("drawSelection"), TextComponent.of("The new draw selection state")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.boolean_Key)).build();
        this.worldPart = CommandParts.arg(TranslatableComponent.of("world"), TextComponent.of("The world override")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.world_Key)).build();
        this.hookModePart = CommandParts.arg(TranslatableComponent.of("hookMode"), TextComponent.of("The mode to set the watchdog hook to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.hookMode_Key)).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.mask_Key)).build();
        this.blocksOnlyPart = CommandParts.flag('b', TextComponent.of("Only search for blocks")).build();
        this.itemsOnlyPart = CommandParts.flag('i', TextComponent.of("Only search for items")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page of results to return")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.integer_Key)).build();
        this.queryPart = CommandParts.arg(TranslatableComponent.of("query"), TextComponent.of("Search query")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.string_Key)).variable(true).build();
        this.argumentsPart = CommandParts.arg(TranslatableComponent.of("context"), TextComponent.of("InjectedValueAccess")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.string_Key)).build();
        this.maskOptPart = CommandParts.arg(TranslatableComponent.of("maskOpt"), TextComponent.of("The mask to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.mask_Key)).build();
        this.transformPart = CommandParts.arg(TranslatableComponent.of("transform"), TextComponent.of("The transform to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.resettableExtent_Key)).build();
        this.fastModePart = CommandParts.arg(TranslatableComponent.of("fastMode"), TextComponent.of("The new fast mode state")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GeneralCommandsRegistration.boolean_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static GeneralCommandsRegistration builder() {
        return new GeneralCommandsRegistration();
    }
    
    @Override
    public GeneralCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public GeneralCommandsRegistration containerInstance(final GeneralCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public GeneralCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public GeneralCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/limit", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Modify block change limit"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.limitPart));
            b.action(this::cmd$_limit);
            final Method commandMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "limit", Actor.class, LocalSession.class, Integer.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/timeout", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Modify evaluation timeout time."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.limitPart2));
            b.action(this::cmd$_timeout);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "timeout", Actor.class, LocalSession.class, Integer.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/perf", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Toggle side effects for performance"));
            b.footer(TextComponent.of("Note that this command is GOING to change in the future. Do not depend on the exact format of this command yet."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sideEffectPart, (Object)this.newStatePart, (Object)this.showInfoBoxPart));
            b.action(this::cmd$_perf);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "perf", Actor.class, LocalSession.class, SideEffect.class, SideEffect.State.class, Boolean.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("/reorder", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Sets the reorder mode of WorldEdit"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.reorderModePart));
            b.action(this::cmd$_reorder);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "reorderMode", Actor.class, LocalSession.class, EditSession.ReorderMode.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("/drawsel", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Toggle drawing the current selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.drawSelectionPart));
            b.action(this::cmd$_drawsel);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "drawSelection", Player.class, LocalSession.class, Boolean.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/world", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Sets the world override"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.worldPart));
            b.action(this::cmd$_world);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "world", Actor.class, LocalSession.class, World.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("/watchdog", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Changes watchdog hook state."));
            b.footer(TextComponent.of("This is dependent on platform implementation. Not all platforms support watchdog hooks, or contain a watchdog."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.hookModePart));
            b.action(this::cmd$_watchdog);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "watchdog", Actor.class, LocalSession.class, HookMode.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("gmask", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/gmask"));
            b.description(TextComponent.of("Set the global mask"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart));
            b.action(this::cmd$gmask);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gmask", Actor.class, LocalSession.class, Mask.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("toggleplace", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/toggleplace"));
            b.description(TextComponent.of("Switch between your position and pos1 for placement"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$toggleplace);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "togglePlace", Actor.class, LocalSession.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("searchitem", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/searchitem", (Object)"/l", (Object)"/search"));
            b.description(TextComponent.of("Search for an item"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.blocksOnlyPart, (Object)this.itemsOnlyPart, (Object)this.pagePart, (Object)this.queryPart));
            b.action(this::cmd$searchitem);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "searchItem", Actor.class, Boolean.TYPE, Boolean.TYPE, Integer.TYPE, List.class);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("/gtexture", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"gtexture"));
            b.description(TextComponent.of("Set the global mask"));
            b.footer(TextComponent.of("The global destination mask applies to all edits you do and masks based on the destination blocks (i.e., the blocks in the world)."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.argumentsPart));
            b.action(this::cmd$_gtexture);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gtexture", Actor.class, World.class, LocalSession.class, EditSession.class, List.class);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("/gsmask", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"gsmask", (Object)"globalsourcemask", (Object)"/globalsourcemask"));
            b.description(TextComponent.of("Set the global source mask"));
            b.footer(TextComponent.of("The global source mask applies to all edits you do and masks based on the source blocks (e.g., the blocks in your clipboard)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskOptPart));
            b.action(this::cmd$_gsmask);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gsmask", Actor.class, LocalSession.class, EditSession.class, Mask.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("/gtransform", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"gtransform"));
            b.description(TextComponent.of("Set the global transform"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.transformPart));
            b.action(this::cmd$_gtransform);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gtransform", Actor.class, EditSession.class, LocalSession.class, ResettableExtent.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("/tips", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"tips"));
            b.description(TextComponent.of("Toggle FAWE tips"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_tips);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "tips", Actor.class, LocalSession.class);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("/fast", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Toggle fast mode"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fastModePart));
            b.action(this::cmd$_fast);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(GeneralCommands.class, "fast", Actor.class, LocalSession.class, Boolean.class);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
        });
    }
    
    private int cmd$_limit(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "limit", Actor.class, LocalSession.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.limit(this.extract$actor(parameters), this.extract$session(parameters), this.extract$limit(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_timeout(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "timeout", Actor.class, LocalSession.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.timeout(this.extract$actor(parameters), this.extract$session(parameters), this.extract$limit2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_perf(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "perf", Actor.class, LocalSession.class, SideEffect.class, SideEffect.State.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.perf(this.extract$actor(parameters), this.extract$session(parameters), this.extract$sideEffect(parameters), this.extract$newState(parameters), this.extract$showInfoBox(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_reorder(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "reorderMode", Actor.class, LocalSession.class, EditSession.ReorderMode.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.reorderMode(this.extract$actor(parameters), this.extract$session(parameters), this.extract$reorderMode(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_drawsel(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "drawSelection", Player.class, LocalSession.class, Boolean.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.drawSelection(this.extract$player(parameters), this.extract$session(parameters), this.extract$drawSelection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_world(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "world", Actor.class, LocalSession.class, World.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.world(this.extract$actor(parameters), this.extract$session(parameters), this.extract$world(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_watchdog(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "watchdog", Actor.class, LocalSession.class, HookMode.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.watchdog(this.extract$actor(parameters), this.extract$session(parameters), this.extract$hookMode(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$gmask(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gmask", Actor.class, LocalSession.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.gmask(this.extract$actor(parameters), this.extract$session(parameters), this.extract$mask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$toggleplace(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "togglePlace", Actor.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.togglePlace(this.extract$actor(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$searchitem(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "searchItem", Actor.class, Boolean.TYPE, Boolean.TYPE, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.searchItem(this.extract$actor(parameters), this.extract$blocksOnly(parameters), this.extract$itemsOnly(parameters), this.extract$page(parameters), this.extract$query(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_gtexture(final CommandParameters parameters) throws WorldEditException, FileNotFoundException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gtexture", Actor.class, World.class, LocalSession.class, EditSession.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.gtexture(this.extract$actor(parameters), this.extract$worldArg(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_gsmask(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gsmask", Actor.class, LocalSession.class, EditSession.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.gsmask(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$maskOpt(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_gtransform(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "gtransform", Actor.class, EditSession.class, LocalSession.class, ResettableExtent.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.gtransform(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$session(parameters), this.extract$transform(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_tips(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "tips", Actor.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.tips(this.extract$actor(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_fast(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GeneralCommands.class, "fast", Actor.class, LocalSession.class, Boolean.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.fast(this.extract$actor(parameters), this.extract$session(parameters), this.extract$fastMode(parameters));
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
        return RegistrationUtil.requireOptional(GeneralCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)GeneralCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GeneralCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)GeneralCommandsRegistration.localSession_Key));
    }
    
    private Integer extract$limit(final CommandParameters parameters) {
        return this.limitPart.value(parameters).asSingle(GeneralCommandsRegistration.integer_Key);
    }
    
    private Integer extract$limit2(final CommandParameters parameters) {
        return this.limitPart2.value(parameters).asSingle(GeneralCommandsRegistration.integer_Key);
    }
    
    private SideEffect extract$sideEffect(final CommandParameters parameters) {
        return this.sideEffectPart.value(parameters).asSingle(GeneralCommandsRegistration.sideEffect_Key);
    }
    
    private SideEffect.State extract$newState(final CommandParameters parameters) {
        return this.newStatePart.value(parameters).asSingle(GeneralCommandsRegistration.state_Key);
    }
    
    private boolean extract$showInfoBox(final CommandParameters parameters) {
        return this.showInfoBoxPart.in(parameters);
    }
    
    private EditSession.ReorderMode extract$reorderMode(final CommandParameters parameters) {
        return this.reorderModePart.value(parameters).asSingle(GeneralCommandsRegistration.reorderMode_Key);
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GeneralCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)GeneralCommandsRegistration.player_Key));
    }
    
    private Boolean extract$drawSelection(final CommandParameters parameters) {
        return this.drawSelectionPart.value(parameters).asSingle(GeneralCommandsRegistration.boolean_Key);
    }
    
    private World extract$world(final CommandParameters parameters) {
        return this.worldPart.value(parameters).asSingle(GeneralCommandsRegistration.world_Key);
    }
    
    private HookMode extract$hookMode(final CommandParameters parameters) {
        return this.hookModePart.value(parameters).asSingle(GeneralCommandsRegistration.hookMode_Key);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(GeneralCommandsRegistration.mask_Key);
    }
    
    private boolean extract$blocksOnly(final CommandParameters parameters) {
        return this.blocksOnlyPart.in(parameters);
    }
    
    private boolean extract$itemsOnly(final CommandParameters parameters) {
        return this.itemsOnlyPart.in(parameters);
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(GeneralCommandsRegistration.integer_Key);
    }
    
    private List<String> extract$query(final CommandParameters parameters) {
        return (List<String>)this.queryPart.value(parameters).asMultiple(GeneralCommandsRegistration.string_Key);
    }
    
    private World extract$worldArg(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GeneralCommandsRegistration.world_Key, "worldArg", (Optional<World>)parameters.injectedValue((Key<T>)GeneralCommandsRegistration.world_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GeneralCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)GeneralCommandsRegistration.editSession_Key));
    }
    
    private List<String> extract$arguments(final CommandParameters parameters) {
        return (List<String>)this.argumentsPart.value(parameters).asMultiple(GeneralCommandsRegistration.string_Key);
    }
    
    private Mask extract$maskOpt(final CommandParameters parameters) {
        return this.maskOptPart.value(parameters).asSingle(GeneralCommandsRegistration.mask_Key);
    }
    
    private ResettableExtent extract$transform(final CommandParameters parameters) {
        return this.transformPart.value(parameters).asSingle(GeneralCommandsRegistration.resettableExtent_Key);
    }
    
    private Boolean extract$fastMode(final CommandParameters parameters) {
        return this.fastModePart.value(parameters).asSingle(GeneralCommandsRegistration.boolean_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        sideEffect_Key = Key.of(SideEffect.class);
        state_Key = Key.of(SideEffect.State.class);
        reorderMode_Key = Key.of(EditSession.ReorderMode.class);
        boolean_Key = Key.of(Boolean.class);
        world_Key = Key.of(World.class);
        hookMode_Key = Key.of(HookMode.class);
        mask_Key = Key.of(Mask.class);
        string_Key = Key.of(String.class);
        resettableExtent_Key = Key.of(ResettableExtent.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
        player_Key = Key.of(Player.class);
        editSession_Key = Key.of(EditSession.class);
    }
}
