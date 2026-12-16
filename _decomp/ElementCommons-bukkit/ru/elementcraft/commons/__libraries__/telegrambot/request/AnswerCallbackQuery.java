// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class AnswerCallbackQuery extends BaseRequest<AnswerCallbackQuery, BaseResponse>
{
    public AnswerCallbackQuery(final String callbackQueryId) {
        super(BaseResponse.class);
        this.add("callback_query_id", callbackQueryId);
    }
    
    public AnswerCallbackQuery text(final String text) {
        return ((BaseRequest<AnswerCallbackQuery, R>)this).add("text", text);
    }
    
    public AnswerCallbackQuery showAlert(final boolean showAlert) {
        return ((BaseRequest<AnswerCallbackQuery, R>)this).add("show_alert", showAlert);
    }
    
    public AnswerCallbackQuery url(final String url) {
        return ((BaseRequest<AnswerCallbackQuery, R>)this).add("url", url);
    }
    
    public AnswerCallbackQuery cacheTime(final int cacheTime) {
        return ((BaseRequest<AnswerCallbackQuery, R>)this).add("cache_time", cacheTime);
    }
}
