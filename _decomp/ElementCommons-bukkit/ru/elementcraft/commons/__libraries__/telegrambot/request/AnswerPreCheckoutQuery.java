// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class AnswerPreCheckoutQuery extends BaseRequest<AnswerPreCheckoutQuery, BaseResponse>
{
    public AnswerPreCheckoutQuery(final String preCheckoutQueryId) {
        super(BaseResponse.class);
        ((BaseRequest<AnswerPreCheckoutQuery, R>)this).add("pre_checkout_query_id", preCheckoutQueryId).add("ok", true);
    }
    
    public AnswerPreCheckoutQuery(final String preCheckoutQueryId, final String errorMessage) {
        super(BaseResponse.class);
        ((BaseRequest<AnswerPreCheckoutQuery, R>)((BaseRequest<AnswerPreCheckoutQuery, R>)this).add("pre_checkout_query_id", preCheckoutQueryId)).add("ok", false).add("error_message", errorMessage);
    }
}
