// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import ru.elementcraft.commons.__libraries__.telegrambot.AttachName;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import java.io.Serializable;

public abstract class InputMedia<T extends InputMedia<T>> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final T thisAsT;
    private final String type;
    private final String media;
    private String thumbnail;
    private Boolean show_caption_above_media;
    private String caption;
    private String parse_mode;
    private MessageEntity[] caption_entities;
    private transient Map<String, Object> attachments;
    private transient InputFile inputFile;
    private transient String inputFileAttachId;
    private transient String fileName;
    private transient String contentType;
    
    InputMedia(final String type, final Object media) {
        this.thisAsT = (T)this;
        this.attachments = new HashMap<String, Object>();
        this.type = type;
        if (media instanceof String) {
            this.media = (String)media;
        }
        else {
            final String attachName = AttachName.next();
            this.media = "attach://" + attachName;
            this.inputFileAttachId = attachName;
            if (media instanceof File) {
                this.fileName = ((File)media).getName();
                this.inputFile = new InputFile((File)media, this.getFileName(), this.getContentType());
            }
            else if (media instanceof byte[]) {
                this.inputFile = new InputFile((byte[])media, this.getFileName(), this.getContentType());
            }
        }
    }
    
    public Map<String, Object> getAttachments() {
        return this.attachments;
    }
    
    public InputFile inputFile() {
        return this.inputFile;
    }
    
    public String getInputFileId() {
        return this.inputFileAttachId;
    }
    
    @Deprecated
    public T thumb(final File thumb) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumb);
        this.thumbnail = "attach://" + attachName;
        return this.thisAsT;
    }
    
    public T showCaptionAboveMedia(final Boolean showCaptionAboveMedia) {
        this.show_caption_above_media = showCaptionAboveMedia;
        return this.thisAsT;
    }
    
    @Deprecated
    public T thumb(final byte[] thumb) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumb);
        this.thumbnail = "attach://" + attachName;
        return this.thisAsT;
    }
    
    public T thumbnail(final File thumbnail) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumbnail);
        this.thumbnail = "attach://" + attachName;
        return this.thisAsT;
    }
    
    public T thumbnail(final byte[] thumbnail) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumbnail);
        this.thumbnail = "attach://" + attachName;
        return this.thisAsT;
    }
    
    public T caption(final String caption) {
        this.caption = caption;
        return this.thisAsT;
    }
    
    public T parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this.thisAsT;
    }
    
    public T captionEntities(final MessageEntity... entities) {
        this.caption_entities = entities;
        return this.thisAsT;
    }
    
    public T fileName(final String fileName) {
        if (this.inputFile != null) {
            this.inputFile.setFileName(fileName);
        }
        this.fileName = fileName;
        return this.thisAsT;
    }
    
    public T contentType(final String contentType) {
        if (this.inputFile != null) {
            this.inputFile.setContentType(contentType);
        }
        this.contentType = contentType;
        return this.thisAsT;
    }
    
    public String getFileName() {
        return (this.fileName != null && !this.fileName.isEmpty()) ? this.fileName : this.getDefaultFileName();
    }
    
    public String getContentType() {
        return (this.contentType != null && !this.contentType.isEmpty()) ? this.contentType : this.getDefaultContentType();
    }
    
    protected abstract String getDefaultFileName();
    
    protected abstract String getDefaultContentType();
}
