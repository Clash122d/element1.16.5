// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.events;

import lombok.Generated;
import ru.elementcraft.elementquests.QuestProgress;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;

public class PlayerQuestCompleteEvent extends Event implements Cancellable
{
    private static final HandlerList handlers;
    private final Player player;
    private final String npcName;
    private final QuestProgress questProgress;
    private boolean cancelled;
    
    public HandlerList getHandlers() {
        return PlayerQuestCompleteEvent.handlers;
    }
    
    public static HandlerList getHandlerList() {
        return PlayerQuestCompleteEvent.handlers;
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerQuestCompleteEvent)) {
            return false;
        }
        final PlayerQuestCompleteEvent other = (PlayerQuestCompleteEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isCancelled() != other.isCancelled()) {
            return false;
        }
        final Object this$player = this.getPlayer();
        final Object other$player = other.getPlayer();
        Label_0078: {
            if (this$player == null) {
                if (other$player == null) {
                    break Label_0078;
                }
            }
            else if (this$player.equals(other$player)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$npcName = this.getNpcName();
        final Object other$npcName = other.getNpcName();
        Label_0115: {
            if (this$npcName == null) {
                if (other$npcName == null) {
                    break Label_0115;
                }
            }
            else if (this$npcName.equals(other$npcName)) {
                break Label_0115;
            }
            return false;
        }
        final Object this$questProgress = this.getQuestProgress();
        final Object other$questProgress = other.getQuestProgress();
        if (this$questProgress == null) {
            if (other$questProgress == null) {
                return true;
            }
        }
        else if (this$questProgress.equals(other$questProgress)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PlayerQuestCompleteEvent;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isCancelled() ? 79 : 97);
        final Object $player = this.getPlayer();
        result = result * 59 + (($player == null) ? 43 : $player.hashCode());
        final Object $npcName = this.getNpcName();
        result = result * 59 + (($npcName == null) ? 43 : $npcName.hashCode());
        final Object $questProgress = this.getQuestProgress();
        result = result * 59 + (($questProgress == null) ? 43 : $questProgress.hashCode());
        return result;
    }
    
    @Generated
    public Player getPlayer() {
        return this.player;
    }
    
    @Generated
    public String getNpcName() {
        return this.npcName;
    }
    
    @Generated
    public QuestProgress getQuestProgress() {
        return this.questProgress;
    }
    
    @Generated
    public boolean isCancelled() {
        return this.cancelled;
    }
    
    @Generated
    public void setCancelled(final boolean cancelled) {
        this.cancelled = cancelled;
    }
    
    @Generated
    public String toString() {
        return "PlayerQuestCompleteEvent(player=" + String.valueOf(this.getPlayer()) + ", npcName=" + this.getNpcName() + ", questProgress=" + String.valueOf(this.getQuestProgress()) + ", cancelled=" + this.isCancelled();
    }
    
    @Generated
    public PlayerQuestCompleteEvent(final Player player, final String npcName, final QuestProgress questProgress, final boolean cancelled) {
        this.player = player;
        this.npcName = npcName;
        this.questProgress = questProgress;
        this.cancelled = cancelled;
    }
    
    static {
        handlers = new HandlerList();
    }
}
