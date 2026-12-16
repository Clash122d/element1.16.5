// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.ParseMode;
import java.io.File;

public class SendDocument extends AbstractMultipartRequest<SendDocument>
{
    public SendDocument(final Object chatId, final String document) {
        super(chatId, document);
    }
    
    public SendDocument(final Object chatId, final File document) {
        super(chatId, document);
    }
    
    public SendDocument(final Object chatId, final byte[] document) {
        super(chatId, document);
    }
    
    @Deprecated
    public SendDocument thumb(final byte[] thumb) {
        return this.thumbnail(thumb);
    }
    
    @Deprecated
    public SendDocument thumb(final File thumb) {
        return this.thumbnail(thumb);
    }
    
    public SendDocument thumbnail(final byte[] thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendDocument thumbnail(final File thumbnail) {
        return super.thumbnail(thumbnail);
    }
    
    public SendDocument caption(final String caption) {
        return ((BaseRequest<SendDocument, R>)this).add("caption", caption);
    }
    
    public SendDocument parseMode(final ParseMode parseMode) {
        return ((BaseRequest<SendDocument, R>)this).add("parse_mode", parseMode.name());
    }
    
    public SendDocument captionEntities(final MessageEntity... entities) {
        return ((BaseRequest<SendDocument, R>)this).add("caption_entities", entities);
    }
    
    public SendDocument disableContentTypeDetection(final boolean disableContentTypeDetection) {
        return ((BaseRequest<SendDocument, R>)this).add("disable_content_type_detection", disableContentTypeDetection);
    }
    
    @Override
    protected String getFileParamName() {
        return "document";
    }
    
    public String getDefaultFileName() {
        return "file.txt";
    }
    
    public String getDefaultContentType() {
        return "text/plain";
    }
}
