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
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.util.Location;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class NavigationCommandsRegistration implements CommandRegistration<NavigationCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<Location> location_Key;
    private static final Key<Player> player_Key;
    private CommandManager commandManager;
    private NavigationCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument levelsPart;
    private final CommandArgument levelsPart2;
    private final CommandArgument clearancePart;
    private final NoArgCommandFlag forceFlightPart;
    private final NoArgCommandFlag forceGlassPart;
    private final CommandArgument posPart;
    private final NoArgCommandFlag forcePart;
    private final CommandArgument distancePart;
    
    private NavigationCommandsRegistration() {
        this.levelsPart = CommandParts.arg(TranslatableComponent.of("levels"), TextComponent.of("# of levels to ascend")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)NavigationCommandsRegistration.integer_Key)).build();
        this.levelsPart2 = CommandParts.arg(TranslatableComponent.of("levels"), TextComponent.of("# of levels to descend")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)NavigationCommandsRegistration.integer_Key)).build();
        this.clearancePart = CommandParts.arg(TranslatableComponent.of("clearance"), TextComponent.of("# of blocks to leave above you")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)NavigationCommandsRegistration.integer_Key)).build();
        this.forceFlightPart = CommandParts.flag('f', TextComponent.of("Force using flight to keep you still")).build();
        this.forceGlassPart = CommandParts.flag('g', TextComponent.of("Force using glass to keep you still")).build();
        this.posPart = CommandParts.arg(TranslatableComponent.of("pos"), TextComponent.of("Location to jump to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)NavigationCommandsRegistration.location_Key)).build();
        this.forcePart = CommandParts.flag('f', TextComponent.of("force teleport")).build();
        this.distancePart = CommandParts.arg(TranslatableComponent.of("distance"), TextComponent.of("Distance to go upwards")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)NavigationCommandsRegistration.integer_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static NavigationCommandsRegistration builder() {
        return new NavigationCommandsRegistration();
    }
    
    @Override
    public NavigationCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public NavigationCommandsRegistration containerInstance(final NavigationCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public NavigationCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public NavigationCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("unstuck", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"!", (Object)"/unstuck"));
            b.description(TextComponent.of("Escape from being stuck inside a block"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$unstuck);
            final Method commandMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "unstuck", Player.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("ascend", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"asc", (Object)"/asc", (Object)"/ascend"));
            b.description(TextComponent.of("Go up a floor"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.levelsPart));
            b.action(this::cmd$ascend);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "ascend", Player.class, Integer.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("descend", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"desc", (Object)"/desc", (Object)"/descend"));
            b.description(TextComponent.of("Go down a floor"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.levelsPart2));
            b.action(this::cmd$descend);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "descend", Player.class, Integer.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("ceil", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/ceil", (Object)"/ceiling"));
            b.description(TextComponent.of("Go to the ceiling"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.clearancePart, (Object)this.forceFlightPart, (Object)this.forceGlassPart));
            b.action(this::cmd$ceil);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "ceiling", Player.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("thru", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/thru"));
            b.description(TextComponent.of("Pass through walls"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$thru);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "thru", Player.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("jumpto", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"j", (Object)"/jumpto", (Object)"/j"));
            b.description(TextComponent.of("Teleport to a location"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.posPart, (Object)this.forcePart));
            b.action(this::cmd$jumpto);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "jumpTo", Player.class, Location.class, Boolean.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("up", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/up"));
            b.description(TextComponent.of("Go upwards some distance"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.distancePart, (Object)this.forceFlightPart, (Object)this.forceGlassPart));
            b.action(this::cmd$up);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(NavigationCommands.class, "up", Player.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
        });
    }
    
    private int cmd$unstuck(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "unstuck", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.unstuck(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$ascend(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "ascend", Player.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.ascend(this.extract$player(parameters), this.extract$levels(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$descend(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "descend", Player.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.descend(this.extract$player(parameters), this.extract$levels2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$ceil(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "ceiling", Player.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.ceiling(this.extract$player(parameters), this.extract$clearance(parameters), this.extract$forceFlight(parameters), this.extract$forceGlass(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$thru(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "thru", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.thru(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$jumpto(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "jumpTo", Player.class, Location.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.jumpTo(this.extract$player(parameters), this.extract$pos(parameters), this.extract$force(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$up(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(NavigationCommands.class, "up", Player.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.up(this.extract$player(parameters), this.extract$distance(parameters), this.extract$forceFlight(parameters), this.extract$forceGlass(parameters));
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
        return RegistrationUtil.requireOptional(NavigationCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)NavigationCommandsRegistration.player_Key));
    }
    
    private int extract$levels(final CommandParameters parameters) {
        return this.levelsPart.value(parameters).asSingle(NavigationCommandsRegistration.integer_Key);
    }
    
    private int extract$levels2(final CommandParameters parameters) {
        return this.levelsPart2.value(parameters).asSingle(NavigationCommandsRegistration.integer_Key);
    }
    
    private int extract$clearance(final CommandParameters parameters) {
        return this.clearancePart.value(parameters).asSingle(NavigationCommandsRegistration.integer_Key);
    }
    
    private boolean extract$forceFlight(final CommandParameters parameters) {
        return this.forceFlightPart.in(parameters);
    }
    
    private boolean extract$forceGlass(final CommandParameters parameters) {
        return this.forceGlassPart.in(parameters);
    }
    
    private Location extract$pos(final CommandParameters parameters) {
        return this.posPart.value(parameters).asSingle(NavigationCommandsRegistration.location_Key);
    }
    
    private boolean extract$force(final CommandParameters parameters) {
        return this.forcePart.in(parameters);
    }
    
    private int extract$distance(final CommandParameters parameters) {
        return this.distancePart.value(parameters).asSingle(NavigationCommandsRegistration.integer_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        location_Key = Key.of(Location.class);
        player_Key = Key.of(Player.class);
    }
}
