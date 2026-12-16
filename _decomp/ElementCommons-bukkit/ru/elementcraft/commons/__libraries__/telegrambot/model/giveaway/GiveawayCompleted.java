// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Message;
import java.io.Serializable;

public class GiveawayCompleted implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer winner_count;
    private Integer unclaimed_prize_count;
    private Message giveaway_message;
    private Boolean is_star_giveaway;
    
    public Integer winnerCount() {
        return this.winner_count;
    }
    
    public Integer unclaimedPrizeCount() {
        return this.unclaimed_prize_count;
    }
    
    public Message giveawayMessage() {
        return this.giveaway_message;
    }
    
    public Boolean isStarGiveaway() {
        return this.is_star_giveaway;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GiveawayCompleted that = (GiveawayCompleted)o;
        return Objects.equals(this.winner_count, that.winner_count) && Objects.equals(this.unclaimed_prize_count, that.unclaimed_prize_count) && Objects.equals(this.giveaway_message, that.giveaway_message) && Objects.equals(this.is_star_giveaway, that.is_star_giveaway);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.winner_count, this.unclaimed_prize_count, this.giveaway_message, this.is_star_giveaway);
    }
    
    @Override
    public String toString() {
        return "GiveawayCompleted{winner_count='" + this.winner_count + "',unclaimed_prize_count='" + this.unclaimed_prize_count + "',giveaway_message='" + this.giveaway_message + "'is_star_giveaway='" + this.is_star_giveaway + "'" + '}';
    }
}
