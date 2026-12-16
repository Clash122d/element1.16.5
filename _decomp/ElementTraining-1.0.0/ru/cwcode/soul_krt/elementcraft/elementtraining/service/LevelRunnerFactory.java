// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service;

import ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels.LevelConfig;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import java.util.function.Function;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.LevelConfigurationService;
import java.util.List;
import java.util.Comparator;
import java.util.ArrayList;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.LevelRunner;
import java.util.Optional;
import org.bukkit.entity.Player;
import ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration.ConfigurationServiceProvider;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class LevelRunnerFactory
{
    private ConfigurationServiceProvider configurationServiceProvider;
    
    private LevelRunnerFactory() {
    }
    
    public Optional<LevelRunner> getAvailable(final Player player) {
        final List<LevelRunner> runners = new ArrayList<LevelRunner>();
        int levelNumber = 1;
        while (true) {
            final LevelRunner levelRunner = this.create(player, levelNumber).orElse(null);
            if (levelRunner == null) {
                break;
            }
            runners.add(levelRunner);
            ++levelNumber;
        }
        return runners.stream().max(Comparator.comparingInt(runner -> runner.getLevel().getLevelNumber()));
    }
    
    public Optional<LevelRunner> create(final Player player, final int levelNumber) {
        return this.configurationServiceProvider.getLevelConfigurationService(levelNumber).map((Function<? super LevelConfigurationService<? extends Level>, ?>)LevelConfigurationService::getConfig).map((Function<? super Object, ?>)LevelConfig::getLevel).map(level -> {
            final boolean canJoin = level.canJoin(player);
            if (!canJoin) {
                return null;
            }
            else {
                return (LevelRunner)(LevelRunner)new LevelRunner(level, player);
            }
        });
    }
}
