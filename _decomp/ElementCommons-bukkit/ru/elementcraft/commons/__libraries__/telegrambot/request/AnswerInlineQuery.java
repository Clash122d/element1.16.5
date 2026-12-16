// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineQueryResultsButton;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineQueryResult;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class AnswerInlineQuery extends BaseRequest<AnswerInlineQuery, BaseResponse>
{
    public AnswerInlineQuery(final String inlineQueryId, final InlineQueryResult<?>... results) {
        super(BaseResponse.class);
        ((BaseRequest<AnswerInlineQuery, R>)this).add("inline_query_id", inlineQueryId).add("results", results);
    }
    
    public AnswerInlineQuery cacheTime(final int cacheTime) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("cache_time", cacheTime);
    }
    
    public AnswerInlineQuery isPersonal(final boolean isPersonal) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("is_personal", isPersonal);
    }
    
    public AnswerInlineQuery nextOffset(final String nextOffset) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("next_offset", nextOffset);
    }
    
    public AnswerInlineQuery button(final InlineQueryResultsButton button) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("button", button);
    }
    
    @Deprecated
    public AnswerInlineQuery switchPmText(final String switchPmText) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("switch_pm_text", switchPmText);
    }
    
    @Deprecated
    public AnswerInlineQuery switchPmParameter(final String switchPmParameter) {
        return ((BaseRequest<AnswerInlineQuery, R>)this).add("switch_pm_parameter", switchPmParameter);
    }
}
