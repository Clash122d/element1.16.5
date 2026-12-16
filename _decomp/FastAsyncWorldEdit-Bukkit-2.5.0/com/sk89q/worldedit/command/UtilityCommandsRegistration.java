// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.internal.annotation.VertHeight;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.Direction;
import java.util.Optional;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.WorldEditException;
import java.io.IOException;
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
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.EntityRemover;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.function.pattern.Pattern;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class UtilityCommandsRegistration implements CommandRegistration<UtilityCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<Expression> expression_Key;
    private static final Key<BlockVector3> blockVector3_direction_Key;
    private static final Key<Double> double_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<Integer> integer_vertHeight_Key;
    private static final Key<EntityRemover> entityRemover_Key;
    private static final Key<String> string_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<World> world_Key;
    private CommandManager commandManager;
    private UtilityCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument minPart;
    private final CommandArgument maxPart;
    private final CommandArgument patternPart;
    private final CommandArgument radiusExpPart;
    private final CommandArgument depthPart;
    private final CommandArgument directionPart;
    private final CommandArgument depthPart2;
    private final CommandArgument radiusExpPart2;
    private final NoArgCommandFlag waterloggedPart;
    private final NoArgCommandFlag plantsPart;
    private final CommandArgument radiusPart;
    private final CommandArgument sizePart;
    private final CommandArgument heightPart;
    private final CommandArgument heightPart2;
    private final CommandArgument maskPart;
    private final CommandArgument radiusPart2;
    private final CommandArgument radiusPart3;
    private final CommandArgument fromPart;
    private final CommandArgument toPart;
    private final CommandArgument sizePart2;
    private final CommandArgument heightPart3;
    private final NoArgCommandFlag stackPart;
    private final CommandArgument sizePart3;
    private final CommandArgument heightPart4;
    private final CommandArgument sizePart4;
    private final CommandArgument heightPart5;
    private final NoArgCommandFlag convertCoarsePart;
    private final CommandArgument radiusPart4;
    private final CommandArgument radiusPart5;
    private final NoArgCommandFlag killPetsPart;
    private final NoArgCommandFlag killNpcsPart;
    private final NoArgCommandFlag killGolemsPart;
    private final NoArgCommandFlag killAnimalsPart;
    private final NoArgCommandFlag killAmbientPart;
    private final NoArgCommandFlag killWithNamePart;
    private final NoArgCommandFlag killFriendlyPart;
    private final NoArgCommandFlag killArmorStandsPart;
    private final NoArgCommandFlag killWaterPart;
    private final CommandArgument removerPart;
    private final CommandArgument radiusPart6;
    private final CommandArgument inputPart;
    private final NoArgCommandFlag listSubCommandsPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument commandPart;
    
    private UtilityCommandsRegistration() {
        this.minPart = CommandParts.arg(TranslatableComponent.of("min"), TextComponent.of("int")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"100")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.maxPart = CommandParts.arg(TranslatableComponent.of("max"), TextComponent.of("int")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"200")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The blocks to fill with")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.pattern_Key)).build();
        this.radiusExpPart = CommandParts.arg(TranslatableComponent.of("radiusExp"), TextComponent.of("The radius to fill in")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.expression_Key)).build();
        this.depthPart = CommandParts.arg(TranslatableComponent.of("depth"), TextComponent.of("The depth to fill")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("The direction to move")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"down")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.blockVector3_direction_Key)).build();
        this.depthPart2 = CommandParts.arg(TranslatableComponent.of("depth"), TextComponent.of("The depth to fill")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.radiusExpPart2 = CommandParts.arg(TranslatableComponent.of("radiusExp"), TextComponent.of("The radius to drain")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.expression_Key)).build();
        this.waterloggedPart = CommandParts.flag('w', TextComponent.of("Also un-waterlog blocks")).build();
        this.plantsPart = CommandParts.flag('p', TextComponent.of("Also remove water plants")).build();
        this.radiusPart = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to fix in")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.double_Key)).build();
        this.sizePart = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The apothem of the square to remove from")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.heightPart = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The maximum height above you to remove from")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.heightPart2 = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The maximum height below you to remove from")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask of blocks to remove")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.mask_Key)).build();
        this.radiusPart2 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the square to remove from")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"50")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.radiusPart3 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the square to remove in")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.fromPart = CommandParts.arg(TranslatableComponent.of("from"), TextComponent.of("The mask matching blocks to remove")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.mask_Key)).build();
        this.toPart = CommandParts.arg(TranslatableComponent.of("to"), TextComponent.of("The pattern of blocks to replace with")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.pattern_Key)).build();
        this.sizePart2 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The radius of the cylinder to snow in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.double_Key)).build();
        this.heightPart3 = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The height of the cylinder to snow in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"default-vertical-height")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_vertHeight_Key)).build();
        this.stackPart = CommandParts.flag('s', TextComponent.of("Stack snow layers")).build();
        this.sizePart3 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The radius of the cylinder to thaw in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.double_Key)).build();
        this.heightPart4 = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The height of the cylinder to thaw in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"default-vertical-height")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_vertHeight_Key)).build();
        this.sizePart4 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The radius of the cylinder to convert in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.double_Key)).build();
        this.heightPart5 = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The height of the cylinder to convert in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"default-vertical-height")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_vertHeight_Key)).build();
        this.convertCoarsePart = CommandParts.flag('f', TextComponent.of("Also convert coarse dirt")).build();
        this.radiusPart4 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the square to remove in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.radiusPart5 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("Radius to kill mobs in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.killPetsPart = CommandParts.flag('p', TextComponent.of("Also kill pets")).build();
        this.killNpcsPart = CommandParts.flag('n', TextComponent.of("Also kill NPCs")).build();
        this.killGolemsPart = CommandParts.flag('g', TextComponent.of("Also kill golems")).build();
        this.killAnimalsPart = CommandParts.flag('a', TextComponent.of("Also kill animals")).build();
        this.killAmbientPart = CommandParts.flag('b', TextComponent.of("Also kill ambient mobs")).build();
        this.killWithNamePart = CommandParts.flag('t', TextComponent.of("Also kill mobs with name tags")).build();
        this.killFriendlyPart = CommandParts.flag('f', TextComponent.of("Also kill all friendly mobs (Applies the flags `-abgnpt`)")).build();
        this.killArmorStandsPart = CommandParts.flag('r', TextComponent.of("Also destroy armor stands")).build();
        this.killWaterPart = CommandParts.flag('w', TextComponent.of("Also kill water mobs")).build();
        this.removerPart = CommandParts.arg(TranslatableComponent.of("remover"), TextComponent.of("The type of entity to remove")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.entityRemover_Key)).build();
        this.radiusPart6 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the cuboid to remove from")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.inputPart = CommandParts.arg(TranslatableComponent.of("input"), TextComponent.of("Expression to evaluate")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.string_Key)).variable(true).build();
        this.listSubCommandsPart = CommandParts.flag('s', TextComponent.of("List sub-commands of the given command, if applicable")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("The page to retrieve")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.integer_Key)).build();
        this.commandPart = CommandParts.arg(TranslatableComponent.of("command"), TextComponent.of("The command to retrieve help for")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)UtilityCommandsRegistration.string_Key)).variable(true).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static UtilityCommandsRegistration builder() {
        return new UtilityCommandsRegistration();
    }
    
    @Override
    public UtilityCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public UtilityCommandsRegistration containerInstance(final UtilityCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public UtilityCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public UtilityCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/macro", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generate or run a macro"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_macro);
            final Method commandMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "macro", Actor.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/heightmapinterface", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/hmi", (Object)"hmi"));
            b.description(TextComponent.of("Generate the heightmap interface: https://github.com/IntellectualSites/HeightMap"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.minPart, (Object)this.maxPart));
            b.action(this::cmd$_heightmapinterface);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "heightmapInterface", Actor.class, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/cancel", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"fcancel"));
            b.description(TextComponent.of("Cancel your current command"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_cancel);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "cancel", Player.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("/fill", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Fill a hole"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiusExpPart, (Object)this.depthPart, (Object)this.directionPart));
            b.action(this::cmd$_fill);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fill", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Expression.class, Integer.TYPE, BlockVector3.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("/fillr", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Fill a hole recursively"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiusExpPart, (Object)this.depthPart2));
            b.action(this::cmd$_fillr);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fillr", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Expression.class, Integer.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/drain", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Drain a pool"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusExpPart2, (Object)this.waterloggedPart, (Object)this.plantsPart));
            b.action(this::cmd$_drain);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "drain", Actor.class, LocalSession.class, EditSession.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("fixlava", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/fixlava"));
            b.description(TextComponent.of("Fix lava to be stationary"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart));
            b.action(this::cmd$fixlava);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fixLava", Actor.class, LocalSession.class, EditSession.class, Double.TYPE);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("fixwater", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/fixwater"));
            b.description(TextComponent.of("Fix water to be stationary"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart));
            b.action(this::cmd$fixwater);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fixWater", Actor.class, LocalSession.class, EditSession.class, Double.TYPE);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("removeabove", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/removeabove"));
            b.description(TextComponent.of("Remove blocks above your head."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart, (Object)this.heightPart));
            b.action(this::cmd$removeabove);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeAbove", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Integer.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("removebelow", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/removebelow"));
            b.description(TextComponent.of("Remove blocks below you."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart, (Object)this.heightPart2));
            b.action(this::cmd$removebelow);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeBelow", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Integer.class);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("removenear", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/removenear"));
            b.description(TextComponent.of("Remove blocks near you."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart, (Object)this.radiusPart2));
            b.action(this::cmd$removenear);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeNear", Actor.class, LocalSession.class, EditSession.class, Mask.class, Integer.TYPE);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("replacenear", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/replacenear"));
            b.description(TextComponent.of("Replace nearby blocks"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart3, (Object)this.fromPart, (Object)this.toPart));
            b.action(this::cmd$replacenear);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "replaceNear", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Mask.class, Pattern.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("snow", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/snow"));
            b.description(TextComponent.of("Simulates snow"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart2, (Object)this.heightPart3, (Object)this.stackPart));
            b.action(this::cmd$snow);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "snow", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("thaw", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/thaw"));
            b.description(TextComponent.of("Thaws the area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart3, (Object)this.heightPart4));
            b.action(this::cmd$thaw);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "thaw", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("green", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/green"));
            b.description(TextComponent.of("Converts dirt to grass blocks in the area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart4, (Object)this.heightPart5, (Object)this.convertCoarsePart));
            b.action(this::cmd$green);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "green", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
            return;
        });
        this.commandManager.register("extinguish", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/ex", (Object)"/ext", (Object)"/extinguish", (Object)"ex", (Object)"ext"));
            b.description(TextComponent.of("Extinguish nearby fire"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart4));
            b.action(this::cmd$extinguish);
            final Method commandMethod16 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "extinguish", Actor.class, LocalSession.class, EditSession.class, Integer.class);
            final Command.Condition condition16 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod16);
            b.condition(condition16);
            return;
        });
        this.commandManager.register("butcher", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/butcher"));
            b.description(TextComponent.of("Kill all or nearby mobs"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart5, (Object)this.killPetsPart, (Object)this.killNpcsPart, (Object)this.killGolemsPart, (Object)this.killAnimalsPart, (Object)this.killAmbientPart, (Object)this.killWithNamePart, (Object)this.killFriendlyPart, (Object)this.killArmorStandsPart, (Object)this.killWaterPart));
            b.action(this::cmd$butcher);
            final Method commandMethod17 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "butcher", Actor.class, Integer.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition17 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod17);
            b.condition(condition17);
            return;
        });
        this.commandManager.register("remove", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"rem", (Object)"rement", (Object)"/remove", (Object)"/rem", (Object)"/rement"));
            b.description(TextComponent.of("Remove all entities of a type"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.removerPart, (Object)this.radiusPart6));
            b.action(this::cmd$remove);
            final Method commandMethod18 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "remove", Actor.class, EntityRemover.class, Integer.TYPE);
            final Command.Condition condition18 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod18);
            b.condition(condition18);
            return;
        });
        this.commandManager.register("/calculate", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/calc", (Object)"/eval", (Object)"/evaluate", (Object)"/solve"));
            b.description(TextComponent.of("Evaluate a mathematical expression"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.inputPart));
            b.action(this::cmd$_calculate);
            final Method commandMethod19 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "calc", Actor.class, List.class);
            final Command.Condition condition19 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod19);
            b.condition(condition19);
            return;
        });
        this.commandManager.register("/help", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Displays help for WorldEdit commands"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.listSubCommandsPart, (Object)this.pagePart, (Object)this.commandPart));
            b.action(this::cmd$_help);
            final Method commandMethod20 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "help", Actor.class, Boolean.TYPE, Integer.TYPE, List.class);
            final Command.Condition condition20 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod20);
            b.condition(condition20);
            return;
        });
        this.commandManager.register("/confirm", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Confirm a command"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_confirm);
            final Method commandMethod21 = RegistrationUtil.getCommandMethod(UtilityCommands.class, "confirm", Actor.class);
            final Command.Condition condition21 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod21);
            b.condition(condition21);
        });
    }
    
    private int cmd$_macro(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "macro", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.macro(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_heightmapinterface(final CommandParameters parameters) throws IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "heightmapInterface", Actor.class, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.heightmapInterface(this.extract$actor(parameters), this.extract$min(parameters), this.extract$max(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_cancel(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "cancel", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cancel(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_fill(final CommandParameters parameters) throws WorldEditException, EvaluationException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fill", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Expression.class, Integer.TYPE, BlockVector3.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.fill(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radiusExp(parameters), this.extract$depth(parameters), this.extract$direction(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_fillr(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fillr", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Expression.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.fillr(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radiusExp(parameters), this.extract$depth2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_drain(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "drain", Actor.class, LocalSession.class, EditSession.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.drain(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$radiusExp2(parameters), this.extract$waterlogged(parameters), this.extract$plants(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$fixlava(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fixLava", Actor.class, LocalSession.class, EditSession.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.fixLava(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$radius(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$fixwater(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "fixWater", Actor.class, LocalSession.class, EditSession.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.fixWater(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$radius(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$removeabove(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeAbove", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.removeAbove(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size(parameters), this.extract$height(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$removebelow(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeBelow", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.removeBelow(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size(parameters), this.extract$height2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$removenear(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "removeNear", Actor.class, LocalSession.class, EditSession.class, Mask.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.removeNear(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$mask(parameters), this.extract$radius2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$replacenear(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "replaceNear", Actor.class, World.class, LocalSession.class, EditSession.class, Integer.TYPE, Mask.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.replaceNear(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$radius3(parameters), this.extract$from(parameters), this.extract$to(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$snow(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "snow", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.snow(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size2(parameters), this.extract$height3(parameters), this.extract$stack(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$thaw(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "thaw", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.thaw(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size3(parameters), this.extract$height4(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$green(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "green", Actor.class, LocalSession.class, EditSession.class, Double.TYPE, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.green(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size4(parameters), this.extract$height5(parameters), this.extract$convertCoarse(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$extinguish(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "extinguish", Actor.class, LocalSession.class, EditSession.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.extinguish(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$radius4(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$butcher(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "butcher", Actor.class, Integer.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.butcher(this.extract$actor(parameters), this.extract$radius5(parameters), this.extract$killPets(parameters), this.extract$killNpcs(parameters), this.extract$killGolems(parameters), this.extract$killAnimals(parameters), this.extract$killAmbient(parameters), this.extract$killWithName(parameters), this.extract$killFriendly(parameters), this.extract$killArmorStands(parameters), this.extract$killWater(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$remove(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "remove", Actor.class, EntityRemover.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.remove(this.extract$actor(parameters), this.extract$remover(parameters), this.extract$radius6(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_calculate(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "calc", Actor.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.calc(this.extract$actor(parameters), this.extract$input(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_help(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "help", Actor.class, Boolean.TYPE, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.help(this.extract$actor(parameters), this.extract$listSubCommands(parameters), this.extract$page(parameters), this.extract$command(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_confirm(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(UtilityCommands.class, "confirm", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.confirm(this.extract$actor(parameters));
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
        return RegistrationUtil.requireOptional(UtilityCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)UtilityCommandsRegistration.actor_Key));
    }
    
    private int extract$min(final CommandParameters parameters) {
        return this.minPart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private int extract$max(final CommandParameters parameters) {
        return this.maxPart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(UtilityCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)UtilityCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(UtilityCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)UtilityCommandsRegistration.localSession_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(UtilityCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)UtilityCommandsRegistration.editSession_Key));
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(UtilityCommandsRegistration.pattern_Key);
    }
    
    private Expression extract$radiusExp(final CommandParameters parameters) {
        return this.radiusExpPart.value(parameters).asSingle(UtilityCommandsRegistration.expression_Key);
    }
    
    private int extract$depth(final CommandParameters parameters) {
        return this.depthPart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private BlockVector3 extract$direction(final CommandParameters parameters) {
        return this.directionPart.value(parameters).asSingle(UtilityCommandsRegistration.blockVector3_direction_Key);
    }
    
    private Integer extract$depth2(final CommandParameters parameters) {
        return this.depthPart2.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Expression extract$radiusExp2(final CommandParameters parameters) {
        return this.radiusExpPart2.value(parameters).asSingle(UtilityCommandsRegistration.expression_Key);
    }
    
    private boolean extract$waterlogged(final CommandParameters parameters) {
        return this.waterloggedPart.in(parameters);
    }
    
    private boolean extract$plants(final CommandParameters parameters) {
        return this.plantsPart.in(parameters);
    }
    
    private double extract$radius(final CommandParameters parameters) {
        return this.radiusPart.value(parameters).asSingle(UtilityCommandsRegistration.double_Key);
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(UtilityCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)UtilityCommandsRegistration.world_Key));
    }
    
    private int extract$size(final CommandParameters parameters) {
        return this.sizePart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Integer extract$height(final CommandParameters parameters) {
        return this.heightPart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Integer extract$height2(final CommandParameters parameters) {
        return this.heightPart2.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(UtilityCommandsRegistration.mask_Key);
    }
    
    private int extract$radius2(final CommandParameters parameters) {
        return this.radiusPart2.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private int extract$radius3(final CommandParameters parameters) {
        return this.radiusPart3.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Mask extract$from(final CommandParameters parameters) {
        return this.fromPart.value(parameters).asSingle(UtilityCommandsRegistration.mask_Key);
    }
    
    private Pattern extract$to(final CommandParameters parameters) {
        return this.toPart.value(parameters).asSingle(UtilityCommandsRegistration.pattern_Key);
    }
    
    private double extract$size2(final CommandParameters parameters) {
        return this.sizePart2.value(parameters).asSingle(UtilityCommandsRegistration.double_Key);
    }
    
    private int extract$height3(final CommandParameters parameters) {
        return this.heightPart3.value(parameters).asSingle(UtilityCommandsRegistration.integer_vertHeight_Key);
    }
    
    private boolean extract$stack(final CommandParameters parameters) {
        return this.stackPart.in(parameters);
    }
    
    private double extract$size3(final CommandParameters parameters) {
        return this.sizePart3.value(parameters).asSingle(UtilityCommandsRegistration.double_Key);
    }
    
    private int extract$height4(final CommandParameters parameters) {
        return this.heightPart4.value(parameters).asSingle(UtilityCommandsRegistration.integer_vertHeight_Key);
    }
    
    private double extract$size4(final CommandParameters parameters) {
        return this.sizePart4.value(parameters).asSingle(UtilityCommandsRegistration.double_Key);
    }
    
    private int extract$height5(final CommandParameters parameters) {
        return this.heightPart5.value(parameters).asSingle(UtilityCommandsRegistration.integer_vertHeight_Key);
    }
    
    private boolean extract$convertCoarse(final CommandParameters parameters) {
        return this.convertCoarsePart.in(parameters);
    }
    
    private Integer extract$radius4(final CommandParameters parameters) {
        return this.radiusPart4.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private Integer extract$radius5(final CommandParameters parameters) {
        return this.radiusPart5.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private boolean extract$killPets(final CommandParameters parameters) {
        return this.killPetsPart.in(parameters);
    }
    
    private boolean extract$killNpcs(final CommandParameters parameters) {
        return this.killNpcsPart.in(parameters);
    }
    
    private boolean extract$killGolems(final CommandParameters parameters) {
        return this.killGolemsPart.in(parameters);
    }
    
    private boolean extract$killAnimals(final CommandParameters parameters) {
        return this.killAnimalsPart.in(parameters);
    }
    
    private boolean extract$killAmbient(final CommandParameters parameters) {
        return this.killAmbientPart.in(parameters);
    }
    
    private boolean extract$killWithName(final CommandParameters parameters) {
        return this.killWithNamePart.in(parameters);
    }
    
    private boolean extract$killFriendly(final CommandParameters parameters) {
        return this.killFriendlyPart.in(parameters);
    }
    
    private boolean extract$killArmorStands(final CommandParameters parameters) {
        return this.killArmorStandsPart.in(parameters);
    }
    
    private boolean extract$killWater(final CommandParameters parameters) {
        return this.killWaterPart.in(parameters);
    }
    
    private EntityRemover extract$remover(final CommandParameters parameters) {
        return this.removerPart.value(parameters).asSingle(UtilityCommandsRegistration.entityRemover_Key);
    }
    
    private int extract$radius6(final CommandParameters parameters) {
        return this.radiusPart6.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private List<String> extract$input(final CommandParameters parameters) {
        return (List<String>)this.inputPart.value(parameters).asMultiple(UtilityCommandsRegistration.string_Key);
    }
    
    private boolean extract$listSubCommands(final CommandParameters parameters) {
        return this.listSubCommandsPart.in(parameters);
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(UtilityCommandsRegistration.integer_Key);
    }
    
    private List<String> extract$command(final CommandParameters parameters) {
        return (List<String>)this.commandPart.value(parameters).asMultiple(UtilityCommandsRegistration.string_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        pattern_Key = Key.of(Pattern.class);
        expression_Key = Key.of(Expression.class);
        blockVector3_direction_Key = Key.of(BlockVector3.class, Direction.class);
        double_Key = Key.of(Double.class);
        mask_Key = Key.of(Mask.class);
        integer_vertHeight_Key = Key.of(Integer.class, VertHeight.class);
        entityRemover_Key = Key.of(EntityRemover.class);
        string_Key = Key.of(String.class);
        actor_Key = Key.of(Actor.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
        editSession_Key = Key.of(EditSession.class);
        world_Key = Key.of(World.class);
    }
}
