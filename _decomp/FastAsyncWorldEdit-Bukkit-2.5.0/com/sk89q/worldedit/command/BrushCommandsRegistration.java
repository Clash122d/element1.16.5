// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.internal.annotation.ClipboardMask;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.command.util.annotation.PatternList;
import java.util.Optional;
import java.io.IOException;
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
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.EditSession;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.TreeGenerator;
import com.sk89q.worldedit.regions.factory.RegionFactory;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.internal.expression.Expression;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class BrushCommandsRegistration implements CommandRegistration<BrushCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Expression> expression_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Mask> mask_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<Boolean> boolean_Key;
    private static final Key<Double> double_Key;
    private static final Key<Vector3> vector3_Key;
    private static final Key<String> string_Key;
    private static final Key<Pattern> pattern_patternList_Key;
    private static final Key<RegionFactory> regionFactory_Key;
    private static final Key<TreeGenerator.TreeType> treeType_Key;
    private static final Key<Mask> mask_clipboardMask_Key;
    private static final Key<InjectedValueAccess> injectedValueAccess_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Actor> actor_Key;
    private CommandManager commandManager;
    private BrushCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument radiusPart;
    private final CommandArgument minFreqDiffPart;
    private final NoArgCommandFlag onlyAirPart;
    private final ArgAcceptingCommandFlag maskPart;
    private final CommandArgument radiusPart2;
    private final CommandArgument erodefacesPart;
    private final CommandArgument erodeRecPart;
    private final CommandArgument fillFacesPart;
    private final CommandArgument fillRecPart;
    private final CommandArgument erodefacesPart2;
    private final CommandArgument erodeRecPart2;
    private final CommandArgument fillFacesPart2;
    private final CommandArgument fillPart;
    private final CommandArgument filledPart;
    private final NoArgCommandFlag depthFirstPart;
    private final CommandArgument radiusPart3;
    private final NoArgCommandFlag shellPart;
    private final NoArgCommandFlag selectPart;
    private final NoArgCommandFlag flatPart;
    private final CommandArgument radiusPart4;
    private final CommandArgument copiesPart;
    private final CommandArgument lengthFactorPart;
    private final NoArgCommandFlag selectPart2;
    private final NoArgCommandFlag facingDirectionPart;
    private final CommandArgument tensionPart;
    private final CommandArgument biasPart;
    private final CommandArgument continuityPart;
    private final CommandArgument qualityPart;
    private final CommandArgument radiusPart5;
    private final CommandArgument sphericityPart;
    private final CommandArgument frequencyPart;
    private final CommandArgument amplitudePart;
    private final CommandArgument radiusPart6;
    private final CommandArgument countPart;
    private final CommandArgument radiusPart7;
    private final CommandArgument imagePart;
    private final CommandArgument rotationPart;
    private final CommandArgument yscalePart;
    private final NoArgCommandFlag onlyWhitePart;
    private final NoArgCommandFlag randomRotatePart;
    private final CommandArgument imageURLPart;
    private final CommandArgument radiusPart8;
    private final CommandArgument yscalePart2;
    private final NoArgCommandFlag alphaPart;
    private final NoArgCommandFlag fadeOutPart;
    private final CommandArgument radiusPart9;
    private final CommandArgument pointsPart;
    private final CommandArgument distancePart;
    private final NoArgCommandFlag overlayPart;
    private final CommandArgument maskPart2;
    private final CommandArgument clipboardStrPart;
    private final CommandArgument radiusPart10;
    private final CommandArgument densityPart;
    private final NoArgCommandFlag rotatePart;
    private final CommandArgument radiusPart11;
    private final CommandArgument patternLayersPart;
    private final CommandArgument pointsPart2;
    private final CommandArgument recursionPart;
    private final CommandArgument solidPart;
    private final CommandArgument radiusPart12;
    private final CommandArgument distancePart2;
    private final CommandArgument commandStrPart;
    private final NoArgCommandFlag printPart;
    private final NoArgCommandFlag randomRotatePart2;
    private final NoArgCommandFlag layersPart;
    private final NoArgCommandFlag dontSmoothPart;
    private final NoArgCommandFlag randomRotatePart3;
    private final NoArgCommandFlag layersPart2;
    private final NoArgCommandFlag dontSmoothPart2;
    private final NoArgCommandFlag randomRotatePart4;
    private final NoArgCommandFlag autoRotatePart;
    private final CommandArgument inputPart;
    private final CommandArgument namePart;
    private final NoArgCommandFlag rootPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument shapePart;
    private final CommandArgument radiusPart13;
    private final CommandArgument expressionPart;
    private final NoArgCommandFlag useRawCoordsPart;
    private final NoArgCommandFlag usePlacementPart;
    private final CommandArgument patternPart;
    private final CommandArgument densityPart2;
    private final CommandArgument typePart;
    private final NoArgCommandFlag stackPart;
    private final CommandArgument radiusPart14;
    private final NoArgCommandFlag hollowPart;
    private final NoArgCommandFlag fallingPart;
    private final CommandArgument radiusPart15;
    private final CommandArgument heightPart;
    private final CommandArgument thicknessPart;
    private final NoArgCommandFlag hollowPart2;
    private final NoArgCommandFlag ignoreAirPart;
    private final NoArgCommandFlag usingOriginPart;
    private final NoArgCommandFlag pasteEntitiesPart;
    private final NoArgCommandFlag pasteBiomesPart;
    private final ArgAcceptingCommandFlag sourceMaskPart;
    private final CommandArgument radiusPart16;
    private final CommandArgument iterationsPart;
    private final CommandArgument maskPart3;
    private final CommandArgument iterationsPart2;
    private final ArgAcceptingCommandFlag snowBlockCountPart;
    private final ArgAcceptingCommandFlag maskPart4;
    private final CommandArgument radiusPart17;
    private final CommandArgument radiusPart18;
    private final NoArgCommandFlag fromMaxYPart;
    private final CommandArgument radiusPart19;
    private final NoArgCommandFlag killPetsPart;
    private final NoArgCommandFlag killNpcsPart;
    private final NoArgCommandFlag killGolemsPart;
    private final NoArgCommandFlag killAnimalsPart;
    private final NoArgCommandFlag killAmbientPart;
    private final NoArgCommandFlag killWithNamePart;
    private final NoArgCommandFlag killFriendlyPart;
    private final NoArgCommandFlag killArmorStandsPart;
    private final NoArgCommandFlag killWaterPart;
    
    private BrushCommandsRegistration() {
        this.radiusPart = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to sample for blending")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.minFreqDiffPart = CommandParts.arg(TranslatableComponent.of("minFreqDiff"), TextComponent.of("Minimum difference in frequency to change block")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.onlyAirPart = CommandParts.flag('a', TextComponent.of("Compare only air vs existing blocks")).build();
        this.maskPart = CommandParts.flag('m', TextComponent.of("Mask to limit blocks being considered")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.mask_Key)).build();
        this.radiusPart2 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius for eroding")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.erodefacesPart = CommandParts.arg(TranslatableComponent.of("erodefaces"), TextComponent.of("erodeFaces")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.erodeRecPart = CommandParts.arg(TranslatableComponent.of("erodeRec"), TextComponent.of("erodeRec")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.fillFacesPart = CommandParts.arg(TranslatableComponent.of("fillFaces"), TextComponent.of("fillFaces")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.fillRecPart = CommandParts.arg(TranslatableComponent.of("fillRec"), TextComponent.of("fillRec")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.erodefacesPart2 = CommandParts.arg(TranslatableComponent.of("erodefaces"), TextComponent.of("erodeFaces")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"6")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.erodeRecPart2 = CommandParts.arg(TranslatableComponent.of("erodeRec"), TextComponent.of("erodeRec")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.fillFacesPart2 = CommandParts.arg(TranslatableComponent.of("fillFaces"), TextComponent.of("fillFaces")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.fillPart = CommandParts.arg(TranslatableComponent.of("fill"), TextComponent.of("Pattern")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.pattern_Key)).build();
        this.filledPart = CommandParts.arg(TranslatableComponent.of("filled"), TextComponent.of("Whether the circle should be filled")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"false")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.boolean_Key)).build();
        this.depthFirstPart = CommandParts.flag('d', TextComponent.of("Apply in depth first order")).build();
        this.radiusPart3 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to sample for blending")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.shellPart = CommandParts.flag('h', TextComponent.of("Create only a shell")).build();
        this.selectPart = CommandParts.flag('s', TextComponent.of("Selects the clicked point after drawing")).build();
        this.flatPart = CommandParts.flag('f', TextComponent.of("Create a flat line")).build();
        this.radiusPart4 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to sample for blending")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"25")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.copiesPart = CommandParts.arg(TranslatableComponent.of("copies"), TextComponent.of("int")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"-1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.lengthFactorPart = CommandParts.arg(TranslatableComponent.of("lengthFactor"), TextComponent.of("Length of wire compared to distance between points")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1.2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.selectPart2 = CommandParts.flag('s', TextComponent.of("Select the clicked point after drawing")).build();
        this.facingDirectionPart = CommandParts.flag('d', TextComponent.of("sags the catenary toward the facing direction")).build();
        this.tensionPart = CommandParts.arg(TranslatableComponent.of("tension"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.biasPart = CommandParts.arg(TranslatableComponent.of("bias"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.continuityPart = CommandParts.arg(TranslatableComponent.of("continuity"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.qualityPart = CommandParts.arg(TranslatableComponent.of("quality"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.radiusPart5 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("radii to multiply x,y,z by")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.vector3_Key)).build();
        this.sphericityPart = CommandParts.arg(TranslatableComponent.of("roundness"), TextComponent.of("roundness")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"100")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.frequencyPart = CommandParts.arg(TranslatableComponent.of("frequency"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"30")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.amplitudePart = CommandParts.arg(TranslatableComponent.of("amplitude"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"50")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.radiusPart6 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to sample for blending")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.countPart = CommandParts.arg(TranslatableComponent.of("count"), TextComponent.of("Lines")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"10")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.radiusPart7 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("Expression")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.imagePart = CommandParts.arg(TranslatableComponent.of("image"), TextComponent.of("String")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.rotationPart = CommandParts.arg(TranslatableComponent.of("rotation"), TextComponent.of("rotation")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.yscalePart = CommandParts.arg(TranslatableComponent.of("yscale"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.onlyWhitePart = CommandParts.flag('w', TextComponent.of("Apply at maximum saturation")).build();
        this.randomRotatePart = CommandParts.flag('r', TextComponent.of("Apply random rotation")).build();
        this.imageURLPart = CommandParts.arg(TranslatableComponent.of("imageURL"), TextComponent.of("Image URL (imgur only)")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.radiusPart8 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The size of the brush")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.yscalePart2 = CommandParts.arg(TranslatableComponent.of("yscale"), TextComponent.of("scale height")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.alphaPart = CommandParts.flag('a', TextComponent.of("Use image Alpha")).build();
        this.fadeOutPart = CommandParts.flag('f', TextComponent.of("Blend the image with existing terrain")).build();
        this.radiusPart9 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("radius")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.pointsPart = CommandParts.arg(TranslatableComponent.of("points"), TextComponent.of("points")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.distancePart = CommandParts.arg(TranslatableComponent.of("distance"), TextComponent.of("distance")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.overlayPart = CommandParts.flag('o', TextComponent.of("Overlay the block")).build();
        this.maskPart2 = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("Mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.mask_Key)).build();
        this.clipboardStrPart = CommandParts.arg(TranslatableComponent.of("clipboard"), TextComponent.of("Clipboard uri")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.radiusPart10 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("Expression")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"30")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.densityPart = CommandParts.arg(TranslatableComponent.of("density"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"50")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.rotatePart = CommandParts.flag('r', TextComponent.of("Apply random rotation")).build();
        this.radiusPart11 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("Expression")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.patternLayersPart = CommandParts.arg(TranslatableComponent.of("patternLayers"), TextComponent.of("List of comma-separated patterns")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.pattern_patternList_Key)).build();
        this.pointsPart2 = CommandParts.arg(TranslatableComponent.of("points"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.recursionPart = CommandParts.arg(TranslatableComponent.of("recursion"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.solidPart = CommandParts.arg(TranslatableComponent.of("solid"), TextComponent.of("boolean")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"true")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.boolean_Key)).build();
        this.radiusPart12 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The minimum distance between each point")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.distancePart2 = CommandParts.arg(TranslatableComponent.of("distance"), TextComponent.of("double")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.commandStrPart = CommandParts.arg(TranslatableComponent.of("commandStr"), TextComponent.of("List of comma-separated commands")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.printPart = CommandParts.flag('p', TextComponent.of("Show any printed output")).build();
        this.randomRotatePart2 = CommandParts.flag('r', TextComponent.of("Random off-axis rotation")).build();
        this.layersPart = CommandParts.flag('l', TextComponent.of("Work on snow layers")).build();
        this.dontSmoothPart = CommandParts.flag('s', TextComponent.of("Disable smoothing")).build();
        this.randomRotatePart3 = CommandParts.flag('r', TextComponent.of("Enables random off-axis rotation")).build();
        this.layersPart2 = CommandParts.flag('l', TextComponent.of("Will work on snow layers")).build();
        this.dontSmoothPart2 = CommandParts.flag('s', TextComponent.of("Disables smoothing")).build();
        this.randomRotatePart4 = CommandParts.flag('r', TextComponent.of("Apply random rotation on paste")).build();
        this.autoRotatePart = CommandParts.flag('a', TextComponent.of("Apply auto view based rotation on paste")).build();
        this.inputPart = CommandParts.arg(TranslatableComponent.of("input"), TextComponent.of("Command to run")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.namePart = CommandParts.arg(TranslatableComponent.of("name"), TextComponent.of("String name")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.rootPart = CommandParts.flag('g', TextComponent.of("Save the brush globally")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("Prints the requested page")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.shapePart = CommandParts.arg(TranslatableComponent.of("shape"), TextComponent.of("The shape of the region")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.regionFactory_Key)).build();
        this.radiusPart13 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The size of the brush")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.expressionPart = CommandParts.arg(TranslatableComponent.of("expression"), TextComponent.of("Expression to apply")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"y-=0.2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.string_Key)).build();
        this.useRawCoordsPart = CommandParts.flag('r', TextComponent.of("Use the game's coordinate origin")).build();
        this.usePlacementPart = CommandParts.flag('o', TextComponent.of("Use the placement position as the origin")).build();
        this.patternPart = CommandParts.arg(TranslatableComponent.of("pattern"), TextComponent.of("The pattern of blocks to set")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.pattern_Key)).build();
        this.densityPart2 = CommandParts.arg(TranslatableComponent.of("density"), TextComponent.of("The density of the brush")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"20")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.typePart = CommandParts.arg(TranslatableComponent.of("type"), TextComponent.of("The type of tree to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.treeType_Key)).build();
        this.stackPart = CommandParts.flag('s', TextComponent.of("Whether to stack snow")).build();
        this.radiusPart14 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the sphere")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.hollowPart = CommandParts.flag('h', TextComponent.of("Create hollow spheres instead")).build();
        this.fallingPart = CommandParts.flag('f', TextComponent.of("Create falling spheres instead")).build();
        this.radiusPart15 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius of the cylinder")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.heightPart = CommandParts.arg(TranslatableComponent.of("height"), TextComponent.of("The height of the cylinder")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.thicknessPart = CommandParts.arg(TranslatableComponent.of("thickness"), TextComponent.of("The thickness of the cylinder. Requires -h switch be given. 0 creates a standard hollow cylinder.")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.double_Key)).build();
        this.hollowPart2 = CommandParts.flag('h', TextComponent.of("Create hollow cylinders instead")).build();
        this.ignoreAirPart = CommandParts.flag('a', TextComponent.of("Don't paste air from the clipboard")).build();
        this.usingOriginPart = CommandParts.flag('o', TextComponent.of("Paste starting at the target location, instead of centering on it")).build();
        this.pasteEntitiesPart = CommandParts.flag('e', TextComponent.of("Paste entities if available")).build();
        this.pasteBiomesPart = CommandParts.flag('b', TextComponent.of("Paste biomes if available")).build();
        this.sourceMaskPart = CommandParts.flag('m', TextComponent.of("Skip blocks matching this mask in the clipboard")).withRequiredArg().argNamed(TranslatableComponent.of("sourceMask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.mask_clipboardMask_Key)).build();
        this.radiusPart16 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to sample for softening")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"2")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.iterationsPart = CommandParts.arg(TranslatableComponent.of("iterations"), TextComponent.of("The number of iterations to perform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"4")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.maskPart3 = CommandParts.arg(TranslatableComponent.of("mask"), TextComponent.of("The mask of blocks to use for the heightmap")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.mask_Key)).build();
        this.iterationsPart2 = CommandParts.arg(TranslatableComponent.of("iterations"), TextComponent.of("The number of iterations to perform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.snowBlockCountPart = CommandParts.flag('l', TextComponent.of("The number of snow blocks under snow")).withRequiredArg().argNamed(TranslatableComponent.of("snowBlockCount")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.integer_Key)).build();
        this.maskPart4 = CommandParts.flag('m', TextComponent.of("The mask of blocks to use for the heightmap")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.mask_Key)).build();
        this.radiusPart17 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to extinguish")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.radiusPart18 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("The radius to apply gravity in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.fromMaxYPart = CommandParts.flag('h', TextComponent.of("Affect blocks starting at max Y, rather than the target location Y + radius")).build();
        this.radiusPart19 = CommandParts.arg(TranslatableComponent.of("radius"), TextComponent.of("Radius to kill mobs in")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"5")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BrushCommandsRegistration.expression_Key)).build();
        this.killPetsPart = CommandParts.flag('p', TextComponent.of("Also kill pets")).build();
        this.killNpcsPart = CommandParts.flag('n', TextComponent.of("Also kill NPCs")).build();
        this.killGolemsPart = CommandParts.flag('g', TextComponent.of("Also kill golems")).build();
        this.killAnimalsPart = CommandParts.flag('a', TextComponent.of("Also kill animals")).build();
        this.killAmbientPart = CommandParts.flag('b', TextComponent.of("Also kill ambient mobs")).build();
        this.killWithNamePart = CommandParts.flag('t', TextComponent.of("Also kill mobs with name tags")).build();
        this.killFriendlyPart = CommandParts.flag('f', TextComponent.of("Also kill all friendly mobs (Applies the flags `-abgnpt`)")).build();
        this.killArmorStandsPart = CommandParts.flag('r', TextComponent.of("Also destroy armor stands")).build();
        this.killWaterPart = CommandParts.flag('w', TextComponent.of("Also kill water mobs")).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static BrushCommandsRegistration builder() {
        return new BrushCommandsRegistration();
    }
    
    @Override
    public BrushCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public BrushCommandsRegistration containerInstance(final BrushCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public BrushCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public BrushCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("blendball", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"bb", (Object)"blend"));
            b.description(TextComponent.of("Smooths and blends terrain"));
            b.footer(TextComponent.of("Smooths and blends terrain\nPic: https://i.imgur.com/cNUQUkj.png \u2192 https://i.imgur.com/hFOFsNf.png"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart, (Object)this.minFreqDiffPart, (Object)this.onlyAirPart, (Object)this.maskPart));
            b.action(this::cmd$blendball);
            final Method commandMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "blendBallBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("erode", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Erodes terrain"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart2, (Object)this.erodefacesPart, (Object)this.erodeRecPart, (Object)this.fillFacesPart, (Object)this.fillRecPart));
            b.action(this::cmd$erode);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(BrushCommands.class, "erodeBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("pull", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Pull terrain towards you"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart, (Object)this.erodefacesPart2, (Object)this.erodeRecPart2, (Object)this.fillFacesPart2, (Object)this.fillRecPart));
            b.action(this::cmd$pull);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(BrushCommands.class, "pullBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("circle", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Creates a circle, which revolves around your facing direction"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart, (Object)this.filledPart));
            b.action(this::cmd$circle);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(BrushCommands.class, "circleBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("recursive", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"recurse", (Object)"r"));
            b.description(TextComponent.of("Set all connected blocks"));
            b.footer(TextComponent.of("Set all connected blocks\nNote: Set a mask to recurse along specific blocks"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart, (Object)this.depthFirstPart));
            b.action(this::cmd$recursive);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(BrushCommands.class, "recursiveBrush", InjectedValueAccess.class, EditSession.class, Pattern.class, Expression.class, Boolean.TYPE);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("line", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"l"));
            b.description(TextComponent.of("Create lines"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart3, (Object)this.shellPart, (Object)this.selectPart, (Object)this.flatPart));
            b.action(this::cmd$line);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(BrushCommands.class, "lineBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("spline", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"spl", (Object)"curve"));
            b.description(TextComponent.of("Join multiple objects together in a curve"));
            b.footer(TextComponent.of("""
                                      Click to select some objects,click the same block twice to connect the objects.
                                      Insufficient brush radius, or clicking the the wrong spot will result in undesired shapes. The shapes must be simple lines or loops.
                                      Pic1: http://i.imgur.com/CeRYAoV.jpg -> http://i.imgur.com/jtM0jA4.png
                                      Pic2: http://i.imgur.com/bUeyc72.png -> http://i.imgur.com/tg6MkcF.pngTutorial: https://www.planetminecraft.com/blog/fawe-tutorial/"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart4));
            b.action(this::cmd$spline);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(BrushCommands.class, "splineBrush", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("sweep", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"sw", (Object)"vaesweep"));
            b.description(TextComponent.of("Sweep your clipboard content along a curve"));
            b.footer(TextComponent.of("""
                                      Sweeps your clipboard content along a curve.
                                      Define a curve by selecting the individual points with a brush
                                      Set [copies] to a value > 0 if you want to have your selection pasted a limited amount of times equally spaced on the curve"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.copiesPart));
            b.action(this::cmd$sweep);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(BrushCommands.class, "sweepBrush", Player.class, InjectedValueAccess.class, Integer.TYPE);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("catenary", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"cat", (Object)"gravityline", (Object)"saggedline"));
            b.description(TextComponent.of("Create a hanging line between two points"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.lengthFactorPart, (Object)this.radiusPart3, (Object)this.shellPart, (Object)this.selectPart2, (Object)this.facingDirectionPart));
            b.action(this::cmd$catenary);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(BrushCommands.class, "catenaryBrush", InjectedValueAccess.class, Pattern.class, Double.TYPE, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("surfacespline", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"sspline", (Object)"sspl"));
            b.description(TextComponent.of("Draws a spline (curved line) on the surface"));
            b.footer(TextComponent.of("Create a spline on the surface\nVideo: https://www.youtube.com/watch?v=CukvVOi4jv8"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart3, (Object)this.tensionPart, (Object)this.biasPart, (Object)this.continuityPart, (Object)this.qualityPart));
            b.action(this::cmd$surfacespline);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceSpline", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("rock", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"blob"));
            b.description(TextComponent.of("Creates a distorted sphere"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart5, (Object)this.sphericityPart, (Object)this.frequencyPart, (Object)this.amplitudePart));
            b.action(this::cmd$rock);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(BrushCommands.class, "blobBrush", InjectedValueAccess.class, Pattern.class, Vector3.class, Double.TYPE, Double.TYPE, Double.TYPE);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("shatter", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"partition", (Object)"split"));
            b.description(TextComponent.of("Creates random lines to break the terrain into pieces"));
            b.footer(TextComponent.of("Creates uneven lines separating terrain into multiple pieces\nPic: https://i.imgur.com/2xKsZf2.png"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart6, (Object)this.countPart));
            b.action(this::cmd$shatter);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(BrushCommands.class, "shatterBrush", EditSession.class, InjectedValueAccess.class, Pattern.class, Expression.class, Integer.TYPE);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("stencil", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Use a height map to paint a surface"));
            b.footer(TextComponent.of("Use a height map to paint any surface."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart7, (Object)this.imagePart, (Object)this.rotationPart, (Object)this.yscalePart, (Object)this.onlyWhitePart, (Object)this.randomRotatePart));
            b.action(this::cmd$stencil);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(BrushCommands.class, "stencilBrush", Player.class, LocalSession.class, InjectedValueAccess.class, Pattern.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("image", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Use a height map to paint a surface"));
            b.footer(TextComponent.of("Use a height map to paint any surface.\n"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.imageURLPart, (Object)this.radiusPart8, (Object)this.yscalePart2, (Object)this.alphaPart, (Object)this.fadeOutPart));
            b.action(this::cmd$image);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(BrushCommands.class, "imageBrush", LocalSession.class, InjectedValueAccess.class, String.class, Expression.class, Double.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("surface", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"surf"));
            b.description(TextComponent.of("Use a height map to paint a surface"));
            b.footer(TextComponent.of("Use a height map to paint any surface."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart7));
            b.action(this::cmd$surface);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceBrush", InjectedValueAccess.class, Pattern.class, Expression.class);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
            return;
        });
        this.commandManager.register("scatter", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Scatter a pattern on a surface"));
            b.footer(TextComponent.of("Set a number of blocks randomly on a surface each a certain distance apart.\nVideo: https://youtu.be/RPZIaTbqoZw?t=34s"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart9, (Object)this.pointsPart, (Object)this.distancePart, (Object)this.overlayPart));
            b.action(this::cmd$scatter);
            final Method commandMethod16 = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Boolean.TYPE);
            final Command.Condition condition16 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod16);
            b.condition(condition16);
            return;
        });
        this.commandManager.register("populateschematic", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"populateschem", (Object)"popschem", (Object)"pschem", (Object)"ps"));
            b.description(TextComponent.of("Scatter a schematic on a surface"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.maskPart2, (Object)this.clipboardStrPart, (Object)this.radiusPart10, (Object)this.densityPart, (Object)this.rotatePart));
            b.action(this::cmd$populateschematic);
            final Method commandMethod17 = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterSchemBrush", Player.class, InjectedValueAccess.class, Mask.class, String.class, Expression.class, Double.TYPE, Boolean.TYPE);
            final Command.Condition condition17 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod17);
            b.condition(condition17);
            return;
        });
        this.commandManager.register("layer", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Replaces terrain with a layer."));
            b.footer(TextComponent.of("""
                                      Replaces terrain with a layer.
                                      Example: /br layer 5 oak_planks,orange_stained_glass,magenta_stained_glass,black_wool - Places several layers on a surface
                                      Pic: https://i.imgur.com/XV0vYoX.png"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart11, (Object)this.patternLayersPart));
            b.action(this::cmd$layer);
            final Method commandMethod18 = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceLayer", InjectedValueAccess.class, Expression.class, List.class);
            final Command.Condition condition18 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod18);
            b.condition(condition18);
            return;
        });
        this.commandManager.register("splatter", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Splatter a pattern on a surface"));
            b.footer(TextComponent.of("""
                                      Sets a bunch of blocks randomly on a surface.
                                      Pic: https://i.imgur.com/hMD29oO.png
                                      Example: /br splatter stone,dirt 30 15
                                      Note: The seeds define how many splotches there are, recursion defines how large, solid defines whether the pattern is applied per seed, else per block."""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fillPart, (Object)this.radiusPart7, (Object)this.pointsPart2, (Object)this.recursionPart, (Object)this.solidPart));
            b.action(this::cmd$splatter);
            final Method commandMethod19 = RegistrationUtil.getCommandMethod(BrushCommands.class, "splatterBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Boolean.TYPE);
            final Command.Condition condition19 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod19);
            b.condition(condition19);
            return;
        });
        this.commandManager.register("scattercommand", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"scattercmd", (Object)"scmd", (Object)"scommand"));
            b.description(TextComponent.of("Run commands at random points on a surface"));
            b.footer(TextComponent.of("""
                                      Run commands at random points on a surface
                                       - Your selection will be expanded to the specified size around each point
                                       - Placeholders: {x}, {y}, {z}, {world}, {size}"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart12, (Object)this.pointsPart2, (Object)this.distancePart2, (Object)this.commandStrPart, (Object)this.printPart));
            b.action(this::cmd$scattercommand);
            final Method commandMethod20 = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterCommandBrush", Player.class, InjectedValueAccess.class, Expression.class, Double.TYPE, Double.TYPE, List.class, Boolean.TYPE);
            final Command.Condition condition20 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod20);
            b.condition(condition20);
            return;
        });
        this.commandManager.register("height", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"heightmap"));
            b.description(TextComponent.of("Raise or lower terrain using a heightmap"));
            b.footer(TextComponent.of("""
                                      This brush raises and lowers land.
                                      Note: Use a negative yscale to reduce height
                                      Snow Pic: https://i.imgur.com/Hrzn0I4.png"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart7, (Object)this.yscalePart, (Object)this.imagePart, (Object)this.rotationPart, (Object)this.randomRotatePart2, (Object)this.layersPart, (Object)this.dontSmoothPart));
            b.action(this::cmd$height);
            final Method commandMethod21 = RegistrationUtil.getCommandMethod(BrushCommands.class, "heightBrush", Player.class, LocalSession.class, Expression.class, Double.TYPE, String.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
            final Command.Condition condition21 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod21);
            b.condition(condition21);
            return;
        });
        this.commandManager.register("cliff", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"flatcylinder"));
            b.description(TextComponent.of("Cliff brush"));
            b.footer(TextComponent.of("This brush flattens terrain and creates cliffs."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart7, (Object)this.imagePart, (Object)this.rotationPart, (Object)this.yscalePart, (Object)this.randomRotatePart3, (Object)this.layersPart2, (Object)this.dontSmoothPart2));
            b.action(this::cmd$cliff);
            final Method commandMethod22 = RegistrationUtil.getCommandMethod(BrushCommands.class, "cliffBrush", Player.class, LocalSession.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
            final Command.Condition condition22 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod22);
            b.condition(condition22);
            return;
        });
        this.commandManager.register("flatten", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"flatmap", (Object)"flat"));
            b.description(TextComponent.of("This brush raises or lowers land towards the clicked point"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart7, (Object)this.imagePart, (Object)this.rotationPart, (Object)this.yscalePart, (Object)this.randomRotatePart3, (Object)this.layersPart2, (Object)this.dontSmoothPart2));
            b.action(this::cmd$flatten);
            final Method commandMethod23 = RegistrationUtil.getCommandMethod(BrushCommands.class, "flattenBrush", Player.class, LocalSession.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
            final Command.Condition condition23 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod23);
            b.condition(condition23);
            return;
        });
        this.commandManager.register("copypaste", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"cp", (Object)"copypasta"));
            b.description(TextComponent.of("Copy Paste brush"));
            b.footer(TextComponent.of("""
                                      Left click the base of an object to copy.
                                      Right click to paste
                                      Note: Works well with the clipboard scroll action
                                      Video: https://www.youtube.com/watch?v=RPZIaTbqoZw"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart7, (Object)this.randomRotatePart4, (Object)this.autoRotatePart));
            b.action(this::cmd$copypaste);
            final Method commandMethod24 = RegistrationUtil.getCommandMethod(BrushCommands.class, "copy", Player.class, LocalSession.class, InjectedValueAccess.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition24 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod24);
            b.condition(condition24);
            return;
        });
        this.commandManager.register("command", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"cmd"));
            b.description(TextComponent.of("Command brush"));
            b.footer(TextComponent.of("""
                                      Run the commands at the clicked position.
                                       - Your selection will be expanded to the specified size around each point
                                       - Placeholders: {x}, {y}, {z}, {world}, {size}"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart11, (Object)this.inputPart));
            b.action(this::cmd$command);
            final Method commandMethod25 = RegistrationUtil.getCommandMethod(BrushCommands.class, "command", InjectedValueAccess.class, Expression.class, List.class);
            final Command.Condition condition25 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod25);
            b.condition(condition25);
            return;
        });
        this.commandManager.register("savebrush", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"save"));
            b.description(TextComponent.of("Save your current brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.namePart, (Object)this.rootPart));
            b.action(this::cmd$savebrush);
            final Method commandMethod26 = RegistrationUtil.getCommandMethod(BrushCommands.class, "saveBrush", Player.class, LocalSession.class, String.class, Boolean.TYPE);
            final Command.Condition condition26 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod26);
            b.condition(condition26);
            return;
        });
        this.commandManager.register("/listbrush", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("List saved brushes"));
            b.footer(TextComponent.of("List all brushes in the brush directory"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.pagePart));
            b.action(this::cmd$_listbrush);
            final Method commandMethod27 = RegistrationUtil.getCommandMethod(BrushCommands.class, "list", Actor.class, InjectedValueAccess.class, Integer.TYPE);
            final Command.Condition condition27 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod27);
            b.condition(condition27);
            return;
        });
        this.commandManager.register("deform", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Deform brush, applies an expression to an area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart13, (Object)this.expressionPart, (Object)this.useRawCoordsPart, (Object)this.usePlacementPart));
            b.action(this::cmd$deform);
            final Method commandMethod28 = RegistrationUtil.getCommandMethod(BrushCommands.class, "deform", Player.class, LocalSession.class, RegionFactory.class, Double.TYPE, String.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition28 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod28);
            b.condition(condition28);
            return;
        });
        this.commandManager.register("set", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set brush, sets all blocks in the area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart8, (Object)this.patternPart));
            b.action(this::cmd$set);
            final Method commandMethod29 = RegistrationUtil.getCommandMethod(BrushCommands.class, "set", Player.class, LocalSession.class, RegionFactory.class, Expression.class, Pattern.class);
            final Command.Condition condition29 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod29);
            b.condition(condition29);
            return;
        });
        this.commandManager.register("forest", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Forest brush, creates a forest in the area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart8, (Object)this.densityPart2, (Object)this.typePart));
            b.action(this::cmd$forest);
            final Method commandMethod30 = RegistrationUtil.getCommandMethod(BrushCommands.class, "forest", Player.class, LocalSession.class, RegionFactory.class, Expression.class, Double.TYPE, TreeGenerator.TreeType.class);
            final Command.Condition condition30 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod30);
            b.condition(condition30);
            return;
        });
        this.commandManager.register("raise", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Raise brush, raise all blocks by one"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart8));
            b.action(this::cmd$raise);
            final Method commandMethod31 = RegistrationUtil.getCommandMethod(BrushCommands.class, "raise", Player.class, LocalSession.class, RegionFactory.class, Expression.class);
            final Command.Condition condition31 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod31);
            b.condition(condition31);
            return;
        });
        this.commandManager.register("lower", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Lower brush, lower all blocks by one"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart8));
            b.action(this::cmd$lower);
            final Method commandMethod32 = RegistrationUtil.getCommandMethod(BrushCommands.class, "lower", Player.class, LocalSession.class, RegionFactory.class, Expression.class);
            final Command.Condition condition32 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod32);
            b.condition(condition32);
            return;
        });
        this.commandManager.register("snow", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Snow brush, sets snow in the area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.shapePart, (Object)this.radiusPart13, (Object)this.stackPart));
            b.action(this::cmd$snow);
            final Method commandMethod33 = RegistrationUtil.getCommandMethod(BrushCommands.class, "snow", Player.class, LocalSession.class, RegionFactory.class, Double.TYPE, Boolean.TYPE);
            final Command.Condition condition33 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod33);
            b.condition(condition33);
            return;
        });
        this.commandManager.register("sphere", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"s"));
            b.description(TextComponent.of("Choose the sphere brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiusPart14, (Object)this.hollowPart, (Object)this.fallingPart));
            b.action(this::cmd$sphere);
            final Method commandMethod34 = RegistrationUtil.getCommandMethod(BrushCommands.class, "sphereBrush", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition34 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod34);
            b.condition(condition34);
            return;
        });
        this.commandManager.register("cylinder", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"cyl", (Object)"c"));
            b.description(TextComponent.of("Choose the cylinder brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.patternPart, (Object)this.radiusPart15, (Object)this.heightPart, (Object)this.thicknessPart, (Object)this.hollowPart2));
            b.action(this::cmd$cylinder);
            final Method commandMethod35 = RegistrationUtil.getCommandMethod(BrushCommands.class, "cylinderBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Integer.TYPE, Double.TYPE, Boolean.TYPE);
            final Command.Condition condition35 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod35);
            b.condition(condition35);
            return;
        });
        this.commandManager.register("clipboard", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("@Deprecated use instead: `/br copypaste`)"));
            b.footer(TextComponent.of("Choose the clipboard brush.\nWithout the -o flag, the paste will appear centered at the target location. With the flag, then the paste will appear relative to where you had stood relative to the copied area when you copied it."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.ignoreAirPart, (Object)this.usingOriginPart, (Object)this.pasteEntitiesPart, (Object)this.pasteBiomesPart, (Object)this.sourceMaskPart));
            b.action(this::cmd$clipboard);
            final Method commandMethod36 = RegistrationUtil.getCommandMethod(BrushCommands.class, "clipboardBrush", Player.class, LocalSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class, InjectedValueAccess.class);
            final Command.Condition condition36 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod36);
            b.condition(condition36);
            return;
        });
        this.commandManager.register("smooth", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose the terrain softener brush"));
            b.footer(TextComponent.of("Example: '/brush smooth 2 4 grass_block,dirt,stone'"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart16, (Object)this.iterationsPart, (Object)this.maskPart3));
            b.action(this::cmd$smooth);
            final Method commandMethod37 = RegistrationUtil.getCommandMethod(BrushCommands.class, "smoothBrush", Player.class, LocalSession.class, Expression.class, Integer.TYPE, Mask.class, InjectedValueAccess.class);
            final Command.Condition condition37 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod37);
            b.condition(condition37);
            return;
        });
        this.commandManager.register("snowsmooth", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose the snow terrain softener brush"));
            b.footer(TextComponent.of("Example: '/brush snowsmooth 5 1 -l 3'"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart16, (Object)this.iterationsPart2, (Object)this.snowBlockCountPart, (Object)this.maskPart4));
            b.action(this::cmd$snowsmooth);
            final Method commandMethod38 = RegistrationUtil.getCommandMethod(BrushCommands.class, "snowSmoothBrush", Player.class, LocalSession.class, Expression.class, Integer.TYPE, Integer.TYPE, Mask.class, InjectedValueAccess.class);
            final Command.Condition condition38 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod38);
            b.condition(condition38);
            return;
        });
        this.commandManager.register("extinguish", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"ex"));
            b.description(TextComponent.of("Shortcut fire extinguisher brush"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart17));
            b.action(this::cmd$extinguish);
            final Method commandMethod39 = RegistrationUtil.getCommandMethod(BrushCommands.class, "extinguishBrush", InjectedValueAccess.class, EditSession.class, Expression.class);
            final Command.Condition condition39 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod39);
            b.condition(condition39);
            return;
        });
        this.commandManager.register("gravity", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"grav"));
            b.description(TextComponent.of("Gravity brush, simulates the effect of gravity"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart18, (Object)this.fromMaxYPart));
            b.action(this::cmd$gravity);
            final Method commandMethod40 = RegistrationUtil.getCommandMethod(BrushCommands.class, "gravityBrush", InjectedValueAccess.class, Expression.class, Boolean.TYPE);
            final Command.Condition condition40 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod40);
            b.condition(condition40);
            return;
        });
        this.commandManager.register("butcher", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"kill"));
            b.description(TextComponent.of("Butcher brush, kills mobs within a radius"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.radiusPart19, (Object)this.killPetsPart, (Object)this.killNpcsPart, (Object)this.killGolemsPart, (Object)this.killAnimalsPart, (Object)this.killAmbientPart, (Object)this.killWithNamePart, (Object)this.killFriendlyPart, (Object)this.killArmorStandsPart, (Object)this.killWaterPart));
            b.action(this::cmd$butcher);
            final Method commandMethod41 = RegistrationUtil.getCommandMethod(BrushCommands.class, "butcherBrush", Player.class, LocalSession.class, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
            final Command.Condition condition41 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod41);
            b.condition(condition41);
        });
    }
    
    private int cmd$blendball(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "blendBallBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.blendBallBrush(this.extract$context(parameters), this.extract$radius(parameters), this.extract$minFreqDiff(parameters), this.extract$onlyAir(parameters), this.extract$mask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$erode(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "erodeBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.erodeBrush(this.extract$context(parameters), this.extract$radius2(parameters), this.extract$erodefaces(parameters), this.extract$erodeRec(parameters), this.extract$fillFaces(parameters), this.extract$fillRec(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$pull(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "pullBrush", InjectedValueAccess.class, Expression.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.pullBrush(this.extract$context(parameters), this.extract$radius(parameters), this.extract$erodefaces2(parameters), this.extract$erodeRec2(parameters), this.extract$fillFaces2(parameters), this.extract$fillRec(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$circle(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "circleBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.circleBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius(parameters), this.extract$filled(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$recursive(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "recursiveBrush", InjectedValueAccess.class, EditSession.class, Pattern.class, Expression.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.recursiveBrush(this.extract$context(parameters), this.extract$editSession(parameters), this.extract$fill(parameters), this.extract$radius(parameters), this.extract$depthFirst(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$line(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "lineBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.lineBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius3(parameters), this.extract$shell(parameters), this.extract$select(parameters), this.extract$flat(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$spline(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "splineBrush", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.splineBrush(this.extract$player(parameters), this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius4(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$sweep(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "sweepBrush", Player.class, InjectedValueAccess.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.sweepBrush(this.extract$player(parameters), this.extract$context(parameters), this.extract$copies(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$catenary(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "catenaryBrush", InjectedValueAccess.class, Pattern.class, Double.TYPE, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.catenaryBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$lengthFactor(parameters), this.extract$radius3(parameters), this.extract$shell(parameters), this.extract$select2(parameters), this.extract$facingDirection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$surfacespline(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceSpline", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.surfaceSpline(this.extract$player(parameters), this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius3(parameters), this.extract$tension(parameters), this.extract$bias(parameters), this.extract$continuity(parameters), this.extract$quality(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$rock(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "blobBrush", InjectedValueAccess.class, Pattern.class, Vector3.class, Double.TYPE, Double.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.blobBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius5(parameters), this.extract$sphericity(parameters), this.extract$frequency(parameters), this.extract$amplitude(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$shatter(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "shatterBrush", EditSession.class, InjectedValueAccess.class, Pattern.class, Expression.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.shatterBrush(this.extract$editSession(parameters), this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius6(parameters), this.extract$count(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$stencil(final CommandParameters parameters) throws WorldEditException, FileNotFoundException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "stencilBrush", Player.class, LocalSession.class, InjectedValueAccess.class, Pattern.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.stencilBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius7(parameters), this.extract$image(parameters), this.extract$rotation(parameters), this.extract$yscale(parameters), this.extract$onlyWhite(parameters), this.extract$randomRotate(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$image(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "imageBrush", LocalSession.class, InjectedValueAccess.class, String.class, Expression.class, Double.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.imageBrush(this.extract$session(parameters), this.extract$context(parameters), this.extract$imageURL(parameters), this.extract$radius8(parameters), this.extract$yscale2(parameters), this.extract$alpha(parameters), this.extract$fadeOut(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$surface(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceBrush", InjectedValueAccess.class, Pattern.class, Expression.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.surfaceBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius7(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$scatter(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.scatterBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius9(parameters), this.extract$points(parameters), this.extract$distance(parameters), this.extract$overlay(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$populateschematic(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterSchemBrush", Player.class, InjectedValueAccess.class, Mask.class, String.class, Expression.class, Double.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.scatterSchemBrush(this.extract$player(parameters), this.extract$context(parameters), this.extract$mask2(parameters), this.extract$clipboardStr(parameters), this.extract$radius10(parameters), this.extract$density(parameters), this.extract$rotate(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$layer(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "surfaceLayer", InjectedValueAccess.class, Expression.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.surfaceLayer(this.extract$context(parameters), this.extract$radius11(parameters), this.extract$patternLayers(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$splatter(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "splatterBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Double.TYPE, Double.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.splatterBrush(this.extract$context(parameters), this.extract$fill(parameters), this.extract$radius7(parameters), this.extract$points2(parameters), this.extract$recursion(parameters), this.extract$solid(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$scattercommand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "scatterCommandBrush", Player.class, InjectedValueAccess.class, Expression.class, Double.TYPE, Double.TYPE, List.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.scatterCommandBrush(this.extract$player(parameters), this.extract$context(parameters), this.extract$radius12(parameters), this.extract$points2(parameters), this.extract$distance2(parameters), this.extract$commandStr(parameters), this.extract$print(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$height(final CommandParameters parameters) throws WorldEditException, FileNotFoundException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "heightBrush", Player.class, LocalSession.class, Expression.class, Double.TYPE, String.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.heightBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius7(parameters), this.extract$yscale(parameters), this.extract$image(parameters), this.extract$rotation(parameters), this.extract$randomRotate2(parameters), this.extract$layers(parameters), this.extract$dontSmooth(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$cliff(final CommandParameters parameters) throws WorldEditException, FileNotFoundException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "cliffBrush", Player.class, LocalSession.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cliffBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius7(parameters), this.extract$image(parameters), this.extract$rotation(parameters), this.extract$yscale(parameters), this.extract$randomRotate3(parameters), this.extract$layers2(parameters), this.extract$dontSmooth2(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$flatten(final CommandParameters parameters) throws WorldEditException, FileNotFoundException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "flattenBrush", Player.class, LocalSession.class, Expression.class, String.class, Integer.TYPE, Double.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.flattenBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius7(parameters), this.extract$image(parameters), this.extract$rotation(parameters), this.extract$yscale(parameters), this.extract$randomRotate3(parameters), this.extract$layers2(parameters), this.extract$dontSmooth2(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$copypaste(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "copy", Player.class, LocalSession.class, InjectedValueAccess.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.copy(this.extract$player(parameters), this.extract$session(parameters), this.extract$context(parameters), this.extract$radius7(parameters), this.extract$randomRotate4(parameters), this.extract$autoRotate(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$command(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "command", InjectedValueAccess.class, Expression.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.command(this.extract$context(parameters), this.extract$radius11(parameters), this.extract$input(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$savebrush(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "saveBrush", Player.class, LocalSession.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.saveBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$name(parameters), this.extract$root(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_listbrush(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "list", Actor.class, InjectedValueAccess.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.list(this.extract$actor(parameters), this.extract$args(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deform(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "deform", Player.class, LocalSession.class, RegionFactory.class, Double.TYPE, String.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deform(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius13(parameters), this.extract$expression(parameters), this.extract$useRawCoords(parameters), this.extract$usePlacement(parameters));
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
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "set", Player.class, LocalSession.class, RegionFactory.class, Expression.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.set(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius8(parameters), this.extract$pattern(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$forest(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "forest", Player.class, LocalSession.class, RegionFactory.class, Expression.class, Double.TYPE, TreeGenerator.TreeType.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.forest(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius8(parameters), this.extract$density2(parameters), this.extract$type(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$raise(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "raise", Player.class, LocalSession.class, RegionFactory.class, Expression.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.raise(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius8(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$lower(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "lower", Player.class, LocalSession.class, RegionFactory.class, Expression.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.lower(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius8(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$snow(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "snow", Player.class, LocalSession.class, RegionFactory.class, Double.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.snow(this.extract$player(parameters), this.extract$localSession(parameters), this.extract$shape(parameters), this.extract$radius13(parameters), this.extract$stack(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$sphere(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "sphereBrush", Player.class, InjectedValueAccess.class, Pattern.class, Expression.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.sphereBrush(this.extract$player(parameters), this.extract$context(parameters), this.extract$pattern(parameters), this.extract$radius14(parameters), this.extract$hollow(parameters), this.extract$falling(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$cylinder(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "cylinderBrush", InjectedValueAccess.class, Pattern.class, Expression.class, Integer.TYPE, Double.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cylinderBrush(this.extract$context(parameters), this.extract$pattern(parameters), this.extract$radius15(parameters), this.extract$height(parameters), this.extract$thickness(parameters), this.extract$hollow2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clipboard(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "clipboardBrush", Player.class, LocalSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.clipboardBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$ignoreAir(parameters), this.extract$usingOrigin(parameters), this.extract$pasteEntities(parameters), this.extract$pasteBiomes(parameters), this.extract$sourceMask(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$smooth(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "smoothBrush", Player.class, LocalSession.class, Expression.class, Integer.TYPE, Mask.class, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.smoothBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius16(parameters), this.extract$iterations(parameters), this.extract$mask3(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$snowsmooth(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "snowSmoothBrush", Player.class, LocalSession.class, Expression.class, Integer.TYPE, Integer.TYPE, Mask.class, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.snowSmoothBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius16(parameters), this.extract$iterations2(parameters), this.extract$snowBlockCount(parameters), this.extract$mask4(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$extinguish(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "extinguishBrush", InjectedValueAccess.class, EditSession.class, Expression.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.extinguishBrush(this.extract$context(parameters), this.extract$editSession(parameters), this.extract$radius17(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$gravity(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "gravityBrush", InjectedValueAccess.class, Expression.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.gravityBrush(this.extract$context(parameters), this.extract$radius18(parameters), this.extract$fromMaxY(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$butcher(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BrushCommands.class, "butcherBrush", Player.class, LocalSession.class, Expression.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, InjectedValueAccess.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.butcherBrush(this.extract$player(parameters), this.extract$session(parameters), this.extract$radius19(parameters), this.extract$killPets(parameters), this.extract$killNpcs(parameters), this.extract$killGolems(parameters), this.extract$killAnimals(parameters), this.extract$killAmbient(parameters), this.extract$killWithName(parameters), this.extract$killFriendly(parameters), this.extract$killArmorStands(parameters), this.extract$killWater(parameters), this.extract$context(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private InjectedValueAccess extract$context(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.injectedValueAccess_Key, "context", (Optional<InjectedValueAccess>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.injectedValueAccess_Key));
    }
    
    private Expression extract$radius(final CommandParameters parameters) {
        return this.radiusPart.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$minFreqDiff(final CommandParameters parameters) {
        return this.minFreqDiffPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private boolean extract$onlyAir(final CommandParameters parameters) {
        return this.onlyAirPart.in(parameters);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(BrushCommandsRegistration.mask_Key);
    }
    
    private Expression extract$radius2(final CommandParameters parameters) {
        return this.radiusPart2.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$erodefaces(final CommandParameters parameters) {
        return this.erodefacesPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$erodeRec(final CommandParameters parameters) {
        return this.erodeRecPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$fillFaces(final CommandParameters parameters) {
        return this.fillFacesPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$fillRec(final CommandParameters parameters) {
        return this.fillRecPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$erodefaces2(final CommandParameters parameters) {
        return this.erodefacesPart2.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$erodeRec2(final CommandParameters parameters) {
        return this.erodeRecPart2.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$fillFaces2(final CommandParameters parameters) {
        return this.fillFacesPart2.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private Pattern extract$fill(final CommandParameters parameters) {
        return this.fillPart.value(parameters).asSingle(BrushCommandsRegistration.pattern_Key);
    }
    
    private boolean extract$filled(final CommandParameters parameters) {
        return this.filledPart.value(parameters).asSingle(BrushCommandsRegistration.boolean_Key);
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.editSession_Key));
    }
    
    private boolean extract$depthFirst(final CommandParameters parameters) {
        return this.depthFirstPart.in(parameters);
    }
    
    private Expression extract$radius3(final CommandParameters parameters) {
        return this.radiusPart3.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private boolean extract$shell(final CommandParameters parameters) {
        return this.shellPart.in(parameters);
    }
    
    private boolean extract$select(final CommandParameters parameters) {
        return this.selectPart.in(parameters);
    }
    
    private boolean extract$flat(final CommandParameters parameters) {
        return this.flatPart.in(parameters);
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.player_Key));
    }
    
    private Expression extract$radius4(final CommandParameters parameters) {
        return this.radiusPart4.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$copies(final CommandParameters parameters) {
        return this.copiesPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private double extract$lengthFactor(final CommandParameters parameters) {
        return this.lengthFactorPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$select2(final CommandParameters parameters) {
        return this.selectPart2.in(parameters);
    }
    
    private boolean extract$facingDirection(final CommandParameters parameters) {
        return this.facingDirectionPart.in(parameters);
    }
    
    private double extract$tension(final CommandParameters parameters) {
        return this.tensionPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$bias(final CommandParameters parameters) {
        return this.biasPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$continuity(final CommandParameters parameters) {
        return this.continuityPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$quality(final CommandParameters parameters) {
        return this.qualityPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private Vector3 extract$radius5(final CommandParameters parameters) {
        return this.radiusPart5.value(parameters).asSingle(BrushCommandsRegistration.vector3_Key);
    }
    
    private double extract$sphericity(final CommandParameters parameters) {
        return this.sphericityPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$frequency(final CommandParameters parameters) {
        return this.frequencyPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$amplitude(final CommandParameters parameters) {
        return this.amplitudePart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private Expression extract$radius6(final CommandParameters parameters) {
        return this.radiusPart6.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$count(final CommandParameters parameters) {
        return this.countPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.localSession_Key));
    }
    
    private Expression extract$radius7(final CommandParameters parameters) {
        return this.radiusPart7.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private String extract$image(final CommandParameters parameters) {
        return this.imagePart.value(parameters).asSingle(BrushCommandsRegistration.string_Key);
    }
    
    private int extract$rotation(final CommandParameters parameters) {
        return this.rotationPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private double extract$yscale(final CommandParameters parameters) {
        return this.yscalePart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$onlyWhite(final CommandParameters parameters) {
        return this.onlyWhitePart.in(parameters);
    }
    
    private boolean extract$randomRotate(final CommandParameters parameters) {
        return this.randomRotatePart.in(parameters);
    }
    
    private String extract$imageURL(final CommandParameters parameters) {
        return this.imageURLPart.value(parameters).asSingle(BrushCommandsRegistration.string_Key);
    }
    
    private Expression extract$radius8(final CommandParameters parameters) {
        return this.radiusPart8.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private double extract$yscale2(final CommandParameters parameters) {
        return this.yscalePart2.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$alpha(final CommandParameters parameters) {
        return this.alphaPart.in(parameters);
    }
    
    private boolean extract$fadeOut(final CommandParameters parameters) {
        return this.fadeOutPart.in(parameters);
    }
    
    private Expression extract$radius9(final CommandParameters parameters) {
        return this.radiusPart9.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private double extract$points(final CommandParameters parameters) {
        return this.pointsPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$distance(final CommandParameters parameters) {
        return this.distancePart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$overlay(final CommandParameters parameters) {
        return this.overlayPart.in(parameters);
    }
    
    private Mask extract$mask2(final CommandParameters parameters) {
        return this.maskPart2.value(parameters).asSingle(BrushCommandsRegistration.mask_Key);
    }
    
    private String extract$clipboardStr(final CommandParameters parameters) {
        return this.clipboardStrPart.value(parameters).asSingle(BrushCommandsRegistration.string_Key);
    }
    
    private Expression extract$radius10(final CommandParameters parameters) {
        return this.radiusPart10.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private double extract$density(final CommandParameters parameters) {
        return this.densityPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$rotate(final CommandParameters parameters) {
        return this.rotatePart.in(parameters);
    }
    
    private Expression extract$radius11(final CommandParameters parameters) {
        return this.radiusPart11.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private List<Pattern> extract$patternLayers(final CommandParameters parameters) {
        return (List<Pattern>)this.patternLayersPart.value(parameters).asMultiple(BrushCommandsRegistration.pattern_patternList_Key);
    }
    
    private double extract$points2(final CommandParameters parameters) {
        return this.pointsPart2.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private double extract$recursion(final CommandParameters parameters) {
        return this.recursionPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$solid(final CommandParameters parameters) {
        return this.solidPart.value(parameters).asSingle(BrushCommandsRegistration.boolean_Key);
    }
    
    private Expression extract$radius12(final CommandParameters parameters) {
        return this.radiusPart12.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private double extract$distance2(final CommandParameters parameters) {
        return this.distancePart2.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private List<String> extract$commandStr(final CommandParameters parameters) {
        return (List<String>)this.commandStrPart.value(parameters).asMultiple(BrushCommandsRegistration.string_Key);
    }
    
    private boolean extract$print(final CommandParameters parameters) {
        return this.printPart.in(parameters);
    }
    
    private boolean extract$randomRotate2(final CommandParameters parameters) {
        return this.randomRotatePart2.in(parameters);
    }
    
    private boolean extract$layers(final CommandParameters parameters) {
        return this.layersPart.in(parameters);
    }
    
    private boolean extract$dontSmooth(final CommandParameters parameters) {
        return this.dontSmoothPart.in(parameters);
    }
    
    private boolean extract$randomRotate3(final CommandParameters parameters) {
        return this.randomRotatePart3.in(parameters);
    }
    
    private boolean extract$layers2(final CommandParameters parameters) {
        return this.layersPart2.in(parameters);
    }
    
    private boolean extract$dontSmooth2(final CommandParameters parameters) {
        return this.dontSmoothPart2.in(parameters);
    }
    
    private boolean extract$randomRotate4(final CommandParameters parameters) {
        return this.randomRotatePart4.in(parameters);
    }
    
    private boolean extract$autoRotate(final CommandParameters parameters) {
        return this.autoRotatePart.in(parameters);
    }
    
    private List<String> extract$input(final CommandParameters parameters) {
        return (List<String>)this.inputPart.value(parameters).asMultiple(BrushCommandsRegistration.string_Key);
    }
    
    private String extract$name(final CommandParameters parameters) {
        return this.namePart.value(parameters).asSingle(BrushCommandsRegistration.string_Key);
    }
    
    private boolean extract$root(final CommandParameters parameters) {
        return this.rootPart.in(parameters);
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.actor_Key));
    }
    
    private InjectedValueAccess extract$args(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.injectedValueAccess_Key, "args", (Optional<InjectedValueAccess>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.injectedValueAccess_Key));
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private LocalSession extract$localSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BrushCommandsRegistration.localSession_Key, "localSession", (Optional<LocalSession>)parameters.injectedValue((Key<T>)BrushCommandsRegistration.localSession_Key));
    }
    
    private RegionFactory extract$shape(final CommandParameters parameters) {
        return this.shapePart.value(parameters).asSingle(BrushCommandsRegistration.regionFactory_Key);
    }
    
    private double extract$radius13(final CommandParameters parameters) {
        return this.radiusPart13.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private String extract$expression(final CommandParameters parameters) {
        return this.expressionPart.value(parameters).asSingle(BrushCommandsRegistration.string_Key);
    }
    
    private boolean extract$useRawCoords(final CommandParameters parameters) {
        return this.useRawCoordsPart.in(parameters);
    }
    
    private boolean extract$usePlacement(final CommandParameters parameters) {
        return this.usePlacementPart.in(parameters);
    }
    
    private Pattern extract$pattern(final CommandParameters parameters) {
        return this.patternPart.value(parameters).asSingle(BrushCommandsRegistration.pattern_Key);
    }
    
    private double extract$density2(final CommandParameters parameters) {
        return this.densityPart2.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private TreeGenerator.TreeType extract$type(final CommandParameters parameters) {
        return this.typePart.value(parameters).asSingle(BrushCommandsRegistration.treeType_Key);
    }
    
    private boolean extract$stack(final CommandParameters parameters) {
        return this.stackPart.in(parameters);
    }
    
    private Expression extract$radius14(final CommandParameters parameters) {
        return this.radiusPart14.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private boolean extract$hollow(final CommandParameters parameters) {
        return this.hollowPart.in(parameters);
    }
    
    private boolean extract$falling(final CommandParameters parameters) {
        return this.fallingPart.in(parameters);
    }
    
    private Expression extract$radius15(final CommandParameters parameters) {
        return this.radiusPart15.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$height(final CommandParameters parameters) {
        return this.heightPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private double extract$thickness(final CommandParameters parameters) {
        return this.thicknessPart.value(parameters).asSingle(BrushCommandsRegistration.double_Key);
    }
    
    private boolean extract$hollow2(final CommandParameters parameters) {
        return this.hollowPart2.in(parameters);
    }
    
    private boolean extract$ignoreAir(final CommandParameters parameters) {
        return this.ignoreAirPart.in(parameters);
    }
    
    private boolean extract$usingOrigin(final CommandParameters parameters) {
        return this.usingOriginPart.in(parameters);
    }
    
    private boolean extract$pasteEntities(final CommandParameters parameters) {
        return this.pasteEntitiesPart.in(parameters);
    }
    
    private boolean extract$pasteBiomes(final CommandParameters parameters) {
        return this.pasteBiomesPart.in(parameters);
    }
    
    private Mask extract$sourceMask(final CommandParameters parameters) {
        return this.sourceMaskPart.value(parameters).asSingle(BrushCommandsRegistration.mask_clipboardMask_Key);
    }
    
    private Expression extract$radius16(final CommandParameters parameters) {
        return this.radiusPart16.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private int extract$iterations(final CommandParameters parameters) {
        return this.iterationsPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask3(final CommandParameters parameters) {
        return this.maskPart3.value(parameters).asSingle(BrushCommandsRegistration.mask_Key);
    }
    
    private int extract$iterations2(final CommandParameters parameters) {
        return this.iterationsPart2.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private int extract$snowBlockCount(final CommandParameters parameters) {
        return this.snowBlockCountPart.value(parameters).asSingle(BrushCommandsRegistration.integer_Key);
    }
    
    private Mask extract$mask4(final CommandParameters parameters) {
        return this.maskPart4.value(parameters).asSingle(BrushCommandsRegistration.mask_Key);
    }
    
    private Expression extract$radius17(final CommandParameters parameters) {
        return this.radiusPart17.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private Expression extract$radius18(final CommandParameters parameters) {
        return this.radiusPart18.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
    }
    
    private boolean extract$fromMaxY(final CommandParameters parameters) {
        return this.fromMaxYPart.in(parameters);
    }
    
    private Expression extract$radius19(final CommandParameters parameters) {
        return this.radiusPart19.value(parameters).asSingle(BrushCommandsRegistration.expression_Key);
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
    
    static {
        expression_Key = Key.of(Expression.class);
        integer_Key = Key.of(Integer.class);
        mask_Key = Key.of(Mask.class);
        pattern_Key = Key.of(Pattern.class);
        boolean_Key = Key.of(Boolean.class);
        double_Key = Key.of(Double.class);
        vector3_Key = Key.of(Vector3.class);
        string_Key = Key.of(String.class);
        pattern_patternList_Key = Key.of(Pattern.class, PatternList.class);
        regionFactory_Key = Key.of(RegionFactory.class);
        treeType_Key = Key.of(TreeGenerator.TreeType.class);
        mask_clipboardMask_Key = Key.of(Mask.class, ClipboardMask.class);
        injectedValueAccess_Key = Key.of(InjectedValueAccess.class);
        editSession_Key = Key.of(EditSession.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
        actor_Key = Key.of(Actor.class);
    }
}
