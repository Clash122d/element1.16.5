// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InlineQueryResult;
import ru.elementcraft.commons.__libraries__.telegrambot.response.SentWebAppMessageResponse;

public class AnswerWebAppQuery extends BaseRequest<AnswerWebAppQuery, SentWebAppMessageResponse>
{
    public AnswerWebAppQuery(final String web_app_query_id, final InlineQueryResult<?> result) {
        super(SentWebAppMessageResponse.class);
        ((BaseRequest<AnswerWebAppQuery, R>)this).add("web_app_query_id", web_app_query_id).add("result", result);
    }
}
