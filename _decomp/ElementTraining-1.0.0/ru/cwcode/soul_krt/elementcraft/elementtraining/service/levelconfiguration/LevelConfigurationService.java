// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration;

import lombok.Generated;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.soul_krt.elementcraft.elementtraining.wrapper.persistent.ElementTrainingPDW;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.Optional;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels.LevelConfig;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.arena.ArenaSession;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.LevelArenaService;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTraining;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;

public abstract class LevelConfigurationService<LEVEL extends Level>
{
    private static ElementTraining elementTraining;
    private static LevelArenaService arenaService;
    private LEVEL configuringLevel;
    private ArenaSession configuringArenaSession;
    
    public abstract LevelConfig<LEVEL> getConfig();
    
    public abstract LEVEL createLevelInstance();
    
    public Optional<LEVEL> getConfiguringLevel() {
        return Optional.ofNullable(this.configuringLevel);
    }
    
    public Optional<ArenaSession> getConfiguringArenaSession() {
        return Optional.ofNullable(this.configuringArenaSession);
    }
    
    public void configureLevel(final Player player, final String worldName, final String schematicName) {
        final LEVEL levelInstance = this.createLevelInstance();
        this.setConfiguringLevel(levelInstance);
        levelInstance.setWorldName(worldName);
        levelInstance.setSchematicName(schematicName);
        player.sendMessage((Component)Component.text("\u0417\u0430\u0433\u0440\u0443\u0437\u043a\u0430 \u043d\u0430\u0441\u0442\u0440\u043e\u0435\u043a \u0443\u0440\u043e\u0432\u043d\u044f..."));
        final ElementTrainingPDW pdw = new ElementTrainingPDW((PersistentDataHolder)player);
        if (pdw.LOCATION_BEFORE_TRAINING.get().isEmpty()) {
            pdw.LOCATION_BEFORE_TRAINING.set((Object)player.getLocation());
        }
        LevelConfigurationService.arenaService.createSession(player, levelInstance).thenAcceptAsync(arenaSession -> {
            this.setConfiguringArenaSession(arenaSession);
            arenaSession.paste().thenRun(() -> {
                final Location location = levelInstance.getLocationTeleport(arenaSession);
                Bukkit.getScheduler().runTask((Plugin)LevelConfigurationService.elementTraining, () -> player.teleport(location));
            });
        });
    }
    
    public void save(final Player player) {
        this.getConfiguringLevel().ifPresentOrElse(configuringLevel -> {
            this.getConfig().setLevel((LEVEL)configuringLevel);
            this.getConfig().save(true);
            this.getConfiguringArenaSession().ifPresent(ArenaSession::remove);
            this.setConfiguringLevel(null);
            this.setConfiguringArenaSession(null);
            player.sendMessage((Component)Component.text("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0443\u0440\u043e\u0432\u043d\u044f \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b"));
            LevelConfigurationService.arenaService.teleportFromTraining(player);
        }, () -> player.sendMessage((Component)Component.text("\u042d\u0442\u043e\u0442 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u043d\u0435 \u043d\u0430\u0441\u0442\u0440\u0430\u0438\u0432\u0430\u0435\u0442\u0441\u044f")));
    }
    
    public void rollback(final Player player) {
        this.getConfiguringLevel().ifPresentOrElse(configuringLevel -> {
            this.getConfiguringArenaSession().ifPresent(ArenaSession::remove);
            this.setConfiguringLevel(null);
            this.setConfiguringArenaSession(null);
            player.sendMessage((Component)Component.text("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u0443\u0440\u043e\u0432\u043d\u044f \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u0431\u0440\u043e\u0448\u0435\u043d\u044b"));
            LevelConfigurationService.arenaService.teleportFromTraining(player);
        }, () -> player.sendMessage((Component)Component.text("\u042d\u0442\u043e\u0442 \u0443\u0440\u043e\u0432\u0435\u043d\u044c \u043d\u0435 \u043d\u0430\u0441\u0442\u0440\u0430\u0438\u0432\u0430\u0435\u0442\u0441\u044f")));
    }
    
    @Generated
    protected void setConfiguringLevel(final LEVEL configuringLevel) {
        this.configuringLevel = configuringLevel;
    }
    
    @Generated
    protected void setConfiguringArenaSession(final ArenaSession configuringArenaSession) {
        this.configuringArenaSession = configuringArenaSession;
    }
}
