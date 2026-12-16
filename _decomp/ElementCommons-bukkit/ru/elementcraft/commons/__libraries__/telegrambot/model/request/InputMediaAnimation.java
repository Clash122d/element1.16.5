// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputMediaAnimation extends InputMedia<InputMediaAnimation> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer width;
    private Integer height;
    private Integer duration;
    private Boolean has_spoiler;
    
    public InputMediaAnimation(final String media) {
        super("animation", media);
    }
    
    public InputMediaAnimation(final File media) {
        super("animation", media);
    }
    
    public InputMediaAnimation(final byte[] media) {
        super("animation", media);
    }
    
    public InputMediaAnimation width(final Integer width) {
        this.width = width;
        return this;
    }
    
    public InputMediaAnimation height(final Integer height) {
        this.height = height;
        return this;
    }
    
    public InputMediaAnimation duration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public InputMediaAnimation hasSpoiler(final boolean has_spoiler) {
        this.has_spoiler = has_spoiler;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.gif";
    }
    
    public String getDefaultContentType() {
        return "image/gif";
    }
}
