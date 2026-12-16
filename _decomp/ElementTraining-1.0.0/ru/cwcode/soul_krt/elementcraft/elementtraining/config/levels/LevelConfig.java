// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.config.levels;

import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;

public interface LevelConfig<LEVEL extends Level>
{
    LEVEL getLevel();
    
    void setLevel(final LEVEL level);
    
    void save(final boolean async);
}
