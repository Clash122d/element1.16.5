// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.service.levelconfiguration;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels.LevelConfig;
import ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels.FirstLevelConfig;
import ru.cwcode.tkach.minedi.annotation.Service;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;

@Service
public class FirstLevelConfigurationService extends LevelConfigurationService<FirstLevel>
{
    private FirstLevelConfig firstLevelConfig;
    
    private FirstLevelConfigurationService() {
    }
    
    @Override
    public LevelConfig<FirstLevel> getConfig() {
        return this.firstLevelConfig;
    }
    
    @Override
    public FirstLevel createLevelInstance() {
        return new FirstLevel(this.getConfig().getLevel());
    }
}
