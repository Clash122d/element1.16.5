// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import java.util.Optional;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class ConfigurationServiceProvider
{
    private FirstLevelConfigurationService firstLevelConfigurationService;
    
    private ConfigurationServiceProvider() {
    }
    
    public Optional<LevelConfigurationService<? extends Level>> getLevelConfigurationService(final int levelNumber) {
        return switch (levelNumber) {
            case 1 -> Optional.of(this.firstLevelConfigurationService);
            default -> Optional.empty();
        };
    }
}
