// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultLocation extends InlineQueryResult<InlineQueryResultLocation> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private float latitude;
    private float longitude;
    private String title;
    private Float horizontal_accuracy;
    private Integer live_period;
    private Integer heading;
    private Integer proximity_alert_radius;
    private String thumbnail_url;
    private Integer thumbnail_width;
    private Integer thumbnail_height;
    
    public InlineQueryResultLocation(final String id, final float latitude, final float longitude, final String title) {
        super("location", id);
        this.latitude = latitude;
        this.longitude = longitude;
        this.title = title;
    }
    
    public InlineQueryResultLocation horizontalAccuracy(final float horizontalAccuracy) {
        this.horizontal_accuracy = horizontalAccuracy;
        return this;
    }
    
    public InlineQueryResultLocation livePeriod(final Integer livePeriod) {
        this.live_period = livePeriod;
        return this;
    }
    
    public InlineQueryResultLocation heading(final int heading) {
        this.heading = heading;
        return this;
    }
    
    public InlineQueryResultLocation proximityAlertRadius(final int proximityAlertRadius) {
        this.proximity_alert_radius = proximityAlertRadius;
        return this;
    }
    
    @Deprecated
    public InlineQueryResultLocation thumbUrl(final String thumbUrl) {
        return this.thumbnailUrl(thumbUrl);
    }
    
    @Deprecated
    public InlineQueryResultLocation thumbWidth(final Integer thumbWidth) {
        return this.thumbnailWidth(thumbWidth);
    }
    
    @Deprecated
    public InlineQueryResultLocation thumbHeight(final Integer thumbHeight) {
        return this.thumbnailHeight(thumbHeight);
    }
    
    public InlineQueryResultLocation thumbnailUrl(final String thumbnailUrl) {
        this.thumbnail_url = thumbnailUrl;
        return this;
    }
    
    public InlineQueryResultLocation thumbnailWidth(final Integer thumbnailWidth) {
        this.thumbnail_width = thumbnailWidth;
        return this;
    }
    
    public InlineQueryResultLocation thumbnailHeight(final Integer thumbnailHeight) {
        this.thumbnail_height = thumbnailHeight;
        return this;
    }
}
