// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import org.bukkit.potion.PotionEffectType;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.ElementTrainingPDW;
import org.bukkit.plugin.Plugin;
import org.bukkit.Location;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import org.bukkit.entity.Player;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import ru.cwcode.cwutils.worldEdit.WorldEditUtils;
import java.nio.file.Path;
import org.bukkit.GameRule;
import org.bukkit.Difficulty;
import ru.cwcode.cwutils.world.WorldUtils;
import org.bukkit.Bukkit;
import java.util.concurrent.CompletableFuture;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.WorldSession;
import org.bukkit.World;
import java.util.Map;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class LevelArenaService
{
    @Generated
    private static final Logger log;
    private ElementTraining elementTraining;
    private GeneralConfig generalConfig;
    private HologramService hologramService;
    private final Map<World, WorldSession> sessions;
    
    private LevelArenaService() {
        this.sessions = new ConcurrentHashMap<World, WorldSession>();
    }
    
    public boolean hasWorldSession(final World world) {
        return this.sessions.containsKey(world);
    }
    
    public Optional<WorldSession> getWorldSession(final World world) {
        return Optional.ofNullable(this.sessions.get(world));
    }
    
    public CompletableFuture<WorldSession> getOrCreateWorldSession(final Level level) {
        World world;
        try {
            final String worldName = level.getWorldName();
            world = ((Bukkit.getWorld(worldName) == null) ? WorldUtils.createEmptyWorld(worldName) : Bukkit.getWorld(worldName));
            world.setDifficulty(Difficulty.NORMAL);
            world.setGameRule(GameRule.DO_MOB_SPAWNING, (Object)true);
            if (this.sessions.containsKey(world)) {
                return CompletableFuture.completedFuture(this.sessions.get(world));
            }
        }
        catch (final Exception e) {
            LevelArenaService.log.severe("\u0412\u043e\u0437\u043d\u0438\u043a\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u043f\u043e\u043b\u0443\u0447\u0435\u043d\u0438\u0438/\u0441\u043e\u0437\u0434\u0430\u043d\u0438\u0438 \u043c\u0438\u0440\u0430: %s".formatted(e.getMessage()));
            return CompletableFuture.failedFuture(e);
        }
        final Exception e;
        return CompletableFuture.supplyAsync(() -> {
            final Path path = Path.of(this.elementTraining.getDataFolder().toString(), "schematics", level.getSchematicName());
            final Clipboard clipboard = WorldEditUtils.loadSchematic(path);
            final WorldSession worldSession = new WorldSession(world, clipboard);
            this.sessions.put(world, worldSession);
            return worldSession;
        }).whenComplete((__, e) -> {
            if (e != null) {
                LevelArenaService.log.severe("\u0412\u043e\u0437\u043d\u0438\u043a\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0435 Schematic: %s".formatted(e.getMessage()));
            }
        });
    }
    
    public CompletableFuture<ArenaSession> createSession(final Player player, final Level level) {
        return this.getOrCreateWorldSession(level).thenApply(worldSession -> worldSession.createSession(player, level)).thenApply(arenaSession -> {
            final Location location = level.getLocationTasks(arenaSession);
            if (location != null) {
                this.hologramService.removeHologram(location);
            }
            return arenaSession;
        }).whenComplete((__, e) -> {
            if (e != null) {
                LevelArenaService.log.severe("\u0412\u043e\u0437\u043d\u0438\u043a\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0441\u043e\u0437\u0434\u0430\u043d\u0438\u0438 ArenaSession: %s".formatted(e.getMessage()));
            }
        });
    }
    
    public void teleportFromTraining(final Player player) {
        if (!Bukkit.isPrimaryThread()) {
            Bukkit.getScheduler().runTask((Plugin)this.elementTraining, () -> this.teleportFromTraining(player));
            return;
        }
        if (!player.isOnline()) {
            return;
        }
        final Optional remove = new ElementTrainingPDW((PersistentDataHolder)player).LOCATION_BEFORE_TRAINING.remove();
        Objects.requireNonNull(player);
        remove.ifPresentOrElse(player::teleport, () -> player.teleport(this.generalConfig.getLocationSpawn()));
        player.removePotionEffect(PotionEffectType.BLINDNESS);
    }
    
    static {
        log = Logger.getLogger(LevelArenaService.class.getName());
    }
}
