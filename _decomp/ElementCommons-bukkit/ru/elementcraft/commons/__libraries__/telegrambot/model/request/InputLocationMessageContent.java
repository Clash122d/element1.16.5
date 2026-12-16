// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InputLocationMessageContent extends InputMessageContent implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Float latitude;
    private Float longitude;
    private Float horizontal_accuracy;
    private Integer live_period;
    private Integer heading;
    private Integer proximity_alert_radius;
    
    public InputLocationMessageContent(final Float latitude, final Float longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
    
    public InputLocationMessageContent horizontalAccuracy(final float horizontalAccuracy) {
        this.horizontal_accuracy = horizontalAccuracy;
        return this;
    }
    
    public InputLocationMessageContent livePeriod(final Integer livePeriod) {
        this.live_period = livePeriod;
        return this;
    }
    
    public InputLocationMessageContent heading(final int heading) {
        this.heading = heading;
        return this;
    }
    
    public InputLocationMessageContent proximityAlertRadius(final int proximityAlertRadius) {
        this.proximity_alert_radius = proximityAlertRadius;
        return this;
    }
}
