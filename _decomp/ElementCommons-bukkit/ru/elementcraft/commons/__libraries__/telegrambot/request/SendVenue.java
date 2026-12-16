// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

public class SendVenue extends AbstractSendRequest<SendVenue>
{
    public SendVenue(final Object chatId, final float latitude, final float longitude, final String title, final String address) {
        super(chatId);
        this.add("latitude", latitude);
        this.add("longitude", longitude);
        this.add("title", title);
        this.add("address", address);
    }
    
    public SendVenue foursquareId(final String foursquareId) {
        return ((BaseRequest<SendVenue, R>)this).add("foursquare_id", foursquareId);
    }
    
    public SendVenue foursquareType(final String foursquareType) {
        return ((BaseRequest<SendVenue, R>)this).add("foursquare_type", foursquareType);
    }
    
    public SendVenue googlePlaceId(final String googlePlaceId) {
        return ((BaseRequest<SendVenue, R>)this).add("google_place_id", googlePlaceId);
    }
    
    public SendVenue googlePlaceType(final String googlePlaceType) {
        return ((BaseRequest<SendVenue, R>)this).add("google_place_type", googlePlaceType);
    }
}
