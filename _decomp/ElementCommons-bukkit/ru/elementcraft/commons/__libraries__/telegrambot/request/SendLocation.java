// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

public class SendLocation extends AbstractSendRequest<SendLocation>
{
    public SendLocation(final Object chatId, final float latitude, final float longitude) {
        super(chatId);
        this.add("latitude", latitude);
        this.add("longitude", longitude);
    }
    
    public SendLocation horizontalAccuracy(final float horizontalAccuracy) {
        return ((BaseRequest<SendLocation, R>)this).add("horizontal_accuracy", horizontalAccuracy);
    }
    
    public SendLocation livePeriod(final int livePeriod) {
        return ((BaseRequest<SendLocation, R>)this).add("live_period", livePeriod);
    }
    
    public SendLocation heading(final int heading) {
        return ((BaseRequest<SendLocation, R>)this).add("heading", heading);
    }
    
    public SendLocation proximityAlertRadius(final int proximityAlertRadius) {
        return ((BaseRequest<SendLocation, R>)this).add("proximity_alert_radius", proximityAlertRadius);
    }
}
