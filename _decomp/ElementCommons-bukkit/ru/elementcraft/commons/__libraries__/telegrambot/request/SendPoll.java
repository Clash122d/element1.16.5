// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import ru.elementcraft.commons.__libraries__.telegrambot.model.Poll;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputPollOption;

public class SendPoll extends AbstractSendRequest<SendPoll>
{
    public SendPoll(final Object chatId, final String question, final InputPollOption... options) {
        super(chatId);
        this.add("question", question);
        this.add("options", options);
    }
    
    @Deprecated
    public SendPoll(final Object chatId, final String question, final String... options) {
        super(chatId);
        this.add("question", question);
        this.add("options", options);
    }
    
    public SendPoll isAnonymous(final boolean isAnonymous) {
        return ((BaseRequest<SendPoll, R>)this).add("is_anonymous", isAnonymous);
    }
    
    public SendPoll type(final String type) {
        return ((BaseRequest<SendPoll, R>)this).add("type", type);
    }
    
    public SendPoll type(final Poll.Type type) {
        return ((BaseRequest<SendPoll, R>)this).add("type", type.name());
    }
    
    public SendPoll allowsMultipleAnswers(final boolean allowsMultipleAnswers) {
        return ((BaseRequest<SendPoll, R>)this).add("allows_multiple_answers", allowsMultipleAnswers);
    }
    
    public SendPoll correctOptionId(final int correctOptionId) {
        return ((BaseRequest<SendPoll, R>)this).add("correct_option_id", correctOptionId);
    }
    
    public SendPoll explanation(final String explanation) {
        return ((BaseRequest<SendPoll, R>)this).add("explanation", explanation);
    }
    
    public SendPoll explanationParseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendPoll, R>)this).add("explanation_parse_mode", parseMode.name());
    }
    
    public SendPoll explanationEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendPoll, R>)this).add("explanation_entities", entities);
    }
    
    public SendPoll questionParseMode(final String questionParseMode) {
        return ((BaseRequest<SendPoll, R>)this).add("question_parse_mode", questionParseMode);
    }
    
    public SendPoll questionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendPoll, R>)this).add("question_entities", entities);
    }
    
    public SendPoll openPeriod(final int openPeriod) {
        return ((BaseRequest<SendPoll, R>)this).add("open_period", openPeriod);
    }
    
    public SendPoll closeDate(final long closeDate) {
        return ((BaseRequest<SendPoll, R>)this).add("close_date", closeDate);
    }
    
    public SendPoll isClosed(final boolean isClosed) {
        return ((BaseRequest<SendPoll, R>)this).add("is_closed", isClosed);
    }
}
