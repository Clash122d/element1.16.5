// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.LabeledPrice;
import ru.elementcraft.commons.__libraries__.telegrambot.response.StringResponse;

public class CreateInvoiceLink extends BaseRequest<CreateInvoiceLink, StringResponse>
{
    public CreateInvoiceLink(final String title, final String description, final String payload, final String currency, final LabeledPrice... prices) {
        super(StringResponse.class);
        ((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)this).add("title", title)).add("description", description)).add("payload", payload)).add("currency", currency).add("prices", prices);
    }
    
    @Deprecated
    public CreateInvoiceLink(final String title, final String description, final String payload, final String providerToken, final String currency, final LabeledPrice... prices) {
        super(StringResponse.class);
        ((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)((BaseRequest<CreateInvoiceLink, R>)this).add("title", title)).add("description", description)).add("payload", payload)).add("provider_token", providerToken)).add("currency", currency).add("prices", prices);
    }
    
    public CreateInvoiceLink providerToken(final String providerToken) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("provider_token", providerToken);
    }
    
    public CreateInvoiceLink maxTipAmount(final int maxTipAmount) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("max_tip_amount", maxTipAmount);
    }
    
    public CreateInvoiceLink suggestedTipAmounts(final Integer[] suggestedTipAmounts) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("suggested_tip_amounts", suggestedTipAmounts);
    }
    
    public CreateInvoiceLink providerData(final String providerData) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("provider_data", providerData);
    }
    
    public CreateInvoiceLink photoUrl(final String photoUrl) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("photo_url", photoUrl);
    }
    
    public CreateInvoiceLink photoSize(final Integer photoSize) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("photo_size", photoSize);
    }
    
    public CreateInvoiceLink photoWidth(final Integer photoWidth) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("photo_width", photoWidth);
    }
    
    public CreateInvoiceLink photoHeight(final Integer photoHeight) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("photo_height", photoHeight);
    }
    
    public CreateInvoiceLink needName(final boolean needName) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("need_name", needName);
    }
    
    public CreateInvoiceLink needPhoneNumber(final boolean needPhoneNumber) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("need_phone_number", needPhoneNumber);
    }
    
    public CreateInvoiceLink needEmail(final boolean needEmail) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("need_email", needEmail);
    }
    
    public CreateInvoiceLink needShippingAddress(final boolean needShippingAddress) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("need_shipping_address", needShippingAddress);
    }
    
    public CreateInvoiceLink sendEmailToProvider(final boolean sendEmailToProvider) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("send_email_to_provider", sendEmailToProvider);
    }
    
    public CreateInvoiceLink sendPhoneNumberToProvider(final boolean sendPhoneNumberToProvider) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("send_phone_number_to_provider", sendPhoneNumberToProvider);
    }
    
    public CreateInvoiceLink isFlexible(final boolean isFlexible) {
        return ((BaseRequest<CreateInvoiceLink, R>)this).add("is_flexible", isFlexible);
    }
}
