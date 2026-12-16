// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Scoreboards;

import java.util.Iterator;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardInfo
{
    private Scoreboard scoreBoard;
    private Objective obj;
    private Long time;
    private long keepSeconds;
    
    public ScoreboardInfo(final Scoreboard scoreBoard, final DisplaySlot slot, final long keepSeconds) {
        this.scoreBoard = scoreBoard;
        this.keepSeconds = keepSeconds;
        for (final Objective one : this.scoreBoard.getObjectives()) {
            if (one.getDisplaySlot() == slot) {
                this.obj = one;
            }
        }
        this.time = System.currentTimeMillis();
    }
    
    public Scoreboard getScoreBoard() {
        return this.scoreBoard;
    }
    
    public void setScoreBoard(final Scoreboard scoreBoard) {
        this.scoreBoard = scoreBoard;
    }
    
    public Long getTime() {
        return this.time;
    }
    
    public void setTime(final Long time) {
        this.time = time;
    }
    
    public Objective getObj() {
        return this.obj;
    }
    
    public void setObj(final Objective obj) {
        this.obj = obj;
    }
    
    public long getKeepSeconds() {
        return this.keepSeconds;
    }
    
    public void setKeepSeconds(final long keepSeconds) {
        this.keepSeconds = keepSeconds;
    }
}
