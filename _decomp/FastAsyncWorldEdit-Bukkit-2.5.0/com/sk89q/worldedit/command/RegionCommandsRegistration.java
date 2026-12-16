// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.internal.annotation.Offset;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.Direction;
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
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.pattern.Pattern;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class RegionCommandsRegistration implements CommandRegistration<RegionCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Pattern> pattern_Key;
    private static final Key<Double> double_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<BlockVector3> blockVector3_directionIncludeDiagonalstrue_Key;
    private static final Key<BlockStateHolder> blockStateHolder_Key;
    private static final Key<Integer> integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_REGION_Key;
    private static final Key<BlockVector3> blockVector3_offset_Key;
    private static final Key<Long> long_Key;
    private static final Key<BiomeType> biomeType_Key;
    private static final Key<String> string_Key;
    private static final Key<TreeGenerator.TreeType> treeType_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<Region> region_selection_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Player> player_Key;
    private static final Key<World> world_Key;
    private CommandManager commandManager;
    private RegionCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument patternPart;
    private final CommandArgument testValuePart;
    private final CommandArgument patternPart2;
    private final CommandArgument thicknessPart;
    private final NoArgCommandFlag shellPart;
    private final CommandArgument thicknessPart2;
    private final CommandArgument fromPart;
    private final CommandArgument toPart;
    private final CommandArgument patternPart3;
    private final CommandArgument patternArgPart;
    private final CommandArgument iterationsPart;
    private final CommandArgument maskPart;
    private final ArgAcceptingCommandFlag snowBlockCountPart;
    private final ArgAcceptingCommandFlag maskPart2;
    private final CommandArgument countPart;
    private final CommandArgument directionPart;
    private final CommandArgument replacePart;
    private final NoArgCommandFlag moveSelectionPart;
    private final NoArgCommandFlag ignoreAirBlocksPart;
    private final NoArgCommandFlag copyEntitiesPart;
    private final NoArgCommandFlag copyBiomesPart;
    private final ArgAcceptingCommandFlag maskPart3;
    private final CommandArgument replacePart2;
    private final NoArgCommandFlag notFullHeightPart;
    private final CommandArgument countPart2;
    private final CommandArgument directionPart2;
    private final NoArgCommandFlag moveSelectionPart2;
    private final CommandArgument seedPart;
    private final NoArgCommandFlag regenBiomesPart;
    private final NoArgCommandFlag randomSeedPart;
    private final CommandArgument biomeTypePart;
    private final CommandArgument expressionPart;
    private final NoArgCommandFlag useRawCoordsPart;
    private final NoArgCommandFlag offsetPart;
    private final NoArgCommandFlag offsetCenterPart;
    private final CommandArgument thicknessPart3;
    private final CommandArgument patternPart4;
    private final ArgAcceptingCommandFlag maskPart4;
    private final CommandArgument typePart;
    private final CommandArgument densityPart;
    
    private RegionCommandsRegistration() {
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to set")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.testValuePart = CommandParts.arg(TranslatableComponent.of("testValue"), TextComponent.of("test")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.double_Key)).build();
        this.patternPart2 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to place")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.thicknessPart = CommandParts.arg(TranslatableComponent.of("thickness"), TextComponent.of("The thickness of the line")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.shellPart = CommandParts.flag('h', TextComponent.of("Generate only a shell")).build();
        this.thicknessPart2 = CommandParts.arg(TranslatableComponent.of("thickness"), TextComponent.of("The thickness of the curve")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.fromPart = CommandParts.arg(TranslatableComponent.of("from"), TextComponent.of("The mask representing blocks to replace")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.mask_Key)).build();
        this.toPart = CommandParts.arg(TranslatableComponent.of("to"), TextComponent.of("The pattern of blocks to replace with")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.patternPart3 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to overlay")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.patternArgPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to lay")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.iterationsPart = CommandParts.arg(TranslatableComponent.of("iterations"), TextComponent.of("# of iterations to perform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask of blocks to use as the height map")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.mask_Key)).build();
        this.snowBlockCountPart = CommandParts.flag('l', TextComponent.of("Set the amount of snow blocks under the snow")).withRequiredArg().argNamed(TranslatableComponent.of("snowBlockCount")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.maskPart2 = CommandParts.flag('m', TextComponent.of("The mask of blocks to use as the height map")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.mask_Key)).build();
        this.countPart = CommandParts.arg(TranslatableComponent.of("count"), TextComponent.of("# of blocks to move")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("The direction to move")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"me")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.blockVector3_directionIncludeDiagonalstrue_Key)).build();
        this.replacePart = CommandParts.arg(TranslatableComponent.of("replace"), TextComponent.of("The pattern of blocks to leave")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"air")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.moveSelectionPart = CommandParts.flag('s', TextComponent.of("Shift the selection to the target location")).build();
        this.ignoreAirBlocksPart = CommandParts.flag('a', TextComponent.of("Ignore air blocks")).build();
        this.copyEntitiesPart = CommandParts.flag('e', TextComponent.of("Also copy entities")).build();
        this.copyBiomesPart = CommandParts.flag('b', TextComponent.of("Also copy biomes")).build();
        this.maskPart3 = CommandParts.flag('m', TextComponent.of("Set the include mask, non-matching blocks become air")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.mask_Key)).build();
        this.replacePart2 = CommandParts.arg(TranslatableComponent.of("replace"), TextComponent.of("BlockStateHolder")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"air")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.blockStateHolder_Key)).build();
        this.notFullHeightPart = CommandParts.flag('m', TextComponent.of("Only fall within the vertical selection")).build();
        this.countPart2 = CommandParts.arg(TranslatableComponent.of("count"), TextComponent.of("# of copies to stack")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_REGION_Key)).build();
        this.directionPart2 = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("How far to move the contents each stack")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"forward")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.blockVector3_offset_Key)).build();
        this.moveSelectionPart2 = CommandParts.flag('s', TextComponent.of("Shift the selection to the last stacked copy")).build();
        this.seedPart = CommandParts.arg(TranslatableComponent.of("seed"), TextComponent.of("The seed to regenerate with, otherwise uses world seed")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.long_Key)).build();
        this.regenBiomesPart = CommandParts.flag('b', TextComponent.of("Regenerate biomes as well")).build();
        this.randomSeedPart = CommandParts.flag('r', TextComponent.of("If the seed should be randomized")).build();
        this.biomeTypePart = CommandParts.arg(TranslatableComponent.of("biomeType"), TextComponent.of("Biome to apply for this regeneration (only works in overworld)")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.biomeType_Key)).build();
        this.expressionPart = CommandParts.arg(TranslatableComponent.of("expression"), TextComponent.of("The expression to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.string_Key)).variable(true).build();
        this.useRawCoordsPart = CommandParts.flag('r', TextComponent.of("Use the game's coordinate origin")).build();
        this.offsetPart = CommandParts.flag('o', TextComponent.of("Use the placement's coordinate origin")).build();
        this.offsetCenterPart = CommandParts.flag('c', TextComponent.of("Use the selection's center as origin")).build();
        this.thicknessPart3 = CommandParts.arg(TranslatableComponent.of("thickness"), TextComponent.of("Thickness of the shell to leave")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.integer_Key)).build();
        this.patternPart4 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to replace the hollowed area with")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"air")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.pattern_Key)).build();
        this.maskPart4 = CommandParts.flag('m', TextComponent.of("Mask to hollow with")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.mask_Key)).build();
        this.typePart = CommandParts.arg(TranslatableComponent.of("type"), TextComponent.of("The type of tree to place")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"tree")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.treeType_Key)).build();
        this.densityPart = CommandParts.arg(TranslatableComponent.of("density"), TextComponent.of("The density of the forest")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)RegionCommandsRegistration.double_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static RegionCommandsRegistration builder() {
        return new RegionCommandsRegistration();
    }
    
    @Override
    public RegionCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public RegionCommandsRegistration containerInstance(final RegionCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public RegionCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public RegionCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/set", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Sets all the blocks in the region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$_set);
            final Method commandMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "set", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/air", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/0"));
            b.description(TextComponent.of("Sets all the blocks in the region to air"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_air);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(RegionCommands.class, "air", Actor.class, EditSession.class, Region.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/test", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("test region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.testValuePart));
            b.action(this::cmd$_test);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(RegionCommands.class, "test", Actor.class, EditSession.class, Double.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("/fixlighting", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Get the light at a position"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_fixlighting);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(RegionCommands.class, "fixLighting", Actor.class, LocalSession.class, Region.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("/removelighting", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/removelight"));
            b.description(TextComponent.of("Removing lighting in a selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_removelighting);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(RegionCommands.class, "removeLighting", Actor.class, LocalSession.class, Region.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/nbtinfo", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/nbt"));
            b.description(TextComponent.of("View nbt info for a block"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_nbtinfo);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(RegionCommands.class, "nbtinfo", Player.class, EditSession.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("/setblocklight", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/setlight"));
            b.description(TextComponent.of("Set block lighting in a selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_setblocklight);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(RegionCommands.class, "setlighting", Actor.class, EditSession.class, Region.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("/setskylight", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set sky lighting in a selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_setskylight);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(RegionCommands.class, "setskylighting", Actor.class, Region.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("/line", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Draws line segments between cuboid selection corners or convex polyhedral selection vertices"));
            b.footer(TextComponent.of("Can only be used with a cuboid selection or a convex polyhedral selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.thicknessPart, (Object)this.shellPart));
            b.action(this::cmd$_line);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(RegionCommands.class, "line", Actor.class, EditSession.class, Region.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("/curve", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Draws a spline through selected points"));
            b.footer(TextComponent.of("Can only be used with a convex polyhedral selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.thicknessPart2, (Object)this.shellPart));
            b.action(this::cmd$_curve);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(RegionCommands.class, "curve", Actor.class, EditSession.class, Region.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("/replace", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/re", (Object)"/rep"));
            b.description(TextComponent.of("Replace all blocks in the selection with another"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fromPart, (Object)this.toPart));
            b.action(this::cmd$_replace);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(RegionCommands.class, "replace", Actor.class, EditSession.class, Region.class, Mask.class, Pattern.class);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("/overlay", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set a block on top of blocks in the region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart3));
            b.action(this::cmd$_overlay);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(RegionCommands.class, "overlay", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("/lay", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set the top block in the region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternArgPart));
            b.action(this::cmd$_lay);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(RegionCommands.class, "lay", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("/center", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/middle"));
            b.description(TextComponent.of("Set the center block(s)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$_center);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(RegionCommands.class, "center", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("/naturalize", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("3 layers of dirt on top then rock below"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_naturalize);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(RegionCommands.class, "naturalize", Actor.class, EditSession.class, Region.class);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
            return;
        });
        this.commandManager.register("/walls", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Build the four sides of the selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$_walls);
            final Method commandMethod16 = RegistrationUtil.getCommandMethod(RegionCommands.class, "walls", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition16 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod16);
            b.condition(condition16);
            return;
        });
        this.commandManager.register("/faces", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/outline"));
            b.description(TextComponent.of("Build the walls, ceiling, and floor of a selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart));
            b.action(this::cmd$_faces);
            final Method commandMethod17 = RegistrationUtil.getCommandMethod(RegionCommands.class, "faces", Actor.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition17 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod17);
            b.condition(condition17);
            return;
        });
        this.commandManager.register("/smooth", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Smooth the elevation in the selection"));
            b.footer(TextComponent.of("Example: '//smooth 1 grass_block,dirt,stone' would only smooth natural surface terrain."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.iterationsPart, (Object)this.maskPart));
            b.action(this::cmd$_smooth);
            final Method commandMethod18 = RegistrationUtil.getCommandMethod(RegionCommands.class, "smooth", Actor.class, EditSession.class, Region.class, Integer.TYPE, Mask.class);
            final Command.Condition condition18 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod18);
            b.condition(condition18);
            return;
        });
        this.commandManager.register("/wea", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"wea", (Object)"worldeditanywhere", (Object)"/worldeditanywhere", (Object)"/weanywhere"));
            b.description(TextComponent.of("Bypass region restrictions"));
            b.footer(TextComponent.of("Bypass region restrictions"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_wea);
            final Method commandMethod19 = RegistrationUtil.getCommandMethod(RegionCommands.class, "wea", Actor.class);
            final Command.Condition condition19 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod19);
            b.condition(condition19);
            return;
        });
        this.commandManager.register("/wer", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"wer", (Object)"worldeditregion", (Object)"/worldeditregion", (Object)"select", (Object)"/select"));
            b.description(TextComponent.of("Select your current allowed region"));
            b.footer(TextComponent.of("Select your current allowed region"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$_wer);
            final Method commandMethod20 = RegistrationUtil.getCommandMethod(RegionCommands.class, "wer", Player.class);
            final Command.Condition condition20 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod20);
            b.condition(condition20);
            return;
        });
        this.commandManager.register("/snowsmooth", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Smooth the elevation in the selection with snow layers"));
            b.footer(TextComponent.of("Example: '//snowsmooth 1 -m snow_block,snow' would only smooth snow terrain."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.iterationsPart, (Object)this.snowBlockCountPart, (Object)this.maskPart2));
            b.action(this::cmd$_snowsmooth);
            final Method commandMethod21 = RegistrationUtil.getCommandMethod(RegionCommands.class, "snowSmooth", Actor.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Mask.class);
            final Command.Condition condition21 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod21);
            b.condition(condition21);
            return;
        });
        this.commandManager.register("/move", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/mv"));
            b.description(TextComponent.of("Move the contents of the selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.countPart, (Object)this.directionPart, (Object)this.replacePart, (Object)this.moveSelectionPart, (Object)this.ignoreAirBlocksPart, (Object)this.copyEntitiesPart, (Object)this.copyBiomesPart, (Object)this.maskPart3));
            b.action(this::cmd$_move);
            final Method commandMethod22 = RegistrationUtil.getCommandMethod(RegionCommands.class, "move", Actor.class, World.class, EditSession.class, LocalSession.class, Region.class, Integer.TYPE, BlockVector3.class, Pattern.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition22 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod22);
            b.condition(condition22);
            return;
        });
        this.commandManager.register("/fall", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Have the blocks in the selection fall"));
            b.footer(TextComponent.of("Make the blocks in the selection fall\n"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.replacePart2, (Object)this.notFullHeightPart));
            b.action(this::cmd$_fall);
            final Method commandMethod23 = RegistrationUtil.getCommandMethod(RegionCommands.class, "fall", Actor.class, EditSession.class, Region.class, BlockStateHolder.class, Boolean.TYPE);
            final Command.Condition condition23 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod23);
            b.condition(condition23);
            return;
        });
        this.commandManager.register("/stack", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Repeat the contents of the selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.countPart2, (Object)this.directionPart2, (Object)this.moveSelectionPart2, (Object)this.ignoreAirBlocksPart, (Object)this.copyEntitiesPart, (Object)this.copyBiomesPart, (Object)this.maskPart3));
            b.action(this::cmd$_stack);
            final Method commandMethod24 = RegistrationUtil.getCommandMethod(RegionCommands.class, "stack", Actor.class, World.class, EditSession.class, LocalSession.class, Region.class, Integer.TYPE, BlockVector3.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition24 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod24);
            b.condition(condition24);
            return;
        });
        this.commandManager.register("/regen", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Regenerates the contents of the selection"));
            b.footer(TextComponent.of("This command might affect things outside the selection,\nif they are within the same chunk."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.seedPart, (Object)this.regenBiomesPart, (Object)this.randomSeedPart, (Object)this.biomeTypePart));
            b.action(this::cmd$_regen);
            final Method commandMethod25 = RegistrationUtil.getCommandMethod(RegionCommands.class, "regenerate", Actor.class, World.class, LocalSession.class, EditSession.class, Region.class, Long.class, Boolean.TYPE, Boolean.TYPE, BiomeType.class);
            final Command.Condition condition25 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod25);
            b.condition(condition25);
            return;
        });
        this.commandManager.register("/deform", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Deforms a selected region with an expression"));
            b.footer(TextComponent.of("""
                                      The expression is executed for each block and is expected
                                      to modify the variables x, y and z to point to a new block
                                      to fetch. For details, see https://ehub.to/we/expr"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.expressionPart, (Object)this.useRawCoordsPart, (Object)this.offsetPart, (Object)this.offsetCenterPart));
            b.action(this::cmd$_deform);
            final Method commandMethod26 = RegistrationUtil.getCommandMethod(RegionCommands.class, "deform", Actor.class, LocalSession.class, EditSession.class, Region.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition26 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod26);
            b.condition(condition26);
            return;
        });
        this.commandManager.register("/hollow", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Hollows out the object contained in this selection"));
            b.footer(TextComponent.of("""
                                      Hollows out the object contained in this selection.
                                      Optionally fills the hollowed out part with the given block.
                                      Thickness is measured in manhattan distance."""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.thicknessPart3, (Object)this.patternPart4, (Object)this.maskPart4));
            b.action(this::cmd$_hollow);
            final Method commandMethod27 = RegistrationUtil.getCommandMethod(RegionCommands.class, "hollow", Actor.class, EditSession.class, Region.class, Integer.TYPE, Pattern.class, Mask.class);
            final Command.Condition condition27 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod27);
            b.condition(condition27);
            return;
        });
        this.commandManager.register("/forest", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Make a forest within the region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.typePart, (Object)this.densityPart));
            b.action(this::cmd$_forest);
            final Method commandMethod28 = RegistrationUtil.getCommandMethod(RegionCommands.class, "forest", Actor.class, EditSession.class, Region.class, TreeGenerator.TreeType.class, Double.TYPE);
            final Command.Condition condition28 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod28);
            b.condition(condition28);
            return;
        });
        this.commandManager.register("/flora", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Make flora within the region"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.densityPart));
            b.action(this::cmd$_flora);
            final Method commandMethod29 = RegistrationUtil.getCommandMethod(RegionCommands.class, "flora", Actor.class, EditSession.class, Region.class, Double.TYPE);
            final Command.Condition condition29 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod29);
            b.condition(condition29);
        });
    }
    
    private int cmd$_set(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "set", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.set(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_air(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "air", Actor.class, EditSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.air(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_test(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "test", Actor.class, EditSession.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.test(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$testValue(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_fixlighting(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "fixLighting", Actor.class, LocalSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.fixLighting(this.extract$actor(parameters), this.extract$session(parameters), this.extract$selection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_removelighting(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "removeLighting", Actor.class, LocalSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.removeLighting(this.extract$actor(parameters), this.extract$session(parameters), this.extract$selection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_nbtinfo(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "nbtinfo", Player.class, EditSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.nbtinfo(this.extract$player(parameters), this.extract$editSession(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_setblocklight(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "setlighting", Actor.class, EditSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.setlighting(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_setskylight(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "setskylighting", Actor.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.setskylighting(this.extract$actor(parameters), this.extract$region(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_line(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "line", Actor.class, EditSession.class, Region.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.line(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern2(parameters), this.extract$thickness(parameters), this.extract$shell(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_curve(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "curve", Actor.class, EditSession.class, Region.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.curve(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern2(parameters), this.extract$thickness2(parameters), this.extract$shell(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_replace(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "replace", Actor.class, EditSession.class, Region.class, Mask.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.replace(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$from(parameters), this.extract$to(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_overlay(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "overlay", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.overlay(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern3(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_lay(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "lay", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.lay(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$patternArg(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_center(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "center", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.center(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_naturalize(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "naturalize", Actor.class, EditSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.naturalize(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_walls(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "walls", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.walls(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_faces(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "faces", Actor.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.faces(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_smooth(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "smooth", Actor.class, EditSession.class, Region.class, Integer.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.smooth(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$iterations(parameters), this.extract$mask(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_wea(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "wea", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.wea(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_wer(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "wer", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.wer(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_snowsmooth(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "snowSmooth", Actor.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.snowSmooth(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$iterations(parameters), this.extract$snowBlockCount(parameters), this.extract$mask2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_move(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "move", Actor.class, World.class, EditSession.class, LocalSession.class, Region.class, Integer.TYPE, BlockVector3.class, Pattern.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.move(this.extract$actor(parameters), this.extract$world(parameters), this.extract$editSession(parameters), this.extract$session(parameters), this.extract$region(parameters), this.extract$count(parameters), this.extract$direction(parameters), this.extract$replace(parameters), this.extract$moveSelection(parameters), this.extract$ignoreAirBlocks(parameters), this.extract$copyEntities(parameters), this.extract$copyBiomes(parameters), this.extract$mask3(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_fall(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "fall", Actor.class, EditSession.class, Region.class, BlockStateHolder.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.fall(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$replace2(parameters), this.extract$notFullHeight(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_stack(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "stack", Actor.class, World.class, EditSession.class, LocalSession.class, Region.class, Integer.TYPE, BlockVector3.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.stack(this.extract$actor(parameters), this.extract$world(parameters), this.extract$editSession(parameters), this.extract$session(parameters), this.extract$region(parameters), this.extract$count2(parameters), this.extract$direction2(parameters), this.extract$moveSelection2(parameters), this.extract$ignoreAirBlocks(parameters), this.extract$copyEntities(parameters), this.extract$copyBiomes(parameters), this.extract$mask3(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_regen(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "regenerate", Actor.class, World.class, LocalSession.class, EditSession.class, Region.class, Long.class, Boolean.TYPE, Boolean.TYPE, BiomeType.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.regenerate(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$seed(parameters), this.extract$regenBiomes(parameters), this.extract$randomSeed(parameters), this.extract$biomeType(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_deform(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "deform", Actor.class, LocalSession.class, EditSession.class, Region.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.deform(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$expression(parameters), this.extract$useRawCoords(parameters), this.extract$offset(parameters), this.extract$offsetCenter(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_hollow(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "hollow", Actor.class, EditSession.class, Region.class, Integer.TYPE, Pattern.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.hollow(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$thickness3(parameters), this.extract$pattern4(parameters), this.extract$mask4(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_forest(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "forest", Actor.class, EditSession.class, Region.class, TreeGenerator.TreeType.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.forest(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$type(parameters), this.extract$density(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_flora(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(RegionCommands.class, "flora", Actor.class, EditSession.class, Region.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.flora(this.extract$actor(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$density(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.actor_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.editSession_Key));
    }
    
    private Region extract$region(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.region_selection_Key, "region", (Optional<Region>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.region_selection_Key));
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private double extract$testValue(final CommandParameters parameters) {
        return this.testValuePart.value(parameters).asSingle(RegionCommandsRegistration.double_Key);
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.localSession_Key));
    }
    
    private Region extract$selection(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.region_selection_Key, "selection", (Optional<Region>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.region_selection_Key));
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.player_Key));
    }
    
    private Pattern extract$pattern2(final CommandParameters parameters) {
        return this.patternPart2.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private int extract$thickness(final CommandParameters parameters) {
        return this.thicknessPart.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private boolean extract$shell(final CommandParameters parameters) {
        return this.shellPart.in(parameters);
    }
    
    private int extract$thickness2(final CommandParameters parameters) {
        return this.thicknessPart2.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private Mask extract$from(final CommandParameters parameters) {
        return this.fromPart.value(parameters).asSingle(RegionCommandsRegistration.mask_Key);
    }
    
    private Pattern extract$to(final CommandParameters parameters) {
        return this.toPart.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private Pattern extract$pattern3(final CommandParameters parameters) {
        return this.patternPart3.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private Pattern extract$patternArg(final CommandParameters parameters) {
        return this.patternArgPart.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private int extract$iterations(final CommandParameters parameters) {
        return this.iterationsPart.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(RegionCommandsRegistration.mask_Key);
    }
    
    private int extract$snowBlockCount(final CommandParameters parameters) {
        return this.snowBlockCountPart.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask2(final CommandParameters parameters) {
        return this.maskPart2.value(parameters).asSingle(RegionCommandsRegistration.mask_Key);
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(RegionCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)RegionCommandsRegistration.world_Key));
    }
    
    private int extract$count(final CommandParameters parameters) {
        return this.countPart.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private BlockVector3 extract$direction(final CommandParameters parameters) {
        return this.directionPart.value(parameters).asSingle(RegionCommandsRegistration.blockVector3_directionIncludeDiagonalstrue_Key);
    }
    
    private Pattern extract$replace(final CommandParameters parameters) {
        return this.replacePart.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private boolean extract$moveSelection(final CommandParameters parameters) {
        return this.moveSelectionPart.in(parameters);
    }
    
    private boolean extract$ignoreAirBlocks(final CommandParameters parameters) {
        return this.ignoreAirBlocksPart.in(parameters);
    }
    
    private boolean extract$copyEntities(final CommandParameters parameters) {
        return this.copyEntitiesPart.in(parameters);
    }
    
    private boolean extract$copyBiomes(final CommandParameters parameters) {
        return this.copyBiomesPart.in(parameters);
    }
    
    private Mask extract$mask3(final CommandParameters parameters) {
        return this.maskPart3.value(parameters).asSingle(RegionCommandsRegistration.mask_Key);
    }
    
    private BlockStateHolder extract$replace2(final CommandParameters parameters) {
        return this.replacePart2.value(parameters).asSingle(RegionCommandsRegistration.blockStateHolder_Key);
    }
    
    private boolean extract$notFullHeight(final CommandParameters parameters) {
        return this.notFullHeightPart.in(parameters);
    }
    
    private int extract$count2(final CommandParameters parameters) {
        return this.countPart2.value(parameters).asSingle(RegionCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_REGION_Key);
    }
    
    private BlockVector3 extract$direction2(final CommandParameters parameters) {
        return this.directionPart2.value(parameters).asSingle(RegionCommandsRegistration.blockVector3_offset_Key);
    }
    
    private boolean extract$moveSelection2(final CommandParameters parameters) {
        return this.moveSelectionPart2.in(parameters);
    }
    
    private Long extract$seed(final CommandParameters parameters) {
        return this.seedPart.value(parameters).asSingle(RegionCommandsRegistration.long_Key);
    }
    
    private boolean extract$regenBiomes(final CommandParameters parameters) {
        return this.regenBiomesPart.in(parameters);
    }
    
    private boolean extract$randomSeed(final CommandParameters parameters) {
        return this.randomSeedPart.in(parameters);
    }
    
    private BiomeType extract$biomeType(final CommandParameters parameters) {
        return this.biomeTypePart.value(parameters).asSingle(RegionCommandsRegistration.biomeType_Key);
    }
    
    private List<String> extract$expression(final CommandParameters parameters) {
        return (List<String>)this.expressionPart.value(parameters).asMultiple(RegionCommandsRegistration.string_Key);
    }
    
    private boolean extract$useRawCoords(final CommandParameters parameters) {
        return this.useRawCoordsPart.in(parameters);
    }
    
    private boolean extract$offset(final CommandParameters parameters) {
        return this.offsetPart.in(parameters);
    }
    
    private boolean extract$offsetCenter(final CommandParameters parameters) {
        return this.offsetCenterPart.in(parameters);
    }
    
    private int extract$thickness3(final CommandParameters parameters) {
        return this.thicknessPart3.value(parameters).asSingle(RegionCommandsRegistration.integer_Key);
    }
    
    private Pattern extract$pattern4(final CommandParameters parameters) {
        return this.patternPart4.value(parameters).asSingle(RegionCommandsRegistration.pattern_Key);
    }
    
    private Mask extract$mask4(final CommandParameters parameters) {
        return this.maskPart4.value(parameters).asSingle(RegionCommandsRegistration.mask_Key);
    }
    
    private TreeGenerator.TreeType extract$type(final CommandParameters parameters) {
        return this.typePart.value(parameters).asSingle(RegionCommandsRegistration.treeType_Key);
    }
    
    private double extract$density(final CommandParameters parameters) {
        return this.densityPart.value(parameters).asSingle(RegionCommandsRegistration.double_Key);
    }
    
    static {
        pattern_Key = Key.of(Pattern.class);
        double_Key = Key.of(Double.class);
        integer_Key = Key.of(Integer.class);
        mask_Key = Key.of(Mask.class);
        blockVector3_directionIncludeDiagonalstrue_Key = Key.of(BlockVector3.class, new Object() {
            Annotation a(@Direction(includeDiagonals = true) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        blockStateHolder_Key = Key.of(BlockStateHolder.class);
        integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_REGION_Key = Key.of(Integer.class, new Object() {
            Annotation a(@Confirm(Confirm.Processor.REGION) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        blockVector3_offset_Key = Key.of(BlockVector3.class, Offset.class);
        long_Key = Key.of(Long.class);
        biomeType_Key = Key.of(BiomeType.class);
        string_Key = Key.of(String.class);
        treeType_Key = Key.of(TreeGenerator.TreeType.class);
        actor_Key = Key.of(Actor.class);
        editSession_Key = Key.of(EditSession.class);
        region_selection_Key = Key.of(Region.class, Selection.class);
        localSession_Key = Key.of(LocalSession.class);
        player_Key = Key.of(Player.class);
        world_Key = Key.of(World.class);
    }
}
