// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputMediaVideo extends InputMedia<InputMediaVideo> implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Integer width;
    private Integer height;
    private Integer duration;
    private Boolean supports_streaming;
    private Boolean has_spoiler;
    
    public InputMediaVideo(final String media) {
        super("video", media);
    }
    
    public InputMediaVideo(final File media) {
        super("video", media);
    }
    
    public InputMediaVideo(final byte[] media) {
        super("video", media);
    }
    
    public InputMediaVideo width(final Integer width) {
        this.width = width;
        return this;
    }
    
    public InputMediaVideo height(final Integer height) {
        this.height = height;
        return this;
    }
    
    public InputMediaVideo duration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public InputMediaVideo supportsStreaming(final boolean supportsStreaming) {
        this.supports_streaming = supportsStreaming;
        return this;
    }
    
    public InputMediaVideo hasSpoiler(final boolean has_spoiler) {
        this.has_spoiler = has_spoiler;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.mp4";
    }
    
    public String getDefaultContentType() {
        return "video/mp4";
    }
}
