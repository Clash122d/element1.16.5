// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.regions.plotsquared;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import com.sk89q.worldedit.command.util.SuggestionHelper;
import java.util.Iterator;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.registry.BiomeRegistry;
import java.util.Set;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.regions.CuboidRegion;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Bukkit;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Collection;
import com.plotsquared.core.util.StringMan;
import com.plotsquared.core.configuration.caption.LocaleHolder;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.biome.Biomes;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.plotsquared.core.configuration.caption.Templates;
import com.plotsquared.core.permissions.PermissionHolder;
import com.plotsquared.core.util.Permissions;
import com.plotsquared.core.configuration.caption.Caption;
import com.fastasyncworldedit.core.adventure.adventure.text.minimessage.Template;
import com.plotsquared.core.configuration.caption.TranslatableCaption;
import com.plotsquared.core.plot.Plot;
import java.util.concurrent.CompletableFuture;
import com.plotsquared.core.util.task.RunnableVal2;
import com.plotsquared.core.util.task.RunnableVal3;
import com.plotsquared.core.player.PlotPlayer;
import com.plotsquared.core.command.MainCommand;
import com.plotsquared.core.command.RequiredType;
import com.plotsquared.core.command.CommandCategory;
import com.plotsquared.core.command.CommandDeclaration;
import com.plotsquared.core.command.Command;

@CommandDeclaration(command = "generatebiome", permission = "plots.generatebiome", category = CommandCategory.APPEARANCE, requiredType = RequiredType.PLAYER, description = "Generate a biome in your plot", aliases = { "bg", "gb" }, usage = "/plots generatebiome <biome>")
public class PlotSetBiome extends Command
{
    public PlotSetBiome() {
        super((Command)MainCommand.getInstance(), true);
    }
    
    public CompletableFuture<Boolean> execute(final PlotPlayer<?> player, final String[] args, final RunnableVal3<Command, Runnable, Runnable> confirm, final RunnableVal2<Command, Command.CommandResult> whenDone) throws Command.CommandException {
        final Plot plot = (Plot)this.check((Object)player.getCurrentPlot(), (Caption)TranslatableCaption.of("errors.not_in_plot"), new Template[0]);
        this.checkTrue(plot.isOwner(player.getUUID()) || Permissions.hasPermission((PermissionHolder)player, "plots.admin.command.generatebiome"), (Caption)TranslatableCaption.of("permission.no_plot_perms"), new Template[0]);
        if (plot.getRunning() != 0) {
            player.sendMessage((Caption)TranslatableCaption.of("errors.wait_for_timer"), new Template[0]);
            return null;
        }
        this.checkTrue(args.length == 1, (Caption)TranslatableCaption.of("commandconfig.command_syntax"), new Template[] { Templates.of("value", this.getUsage()) });
        final Set<CuboidRegion> regions = plot.getRegions();
        final BiomeRegistry biomeRegistry = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getRegistries().getBiomeRegistry();
        final Collection<BiomeType> knownBiomes = BiomeTypes.values();
        final BiomeType biome = Biomes.findBiomeByName(knownBiomes, args[0], biomeRegistry);
        if (biome == null) {
            final String biomes = StringMan.join((Collection)BiomeType.REGISTRY.values(), TranslatableCaption.of("blocklist.block_list_separator").getComponent((LocaleHolder)player));
            player.sendMessage((Caption)TranslatableCaption.of("biome.need_biome"), new Template[0]);
            player.sendMessage((Caption)TranslatableCaption.of("commandconfig.subcommand_set_options_header"), new Template[] { Templates.of("values", biomes) });
            return CompletableFuture.completedFuture(false);
        }
        confirm.run((Object)this, () -> {
            if (plot.getRunning() != 0) {
                player.sendMessage((Caption)TranslatableCaption.of("errors.wait_for_timer"), new Template[0]);
                return;
            }
            else {
                plot.addRunning();
                TaskManager.taskManager().async(() -> {
                    final EditSession session = WorldEdit.getInstance().newEditSessionBuilder().world(BukkitAdapter.adapt(Bukkit.getWorld(plot.getArea().getWorldName()))).checkMemory(false).allowedRegionsEverywhere().actor(BukkitAdapter.adapt(Bukkit.getPlayer(player.getUUID()))).limitUnlimited().build();
                    final long seed = ThreadLocalRandom.current().nextLong();
                    regions.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final CuboidRegion region = iterator.next();
                        session.regenerate(region, biome, seed);
                    }
                    session.flushQueue();
                    plot.removeRunning();
                });
                return;
            }
        }, (Object)null);
        return CompletableFuture.completedFuture(true);
    }
    
    public Collection<Command> tab(final PlotPlayer<?> player, final String[] args, final boolean space) {
        return SuggestionHelper.getNamespacedRegistrySuggestions(BiomeType.REGISTRY, args[0]).map(value -> value.toLowerCase(Locale.ENGLISH).replace("minecraft:", "")).filter(value -> value.startsWith(args[0].toLowerCase(Locale.ENGLISH))).map(value -> new Command(null, false, value, "", RequiredType.PLAYER, null) {}).collect((Collector<? super Object, ?, Collection<Command>>)Collectors.toList());
    }
}
