// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.manager;

import me.jet315.antiafkpro.actions.ActionNode;
import java.util.ArrayList;
import org.bukkit.OfflinePlayer;
import me.jet315.antiafkpro.utils.MouseLocation;
import java.util.UUID;
import org.bukkit.entity.Player;

public class AFKPlayer
{
    private Player player;
    private UUID playersUUID;
    private int secondsPlayed;
    private MouseLocation lastMouseLocation;
    private OfflinePlayer offlinePlayer;
    private boolean isPlayerAFKByCommand;
    private int secondsAFK;
    private int sessionPlayTime;
    private ArrayList<ActionNode> actionNodesToExecuteWhenReturnFromAFK;
    
    public AFKPlayer(final Player player, final UUID playersUUID, final int secondsPlayed) {
        this.secondsAFK = 0;
        this.sessionPlayTime = 0;
        this.actionNodesToExecuteWhenReturnFromAFK = new ArrayList<ActionNode>();
        this.player = player;
        this.playersUUID = playersUUID;
        this.secondsPlayed = secondsPlayed;
    }
    
    public AFKPlayer(final Player player, final UUID playersUUID, final int secondsPlayed, final OfflinePlayer offlinePlayer) {
        this.secondsAFK = 0;
        this.sessionPlayTime = 0;
        this.actionNodesToExecuteWhenReturnFromAFK = new ArrayList<ActionNode>();
        this.player = player;
        this.playersUUID = playersUUID;
        this.secondsPlayed = secondsPlayed;
        this.offlinePlayer = offlinePlayer;
    }
    
    public AFKPlayer(final Player player, final int secondsPlayed) {
        this.secondsAFK = 0;
        this.sessionPlayTime = 0;
        this.actionNodesToExecuteWhenReturnFromAFK = new ArrayList<ActionNode>();
        this.player = player;
        this.playersUUID = player.getUniqueId();
        this.secondsPlayed = secondsPlayed;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public UUID getPlayersUUID() {
        return this.playersUUID;
    }
    
    public int getSecondsPlayed() {
        return this.secondsPlayed;
    }
    
    public int getMinutesPlayed() {
        return this.secondsPlayed / 60;
    }
    
    public int getHoursPlayed() {
        return this.secondsPlayed / 3600;
    }
    
    public int getDaysPlayed() {
        return this.getHoursPlayed() / 24;
    }
    
    public int[] getPlaytime(final boolean b) {
        final int secondsPlayed = this.secondsPlayed;
        final int[] array = new int[4];
        array[0] = secondsPlayed / 86400;
        array[1] = secondsPlayed / 3600 - array[0] * 24;
        array[2] = secondsPlayed / 60 - (array[1] * 60 + array[0] * 1440);
        array[3] = secondsPlayed - (array[2] * 60 + array[1] * 3600 + array[0] * 86400);
        return array;
    }
    
    public int[] getSessionPlaytime(final boolean b) {
        final int sessionPlayTime = this.sessionPlayTime;
        final int[] array = new int[4];
        array[0] = sessionPlayTime / 86400;
        array[1] = sessionPlayTime / 3600 - array[0] * 24;
        array[2] = sessionPlayTime / 60 - (array[1] * 60 + array[0] * 1440);
        array[3] = sessionPlayTime - (array[2] * 60 + array[1] * 3600 + array[0] * 86400);
        return array;
    }
    
    public int[] getPlaytimeMonthsAndYears(final boolean b) {
        final int secondsPlayed = this.secondsPlayed;
        final int[] array = { secondsPlayed / 31536000, 0 };
        array[1] = secondsPlayed / 2592000 - ((array[0] > 0) ? (array[0] * 86400 * 365) : 0);
        return array;
    }
    
    public void setSecondsPlayed(final int secondsPlayed) {
        if (this.secondsPlayed == -1) {
            return;
        }
        this.secondsPlayed = secondsPlayed;
    }
    
    public MouseLocation getLastMouseLocation() {
        return this.lastMouseLocation;
    }
    
    public void setLastMouseLocation(final MouseLocation lastMouseLocation) {
        this.lastMouseLocation = lastMouseLocation;
    }
    
    public int getSecondsAFK() {
        return this.secondsAFK;
    }
    
    public void setSecondsAFK(final int secondsAFK) {
        this.secondsAFK = secondsAFK;
    }
    
    public OfflinePlayer getOfflinePlayer() {
        return this.offlinePlayer;
    }
    
    public boolean isPlayerAFKByCommand() {
        return this.isPlayerAFKByCommand;
    }
    
    public void setPlayerAFKByCommand(final boolean isPlayerAFKByCommand) {
        this.isPlayerAFKByCommand = isPlayerAFKByCommand;
    }
    
    public int getSessionPlayTime() {
        return this.sessionPlayTime;
    }
    
    public void setSessionPlayTime(final int sessionPlayTime) {
        this.sessionPlayTime = sessionPlayTime;
    }
    
    public ArrayList<ActionNode> getActionNodesToExecuteWhenReturnFromAFK() {
        return this.actionNodesToExecuteWhenReturnFromAFK;
    }
}
