// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects.trigger;

import me.jasperjh.animatedscoreboard.objects.trigger.reflection.TriggerMethod;

public class Trigger
{
    private String eventName;
    private PlayerScoreboardTriggerTemplate boardToTrigger;
    private String condition;
    private long stayTime;
    private TriggerMethod playerMethod;
    private boolean resetScoreboard;
    
    public boolean hasCondition() {
        return this.condition != null && !this.condition.isEmpty();
    }
    
    public Trigger(final String eventName, final PlayerScoreboardTriggerTemplate boardToTrigger, final String condition, final long stayTime, final TriggerMethod playerMethod, final boolean resetScoreboard) {
        this.eventName = eventName;
        this.boardToTrigger = boardToTrigger;
        this.condition = condition;
        this.stayTime = stayTime;
        this.playerMethod = playerMethod;
        this.resetScoreboard = resetScoreboard;
    }
    
    public String getEventName() {
        return this.eventName;
    }
    
    public PlayerScoreboardTriggerTemplate getBoardToTrigger() {
        return this.boardToTrigger;
    }
    
    public String getCondition() {
        return this.condition;
    }
    
    public long getStayTime() {
        return this.stayTime;
    }
    
    public TriggerMethod getPlayerMethod() {
        return this.playerMethod;
    }
    
    public boolean resetScoreboard() {
        return this.resetScoreboard;
    }
}
