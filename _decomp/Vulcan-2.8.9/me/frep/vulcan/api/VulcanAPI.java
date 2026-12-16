// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.api;

import java.util.Set;
import java.util.List;
import me.frep.vulcan.api.check.Check;
import java.util.Map;
import me.frep.vulcan.api.data.IPlayerData;
import org.bukkit.entity.Player;

public interface VulcanAPI
{
    void toggleAlerts(final Player p0);
    
    void toggleVerbose(final Player p0);
    
    IPlayerData getPlayerData(final Player p0);
    
    int getPing(final Player p0);
    
    double getKurtosis(final Player p0);
    
    int getTransactionPing(final Player p0);
    
    int getSensitivity(final Player p0);
    
    void executeBanWave();
    
    void setFrozen(final Player p0, final boolean p1);
    
    double getCps(final Player p0);
    
    int getTotalViolations(final Player p0);
    
    boolean isFrozen(final Player p0);
    
    int getMovementViolations(final Player p0);
    
    int getPlayerViolations(final Player p0);
    
    int getCombatViolations(final Player p0);
    
    double getTps();
    
    String getServerVersion();
    
    Map getCheckData();
    
    int getJoinTicks(final Player p0);
    
    String getClientVersion(final Player p0);
    
    boolean hasAlertsEnabled(final Player p0);
    
    Check getCheck(final Player p0, final String p1, final char p2);
    
    String getVulcanVersion();
    
    boolean isCheckEnabled(final String p0);
    
    int getTicks();
    
    List getChecks(final Player p0);
    
    Map getEnabledChecks();
    
    Map getMaxViolations();
    
    Map getAlertIntervals();
    
    Map getMinimumViolationsToNotify();
    
    Map getPunishmentCommands();
    
    Map getPunishableChecks();
    
    Map getBroadcastPunishments();
    
    Map getMaximumPings();
    
    Map getMinimumTps();
    
    Map getMaxBuffers();
    
    Map getBufferDecays();
    
    Map getBufferMultiples();
    
    Map getHotbarShuffle();
    
    Map getHotbarShuffleMinimums();
    
    Map getHotbarShuffleIntervals();
    
    Map getRandomRotation();
    
    Map getRandomRotationMinimums();
    
    Map getRandomRotationIntervals();
    
    Set getChecks();
    
    void flag(final Player p0, final String p1, final String p2, final String p3);
}
