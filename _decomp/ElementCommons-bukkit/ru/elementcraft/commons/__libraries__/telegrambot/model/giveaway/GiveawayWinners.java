// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.User;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;
import java.io.Serializable;

public class GiveawayWinners implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Chat chat;
    private Integer giveaway_message_id;
    private Integer winners_selection_date;
    private Integer winner_count;
    private User[] winners;
    private Integer additional_chat_count;
    private Integer premium_subscription_month_count;
    private Integer unclaimed_prize_count;
    private Boolean only_new_members;
    private Boolean was_refunded;
    private String prize_description;
    private Integer prize_star_count;
    
    public Chat chat() {
        return this.chat;
    }
    
    public Integer giveawayMessageId() {
        return this.giveaway_message_id;
    }
    
    public Integer winnersSelectionDate() {
        return this.winners_selection_date;
    }
    
    public Integer winnerCount() {
        return this.winner_count;
    }
    
    public User[] winners() {
        return this.winners;
    }
    
    public Integer additionalChatCount() {
        return this.additional_chat_count;
    }
    
    public Integer premiumSubscriptionMonthCount() {
        return this.premium_subscription_month_count;
    }
    
    public Integer unclaimedPrizeCount() {
        return this.unclaimed_prize_count;
    }
    
    public Boolean onlyNewMembers() {
        return this.only_new_members;
    }
    
    public Boolean wasRefunded() {
        return this.was_refunded;
    }
    
    public String prizeDescription() {
        return this.prize_description;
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
        final GiveawayWinners that = (GiveawayWinners)o;
        return Objects.equals(this.chat, that.chat) && Objects.equals(this.giveaway_message_id, that.giveaway_message_id) && Objects.equals(this.winners_selection_date, that.winners_selection_date) && Objects.equals(this.winner_count, that.winner_count) && Objects.deepEquals(this.winners, that.winners) && Objects.equals(this.additional_chat_count, that.additional_chat_count) && Objects.equals(this.premium_subscription_month_count, that.premium_subscription_month_count) && Objects.equals(this.unclaimed_prize_count, that.unclaimed_prize_count) && Objects.equals(this.only_new_members, that.only_new_members) && Objects.equals(this.was_refunded, that.was_refunded) && Objects.equals(this.prize_description, that.prize_description) && Objects.equals(this.prize_star_count, that.prize_star_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.chat, this.giveaway_message_id, this.winners_selection_date, this.winner_count, Arrays.hashCode(this.winners), this.additional_chat_count, this.premium_subscription_month_count, this.unclaimed_prize_count, this.only_new_members, this.was_refunded, this.prize_description, this.prize_star_count);
    }
    
    @Override
    public String toString() {
        return "GiveawayWinners{chat=" + this.chat + ", giveaway_message_id=" + this.giveaway_message_id + ", winners_selection_date=" + this.winners_selection_date + ", winner_count=" + this.winner_count + ", winners=" + Arrays.toString(this.winners) + ", additional_chat_count=" + this.additional_chat_count + ", premium_subscription_month_count=" + this.premium_subscription_month_count + ", unclaimed_prize_count=" + this.unclaimed_prize_count + ", only_new_members=" + this.only_new_members + ", was_refunded=" + this.was_refunded + ", prize_description='" + this.prize_description + '\'' + ", prize_star_count=" + this.prize_star_count + '}';
    }
}
