// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputMediaAudio extends InputMedia<InputMediaAudio> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer duration;
    private String performer;
    private String title;
    
    public InputMediaAudio(final String media) {
        super("audio", media);
    }
    
    public InputMediaAudio(final File media) {
        super("audio", media);
    }
    
    public InputMediaAudio(final byte[] media) {
        super("audio", media);
    }
    
    public InputMediaAudio duration(final Integer duration) {
        this.duration = duration;
        return this;
    }
    
    public InputMediaAudio performer(final String performer) {
        this.performer = performer;
        return this;
    }
    
    public InputMediaAudio title(final String title) {
        this.title = title;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.mp3";
    }
    
    public String getDefaultContentType() {
        return "audio/mpeg";
    }
}
