// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import lombok.Generated;
import me.realized.duels.setting.MatchOption;
import me.realized.duels.api.user.MatchInfo;

public class MatchData implements MatchInfo
{
    private String name;
    private String winner;
    private String loser;
    private String kit;
    private MatchOption matchOption;
    private long time;
    private long duration;
    private double health;
    
    private MatchData() {
    }
    
    @Override
    public long getCreation() {
        return this.time;
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
    
    @Generated
    @Override
    public String getWinner() {
        return this.winner;
    }
    
    @Generated
    @Override
    public String getLoser() {
        return this.loser;
    }
    
    @Generated
    @Override
    public String getKit() {
        return this.kit;
    }
    
    @Generated
    public MatchOption getMatchOption() {
        return this.matchOption;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    @Override
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    @Override
    public double getHealth() {
        return this.health;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MatchData(name=" + this.getName() + ", winner=" + this.getWinner() + ", loser=" + this.getLoser() + ", kit=" + this.getKit() + ", matchOption=" + String.valueOf(this.getMatchOption()) + ", time=" + this.getTime() + ", duration=" + this.getDuration() + ", health=" + this.getHealth();
    }
    
    @Generated
    public MatchData(final String name, final String winner, final String loser, final String kit, final MatchOption matchOption, final long time, final long duration, final double health) {
        this.name = name;
        this.winner = winner;
        this.loser = loser;
        this.kit = kit;
        this.matchOption = matchOption;
        this.time = time;
        this.duration = duration;
        this.health = health;
    }
}
