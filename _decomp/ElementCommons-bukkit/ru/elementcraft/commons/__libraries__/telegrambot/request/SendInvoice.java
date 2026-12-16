// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.LabeledPrice;

public class SendInvoice extends AbstractSendRequest<SendInvoice>
{
    public SendInvoice(final Long chatId, final String title, final String description, final String payload, final String currency, final LabeledPrice... prices) {
        super(chatId);
        ((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)this).add("title", title)).add("description", description)).add("payload", payload)).add("currency", currency).add("prices", prices);
    }
    
    @Deprecated
    public SendInvoice(final Long chatId, final String title, final String description, final String payload, final String providerToken, final String currency, final LabeledPrice... prices) {
        super(chatId);
        ((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)((BaseRequest<SendInvoice, R>)this).add("title", title)).add("description", description)).add("payload", payload)).add("provider_token", providerToken)).add("currency", currency).add("prices", prices);
    }
    
    @Deprecated
    public SendInvoice(final Long chatId, final String title, final String description, final String payload, final String providerToken, final String startParameter, final String currency, final LabeledPrice... prices) {
        this(chatId, title, description, payload, providerToken, currency, prices);
        this.add("start_parameter", startParameter);
    }
    
    public SendInvoice providerData(final String providerData) {
        return ((BaseRequest<SendInvoice, R>)this).add("provider_data", providerData);
    }
    
    public SendInvoice photoUrl(final String photoUrl) {
        return ((BaseRequest<SendInvoice, R>)this).add("photo_url", photoUrl);
    }
    
    public SendInvoice photoSize(final Integer photoSize) {
        return ((BaseRequest<SendInvoice, R>)this).add("photo_size", photoSize);
    }
    
    public SendInvoice photoWidth(final Integer photoWidth) {
        return ((BaseRequest<SendInvoice, R>)this).add("photo_width", photoWidth);
    }
    
    public SendInvoice photoHeight(final Integer photoHeight) {
        return ((BaseRequest<SendInvoice, R>)this).add("photo_height", photoHeight);
    }
    
    public SendInvoice needName(final boolean needName) {
        return ((BaseRequest<SendInvoice, R>)this).add("need_name", needName);
    }
    
    public SendInvoice needPhoneNumber(final boolean needPhoneNumber) {
        return ((BaseRequest<SendInvoice, R>)this).add("need_phone_number", needPhoneNumber);
    }
    
    public SendInvoice needEmail(final boolean needEmail) {
        return ((BaseRequest<SendInvoice, R>)this).add("need_email", needEmail);
    }
    
    public SendInvoice needShippingAddress(final boolean needShippingAddress) {
        return ((BaseRequest<SendInvoice, R>)this).add("need_shipping_address", needShippingAddress);
    }
    
    public SendInvoice isFlexible(final boolean isFlexible) {
        return ((BaseRequest<SendInvoice, R>)this).add("is_flexible", isFlexible);
    }
    
    public SendInvoice startParameter(final String startParameter) {
        return ((BaseRequest<SendInvoice, R>)this).add("start_parameter", startParameter);
    }
    
    public SendInvoice providerToken(final String providerToken) {
        return ((BaseRequest<SendInvoice, R>)this).add("provider_token", providerToken);
    }
    
    public SendInvoice maxTipAmount(final int maxTipAmount) {
        return ((BaseRequest<SendInvoice, R>)this).add("max_tip_amount", maxTipAmount);
    }
    
    public SendInvoice suggestedTipAmounts(final Integer[] suggestedTipAmounts) {
        return ((BaseRequest<SendInvoice, R>)this).add("suggested_tip_amounts", suggestedTipAmounts);
    }
    
    public SendInvoice sendEmailToProvider(final boolean sendEmailToProvider) {
        return ((BaseRequest<SendInvoice, R>)this).add("send_email_to_provider", sendEmailToProvider);
    }
    
    public SendInvoice sendPhoneNumberToProvider(final boolean sendPhoneNumberToProvider) {
        return ((BaseRequest<SendInvoice, R>)this).add("send_phone_number_to_provider", sendPhoneNumberToProvider);
    }
}
