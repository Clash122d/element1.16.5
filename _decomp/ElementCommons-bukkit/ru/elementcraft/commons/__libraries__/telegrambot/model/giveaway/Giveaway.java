// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.giveaway;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Chat;
import java.io.Serializable;

public class Giveaway implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Chat[] chats;
    private Integer winners_selection_date;
    private Integer winner_count;
    private Boolean only_new_members;
    private Boolean has_public_winners;
    private String prize_description;
    private String[] country_codes;
    private Integer premium_subscription_month_count;
    private Integer prize_star_count;
    
    public Chat[] chats() {
        return this.chats;
    }
    
    public Integer winnersSelectionDate() {
        return this.winners_selection_date;
    }
    
    public Integer winnerCount() {
        return this.winner_count;
    }
    
    public Boolean onlyNewMembers() {
        return this.only_new_members;
    }
    
    public Boolean hasPublicWinners() {
        return this.has_public_winners;
    }
    
    public String prizeDescription() {
        return this.prize_description;
    }
    
    public String[] countryCodes() {
        return this.country_codes;
    }
    
    public Integer premiumSubscriptionMonthCount() {
        return this.premium_subscription_month_count;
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
        final Giveaway giveaway = (Giveaway)o;
        return Objects.deepEquals(this.chats, giveaway.chats) && Objects.equals(this.winners_selection_date, giveaway.winners_selection_date) && Objects.equals(this.winner_count, giveaway.winner_count) && Objects.equals(this.only_new_members, giveaway.only_new_members) && Objects.equals(this.has_public_winners, giveaway.has_public_winners) && Objects.equals(this.prize_description, giveaway.prize_description) && Objects.deepEquals(this.country_codes, giveaway.country_codes) && Objects.equals(this.premium_subscription_month_count, giveaway.premium_subscription_month_count) && Objects.equals(this.prize_star_count, giveaway.prize_star_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(this.chats), this.winners_selection_date, this.winner_count, this.only_new_members, this.has_public_winners, this.prize_description, Arrays.hashCode(this.country_codes), this.premium_subscription_month_count, this.prize_star_count);
    }
    
    @Override
    public String toString() {
        return "Giveaway{chats=" + Arrays.toString(this.chats) + ", winners_selection_date=" + this.winners_selection_date + ", winner_count=" + this.winner_count + ", only_new_members=" + this.only_new_members + ", has_public_winners=" + this.has_public_winners + ", prize_description='" + this.prize_description + '\'' + ", country_codes=" + Arrays.toString(this.country_codes) + ", premium_subscription_month_count=" + this.premium_subscription_month_count + ", prize_star_count=" + this.prize_star_count + '}';
    }
}
