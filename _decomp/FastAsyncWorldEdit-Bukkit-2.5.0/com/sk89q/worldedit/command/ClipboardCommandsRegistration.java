// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.internal.annotation.Direction;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.ClipboardMask;
import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import java.util.List;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.function.mask.Mask;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class ClipboardCommandsRegistration implements CommandRegistration<ClipboardCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Mask> mask_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<String> string_Key;
    private static final Key<Mask> mask_clipboardMask_Key;
    private static final Key<Double> double_Key;
    private static final Key<BlockVector3> blockVector3_direction_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<Region> region_selection_Key;
    private static final Key<World> world_Key;
    private CommandManager commandManager;
    private ClipboardCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final NoArgCommandFlag copyEntitiesPart;
    private final NoArgCommandFlag copyBiomesPart;
    private final NoArgCommandFlag centerClipboardPart;
    private final ArgAcceptingCommandFlag maskPart;
    private final NoArgCommandFlag skipEntitiesPart;
    private final CommandArgument leavePatternPart;
    private final NoArgCommandFlag copyEntitiesPart2;
    private final NoArgCommandFlag copyBiomesPart2;
    private final ArgAcceptingCommandFlag maskPart2;
    private final CommandArgument formatNamePart;
    private final NoArgCommandFlag ignoreAirBlocksPart;
    private final NoArgCommandFlag atOriginPart;
    private final NoArgCommandFlag selectPastedPart;
    private final NoArgCommandFlag pasteEntitiesPart;
    private final NoArgCommandFlag pasteBiomesPart;
    private final NoArgCommandFlag onlySelectPart;
    private final ArgAcceptingCommandFlag sourceMaskPart;
    private final CommandArgument rotateYPart;
    private final CommandArgument rotateXPart;
    private final CommandArgument rotateZPart;
    private final CommandArgument directionPart;
    
    private ClipboardCommandsRegistration() {
        this.copyEntitiesPart = CommandParts.flag('e', TextComponent.of("Also copy entities")).build();
        this.copyBiomesPart = CommandParts.flag('b', TextComponent.of("Also copy biomes")).build();
        this.centerClipboardPart = CommandParts.flag('c', TextComponent.of("Set the origin of the clipboard to the center of the region, at the region's lowest y-level.")).build();
        this.maskPart = CommandParts.flag('m', TextComponent.of("Set the include mask, non-matching blocks become air")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.mask_Key)).build();
        this.skipEntitiesPart = CommandParts.flag('e', TextComponent.of("Skip copy entities")).build();
        this.leavePatternPart = CommandParts.arg(TranslatableComponent.of("leavePattern"), TextComponent.of("Pattern to leave in place of the selection")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"air")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.pattern_Key)).build();
        this.copyEntitiesPart2 = CommandParts.flag('e', TextComponent.of("Also cut entities")).build();
        this.copyBiomesPart2 = CommandParts.flag('b', TextComponent.of("Also copy biomes, source biomes are unaffected")).build();
        this.maskPart2 = CommandParts.flag('m', TextComponent.of("Set the exclude mask, non-matching blocks become air")).withRequiredArg().argNamed(TranslatableComponent.of("mask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.mask_Key)).build();
        this.formatNamePart = CommandParts.arg(TranslatableComponent.of("format"), TextComponent.of("String")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"fast")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.string_Key)).build();
        this.ignoreAirBlocksPart = CommandParts.flag('a', TextComponent.of("Skip air blocks")).build();
        this.atOriginPart = CommandParts.flag('o', TextComponent.of("Paste at the original position")).build();
        this.selectPastedPart = CommandParts.flag('s', TextComponent.of("Select the region after pasting")).build();
        this.pasteEntitiesPart = CommandParts.flag('e', TextComponent.of("Paste entities if available")).build();
        this.pasteBiomesPart = CommandParts.flag('b', TextComponent.of("Paste biomes if available")).build();
        this.onlySelectPart = CommandParts.flag('n', TextComponent.of("No paste, select only. (Implies -s)")).build();
        this.sourceMaskPart = CommandParts.flag('m', TextComponent.of("Only paste blocks matching this mask")).withRequiredArg().argNamed(TranslatableComponent.of("sourceMask")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.mask_clipboardMask_Key)).build();
        this.rotateYPart = CommandParts.arg(TranslatableComponent.of("rotateY"), TextComponent.of("Amount to rotate on the y-axis")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.double_Key)).build();
        this.rotateXPart = CommandParts.arg(TranslatableComponent.of("rotateX"), TextComponent.of("Amount to rotate on the x-axis")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.double_Key)).build();
        this.rotateZPart = CommandParts.arg(TranslatableComponent.of("rotateZ"), TextComponent.of("Amount to rotate on the z-axis")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.double_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("The direction to flip, defaults to look direction.")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"me")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ClipboardCommandsRegistration.blockVector3_direction_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ClipboardCommandsRegistration builder() {
        return new ClipboardCommandsRegistration();
    }
    
    @Override
    public ClipboardCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ClipboardCommandsRegistration containerInstance(final ClipboardCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ClipboardCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public ClipboardCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/copy", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/cp"));
            b.description(TextComponent.of("Copy the selection to the clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.copyEntitiesPart, (Object)this.copyBiomesPart, (Object)this.centerClipboardPart, (Object)this.maskPart));
            b.action(this::cmd$_copy);
            final Method commandMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "copy", Actor.class, LocalSession.class, EditSession.class, Region.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("/lazycopy", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Lazily copy the selection to the clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.skipEntitiesPart, (Object)this.copyBiomesPart));
            b.action(this::cmd$_lazycopy);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "lazyCopy", Actor.class, LocalSession.class, EditSession.class, Region.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/cut", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Cut the selection to the clipboard"));
            b.footer(TextComponent.of("WARNING: Cutting and pasting entities cannot be undone!"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.leavePatternPart, (Object)this.copyEntitiesPart2, (Object)this.copyBiomesPart2, (Object)this.maskPart2));
            b.action(this::cmd$_cut);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "cut", Actor.class, LocalSession.class, EditSession.class, Region.class, Pattern.class, Boolean.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("download", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/download"));
            b.description(TextComponent.of("Downloads your clipboard through the configured web interface"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.formatNamePart));
            b.action(this::cmd$download);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "download", Actor.class, LocalSession.class, String.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("/place", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Place the clipboard's contents without applying transformations (e.g. rotate)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.ignoreAirBlocksPart, (Object)this.atOriginPart, (Object)this.selectPastedPart, (Object)this.pasteEntitiesPart, (Object)this.pasteBiomesPart));
            b.action(this::cmd$_place);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "place", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("/paste", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/p", (Object)"/pa"));
            b.description(TextComponent.of("Paste the clipboard's contents"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.ignoreAirBlocksPart, (Object)this.atOriginPart, (Object)this.selectPastedPart, (Object)this.onlySelectPart, (Object)this.pasteEntitiesPart, (Object)this.pasteBiomesPart, (Object)this.sourceMaskPart));
            b.action(this::cmd$_paste);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "paste", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("/rotate", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Rotate the contents of the clipboard"));
            b.footer(TextComponent.of("""
                                      Non-destructively rotate the contents of the clipboard.
                                      Angles are provided in degrees and a positive angle will result in a clockwise rotation. Multiple rotations can be stacked. Interpolation is not performed so angles should be a multiple of 90 degrees.
                                      """));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.rotateYPart, (Object)this.rotateXPart, (Object)this.rotateZPart));
            b.action(this::cmd$_rotate);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "rotate", Actor.class, LocalSession.class, Double.TYPE, Double.TYPE, Double.TYPE);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("/flip", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Flip the contents of the clipboard across the origin"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.directionPart));
            b.action(this::cmd$_flip);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "flip", Actor.class, LocalSession.class, BlockVector3.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("clearclipboard", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/clearclipboard", (Object)"/cc", (Object)"/clearclip"));
            b.description(TextComponent.of("Clear your clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$clearclipboard);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "clearClipboard", Actor.class, LocalSession.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
        });
    }
    
    private int cmd$_copy(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "copy", Actor.class, LocalSession.class, EditSession.class, Region.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.copy(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$copyEntities(parameters), this.extract$copyBiomes(parameters), this.extract$centerClipboard(parameters), this.extract$mask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_lazycopy(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "lazyCopy", Actor.class, LocalSession.class, EditSession.class, Region.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.lazyCopy(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$skipEntities(parameters), this.extract$copyBiomes(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_cut(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "cut", Actor.class, LocalSession.class, EditSession.class, Region.class, Pattern.class, Boolean.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cut(this.extract$actor(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$region(parameters), this.extract$leavePattern(parameters), this.extract$copyEntities2(parameters), this.extract$copyBiomes2(parameters), this.extract$mask2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$download(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "download", Actor.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.download(this.extract$actor(parameters), this.extract$session(parameters), this.extract$formatName(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_place(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "place", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.place(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$ignoreAirBlocks(parameters), this.extract$atOrigin(parameters), this.extract$selectPasted(parameters), this.extract$pasteEntities(parameters), this.extract$pasteBiomes(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_paste(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "paste", Actor.class, World.class, LocalSession.class, EditSession.class, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Boolean.TYPE, Mask.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.paste(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$ignoreAirBlocks(parameters), this.extract$atOrigin(parameters), this.extract$selectPasted(parameters), this.extract$onlySelect(parameters), this.extract$pasteEntities(parameters), this.extract$pasteBiomes(parameters), this.extract$sourceMask(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_rotate(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "rotate", Actor.class, LocalSession.class, Double.TYPE, Double.TYPE, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.rotate(this.extract$actor(parameters), this.extract$session(parameters), this.extract$rotateY(parameters), this.extract$rotateX(parameters), this.extract$rotateZ(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_flip(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "flip", Actor.class, LocalSession.class, BlockVector3.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.flip(this.extract$actor(parameters), this.extract$session(parameters), this.extract$direction(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clearclipboard(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ClipboardCommands.class, "clearClipboard", Actor.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.clearClipboard(this.extract$actor(parameters), this.extract$session(parameters));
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
        return RegistrationUtil.requireOptional(ClipboardCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)ClipboardCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ClipboardCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ClipboardCommandsRegistration.localSession_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ClipboardCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)ClipboardCommandsRegistration.editSession_Key));
    }
    
    private Region extract$region(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ClipboardCommandsRegistration.region_selection_Key, "region", (Optional<Region>)parameters.injectedValue((Key<T>)ClipboardCommandsRegistration.region_selection_Key));
    }
    
    private boolean extract$copyEntities(final CommandParameters parameters) {
        return this.copyEntitiesPart.in(parameters);
    }
    
    private boolean extract$copyBiomes(final CommandParameters parameters) {
        return this.copyBiomesPart.in(parameters);
    }
    
    private boolean extract$centerClipboard(final CommandParameters parameters) {
        return this.centerClipboardPart.in(parameters);
    }
    
    private Mask extract$mask(final CommandParameters parameters) {
        return this.maskPart.value(parameters).asSingle(ClipboardCommandsRegistration.mask_Key);
    }
    
    private boolean extract$skipEntities(final CommandParameters parameters) {
        return this.skipEntitiesPart.in(parameters);
    }
    
    private Pattern extract$leavePattern(final CommandParameters parameters) {
        return this.leavePatternPart.value(parameters).asSingle(ClipboardCommandsRegistration.pattern_Key);
    }
    
    private boolean extract$copyEntities2(final CommandParameters parameters) {
        return this.copyEntitiesPart2.in(parameters);
    }
    
    private boolean extract$copyBiomes2(final CommandParameters parameters) {
        return this.copyBiomesPart2.in(parameters);
    }
    
    private Mask extract$mask2(final CommandParameters parameters) {
        return this.maskPart2.value(parameters).asSingle(ClipboardCommandsRegistration.mask_Key);
    }
    
    private String extract$formatName(final CommandParameters parameters) {
        return this.formatNamePart.value(parameters).asSingle(ClipboardCommandsRegistration.string_Key);
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ClipboardCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)ClipboardCommandsRegistration.world_Key));
    }
    
    private boolean extract$ignoreAirBlocks(final CommandParameters parameters) {
        return this.ignoreAirBlocksPart.in(parameters);
    }
    
    private boolean extract$atOrigin(final CommandParameters parameters) {
        return this.atOriginPart.in(parameters);
    }
    
    private boolean extract$selectPasted(final CommandParameters parameters) {
        return this.selectPastedPart.in(parameters);
    }
    
    private boolean extract$pasteEntities(final CommandParameters parameters) {
        return this.pasteEntitiesPart.in(parameters);
    }
    
    private boolean extract$pasteBiomes(final CommandParameters parameters) {
        return this.pasteBiomesPart.in(parameters);
    }
    
    private boolean extract$onlySelect(final CommandParameters parameters) {
        return this.onlySelectPart.in(parameters);
    }
    
    private Mask extract$sourceMask(final CommandParameters parameters) {
        return this.sourceMaskPart.value(parameters).asSingle(ClipboardCommandsRegistration.mask_clipboardMask_Key);
    }
    
    private double extract$rotateY(final CommandParameters parameters) {
        return this.rotateYPart.value(parameters).asSingle(ClipboardCommandsRegistration.double_Key);
    }
    
    private double extract$rotateX(final CommandParameters parameters) {
        return this.rotateXPart.value(parameters).asSingle(ClipboardCommandsRegistration.double_Key);
    }
    
    private double extract$rotateZ(final CommandParameters parameters) {
        return this.rotateZPart.value(parameters).asSingle(ClipboardCommandsRegistration.double_Key);
    }
    
    private BlockVector3 extract$direction(final CommandParameters parameters) {
        return this.directionPart.value(parameters).asSingle(ClipboardCommandsRegistration.blockVector3_direction_Key);
    }
    
    static {
        mask_Key = Key.of(Mask.class);
        pattern_Key = Key.of(Pattern.class);
        string_Key = Key.of(String.class);
        mask_clipboardMask_Key = Key.of(Mask.class, ClipboardMask.class);
        double_Key = Key.of(Double.class);
        blockVector3_direction_Key = Key.of(BlockVector3.class, Direction.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
        editSession_Key = Key.of(EditSession.class);
        region_selection_Key = Key.of(Region.class, Selection.class);
        world_Key = Key.of(World.class);
    }
}
