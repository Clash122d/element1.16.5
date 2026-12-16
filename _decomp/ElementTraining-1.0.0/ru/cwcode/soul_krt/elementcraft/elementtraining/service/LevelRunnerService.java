// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import java.util.concurrent.CompletionStage;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.LevelConfigurationService;
import org.bukkit.Location;
import org.spigotmc.event.player.PlayerSpawnLocationEvent;
import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelCompleteEvent;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.soul_krt.elementcraft.elementtraining.menu.CompleteLevelMenu;
import org.bukkit.scheduler.BukkitScheduler;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingLevelStartEvent;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.ElementTrainingPDW;
import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LifeCycleStage;
import org.bukkit.plugin.Plugin;
import java.util.Objects;
import org.bukkit.Bukkit;
import java.util.Collection;
import java.util.Optional;
import org.bukkit.potion.PotionEffectType;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.potion.PotionEffect;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.GeneralConfig;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import org.bukkit.entity.Player;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class LevelRunnerService
{
    @Generated
    private static final Logger log;
    private final Map<Player, LevelRunner> runners;
    private ConfigurationServiceProvider configurationServiceProvider;
    private GeneralConfig generalConfig;
    private ElementTraining elementTraining;
    private LevelDataService levelDataService;
    private LevelRunnerFactory levelRunnerFactory;
    private LevelArenaService arenaService;
    private MenuManager menuManager;
    private MessageService messageService;
    private final PotionEffect BLINDNESS;
    
    private LevelRunnerService() {
        this.runners = new ConcurrentHashMap<Player, LevelRunner>();
        this.BLINDNESS = new PotionEffect(PotionEffectType.BLINDNESS, Integer.MAX_VALUE, 0, false, false, false);
    }
    
    public boolean hasRunner(final Player player) {
        return this.runners.containsKey(player);
    }
    
    public Optional<LevelRunner> getRunner(final Player player) {
        if (player == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.runners.get(player));
    }
    
    public Collection<LevelRunner> getRunners() {
        return this.runners.values();
    }
    
    public void register(final LevelRunner levelRunner) {
        if (!levelRunner.canRegister()) {
            return;
        }
        if (!Bukkit.isPrimaryThread()) {
            final BukkitScheduler scheduler = Bukkit.getScheduler();
            final ElementTraining elementTraining = this.elementTraining;
            Objects.requireNonNull(levelRunner);
            scheduler.runTask((Plugin)elementTraining, levelRunner::register);
            return;
        }
        final Player player = levelRunner.getPlayer();
        levelRunner.setLifeCycleStage(LifeCycleStage.REGISTERING);
        this.runners.put(player, levelRunner);
        player.addPotionEffect(this.BLINDNESS);
        player.sendMessage((Component)Component.text("\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u0443\u0440\u043e\u0432\u043d\u044f..."));
        final ElementTrainingPDW pdw = new ElementTrainingPDW((PersistentDataHolder)player);
        if (pdw.LOCATION_BEFORE_TRAINING.get().isEmpty()) {
            pdw.LOCATION_BEFORE_TRAINING.set((Object)player.getLocation());
        }
        this.arenaService.createSession(player, levelRunner.getLevel()).thenComposeAsync(session -> {
            levelRunner.setArenaSession(session);
            return session.paste().whenComplete((__, e) -> {
                if (e != null) {
                    LevelRunnerService.log.severe("\u0412\u043e\u0437\u043d\u0438\u043a\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0432\u0441\u0442\u0430\u0432\u043a\u0435 \u0441\u0445\u0435\u043c\u0430\u0442\u0438\u043a\u0438: %s".formatted(e.getMessage()));
                }
            }).thenRun(() -> {
                levelRunner.setStage(levelRunner.getLevel().createFirstStage(levelRunner));
                levelRunner.setLifeCycleStage(LifeCycleStage.REGISTERED);
                final TrainingLevelStartEvent event = new TrainingLevelStartEvent(levelRunner.getPlayer(), levelRunner);
                event.callEvent();
            });
        }).whenComplete((__, e) -> {
            if (e != null) {
                this.removeRunner(player);
                LevelRunnerService.log.severe("\u0412\u043e\u0437\u043d\u0438\u043a\u043b\u0430 \u043e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0430\u0446\u0438\u0438 LevelRunner: %s".formatted(e.getMessage()));
            }
        });
    }
    
    public void completeRunner(final Player player) {
        this.getRunner(player).ifPresent(levelRunner -> {
            this.giveReward(player);
            levelRunner.remove();
            final int nextLevel = levelRunner.getLevel().getNextLevelNumber();
            this.levelRunnerFactory.create(player, nextLevel).ifPresentOrElse(nextLevelRunner -> this.menuManager.open((Menu)new CompleteLevelMenu(nextLevelRunner), player), () -> this.arenaService.teleportFromTraining(player));
            final TrainingLevelCompleteEvent event = new TrainingLevelCompleteEvent(levelRunner.getPlayer(), levelRunner);
            event.callEvent();
        });
    }
    
    public void giveReward(final Player player) {
        this.getRunner(player).ifPresent(levelRunner -> {
            final Level level = levelRunner.getLevel();
            final int levelNumber = level.getLevelNumber();
            this.levelDataService.getMaxPassedLevel(player).thenAccept(maxPassedLevel -> {
                final boolean canTakeRewards = maxPassedLevel < levelNumber;
                if (canTakeRewards) {
                    this.levelDataService.setMaxPassedLevel(player, levelNumber);
                    if (levelNumber - maxPassedLevel == 1) {
                        level.giveReward(player);
                    }
                    else {
                        for (int i = maxPassedLevel + 1; i <= levelNumber; ++i) {
                            this.configurationServiceProvider.getLevelConfigurationService(i).ifPresent(levelConfiguration -> levelConfiguration.getConfig().getLevel().giveReward(player));
                        }
                    }
                }
            });
        });
    }
    
    public void removeRunner(final Player player) {
        final LevelRunner levelRunner = this.runners.remove(player);
        if (levelRunner == null) {
            return;
        }
        if (levelRunner.getArenaSession() != null) {
            levelRunner.getArenaSession().remove();
        }
        if (levelRunner.getStage() != null) {
            levelRunner.getStage().remove();
        }
        levelRunner.setLifeCycleStage(LifeCycleStage.REMOVED);
        this.arenaService.teleportFromTraining(player);
    }
    
    public void leave(final Player player) {
        if (!this.hasRunner(player)) {
            this.messageService.send(player, (Component)Component.text("\u0412\u044b \u043d\u0435 \u043d\u0430 \u043e\u0431\u0443\u0447\u0435\u043d\u0438\u0438 :)"));
            return;
        }
        final boolean isPassed = this.levelDataService.getMaxPassedLevelCached(player) > 0;
        final boolean isAdmin = player.hasPermission("elementtraining.admin");
        if (this.generalConfig.isTrainingIsMandatory() && !isPassed && !isAdmin) {
            this.messageService.send(player, (Component)Component.text("\u041e\u0431\u0443\u0447\u0435\u043d\u0438\u0435 \u043e\u0431\u044f\u0437\u0430\u0442\u0435\u043b\u044c\u043d\u043e \u043d\u0443\u0436\u043d\u043e \u043f\u0440\u043e\u0439\u0442\u0438!"));
            return;
        }
        this.removeRunner(player);
    }
    
    public void handleResourcePackStatusChange(final Player player, final PlayerResourcePackStatusEvent.Status status) {
        if (!this.generalConfig.isRunTrainingOnJoin()) {
            return;
        }
        if (status != PlayerResourcePackStatusEvent.Status.SUCCESSFULLY_LOADED) {
            return;
        }
        this.levelDataService.getMaxPassedLevel(player).thenAccept(maxPassedLevel -> {
            if (maxPassedLevel == -1) {
                final CompletableFuture<Boolean> afterSetLevelIfNeed = this.generalConfig.isTrainingIsMandatory() ? CompletableFuture.completedFuture(true) : this.levelDataService.setMaxPassedLevel(player, 0);
                afterSetLevelIfNeed.thenAccept(isUpdated -> {
                    if (!(!isUpdated)) {
                        this.levelRunnerFactory.getAvailable(player).ifPresent(LevelRunner::register);
                    }
                });
            }
        });
    }
    
    public void handlePlayerSpawn(final Player player, final PlayerSpawnLocationEvent event) {
        final Optional remove = new ElementTrainingPDW((PersistentDataHolder)player).LOCATION_BEFORE_TRAINING.remove();
        Objects.requireNonNull(event);
        remove.ifPresent(event::setSpawnLocation);
        final Location spawnLocation = event.getSpawnLocation();
        if (this.arenaService.hasWorldSession(spawnLocation.getWorld())) {
            final Location locationSpawn = this.generalConfig.getLocationSpawn();
            event.setSpawnLocation(locationSpawn);
        }
    }
    
    public void handeQuit(final Player player) {
        this.removeRunner(player);
    }
    
    public void handeServerDisable() {
        this.getRunners().forEach(LevelRunner::remove);
    }
    
    static {
        log = Logger.getLogger(LevelRunnerService.class.getName());
    }
}
