// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import java.util.List;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import com.fastasyncworldedit.core.command.tool.scroll.Scroll;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class ToolUtilCommandsRegistration implements CommandRegistration<ToolUtilCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Mask> mask_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Boolean> boolean_Key;
    private static final Key<String> string_Key;
    private static final Key<Scroll.Action> action_Key;
    private static final Key<ResettableExtent> resettableExtent_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Arguments> arguments_Key;
    private static final Key<EditSession> editSession_Key;
    private CommandManager commandManager;
    private ToolUtilCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final NoArgCommandFlag offHandPart;
    private final CommandArgument maskOptPart;
    private final CommandArgument patternPart;
    private final CommandArgument rangePart;
    private final CommandArgument sizePart;
    private final CommandArgument maskOptPart2;
    private final CommandArgument superPickaxePart;
    private final CommandArgument commandStrPart;
    private final CommandArgument modePart;
    private final CommandArgument offsetPart;
    private final CommandArgument modePart2;
    private final CommandArgument commandStrPart2;
    private final CommandArgument maskArgPart;
    private final CommandArgument transformPart;
    
    private ToolUtilCommandsRegistration() {
        this.offHandPart = CommandParts.flag('h', TextComponent.of("Whether the offhand should be considered or not")).build();
        this.maskOptPart = CommandParts.arg(TranslatableComponent.of("maskOpt"), TextComponent.of("The destination mask")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.mask_Key)).build();
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.pattern_Key)).build();
        this.rangePart = CommandParts.arg(TranslatableComponent.of("range"), TextComponent.of("The range of the brush")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.integer_Key)).build();
        this.sizePart = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The size of the brush")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.integer_Key)).build();
        this.maskOptPart2 = CommandParts.arg(TranslatableComponent.of("maskOpt"), TextComponent.of("The trace mask to set")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.mask_Key)).build();
        this.superPickaxePart = CommandParts.arg(TranslatableComponent.of("superPickaxe"), TextComponent.of("The new super pickaxe state")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.boolean_Key)).build();
        this.commandStrPart = CommandParts.arg(TranslatableComponent.of("commandStr"), TextComponent.of("The brush command")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.string_Key)).variable(true).build();
        this.modePart = CommandParts.arg(TranslatableComponent.of("mode"), TextComponent.of("int")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.integer_Key)).build();
        this.offsetPart = CommandParts.arg(TranslatableComponent.of("offset"), TextComponent.of("offset")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.integer_Key)).build();
        this.modePart2 = CommandParts.arg(TranslatableComponent.of("mode"), TextComponent.of("Target Modes")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"none")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.action_Key)).build();
        this.commandStrPart2 = CommandParts.arg(TranslatableComponent.of("commandStr"), TextComponent.of("The scroll action")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.string_Key)).variable(true).build();
        this.maskArgPart = CommandParts.arg(TranslatableComponent.of("maskArg"), TextComponent.of("The destination mask")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.mask_Key)).build();
        this.transformPart = CommandParts.arg(TranslatableComponent.of("transform"), TextComponent.of("The transform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolUtilCommandsRegistration.resettableExtent_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ToolUtilCommandsRegistration builder() {
        return new ToolUtilCommandsRegistration();
    }
    
    @Override
    public ToolUtilCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ToolUtilCommandsRegistration containerInstance(final ToolUtilCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ToolUtilCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public ToolUtilCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("mask", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/mask"));
            b.description(TextComponent.of("Set the brush destination mask"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.offHandPart, (Object)this.maskOptPart));
            b.action(this::cmd$mask);
            final Method commandMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "mask", Player.class, LocalSession.class, Boolean.TYPE, Mask.class, Arguments.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("material", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"mat", (Object)"/material", (Object)"pattern"));
            b.description(TextComponent.of("Set the brush material"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.offHandPart));
            b.action(this::cmd$material);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "material", Player.class, LocalSession.class, Pattern.class, Boolean.TYPE, Arguments.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("range", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/range"));
            b.description(TextComponent.of("Set the brush range"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.rangePart));
            b.action(this::cmd$range);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "range", Player.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("size", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set the brush size"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart));
            b.action(this::cmd$size);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "size", Player.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("tracemask", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"tarmask", (Object)"tm", (Object)"targetmask"));
            b.description(TextComponent.of("Set the mask used to stop tool traces"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskOptPart2));
            b.action(this::cmd$tracemask);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "traceMask", Player.class, LocalSession.class, Mask.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)","));
            b.description(TextComponent.of("Toggle the super pickaxe function"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.superPickaxePart));
            b.action(this::cmd$_);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "togglePickaxe", Player.class, LocalSession.class, Boolean.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("primary", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/primary"));
            b.description(TextComponent.of("Set the right click brush"));
            b.footer(TextComponent.of("Set the right click brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.commandStrPart));
            b.action(this::cmd$primary);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "primary", Player.class, LocalSession.class, List.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("secondary", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/secondary"));
            b.description(TextComponent.of("Set the left click brush"));
            b.footer(TextComponent.of("Set the left click brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.commandStrPart));
            b.action(this::cmd$secondary);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "secondary", Player.class, LocalSession.class, List.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("target", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"tar", (Object)"/target", (Object)"/tar"));
            b.description(TextComponent.of("Toggle between different target modes"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.modePart));
            b.action(this::cmd$target);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "target", Player.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("targetoffset", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"to"));
            b.description(TextComponent.of("Set the targeting mask"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.offsetPart));
            b.action(this::cmd$targetoffset);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "targetOffset", Player.class, EditSession.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("scroll", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Toggle between different target modes"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.offHandPart, (Object)this.modePart2, (Object)this.commandStrPart2));
            b.action(this::cmd$scroll);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "scroll", Player.class, EditSession.class, LocalSession.class, Boolean.TYPE, Scroll.Action.class, List.class);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("smask", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/smask", (Object)"/sourcemask", (Object)"sourcemask"));
            b.description(TextComponent.of("Set the brush source mask"));
            b.footer(TextComponent.of("Set the brush source mask"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskArgPart, (Object)this.offHandPart));
            b.action(this::cmd$smask);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "smask", Player.class, LocalSession.class, EditSession.class, Mask.class, Boolean.TYPE, Arguments.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("transform", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/transform"));
            b.description(TextComponent.of("Set the brush transform"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.transformPart, (Object)this.offHandPart));
            b.action(this::cmd$transform);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "transform", Player.class, LocalSession.class, EditSession.class, ResettableExtent.class, Boolean.TYPE, Arguments.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
        });
    }
    
    private int cmd$mask(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "mask", Player.class, LocalSession.class, Boolean.TYPE, Mask.class, Arguments.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.mask(this.extract$player(parameters), this.extract$session(parameters), this.extract$offHand(parameters), this.extract$maskOpt(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$material(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "material", Player.class, LocalSession.class, Pattern.class, Boolean.TYPE, Arguments.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.material(this.extract$player(parameters), this.extract$session(parameters), this.extract$pattern(parameters), this.extract$offHand(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$range(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "range", Player.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.range(this.extract$player(parameters), this.extract$session(parameters), this.extract$range(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$size(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "size", Player.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.size(this.extract$player(parameters), this.extract$session(parameters), this.extract$size(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$tracemask(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "traceMask", Player.class, LocalSession.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.traceMask(this.extract$player(parameters), this.extract$session(parameters), this.extract$maskOpt2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "togglePickaxe", Player.class, LocalSession.class, Boolean.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.togglePickaxe(this.extract$player(parameters), this.extract$session(parameters), this.extract$superPickaxe(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$primary(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "primary", Player.class, LocalSession.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.primary(this.extract$player(parameters), this.extract$session(parameters), this.extract$commandStr(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$secondary(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "secondary", Player.class, LocalSession.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.secondary(this.extract$player(parameters), this.extract$session(parameters), this.extract$commandStr(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$target(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "target", Player.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.target(this.extract$player(parameters), this.extract$session(parameters), this.extract$mode(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$targetoffset(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "targetOffset", Player.class, EditSession.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.targetOffset(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$session(parameters), this.extract$offset(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$scroll(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "scroll", Player.class, EditSession.class, LocalSession.class, Boolean.TYPE, Scroll.Action.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.scroll(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$session(parameters), this.extract$offHand(parameters), this.extract$mode2(parameters), this.extract$commandStr2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$smask(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "smask", Player.class, LocalSession.class, EditSession.class, Mask.class, Boolean.TYPE, Arguments.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.smask(this.extract$player(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$maskArg(parameters), this.extract$offHand(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$transform(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolUtilCommands.class, "transform", Player.class, LocalSession.class, EditSession.class, ResettableExtent.class, Boolean.TYPE, Arguments.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.transform(this.extract$player(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$transform(parameters), this.extract$offHand(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ToolUtilCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)ToolUtilCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ToolUtilCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ToolUtilCommandsRegistration.localSession_Key));
    }
    
    private boolean extract$offHand(final CommandParameters parameters) {
        return this.offHandPart.in(parameters);
    }
    
    private Mask extract$maskOpt(final CommandParameters parameters) {
        return this.maskOptPart.value(parameters).asSingle(ToolUtilCommandsRegistration.mask_Key);
    }
    
    private Arguments extract$arguments(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ToolUtilCommandsRegistration.arguments_Key, "arguments", (Optional<Arguments>)parameters.injectedValue((Key<T>)ToolUtilCommandsRegistration.arguments_Key));
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(ToolUtilCommandsRegistration.pattern_Key);
    }
    
    private int extract$range(final CommandParameters parameters) {
        return this.rangePart.value(parameters).asSingle(ToolUtilCommandsRegistration.integer_Key);
    }
    
    private int extract$size(final CommandParameters parameters) {
        return this.sizePart.value(parameters).asSingle(ToolUtilCommandsRegistration.integer_Key);
    }
    
    private Mask extract$maskOpt2(final CommandParameters parameters) {
        return this.maskOptPart2.value(parameters).asSingle(ToolUtilCommandsRegistration.mask_Key);
    }
    
    private Boolean extract$superPickaxe(final CommandParameters parameters) {
        return this.superPickaxePart.value(parameters).asSingle(ToolUtilCommandsRegistration.boolean_Key);
    }
    
    private List<String> extract$commandStr(final CommandParameters parameters) {
        return (List<String>)this.commandStrPart.value(parameters).asMultiple(ToolUtilCommandsRegistration.string_Key);
    }
    
    private int extract$mode(final CommandParameters parameters) {
        return this.modePart.value(parameters).asSingle(ToolUtilCommandsRegistration.integer_Key);
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ToolUtilCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)ToolUtilCommandsRegistration.editSession_Key));
    }
    
    private int extract$offset(final CommandParameters parameters) {
        return this.offsetPart.value(parameters).asSingle(ToolUtilCommandsRegistration.integer_Key);
    }
    
    private Scroll.Action extract$mode2(final CommandParameters parameters) {
        return this.modePart2.value(parameters).asSingle(ToolUtilCommandsRegistration.action_Key);
    }
    
    private List<String> extract$commandStr2(final CommandParameters parameters) {
        return (List<String>)this.commandStrPart2.value(parameters).asMultiple(ToolUtilCommandsRegistration.string_Key);
    }
    
    private Mask extract$maskArg(final CommandParameters parameters) {
        return this.maskArgPart.value(parameters).asSingle(ToolUtilCommandsRegistration.mask_Key);
    }
    
    private ResettableExtent extract$transform(final CommandParameters parameters) {
        return this.transformPart.value(parameters).asSingle(ToolUtilCommandsRegistration.resettableExtent_Key);
    }
    
    static {
        mask_Key = Key.of(Mask.class);
        pattern_Key = Key.of(Pattern.class);
        integer_Key = Key.of(Integer.class);
        boolean_Key = Key.of(Boolean.class);
        string_Key = Key.of(String.class);
        action_Key = Key.of(Scroll.Action.class);
        resettableExtent_Key = Key.of(ResettableExtent.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
        arguments_Key = Key.of(Arguments.class);
        editSession_Key = Key.of(EditSession.class);
    }
}
