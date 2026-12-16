// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.configuration.file.FileConfiguration;
import java.io.File;
import java.util.List;
import com.onarandombox.MultiverseCore.utils.PurgeWorlds;
import java.util.Collection;
import org.bukkit.generator.ChunkGenerator;
import org.bukkit.WorldType;
import org.bukkit.World;

public interface MVWorldManager
{
    boolean addWorld(final String p0, final World.Environment p1, final String p2, final WorldType p3, final Boolean p4, final String p5);
    
    boolean addWorld(final String p0, final World.Environment p1, final String p2, final WorldType p3, final Boolean p4, final String p5, final boolean p6);
    
    @Deprecated
    boolean cloneWorld(final String p0, final String p1, final String p2);
    
    boolean cloneWorld(final String p0, final String p1);
    
    boolean deleteWorld(final String p0);
    
    boolean deleteWorld(final String p0, final boolean p1);
    
    boolean deleteWorld(final String p0, final boolean p1, final boolean p2);
    
    boolean unloadWorld(final String p0);
    
    boolean unloadWorld(final String p0, final boolean p1);
    
    boolean loadWorld(final String p0);
    
    void removePlayersFromWorld(final String p0);
    
    ChunkGenerator getChunkGenerator(final String p0, final String p1, final String p2);
    
    Collection<MultiverseWorld> getMVWorlds();
    
    MultiverseWorld getMVWorld(final String p0);
    
    MultiverseWorld getMVWorld(final World p0);
    
    boolean isMVWorld(final String p0);
    
    boolean isMVWorld(final World p0);
    
    void loadWorlds(final boolean p0);
    
    void loadDefaultWorlds();
    
    @Deprecated
    PurgeWorlds getWorldPurger();
    
    WorldPurger getTheWorldPurger();
    
    MultiverseWorld getSpawnWorld();
    
    List<String> getUnloadedWorlds();
    
    void getDefaultWorldGenerators();
    
    FileConfiguration loadWorldConfig(final File p0);
    
    boolean saveWorldsConfig();
    
    boolean removeWorldFromConfig(final String p0);
    
    void setFirstSpawnWorld(final String p0);
    
    MultiverseWorld getFirstSpawnWorld();
    
    boolean regenWorld(final String p0, final boolean p1, final boolean p2, final String p3);
    
    boolean isKeepingSpawnInMemory(final World p0);
    
    boolean hasUnloadedWorld(final String p0, final boolean p1);
}
