// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ShippingOption;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class AnswerShippingQuery extends BaseRequest<AnswerShippingQuery, BaseResponse>
{
    public AnswerShippingQuery(final String shippingQueryId, final ShippingOption... shippingOptions) {
        super(BaseResponse.class);
        ((BaseRequest<AnswerShippingQuery, R>)((BaseRequest<AnswerShippingQuery, R>)this).add("shipping_query_id", shippingQueryId)).add("ok", true).add("shipping_options", shippingOptions);
    }
    
    public AnswerShippingQuery(final String shippingQueryId, final String errorMessage) {
        super(BaseResponse.class);
        ((BaseRequest<AnswerShippingQuery, R>)((BaseRequest<AnswerShippingQuery, R>)this).add("shipping_query_id", shippingQueryId)).add("ok", false).add("error_message", errorMessage);
    }
}
