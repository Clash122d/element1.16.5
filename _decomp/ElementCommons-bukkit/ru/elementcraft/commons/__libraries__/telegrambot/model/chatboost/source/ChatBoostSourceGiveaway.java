// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.source;

import java.util.Objects;
import java.io.Serializable;

public class ChatBoostSourceGiveaway extends ChatBoostSource implements Serializable
{
    private static final long serialVersionUID = 0L;
    public static final String CHAT_BOOST_TYPE = "giveaway";
    private Integer giveaway_message_id;
    private Boolean is_unclaimed;
    private Integer prize_star_count;
    
    public Integer giveawayMessageId() {
        return this.giveaway_message_id;
    }
    
    public Boolean isUnclaimed() {
        return this.is_unclaimed != null && this.is_unclaimed;
    }
    
    public Integer prizeStarCount() {
        return this.prize_star_count;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final ChatBoostSourceGiveaway that = (ChatBoostSourceGiveaway)o;
        return Objects.equals(this.giveaway_message_id, that.giveaway_message_id) && Objects.equals(this.is_unclaimed, that.is_unclaimed) && Objects.equals(this.prize_star_count, that.prize_star_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.giveaway_message_id, this.is_unclaimed, this.prize_star_count);
    }
    
    @Override
    public String toString() {
        return "ChatBoostSourceGiveaway{source='" + this.source + "',user='" + this.user + "',giveaway_message_id='" + this.giveaway_message_id + "',is_unclaimed='" + this.is_unclaimed + "',prize_star_count='" + this.prize_star_count + "'" + '}';
    }
}
