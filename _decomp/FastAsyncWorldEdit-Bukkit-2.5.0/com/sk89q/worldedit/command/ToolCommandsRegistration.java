// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import java.util.List;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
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
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.util.TreeGenerator;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class ToolCommandsRegistration implements CommandRegistration<ToolCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<TreeGenerator.TreeType> treeType_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private ToolCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument typePart;
    private final CommandArgument rangePart;
    private final CommandArgument maskPart;
    private final CommandArgument patternPart;
    private final CommandArgument patternPart2;
    private final CommandArgument rangePart2;
    private final CommandArgument primaryPart;
    private final CommandArgument secondaryPart;
    
    private ToolCommandsRegistration() {
        this.typePart = CommandParts.arg(TranslatableComponent.of("type"), TextComponent.of("Type of tree to generate")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"tree")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.treeType_Key)).build();
        this.rangePart = CommandParts.arg(TranslatableComponent.of("range"), TextComponent.of("The max range of the stack")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.integer_Key)).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask to stack until")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"!#existing")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.mask_Key)).build();
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to place")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.pattern_Key)).build();
        this.patternPart2 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern to flood fill")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.pattern_Key)).build();
        this.rangePart2 = CommandParts.arg(TranslatableComponent.of("range"), TextComponent.of("The range to perform the fill")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.integer_Key)).build();
        this.primaryPart = CommandParts.arg(TranslatableComponent.of("primary"), TextComponent.of("Pattern to set on left-click")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.pattern_Key)).build();
        this.secondaryPart = CommandParts.arg(TranslatableComponent.of("secondary"), TextComponent.of("Pattern to set on right-click")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ToolCommandsRegistration.pattern_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ToolCommandsRegistration builder() {
        return new ToolCommandsRegistration();
    }
    
    @Override
    public ToolCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ToolCommandsRegistration containerInstance(final ToolCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ToolCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public ToolCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("none", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"unbind"));
            b.description(TextComponent.of("Unbind a bound tool from your current item"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$none);
            final Method commandMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "none", Player.class, LocalSession.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("selwand", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/selwand"));
            b.description(TextComponent.of("Selection wand tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$selwand);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(ToolCommands.class, "selwand", Player.class, LocalSession.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("navwand", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/navwand"));
            b.description(TextComponent.of("Navigation wand tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$navwand);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(ToolCommands.class, "navwand", Player.class, LocalSession.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("info", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/info"));
            b.description(TextComponent.of("Block information tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$info);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(ToolCommands.class, "info", Player.class, LocalSession.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("inspect", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/inspect"));
            b.description(TextComponent.of("Inspect edits within a radius"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$inspect);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(ToolCommands.class, "inspectBrush", Player.class, LocalSession.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("tree", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/tree"));
            b.description(TextComponent.of("Tree generator tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.typePart));
            b.action(this::cmd$tree);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(ToolCommands.class, "tree", Player.class, LocalSession.class, TreeGenerator.TreeType.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("stacker", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Block stacker tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.rangePart, (Object)this.maskPart));
            b.action(this::cmd$stacker);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(ToolCommands.class, "stacker", Player.class, LocalSession.class, Integer.TYPE, Mask.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("repl", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/repl"));
            b.description(TextComponent.of("Block replacer tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$repl);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(ToolCommands.class, "repl", Player.class, LocalSession.class, Pattern.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("cycler", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/cycler"));
            b.description(TextComponent.of("Block data cycler tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$cycler);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(ToolCommands.class, "cycler", Player.class, LocalSession.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("floodfill", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"flood", (Object)"/flood", (Object)"/floodfill"));
            b.description(TextComponent.of("Flood fill tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.rangePart2));
            b.action(this::cmd$floodfill);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(ToolCommands.class, "floodFill", Player.class, LocalSession.class, Pattern.class, Integer.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("deltree", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/deltree"));
            b.description(TextComponent.of("Floating tree remover tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$deltree);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(ToolCommands.class, "deltree", Player.class, LocalSession.class);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("farwand", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/warwand"));
            b.description(TextComponent.of("Wand at a distance tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$farwand);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(ToolCommands.class, "farwand", Player.class, LocalSession.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("lrbuild", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/lrbuild"));
            b.description(TextComponent.of("Long-range building tool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.primaryPart, (Object)this.secondaryPart));
            b.action(this::cmd$lrbuild);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(ToolCommands.class, "longrangebuildtool", Player.class, LocalSession.class, Pattern.class, Pattern.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
        });
    }
    
    private int cmd$none(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "none", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.none(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$selwand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "selwand", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.selwand(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$navwand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "navwand", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.navwand(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$info(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "info", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.info(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$inspect(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "inspectBrush", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.inspectBrush(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$tree(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "tree", Player.class, LocalSession.class, TreeGenerator.TreeType.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.tree(this.extract$player(parameters), this.extract$session(parameters), this.extract$type(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$stacker(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "stacker", Player.class, LocalSession.class, Integer.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.stacker(this.extract$player(parameters), this.extract$session(parameters), this.extract$range(parameters), this.extract$mask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$repl(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "repl", Player.class, LocalSession.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.repl(this.extract$player(parameters), this.extract$session(parameters), this.extract$pattern(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$cycler(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "cycler", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cycler(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$floodfill(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "floodFill", Player.class, LocalSession.class, Pattern.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.floodFill(this.extract$player(parameters), this.extract$session(parameters), this.extract$pattern2(parameters), this.extract$range2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deltree(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "deltree", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deltree(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$farwand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "farwand", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.farwand(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$lrbuild(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ToolCommands.class, "longrangebuildtool", Player.class, LocalSession.class, Pattern.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.longrangebuildtool(this.extract$player(parameters), this.extract$session(parameters), this.extract$primary(parameters), this.extract$secondary(parameters));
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
        return RegistrationUtil.requireOptional(ToolCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)ToolCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ToolCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ToolCommandsRegistration.localSession_Key));
    }
    
    private TreeGenerator.TreeType extract$type(final CommandParameters parameters) {
        return this.typePart.value(parameters).asSingle(ToolCommandsRegistration.treeType_Key);
    }
    
    private int extract$range(final CommandParameters parameters) {
        return this.rangePart.value(parameters).asSingle(ToolCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(ToolCommandsRegistration.mask_Key);
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(ToolCommandsRegistration.pattern_Key);
    }
    
    private Pattern extract$pattern2(final CommandParameters parameters) {
        return this.patternPart2.value(parameters).asSingle(ToolCommandsRegistration.pattern_Key);
    }
    
    private int extract$range2(final CommandParameters parameters) {
        return this.rangePart2.value(parameters).asSingle(ToolCommandsRegistration.integer_Key);
    }
    
    private Pattern extract$primary(final CommandParameters parameters) {
        return this.primaryPart.value(parameters).asSingle(ToolCommandsRegistration.pattern_Key);
    }
    
    private Pattern extract$secondary(final CommandParameters parameters) {
        return this.secondaryPart.value(parameters).asSingle(ToolCommandsRegistration.pattern_Key);
    }
    
    static {
        treeType_Key = Key.of(TreeGenerator.TreeType.class);
        integer_Key = Key.of(Integer.class);
        mask_Key = Key.of(Mask.class);
        pattern_Key = Key.of(Pattern.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
