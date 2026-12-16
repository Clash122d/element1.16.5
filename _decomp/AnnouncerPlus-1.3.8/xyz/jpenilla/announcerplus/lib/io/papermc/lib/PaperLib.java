// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib;

import java.util.logging.Logger;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.inventoryholdersnapshot.InventoryHolderSnapshotResult;
import org.bukkit.inventory.Inventory;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.blockstatesnapshot.BlockStateSnapshotResult;
import org.bukkit.block.Block;
import org.bukkit.World;
import org.bukkit.Chunk;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import javax.annotation.Nonnull;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments.CraftBukkitEnvironment;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments.SpigotEnvironment;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments.PaperEnvironment;
import xyz.jpenilla.announcerplus.lib.io.papermc.lib.environments.Environment;

public class PaperLib
{
    private static Environment ENVIRONMENT;
    
    private PaperLib() {
    }
    
    private static Environment initialize() {
        if (hasClass("com.destroystokyo.paper.PaperConfig") || hasClass("io.papermc.paper.configuration.Configuration")) {
            return new PaperEnvironment();
        }
        if (hasClass("org.spigotmc.SpigotConfig")) {
            return new SpigotEnvironment();
        }
        return new CraftBukkitEnvironment();
    }
    
    private static boolean hasClass(final String className) {
        try {
            Class.forName(className);
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
    
    @Nonnull
    public static Environment getEnvironment() {
        return PaperLib.ENVIRONMENT;
    }
    
    public static void setCustomEnvironment(@Nonnull final Environment environment) {
        PaperLib.ENVIRONMENT = environment;
    }
    
    @Nonnull
    public static CompletableFuture<Boolean> teleportAsync(@Nonnull final Entity entity, @Nonnull final Location location) {
        return PaperLib.ENVIRONMENT.teleport(entity, location, PlayerTeleportEvent.TeleportCause.PLUGIN);
    }
    
    @Nonnull
    public static CompletableFuture<Boolean> teleportAsync(@Nonnull final Entity entity, @Nonnull final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        return PaperLib.ENVIRONMENT.teleport(entity, location, cause);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final Location loc) {
        return getChunkAtAsync(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4, true);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final Location loc, final boolean gen) {
        return getChunkAtAsync(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4, gen);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final World world, final int x, final int z) {
        return getChunkAtAsync(world, x, z, true);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final World world, final int x, final int z, final boolean gen) {
        return PaperLib.ENVIRONMENT.getChunkAtAsync(world, x, z, gen, false);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsync(@Nonnull final World world, final int x, final int z, final boolean gen, final boolean isUrgent) {
        return PaperLib.ENVIRONMENT.getChunkAtAsync(world, x, z, gen, isUrgent);
    }
    
    @Nonnull
    public static CompletableFuture<Chunk> getChunkAtAsyncUrgently(@Nonnull final World world, final int x, final int z, final boolean gen) {
        return PaperLib.ENVIRONMENT.getChunkAtAsync(world, x, z, gen, true);
    }
    
    public static boolean isChunkGenerated(@Nonnull final Location loc) {
        return isChunkGenerated(loc.getWorld(), loc.getBlockX() >> 4, loc.getBlockZ() >> 4);
    }
    
    public static boolean isChunkGenerated(@Nonnull final World world, final int x, final int z) {
        return PaperLib.ENVIRONMENT.isChunkGenerated(world, x, z);
    }
    
    @Nonnull
    public static BlockStateSnapshotResult getBlockState(@Nonnull final Block block, final boolean useSnapshot) {
        return PaperLib.ENVIRONMENT.getBlockState(block, useSnapshot);
    }
    
    @Nonnull
    public static InventoryHolderSnapshotResult getHolder(@Nonnull final Inventory inventory, final boolean useSnapshot) {
        return PaperLib.ENVIRONMENT.getHolder(inventory, useSnapshot);
    }
    
    public static CompletableFuture<Location> getBedSpawnLocationAsync(@Nonnull final Player player, final boolean isUrgent) {
        return PaperLib.ENVIRONMENT.getBedSpawnLocationAsync(player, isUrgent);
    }
    
    public static boolean isVersion(final int minor) {
        return PaperLib.ENVIRONMENT.isVersion(minor);
    }
    
    public static boolean isVersion(final int minor, final int patch) {
        return PaperLib.ENVIRONMENT.isVersion(minor, patch);
    }
    
    public static int getMinecraftVersion() {
        return PaperLib.ENVIRONMENT.getMinecraftVersion();
    }
    
    public static int getMinecraftPatchVersion() {
        return PaperLib.ENVIRONMENT.getMinecraftPatchVersion();
    }
    
    public static int getMinecraftPreReleaseVersion() {
        return PaperLib.ENVIRONMENT.getMinecraftPreReleaseVersion();
    }
    
    public static int getMinecraftReleaseCandidateVersion() {
        return PaperLib.ENVIRONMENT.getMinecraftReleaseCandidateVersion();
    }
    
    public static boolean isSpigot() {
        return PaperLib.ENVIRONMENT.isSpigot();
    }
    
    public static boolean isPaper() {
        return PaperLib.ENVIRONMENT.isPaper();
    }
    
    public static void suggestPaper(@Nonnull final Plugin plugin) {
        suggestPaper(plugin, Level.INFO);
    }
    
    public static void suggestPaper(@Nonnull final Plugin plugin, @Nonnull final Level logLevel) {
        if (isPaper()) {
            return;
        }
        final String benefitsProperty = "paperlib.shown-benefits";
        final String pluginName = plugin.getDescription().getName();
        final Logger logger = plugin.getLogger();
        logger.log(logLevel, "====================================================");
        logger.log(logLevel, " " + pluginName + " works better if you use Paper ");
        logger.log(logLevel, " as your server software. ");
        if (System.getProperty("paperlib.shown-benefits") == null) {
            System.setProperty("paperlib.shown-benefits", "1");
            logger.log(logLevel, "  ");
            logger.log(logLevel, " Paper offers significant performance improvements,");
            logger.log(logLevel, " bug fixes, security enhancements and optional");
            logger.log(logLevel, " features for server owners to enhance their server.");
            logger.log(logLevel, "  ");
            logger.log(logLevel, " Paper includes Timings v2, which is significantly");
            logger.log(logLevel, " better at diagnosing lag problems over v1.");
            logger.log(logLevel, "  ");
            logger.log(logLevel, " All of your plugins should still work, and the");
            logger.log(logLevel, " Paper community will gladly help you fix any issues.");
            logger.log(logLevel, "  ");
            logger.log(logLevel, " Join the Paper Community @ https://papermc.io");
        }
        logger.log(logLevel, "====================================================");
    }
    
    static {
        PaperLib.ENVIRONMENT = initialize();
    }
}
