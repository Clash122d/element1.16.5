// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.business;

import java.util.Arrays;
import java.util.Objects;

public class BusinessOpeningHours
{
    private String time_zone_name;
    private BusinessOpeningHoursInterval[] opening_hours;
    
    public String timeZoneName() {
        return this.time_zone_name;
    }
    
    public BusinessOpeningHoursInterval[] openingHours() {
        return this.opening_hours;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BusinessOpeningHours that = (BusinessOpeningHours)o;
        return Objects.equals(this.time_zone_name, that.time_zone_name) && Objects.deepEquals(this.opening_hours, that.opening_hours);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.time_zone_name, Arrays.hashCode(this.opening_hours));
    }
    
    @Override
    public String toString() {
        return "BusinessOpeningHours{time_zone_name='" + this.time_zone_name + '\'' + ", opening_hours=" + Arrays.toString(this.opening_hours) + '}';
    }
}
