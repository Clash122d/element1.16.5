// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command;

import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.Selection;
import java.util.Optional;
import java.io.IOException;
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
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class AnvilCommandsRegistration implements CommandRegistration<AnvilCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<String> string_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Player> player_Key;
    private static final Key<EditSession> editSession_Key;
    private static final Key<Region> region_selection_Key;
    private static final Key<BiomeType> biomeType_Key;
    private static final Key<Pattern> pattern_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private AnvilCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument fromPatternPart;
    private final NoArgCommandFlag useDataPart;
    private final CommandArgument fileDurationMillisPart;
    private final NoArgCommandFlag debugPart;
    private final NoArgCommandFlag deleteUnvisitedPart;
    private final NoArgCommandFlag unsafePart;
    private final CommandArgument fromPart;
    private final NoArgCommandFlag useDataPart2;
    private final NoArgCommandFlag useMapPart;
    private final NoArgCommandFlag alignChunkPart;
    
    private AnvilCommandsRegistration() {
        this.fromPatternPart = CommandParts.arg(TranslatableComponent.of("from"), TextComponent.of("String")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)AnvilCommandsRegistration.string_Key)).build();
        this.useDataPart = CommandParts.flag('d', TextComponent.of("Disable wildcard data matching")).build();
        this.fileDurationMillisPart = CommandParts.arg(TranslatableComponent.of("fileDurationMillis"), TextComponent.of("int")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"60000")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)AnvilCommandsRegistration.integer_Key)).build();
        this.debugPart = CommandParts.flag('d', TextComponent.of("The flag will debug the task")).build();
        this.deleteUnvisitedPart = CommandParts.flag('v', TextComponent.of("Delete unvisited chunks")).build();
        this.unsafePart = CommandParts.flag('u', TextComponent.of("The flag will run the task unsafe")).build();
        this.fromPart = CommandParts.arg(TranslatableComponent.of("from"), TextComponent.of("String")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)AnvilCommandsRegistration.string_Key)).build();
        this.useDataPart2 = CommandParts.flag('d', TextComponent.of("The flag specifies the data to use")).build();
        this.useMapPart = CommandParts.flag('m', TextComponent.of("The flag specifies the map to use")).build();
        this.alignChunkPart = CommandParts.flag('c', TextComponent.of("Align to chunks")).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static AnvilCommandsRegistration builder() {
        return new AnvilCommandsRegistration();
    }
    
    @Override
    public AnvilCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public AnvilCommandsRegistration containerInstance(final AnvilCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public AnvilCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public AnvilCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("replaceall", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"rea", (Object)"repall"));
            b.description(TextComponent.of("Replace all blocks in the selection with another"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fromPatternPart, (Object)this.useDataPart));
            b.action(this::cmd$replaceall);
            final Method commandMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replaceAll", Player.class, String.class, String.class, String.class, Boolean.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("remapall", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Remap the world between MCPE/PC values"));
            b.footer(TextComponent.of("Remap the world between MCPE/PC values"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$remapall);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "remapall", Player.class, String.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("deleteallunvisited", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"delunvisited"));
            b.description(TextComponent.of("Delete all chunks which haven't been occupied"));
            b.footer(TextComponent.of("""
                                      occupied for `age-ticks` (20t = 1s) and 
                                      Have not been accessed since `file-duration` (ms) after creation and
                                      Have not been used in the past `chunk-inactivity` (ms)The auto-save interval is the recommended value for `file-duration` and `chunk-inactivity`"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fileDurationMillisPart));
            b.action(this::cmd$deleteallunvisited);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllUnvisited", Player.class, String.class, Integer.TYPE, Integer.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("deleteallunclaimed", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"delallunclaimed"));
            b.description(TextComponent.of("Delete all chunks which haven't been occupied"));
            b.footer(TextComponent.of("""
                                      Supports: WorldGuard, PlotSquared, GriefPrevention:
                                      Delete all chunks which aren't claimed AND haven't been occupied for `age-ticks` (20t = 1s) and 
                                      Have not been accessed since `file-duration` (ms) after creation and
                                      Have not been used in the past `chunk-inactivity` (ms)The auto-save interval is the recommended value for `file-duration` and `chunk-inactivity`"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fileDurationMillisPart, (Object)this.debugPart));
            b.action(this::cmd$deleteallunclaimed);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllUnclaimed", Player.class, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("deleteunclaimed", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Delete all chunks which haven't been occupied"));
            b.footer(TextComponent.of("""
                                      (Supports: WorldGuard, PlotSquared, GriefPrevention):
                                      Is not claimed
                                      Has not been occupied for `age-ticks` (20t = 1s) and 
                                      Have not been accessed since `file-duration` (ms) after creation and
                                      Have not been used in the past `chunk-inactivity` (ms)The auto-save interval is the recommended value for `file-duration` and `chunk-inactivity`"""));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fileDurationMillisPart, (Object)this.debugPart));
            b.action(this::cmd$deleteunclaimed);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteUnclaimed", Player.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("deletealloldregions", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"deloldreg"));
            b.description(TextComponent.of("Delete regions which haven't been accessed in a certain amount of time"));
            b.footer(TextComponent.of("""
                                      You can use seconds (s), minutes (m), hours (h), days (d), weeks (w), years (y)
                                      (months are not a unit of time) e.g., 8h5m12s
                                      """));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$deletealloldregions);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllOldRegions", Player.class, String.class, String.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("trimallplots", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Trim chunks in a Plot World"));
            b.footer(TextComponent.of("""
                                      Unclaimed chunks will be deleted
                                      Unmodified chunks will be deleted
                                      """));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.deleteUnvisitedPart));
            b.action(this::cmd$trimallplots);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "trimAllPlots", Player.class, Boolean.TYPE);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("deletebiomechunks", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Delete chunks matching a specific biome"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.unsafePart));
            b.action(this::cmd$deletebiomechunks);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteBiome", Player.class, String.class, BiomeType.class, Boolean.TYPE);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("trimallair", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Trim all air in the world"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.unsafePart));
            b.action(this::cmd$trimallair);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "trimAllAir", Player.class, String.class, Boolean.TYPE);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
            return;
        });
        this.commandManager.register("debugfixroads", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("debug - do not use"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$debugfixroads);
            final Method commandMethod10 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "debugfixroads", Player.class, String.class);
            final Command.Condition condition10 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod10);
            b.condition(condition10);
            return;
        });
        this.commandManager.register("replaceallpattern", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"reap", (Object)"repallpat"));
            b.description(TextComponent.of("Replace all blocks in the selection with another"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fromPart, (Object)this.useDataPart2, (Object)this.useMapPart));
            b.action(this::cmd$replaceallpattern);
            final Method commandMethod11 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replaceAllPattern", Player.class, String.class, String.class, Pattern.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition11 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod11);
            b.condition(condition11);
            return;
        });
        this.commandManager.register("countall", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Count all blocks in a world"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.useDataPart2));
            b.action(this::cmd$countall);
            final Method commandMethod12 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "countAll", Player.class, EditSession.class, String.class, String.class, Boolean.TYPE);
            final Command.Condition condition12 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod12);
            b.condition(condition12);
            return;
        });
        this.commandManager.register("clear", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"unset"));
            b.description(TextComponent.of("Clear the chunks in a selection (delete without defrag)"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$clear);
            final Method commandMethod13 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "unset", Player.class, EditSession.class, Region.class);
            final Command.Condition condition13 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod13);
            b.condition(condition13);
            return;
        });
        this.commandManager.register("count", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Count blocks in a selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.useDataPart2));
            b.action(this::cmd$count);
            final Method commandMethod14 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "count", Player.class, EditSession.class, Region.class, String.class, Boolean.TYPE);
            final Command.Condition condition14 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod14);
            b.condition(condition14);
            return;
        });
        this.commandManager.register("distr", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Replace all blocks in the selection with another"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.useDataPart2));
            b.action(this::cmd$distr);
            final Method commandMethod15 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "distr", Player.class, EditSession.class, Region.class, Boolean.TYPE);
            final Command.Condition condition15 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod15);
            b.condition(condition15);
            return;
        });
        this.commandManager.register("replace", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"r"));
            b.description(TextComponent.of("Replace all blocks in the selection with another"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fromPart, (Object)this.useDataPart2));
            b.action(this::cmd$replace);
            final Method commandMethod16 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replace", Player.class, EditSession.class, Region.class, String.class, String.class, Boolean.TYPE);
            final Command.Condition condition16 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod16);
            b.condition(condition16);
            return;
        });
        this.commandManager.register("replacepattern", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"preplace", (Object)"rp"));
            b.description(TextComponent.of("Replace all blocks in the selection with a pattern"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fromPart, (Object)this.useDataPart2, (Object)this.useMapPart));
            b.action(this::cmd$replacepattern);
            final Method commandMethod17 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replacePattern", Player.class, EditSession.class, Region.class, String.class, Pattern.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition17 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod17);
            b.condition(condition17);
            return;
        });
        this.commandManager.register("set", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set all blocks in the selection with a pattern"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$set);
            final Method commandMethod18 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "set", Player.class, EditSession.class, Region.class, Pattern.class);
            final Command.Condition condition18 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod18);
            b.condition(condition18);
            return;
        });
        this.commandManager.register("removelayers", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Removes matching chunk layers"));
            b.footer(TextComponent.of("Only if a chunk matches the provided id"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$removelayers);
            final Method commandMethod19 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "removeLayers", Player.class, EditSession.class, Region.class, Integer.TYPE);
            final Command.Condition condition19 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod19);
            b.condition(condition19);
            return;
        });
        this.commandManager.register("copy", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Lazily copy chunks to your anvil clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$copy);
            final Method commandMethod20 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "copy", Player.class, LocalSession.class, EditSession.class, Region.class);
            final Command.Condition condition20 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod20);
            b.condition(condition20);
            return;
        });
        this.commandManager.register("paste", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Paste chunks from your anvil clipboard"));
            b.footer(TextComponent.of("Paste the chunks from your anvil clipboard."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.alignChunkPart));
            b.action(this::cmd$paste);
            final Method commandMethod21 = RegistrationUtil.getCommandMethod(AnvilCommands.class, "paste", Player.class, LocalSession.class, EditSession.class, Boolean.TYPE);
            final Command.Condition condition21 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod21);
            b.condition(condition21);
        });
    }
    
    private int cmd$replaceall(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replaceAll", Player.class, String.class, String.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.replaceAll(this.extract$player(parameters), this.extract$folder(parameters), this.extract$fromPattern(parameters), this.extract$toPatternStr(parameters), this.extract$useData(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$remapall(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "remapall", Player.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.remapall(this.extract$player(parameters), this.extract$folder(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deleteallunvisited(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllUnvisited", Player.class, String.class, Integer.TYPE, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteAllUnvisited(this.extract$player(parameters), this.extract$folder(parameters), this.extract$inhabitedTicks(parameters), this.extract$fileDurationMillis(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deleteallunclaimed(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllUnclaimed", Player.class, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteAllUnclaimed(this.extract$player(parameters), this.extract$inhabitedTicks(parameters), this.extract$fileDurationMillis(parameters), this.extract$debug(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deleteunclaimed(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteUnclaimed", Player.class, EditSession.class, Region.class, Integer.TYPE, Integer.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteUnclaimed(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$inhabitedTicks(parameters), this.extract$fileDurationMillis(parameters), this.extract$debug(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deletealloldregions(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteAllOldRegions", Player.class, String.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteAllOldRegions(this.extract$player(parameters), this.extract$folder(parameters), this.extract$time(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$trimallplots(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "trimAllPlots", Player.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.trimAllPlots(this.extract$player(parameters), this.extract$deleteUnvisited(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$deletebiomechunks(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "deleteBiome", Player.class, String.class, BiomeType.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteBiome(this.extract$player(parameters), this.extract$folder(parameters), this.extract$biome(parameters), this.extract$unsafe(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$trimallair(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "trimAllAir", Player.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.trimAllAir(this.extract$player(parameters), this.extract$folder(parameters), this.extract$unsafe(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$debugfixroads(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "debugfixroads", Player.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.debugfixroads(this.extract$player(parameters), this.extract$folder(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$replaceallpattern(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replaceAllPattern", Player.class, String.class, String.class, Pattern.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.replaceAllPattern(this.extract$player(parameters), this.extract$folder(parameters), this.extract$from(parameters), this.extract$toPattern(parameters), this.extract$useData2(parameters), this.extract$useMap(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$countall(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "countAll", Player.class, EditSession.class, String.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.countAll(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$folder(parameters), this.extract$argStr(parameters), this.extract$useData2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clear(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "unset", Player.class, EditSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.unset(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$count(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "count", Player.class, EditSession.class, Region.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.count(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$argStr(parameters), this.extract$useData2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$distr(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "distr", Player.class, EditSession.class, Region.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.distr(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$useData2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$replace(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replace", Player.class, EditSession.class, Region.class, String.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.replace(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$from(parameters), this.extract$toStr(parameters), this.extract$useData2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$replacepattern(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "replacePattern", Player.class, EditSession.class, Region.class, String.class, Pattern.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.replacePattern(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$from(parameters), this.extract$toPattern(parameters), this.extract$useData2(parameters), this.extract$useMap(parameters));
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
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "set", Player.class, EditSession.class, Region.class, Pattern.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.set(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$toPattern(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$removelayers(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "removeLayers", Player.class, EditSession.class, Region.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.removeLayers(this.extract$player(parameters), this.extract$editSession(parameters), this.extract$selection(parameters), this.extract$id(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$copy(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "copy", Player.class, LocalSession.class, EditSession.class, Region.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.copy(this.extract$player(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$selection(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$paste(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(AnvilCommands.class, "paste", Player.class, LocalSession.class, EditSession.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.paste(this.extract$player(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$alignChunk(parameters));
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
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.player_Key));
    }
    
    private String extract$folder(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.string_Key, "folder", (Optional<String>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.string_Key));
    }
    
    private String extract$fromPattern(final CommandParameters parameters) {
        return this.fromPatternPart.value(parameters).asSingle(AnvilCommandsRegistration.string_Key);
    }
    
    private String extract$toPatternStr(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.string_Key, "toPatternStr", (Optional<String>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.string_Key));
    }
    
    private boolean extract$useData(final CommandParameters parameters) {
        return this.useDataPart.in(parameters);
    }
    
    private int extract$inhabitedTicks(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.integer_Key, "inhabitedTicks", (Optional<Integer>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.integer_Key));
    }
    
    private int extract$fileDurationMillis(final CommandParameters parameters) {
        return this.fileDurationMillisPart.value(parameters).asSingle(AnvilCommandsRegistration.integer_Key);
    }
    
    private boolean extract$debug(final CommandParameters parameters) {
        return this.debugPart.in(parameters);
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.editSession_Key));
    }
    
    private Region extract$selection(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.region_selection_Key, "selection", (Optional<Region>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.region_selection_Key));
    }
    
    private String extract$time(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.string_Key, "time", (Optional<String>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.string_Key));
    }
    
    private boolean extract$deleteUnvisited(final CommandParameters parameters) {
        return this.deleteUnvisitedPart.in(parameters);
    }
    
    private BiomeType extract$biome(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.biomeType_Key, "biome", (Optional<BiomeType>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.biomeType_Key));
    }
    
    private boolean extract$unsafe(final CommandParameters parameters) {
        return this.unsafePart.in(parameters);
    }
    
    private String extract$from(final CommandParameters parameters) {
        return this.fromPart.value(parameters).asSingle(AnvilCommandsRegistration.string_Key);
    }
    
    private Pattern extract$toPattern(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.pattern_Key, "toPattern", (Optional<Pattern>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.pattern_Key));
    }
    
    private boolean extract$useData2(final CommandParameters parameters) {
        return this.useDataPart2.in(parameters);
    }
    
    private boolean extract$useMap(final CommandParameters parameters) {
        return this.useMapPart.in(parameters);
    }
    
    private String extract$argStr(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.string_Key, "argStr", (Optional<String>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.string_Key));
    }
    
    private String extract$toStr(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.string_Key, "toStr", (Optional<String>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.string_Key));
    }
    
    private int extract$id(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.integer_Key, "id", (Optional<Integer>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.integer_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(AnvilCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)AnvilCommandsRegistration.localSession_Key));
    }
    
    private boolean extract$alignChunk(final CommandParameters parameters) {
        return this.alignChunkPart.in(parameters);
    }
    
    static {
        string_Key = Key.of(String.class);
        integer_Key = Key.of(Integer.class);
        player_Key = Key.of(Player.class);
        editSession_Key = Key.of(EditSession.class);
        region_selection_Key = Key.of(Region.class, Selection.class);
        biomeType_Key = Key.of(BiomeType.class);
        pattern_Key = Key.of(Pattern.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
