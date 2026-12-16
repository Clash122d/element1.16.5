// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import lombok.Generated;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.firstlevel.FirstLevel;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/levels/first-level")
public class FirstLevelConfig extends ReloadableYmlConfig implements LevelConfig<FirstLevel>
{
    private FirstLevel level;
    
    private FirstLevelConfig() {
        this.level = new FirstLevel();
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    @Generated
    public FirstLevel getLevel() {
        return this.level;
    }
    
    @Generated
    public void setLevel(final FirstLevel level) {
        this.level = level;
    }
}
