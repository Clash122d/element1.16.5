// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendVoice extends AbstractMultipartRequest<SendVoice>
{
    public SendVoice(final Object chatId, final String voice) {
        super(chatId, voice);
    }
    
    public SendVoice(final Object chatId, final File voice) {
        super(chatId, voice);
    }
    
    public SendVoice(final Object chatId, final byte[] voice) {
        super(chatId, voice);
    }
    
    public SendVoice caption(final String caption) {
        return ((BaseRequest<SendVoice, R>)this).add("caption", caption);
    }
    
    public SendVoice parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendVoice, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendVoice captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendVoice, R>)this).add("caption_entities", entities);
    }
    
    public SendVoice duration(final int duration) {
        return ((BaseRequest<SendVoice, R>)this).add("duration", duration);
    }
    
    @Override
    protected String getFileParamName() {
        return "voice";
    }
    
    public String getDefaultFileName() {
        return "file.ogg";
    }
    
    public String getDefaultContentType() {
        return "audio/ogg";
    }
}
