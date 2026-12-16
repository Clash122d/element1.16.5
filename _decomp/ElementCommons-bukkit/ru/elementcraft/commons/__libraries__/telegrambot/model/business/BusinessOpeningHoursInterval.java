// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Objects;

public class BusinessOpeningHoursInterval
{
    private Integer opening_minute;
    private Integer closing_minute;
    
    public Integer opening_minute() {
        return this.opening_minute;
    }
    
    public Integer closing_minute() {
        return this.closing_minute;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessOpeningHoursInterval that = (BusinessOpeningHoursInterval)o;
        return Objects.equals(this.opening_minute, that.opening_minute) && Objects.equals(this.closing_minute, that.closing_minute);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.opening_minute, this.closing_minute);
    }
    
    @Override
    public String toString() {
        return "BusinessOpeningHoursInterval{opening_minute=" + this.opening_minute + ", closing_minute=" + this.closing_minute + '}';
    }
}
