// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import com.onarandombox.MultiverseCore.enums.AllowedPortalType;
import org.bukkit.GameMode;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.ChatColor;
import org.bukkit.permissions.Permission;
import org.bukkit.command.CommandSender;
import com.onarandombox.MultiverseCore.configuration.MVConfigProperty;
import com.onarandombox.MultiverseCore.exceptions.PropertyDoesNotExistException;
import org.bukkit.Difficulty;
import org.bukkit.WorldType;
import org.bukkit.World;

public interface MultiverseWorld
{
    World getCBWorld();
    
    String getName();
    
    WorldType getWorldType();
    
    World.Environment getEnvironment();
    
    void setEnvironment(final World.Environment p0);
    
    Difficulty getDifficulty();
    
    @Deprecated
    boolean setDifficulty(final String p0);
    
    boolean setDifficulty(final Difficulty p0);
    
    long getSeed();
    
    void setSeed(final long p0);
    
    String getGenerator();
    
    void setGenerator(final String p0);
    
    String getPropertyHelp(final String p0) throws PropertyDoesNotExistException;
    
    String getPropertyValue(final String p0) throws PropertyDoesNotExistException;
    
    boolean setPropertyValue(final String p0, final String p1) throws PropertyDoesNotExistException;
    
    @Deprecated
     <T> MVConfigProperty<T> getProperty(final String p0, final Class<T> p1) throws PropertyDoesNotExistException;
    
    @Deprecated
    boolean setProperty(final String p0, final String p1, final CommandSender p2) throws PropertyDoesNotExistException;
    
    @Deprecated
    boolean addToVariable(final String p0, final String p1);
    
    @Deprecated
    boolean removeFromVariable(final String p0, final String p1);
    
    @Deprecated
    boolean clearVariable(final String p0);
    
    @Deprecated
    boolean clearList(final String p0);
    
    String getPermissibleName();
    
    Permission getAccessPermission();
    
    Permission getExemptPermission();
    
    String getAlias();
    
    void setAlias(final String p0);
    
    ChatColor getColor();
    
    boolean setColor(final String p0);
    
    ChatColor getStyle();
    
    boolean setStyle(final String p0);
    
    @Deprecated
    boolean isValidAliasColor(final String p0);
    
    String getColoredWorldString();
    
    boolean canAnimalsSpawn();
    
    void setAllowAnimalSpawn(final boolean p0);
    
    List<String> getAnimalList();
    
    boolean canMonstersSpawn();
    
    void setAllowMonsterSpawn(final boolean p0);
    
    List<String> getMonsterList();
    
    boolean isPVPEnabled();
    
    void setPVPMode(final boolean p0);
    
    @Deprecated
    boolean getFakePVP();
    
    boolean isHidden();
    
    void setHidden(final boolean p0);
    
    boolean isWeatherEnabled();
    
    void setEnableWeather(final boolean p0);
    
    boolean isKeepingSpawnInMemory();
    
    void setKeepSpawnInMemory(final boolean p0);
    
    Location getSpawnLocation();
    
    void setSpawnLocation(final Location p0);
    
    boolean getHunger();
    
    void setHunger(final boolean p0);
    
    GameMode getGameMode();
    
    @Deprecated
    boolean setGameMode(final String p0);
    
    boolean setGameMode(final GameMode p0);
    
    double getPrice();
    
    void setPrice(final double p0);
    
    int getCurrency();
    
    void setCurrency(final int p0);
    
    World getRespawnToWorld();
    
    boolean setRespawnToWorld(final String p0);
    
    double getScaling();
    
    boolean setScaling(final double p0);
    
    boolean getAutoHeal();
    
    void setAutoHeal(final boolean p0);
    
    boolean getAdjustSpawn();
    
    void setAdjustSpawn(final boolean p0);
    
    boolean getAutoLoad();
    
    void setAutoLoad(final boolean p0);
    
    boolean getBedRespawn();
    
    void setBedRespawn(final boolean p0);
    
    void setPlayerLimit(final int p0);
    
    int getPlayerLimit();
    
    String getTime();
    
    boolean setTime(final String p0);
    
    void allowPortalMaking(final AllowedPortalType p0);
    
    AllowedPortalType getAllowedPortals();
    
    List<String> getWorldBlacklist();
    
    String getAllPropertyNames();
    
    boolean getAllowFlight();
    
    void setAllowFlight(final boolean p0);
}
