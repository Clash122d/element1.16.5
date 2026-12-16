// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.AttachName;
import java.io.File;
import java.io.Serializable;

public class InputPaidMediaVideo extends InputPaidMedia implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Integer width;
    private Integer height;
    private Integer duration;
    private Boolean supports_streaming;
    private String thumbnail;
    
    public InputPaidMediaVideo(final String media) {
        super("video", media);
    }
    
    public InputPaidMediaVideo(final File media) {
        super("video", media);
    }
    
    public InputPaidMediaVideo(final byte[] media) {
        super("video", media);
    }
    
    public InputPaidMediaVideo width(final Integer width) {
        this.width = width;
        return this;
    }
    
    public InputPaidMediaVideo height(final Integer height) {
        this.height = height;
        return this;
    }
    
    public InputPaidMediaVideo duration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public InputPaidMediaVideo supportsStreaming(final boolean supportsStreaming) {
        this.supports_streaming = supportsStreaming;
        return this;
    }
    
    public InputPaidMediaVideo thumbnail(final File thumbnail) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumbnail);
        this.thumbnail = "attach://" + attachName;
        return this;
    }
    
    public InputPaidMediaVideo thumbnail(final byte[] thumbnail) {
        final String attachName = AttachName.next();
        this.attachments.put(attachName, thumbnail);
        this.thumbnail = "attach://" + attachName;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.mp4";
    }
    
    public String getDefaultContentType() {
        return "video/mp4";
    }
}
