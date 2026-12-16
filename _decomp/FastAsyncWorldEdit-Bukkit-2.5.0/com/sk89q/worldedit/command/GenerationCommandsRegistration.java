// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.command.util.annotation.Confirm;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.Radii;
import java.util.Optional;
import java.io.IOException;
import com.sk89q.worldedit.WorldEditException;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import java.util.List;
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
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.function.pattern.Pattern;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class GenerationCommandsRegistration implements CommandRegistration<GenerationCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Pattern> pattern_Key;
    private static final Key<Double> double_radii2_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Double> double_Key;
    private static final Key<Double> double_radii3_Key;
    private static final Key<TreeGenerator.TreeType> treeType_Key;
    private static final Key<Integer> integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_RADIUS_Key;
    private static final Key<String> string_Key;
    private static final Key<BiomeType> biomeType_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<Boolean> boolean_Key;
    private static final Key<BlockVector2> blockVector2_Key;
    private static final Key<Vector3> vector3_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<Region> region_selection_Key;
    private CommandManager commandManager;
    private GenerationCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument patternPart;
    private final CommandArgument radiiPart;
    private final CommandArgument heightPart;
    private final CommandArgument thicknessPart;
    private final NoArgCommandFlag hollowPart;
    private final CommandArgument radiiPart2;
    private final NoArgCommandFlag raisedPart;
    private final NoArgCommandFlag hollowPart2;
    private final CommandArgument sizePart;
    private final CommandArgument typePart;
    private final CommandArgument densityPart;
    private final CommandArgument sizePart2;
    private final CommandArgument densityPart2;
    private final CommandArgument patternPart2;
    private final CommandArgument sizePart3;
    private final NoArgCommandFlag hollowPart3;
    private final CommandArgument expressionPart;
    private final NoArgCommandFlag hollowPart4;
    private final NoArgCommandFlag useRawCoordsPart;
    private final NoArgCommandFlag offsetPart;
    private final NoArgCommandFlag offsetCenterPart;
    private final CommandArgument targetPart;
    private final CommandArgument expressionPart2;
    private final CommandArgument sizeOptPart;
    private final CommandArgument frequencyOptPart;
    private final CommandArgument rarityOptPart;
    private final CommandArgument minYOptPart;
    private final CommandArgument maxYOptPart;
    private final CommandArgument systemFrequencyOptPart;
    private final CommandArgument individualRarityOptPart;
    private final CommandArgument pocketChanceOptPart;
    private final CommandArgument pocketMinOptPart;
    private final CommandArgument pocketMaxOptPart;
    private final CommandArgument maskPart;
    private final CommandArgument imageURLPart;
    private final CommandArgument randomizePart;
    private final CommandArgument thresholdPart;
    private final CommandArgument dimensionsPart;
    private final CommandArgument materialPart;
    private final CommandArgument sizePart4;
    private final CommandArgument freqPart;
    private final CommandArgument rarityPart;
    private final CommandArgument minYPart;
    private final CommandArgument maxYPart;
    private final CommandArgument patternPart3;
    private final CommandArgument sizePart5;
    private final CommandArgument radiusPart;
    private final CommandArgument sphericityPart;
    private final CommandArgument frequencyPart;
    private final CommandArgument amplitudePart;
    
    private GenerationCommandsRegistration() {
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to generate")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.pattern_Key)).build();
        this.radiiPart = CommandParts.arg(TranslatableComponent.of("radii"), TextComponent.of("The radii of the cylinder. 1st is N/S, 2nd is E/W")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_radii2_Key)).build();
        this.heightPart = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The height of the cylinder")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.thicknessPart = CommandParts.arg(TranslatableComponent.of("thickness"), TextComponent.of("Thickness of the cyclinder. 0 creates a normal //hcyl.")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.hollowPart = CommandParts.flag('h', TextComponent.of("Make a hollow cylinder")).build();
        this.radiiPart2 = CommandParts.arg(TranslatableComponent.of("radii"), TextComponent.of("The radii of the sphere. Order is N/S, U/D, E/W")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_radii3_Key)).build();
        this.raisedPart = CommandParts.flag('r', TextComponent.of("Raise the bottom of the sphere to the placement position")).build();
        this.hollowPart2 = CommandParts.flag('h', TextComponent.of("Make a hollow sphere")).build();
        this.sizePart = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The size of the forest, in blocks")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.typePart = CommandParts.arg(TranslatableComponent.of("type"), TextComponent.of("The type of forest")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"tree")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.treeType_Key)).build();
        this.densityPart = CommandParts.arg(TranslatableComponent.of("density"), TextComponent.of("The density of the forest, between 0 and 100")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.sizePart2 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The size of the patch")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.densityPart2 = CommandParts.arg(TranslatableComponent.of("density"), TextComponent.of("//TODO ")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0.02")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.patternPart2 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to set")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.pattern_Key)).build();
        this.sizePart3 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("The size of the pyramid")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_RADIUS_Key)).build();
        this.hollowPart3 = CommandParts.flag('h', TextComponent.of("Make a hollow pyramid")).build();
        this.expressionPart = CommandParts.arg(TranslatableComponent.of("expression"), TextComponent.of("Expression to test block placement locations and set block type")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.string_Key)).variable(true).build();
        this.hollowPart4 = CommandParts.flag('h', TextComponent.of("Generate a hollow shape")).build();
        this.useRawCoordsPart = CommandParts.flag('r', TextComponent.of("Use the game's coordinate origin")).build();
        this.offsetPart = CommandParts.flag('o', TextComponent.of("Use the placement's coordinate origin")).build();
        this.offsetCenterPart = CommandParts.flag('c', TextComponent.of("Use the selection's center as origin")).build();
        this.targetPart = CommandParts.arg(TranslatableComponent.of("target"), TextComponent.of("The biome type to set")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.biomeType_Key)).build();
        this.expressionPart2 = CommandParts.arg(TranslatableComponent.of("expression"), TextComponent.of("Expression to test block placement locations and set biome type. Requires x,y,z variables be present")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.string_Key)).variable(true).build();
        this.sizeOptPart = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"8")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.frequencyOptPart = CommandParts.arg(TranslatableComponent.of("frequency"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"40")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.rarityOptPart = CommandParts.arg(TranslatableComponent.of("rarity"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"7")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.minYOptPart = CommandParts.arg(TranslatableComponent.of("minY"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"8")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.maxYOptPart = CommandParts.arg(TranslatableComponent.of("maxY"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"127")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.systemFrequencyOptPart = CommandParts.arg(TranslatableComponent.of("systemFrequency"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.individualRarityOptPart = CommandParts.arg(TranslatableComponent.of("individualRarity"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"25")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.pocketChanceOptPart = CommandParts.arg(TranslatableComponent.of("pocketChance"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.pocketMinOptPart = CommandParts.arg(TranslatableComponent.of("pocketMin"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.pocketMaxOptPart = CommandParts.arg(TranslatableComponent.of("pocketMax"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"3")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.maskPart = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("Mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.mask_Key)).build();
        this.imageURLPart = CommandParts.arg(TranslatableComponent.of("imageURL"), TextComponent.of("Image URL (imgur only)")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.string_Key)).build();
        this.randomizePart = CommandParts.arg(TranslatableComponent.of("randomize"), TextComponent.of("boolean")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"true")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.boolean_Key)).build();
        this.thresholdPart = CommandParts.arg(TranslatableComponent.of("threshold"), TextComponent.of("TODO")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"100")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.dimensionsPart = CommandParts.arg(TranslatableComponent.of("dimensions"), TextComponent.of("BlockVector2")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.blockVector2_Key)).build();
        this.materialPart = CommandParts.arg(TranslatableComponent.of("material"), TextComponent.of("Pattern")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.pattern_Key)).build();
        this.sizePart4 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("Ore vein size")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.freqPart = CommandParts.arg(TranslatableComponent.of("freq"), TextComponent.of("Ore vein frequency (number of times to attempt to place ore)")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.rarityPart = CommandParts.arg(TranslatableComponent.of("rarity"), TextComponent.of("Ore vein rarity (% chance each attempt is placed)")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"100")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.minYPart = CommandParts.arg(TranslatableComponent.of("minY"), TextComponent.of("Ore vein min y")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.maxYPart = CommandParts.arg(TranslatableComponent.of("maxY"), TextComponent.of("Ore vein max y")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"63")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.integer_Key)).build();
        this.patternPart3 = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("Pattern")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.pattern_Key)).build();
        this.sizePart5 = CommandParts.arg(TranslatableComponent.of("size"), TextComponent.of("size")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.radiusPart = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("radius")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.vector3_Key)).build();
        this.sphericityPart = CommandParts.arg(TranslatableComponent.of("roundness"), TextComponent.of("roundness")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"100")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.frequencyPart = CommandParts.arg(TranslatableComponent.of("frequency"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"30")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.amplitudePart = CommandParts.arg(TranslatableComponent.of("amplitude"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"50")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)GenerationCommandsRegistration.double_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static GenerationCommandsRegistration builder() {
        return new GenerationCommandsRegistration();
    }
    
    @Override
    public GenerationCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public GenerationCommandsRegistration containerInstance(final GenerationCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public GenerationCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public GenerationCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/hcyl", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates a hollow cylinder."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiiPart, (Object)this.heightPart, (Object)this.thicknessPart));
            b.action(this::cmd$_hcyl);
            final Method commandMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hcyl", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Integer.TYPE, Double.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/cyl", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates a cylinder."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiiPart, (Object)this.heightPart, (Object)this.hollowPart));
            b.action(this::cmd$_cyl);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "cyl", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/hsphere", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates a hollow sphere."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiiPart2, (Object)this.raisedPart));
            b.action(this::cmd$_hsphere);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hsphere", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Boolean.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("/sphere", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates a filled sphere."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiiPart2, (Object)this.raisedPart, (Object)this.hollowPart2));
            b.action(this::cmd$_sphere);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "sphere", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("forestgen", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/forestgen"));
            b.description(TextComponent.of("Generate a forest"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart, (Object)this.typePart, (Object)this.densityPart));
            b.action(this::cmd$forestgen);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "forestGen", Actor.class, LocalSession.class, EditSession.class, Integer.TYPE, TreeGenerator.TreeType.class, Double.TYPE);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("pumpkins", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/pumpkins"));
            b.description(TextComponent.of("Generate pumpkin patches"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizePart2, (Object)this.densityPart2));
            b.action(this::cmd$pumpkins);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "pumpkins", Actor.class, LocalSession.class, EditSession.class, Integer.TYPE, Double.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("/hpyramid", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generate a hollow pyramid"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.sizePart3));
            b.action(this::cmd$_hpyramid);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hollowPyramid", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Integer.TYPE);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("/pyramid", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generate a filled pyramid"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.sizePart3, (Object)this.hollowPart3));
            b.action(this::cmd$_pyramid);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "pyramid", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("/generate", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/gen", (Object)"/g"));
            b.description(TextComponent.of("Generates a shape according to a formula."));
            b.footer(TextComponent.of("For details, see https://ehub.to/we/expr"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart2, (Object)this.expressionPart, (Object)this.hollowPart4, (Object)this.useRawCoordsPart, (Object)this.offsetPart, (Object)this.offsetCenterPart));
            b.action(this::cmd$_generate);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "generate", Actor.class, LocalSession.class, EditSession.class, Region.class, Pattern.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("/generatebiome", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/genbiome", (Object)"/gb"));
            b.description(TextComponent.of("Sets biome according to a formula."));
            b.footer(TextComponent.of("""
                                      Formula must return positive numbers (true) if the point is inside the shape
                                      Sets the biome of blocks in that shape.
                                      For details, see https://ehub.to/we/expr"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.targetPart, (Object)this.expressionPart2, (Object)this.hollowPart4, (Object)this.useRawCoordsPart, (Object)this.offsetPart, (Object)this.offsetCenterPart));
            b.action(this::cmd$_generatebiome);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "generateBiome", Actor.class, LocalSession.class, EditSession.class, Region.class, BiomeType.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("/caves", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates a cave network"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.sizeOptPart, (Object)this.frequencyOptPart, (Object)this.rarityOptPart, (Object)this.minYOptPart, (Object)this.maxYOptPart, (Object)this.systemFrequencyOptPart, (Object)this.individualRarityOptPart, (Object)this.pocketChanceOptPart, (Object)this.pocketMinOptPart, (Object)this.pocketMaxOptPart));
            b.action(this::cmd$_caves);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "caves", Actor.class, LocalSession.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("/ores", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates ores"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart));
            b.action(this::cmd$_ores);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "ores", Actor.class, LocalSession.class, EditSession.class, Region.class, Mask.class);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("/img", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/image", (Object)"image"));
            b.description(TextComponent.of("Generate an image"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.imageURLPart, (Object)this.randomizePart, (Object)this.thresholdPart, (Object)this.dimensionsPart));
            b.action(this::cmd$_img);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "image", Actor.class, LocalSession.class, EditSession.class, String.class, Boolean.TYPE, Integer.TYPE, BlockVector2.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("/ore", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Generates ores"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart, (Object)this.materialPart, (Object)this.sizePart4, (Object)this.freqPart, (Object)this.rarityPart, (Object)this.minYPart, (Object)this.maxYPart));
            b.action(this::cmd$_ore);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "ore", Actor.class, LocalSession.class, EditSession.class, Region.class, Mask.class, Pattern.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("/blob", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/rock"));
            b.description(TextComponent.of("Creates a distorted sphere"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart3, (Object)this.sizePart5, (Object)this.radiusPart, (Object)this.sphericityPart, (Object)this.frequencyPart, (Object)this.amplitudePart));
            b.action(this::cmd$_blob);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(GenerationCommands.class, "blobBrush", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Double.TYPE, Vector3.class, Double.TYPE, Double.TYPE, Double.TYPE);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
        });
    }
    
    private int cmd$_hcyl(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hcyl", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Integer.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.hcyl(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radii(parameters), this.extract$height(parameters), this.extract$thickness(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_cyl(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "cyl", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.cyl(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radii(parameters), this.extract$height(parameters), this.extract$hollow(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_hsphere(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hsphere", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.hsphere(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radii2(parameters), this.extract$raised(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_sphere(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "sphere", Actor.class, LocalSession.class, EditSession.class, Pattern.class, List.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.sphere(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern(parameters), this.extract$radii2(parameters), this.extract$raised(parameters), this.extract$hollow2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$forestgen(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "forestGen", Actor.class, LocalSession.class, EditSession.class, Integer.TYPE, TreeGenerator.TreeType.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.forestGen(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size(parameters), this.extract$type(parameters), this.extract$density(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$pumpkins(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "pumpkins", Actor.class, LocalSession.class, EditSession.class, Integer.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.pumpkins(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$size2(parameters), this.extract$density2(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_hpyramid(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "hollowPyramid", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.hollowPyramid(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern2(parameters), this.extract$size3(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_pyramid(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "pyramid", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.pyramid(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern2(parameters), this.extract$size3(parameters), this.extract$hollow3(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_generate(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "generate", Actor.class, LocalSession.class, EditSession.class, Region.class, Pattern.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.generate(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$pattern2(parameters), this.extract$expression(parameters), this.extract$hollow4(parameters), this.extract$useRawCoords(parameters), this.extract$offset(parameters), this.extract$offsetCenter(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_generatebiome(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "generateBiome", Actor.class, LocalSession.class, EditSession.class, Region.class, BiomeType.class, List.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.generateBiome(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$target(parameters), this.extract$expression2(parameters), this.extract$hollow4(parameters), this.extract$useRawCoords(parameters), this.extract$offset(parameters), this.extract$offsetCenter(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_caves(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "caves", Actor.class, LocalSession.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.caves(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$sizeOpt(parameters), this.extract$frequencyOpt(parameters), this.extract$rarityOpt(parameters), this.extract$minYOpt(parameters), this.extract$maxYOpt(parameters), this.extract$systemFrequencyOpt(parameters), this.extract$individualRarityOpt(parameters), this.extract$pocketChanceOpt(parameters), this.extract$pocketMinOpt(parameters), this.extract$pocketMaxOpt(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_ores(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "ores", Actor.class, LocalSession.class, EditSession.class, Region.class, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.ores(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$mask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_img(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "image", Actor.class, LocalSession.class, EditSession.class, String.class, Boolean.TYPE, Integer.TYPE, BlockVector2.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.image(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$imageURL(parameters), this.extract$randomize(parameters), this.extract$threshold(parameters), this.extract$dimensions(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_ore(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "ore", Actor.class, LocalSession.class, EditSession.class, Region.class, Mask.class, Pattern.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.ore(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$mask(parameters), this.extract$material(parameters), this.extract$size4(parameters), this.extract$freq(parameters), this.extract$rarity(parameters), this.extract$minY(parameters), this.extract$maxY(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_blob(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(GenerationCommands.class, "blobBrush", Actor.class, LocalSession.class, EditSession.class, Pattern.class, Double.TYPE, Vector3.class, Double.TYPE, Double.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            final int result = this.containerInstance.blobBrush(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$pattern3(parameters), this.extract$size5(parameters), this.extract$radius(parameters), this.extract$sphericity(parameters), this.extract$frequency(parameters), this.extract$amplitude(parameters));
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GenerationCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)GenerationCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GenerationCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)GenerationCommandsRegistration.localSession_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GenerationCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)GenerationCommandsRegistration.editSession_Key));
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(GenerationCommandsRegistration.pattern_Key);
    }
    
    private List<Double> extract$radii(final CommandParameters parameters) {
        return (List<Double>)this.radiiPart.value(parameters).asMultiple(GenerationCommandsRegistration.double_radii2_Key);
    }
    
    private int extract$height(final CommandParameters parameters) {
        return this.heightPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private double extract$thickness(final CommandParameters parameters) {
        return this.thicknessPart.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private boolean extract$hollow(final CommandParameters parameters) {
        return this.hollowPart.in(parameters);
    }
    
    private List<Double> extract$radii2(final CommandParameters parameters) {
        return (List<Double>)this.radiiPart2.value(parameters).asMultiple(GenerationCommandsRegistration.double_radii3_Key);
    }
    
    private boolean extract$raised(final CommandParameters parameters) {
        return this.raisedPart.in(parameters);
    }
    
    private boolean extract$hollow2(final CommandParameters parameters) {
        return this.hollowPart2.in(parameters);
    }
    
    private int extract$size(final CommandParameters parameters) {
        return this.sizePart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private TreeGenerator.TreeType extract$type(final CommandParameters parameters) {
        return this.typePart.value(parameters).asSingle(GenerationCommandsRegistration.treeType_Key);
    }
    
    private double extract$density(final CommandParameters parameters) {
        return this.densityPart.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private int extract$size2(final CommandParameters parameters) {
        return this.sizePart2.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private double extract$density2(final CommandParameters parameters) {
        return this.densityPart2.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private Pattern extract$pattern2(final CommandParameters parameters) {
        return this.patternPart2.value(parameters).asSingle(GenerationCommandsRegistration.pattern_Key);
    }
    
    private int extract$size3(final CommandParameters parameters) {
        return this.sizePart3.value(parameters).asSingle(GenerationCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_RADIUS_Key);
    }
    
    private boolean extract$hollow3(final CommandParameters parameters) {
        return this.hollowPart3.in(parameters);
    }
    
    private Region extract$region(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(GenerationCommandsRegistration.region_selection_Key, "region", (Optional<Region>)parameters.injectedValue((Key<T>)GenerationCommandsRegistration.region_selection_Key));
    }
    
    private List<String> extract$expression(final CommandParameters parameters) {
        return (List<String>)this.expressionPart.value(parameters).asMultiple(GenerationCommandsRegistration.string_Key);
    }
    
    private boolean extract$hollow4(final CommandParameters parameters) {
        return this.hollowPart4.in(parameters);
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
    
    private BiomeType extract$target(final CommandParameters parameters) {
        return this.targetPart.value(parameters).asSingle(GenerationCommandsRegistration.biomeType_Key);
    }
    
    private List<String> extract$expression2(final CommandParameters parameters) {
        return (List<String>)this.expressionPart2.value(parameters).asMultiple(GenerationCommandsRegistration.string_Key);
    }
    
    private int extract$sizeOpt(final CommandParameters parameters) {
        return this.sizeOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$frequencyOpt(final CommandParameters parameters) {
        return this.frequencyOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$rarityOpt(final CommandParameters parameters) {
        return this.rarityOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$minYOpt(final CommandParameters parameters) {
        return this.minYOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$maxYOpt(final CommandParameters parameters) {
        return this.maxYOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$systemFrequencyOpt(final CommandParameters parameters) {
        return this.systemFrequencyOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$individualRarityOpt(final CommandParameters parameters) {
        return this.individualRarityOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$pocketChanceOpt(final CommandParameters parameters) {
        return this.pocketChanceOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$pocketMinOpt(final CommandParameters parameters) {
        return this.pocketMinOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$pocketMaxOpt(final CommandParameters parameters) {
        return this.pocketMaxOptPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(GenerationCommandsRegistration.mask_Key);
    }
    
    private String extract$imageURL(final CommandParameters parameters) {
        return this.imageURLPart.value(parameters).asSingle(GenerationCommandsRegistration.string_Key);
    }
    
    private boolean extract$randomize(final CommandParameters parameters) {
        return this.randomizePart.value(parameters).asSingle(GenerationCommandsRegistration.boolean_Key);
    }
    
    private int extract$threshold(final CommandParameters parameters) {
        return this.thresholdPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private BlockVector2 extract$dimensions(final CommandParameters parameters) {
        return this.dimensionsPart.value(parameters).asSingle(GenerationCommandsRegistration.blockVector2_Key);
    }
    
    private Pattern extract$material(final CommandParameters parameters) {
        return this.materialPart.value(parameters).asSingle(GenerationCommandsRegistration.pattern_Key);
    }
    
    private int extract$size4(final CommandParameters parameters) {
        return this.sizePart4.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$freq(final CommandParameters parameters) {
        return this.freqPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$rarity(final CommandParameters parameters) {
        return this.rarityPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$minY(final CommandParameters parameters) {
        return this.minYPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private int extract$maxY(final CommandParameters parameters) {
        return this.maxYPart.value(parameters).asSingle(GenerationCommandsRegistration.integer_Key);
    }
    
    private Pattern extract$pattern3(final CommandParameters parameters) {
        return this.patternPart3.value(parameters).asSingle(GenerationCommandsRegistration.pattern_Key);
    }
    
    private double extract$size5(final CommandParameters parameters) {
        return this.sizePart5.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private Vector3 extract$radius(final CommandParameters parameters) {
        return this.radiusPart.value(parameters).asSingle(GenerationCommandsRegistration.vector3_Key);
    }
    
    private double extract$sphericity(final CommandParameters parameters) {
        return this.sphericityPart.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private double extract$frequency(final CommandParameters parameters) {
        return this.frequencyPart.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    private double extract$amplitude(final CommandParameters parameters) {
        return this.amplitudePart.value(parameters).asSingle(GenerationCommandsRegistration.double_Key);
    }
    
    static {
        pattern_Key = Key.of(Pattern.class);
        double_radii2_Key = Key.of(Double.class, new Object() {
            Annotation a(@Radii(2) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        integer_Key = Key.of(Integer.class);
        double_Key = Key.of(Double.class);
        double_radii3_Key = Key.of(Double.class, new Object() {
            Annotation a(@Radii(3) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        treeType_Key = Key.of(TreeGenerator.TreeType.class);
        integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_RADIUS_Key = Key.of(Integer.class, new Object() {
            Annotation a(@Confirm(Confirm.Processor.RADIUS) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        string_Key = Key.of(String.class);
        biomeType_Key = Key.of(BiomeType.class);
        mask_Key = Key.of(Mask.class);
        boolean_Key = Key.of(Boolean.class);
        blockVector2_Key = Key.of(BlockVector2.class);
        vector3_Key = Key.of(Vector3.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
        editSession_Key = Key.of(EditSession.class);
        region_selection_Key = Key.of(Region.class, Selection.class);
    }
}
