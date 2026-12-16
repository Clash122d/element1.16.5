// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineKeyboardMarkup;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SendResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditMessageLiveLocation extends BaseRequest<EditMessageLiveLocation, BaseResponse>
{
    public EditMessageLiveLocation(final Object chatId, final int messageId, final float latitude, final float longitude) {
        super(SendResponse.class);
        ((BaseRequest<EditMessageLiveLocation, R>)((BaseRequest<EditMessageLiveLocation, R>)((BaseRequest<EditMessageLiveLocation, R>)this).add("chat_id", chatId)).add("message_id", messageId)).add("latitude", latitude).add("longitude", longitude);
    }
    
    public EditMessageLiveLocation(final String inlineMessageId, final float latitude, final float longitude) {
        super(BaseResponse.class);
        ((BaseRequest<EditMessageLiveLocation, R>)((BaseRequest<EditMessageLiveLocation, R>)this).add("inline_message_id", inlineMessageId)).add("latitude", latitude).add("longitude", longitude);
    }
    
    public EditMessageLiveLocation horizontalAccuracy(final float horizontalAccuracy) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("horizontal_accuracy", horizontalAccuracy);
    }
    
    public EditMessageLiveLocation heading(final int heading) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("heading", heading);
    }
    
    public EditMessageLiveLocation proximityAlertRadius(final int proximityAlertRadius) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("proximity_alert_radius", proximityAlertRadius);
    }
    
    public EditMessageLiveLocation replyMarkup(final InlineKeyboardMarkup replyMarkup) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("reply_markup", replyMarkup);
    }
    
    public EditMessageLiveLocation livePeriod(final int livePeriod) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("live_period", livePeriod);
    }
    
    public EditMessageLiveLocation businessConnectionId(final String businessConnectionId) {
        return ((BaseRequest<EditMessageLiveLocation, R>)this).add("business_connection_id", businessConnectionId);
    }
}
