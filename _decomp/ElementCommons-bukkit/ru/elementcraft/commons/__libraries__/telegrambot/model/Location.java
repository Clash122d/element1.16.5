// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class Location implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Float longitude;
    private Float latitude;
    private Float horizontal_accuracy;
    private Integer live_period;
    private Integer heading;
    private Integer proximity_alert_radius;
    
    public Float longitude() {
        return this.longitude;
    }
    
    public Float latitude() {
        return this.latitude;
    }
    
    public Float horizontalAccuracy() {
        return this.horizontal_accuracy;
    }
    
    public Integer livePeriod() {
        return this.live_period;
    }
    
    public Integer heading() {
        return this.heading;
    }
    
    public Integer proximityAlertRadius() {
        return this.proximity_alert_radius;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Location location = (Location)o;
        return Objects.equals(this.longitude, location.longitude) && Objects.equals(this.latitude, location.latitude) && Objects.equals(this.horizontal_accuracy, location.horizontal_accuracy) && Objects.equals(this.live_period, location.live_period) && Objects.equals(this.heading, location.heading) && Objects.equals(this.proximity_alert_radius, location.proximity_alert_radius);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.longitude, this.latitude, this.horizontal_accuracy, this.live_period, this.heading, this.proximity_alert_radius);
    }
    
    @Override
    public String toString() {
        return "Location{longitude=" + this.longitude + ", latitude=" + this.latitude + ", horizontal_accuracy=" + this.horizontal_accuracy + ", live_period=" + this.live_period + ", heading=" + this.heading + ", proximity_alert_radius=" + this.proximity_alert_radius + '}';
    }
}
