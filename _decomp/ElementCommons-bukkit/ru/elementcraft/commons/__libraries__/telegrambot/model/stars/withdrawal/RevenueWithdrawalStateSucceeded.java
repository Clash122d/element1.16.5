// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.stars.withdrawal;

import java.util.Objects;

public class RevenueWithdrawalStateSucceeded extends RevenueWithdrawalState
{
    public static final String TYPE = "succeeded";
    private Integer date;
    private String url;
    
    public RevenueWithdrawalStateSucceeded() {
        super("succeeded");
    }
    
    public Integer date() {
        return this.date;
    }
    
    public String url() {
        return this.url;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RevenueWithdrawalStateSucceeded that = (RevenueWithdrawalStateSucceeded)o;
        return Objects.equals(this.type(), that.type()) && Objects.equals(this.date, that.date) && Objects.equals(this.url, that.url);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type(), this.date, this.url);
    }
    
    @Override
    public String toString() {
        return "RevenueWithdrawalStateSucceeded{date=" + this.date + ", url='" + this.url + '\'' + '}';
    }
}
