// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputMediaPhoto extends InputMedia<InputMediaPhoto> implements Serializable
{
    private static final long serialVersionUID = 1L;
    private Boolean has_spoiler;
    
    public InputMediaPhoto(final String media) {
        super("photo", media);
    }
    
    public InputMediaPhoto(final File media) {
        super("photo", media);
    }
    
    public InputMediaPhoto(final byte[] media) {
        super("photo", media);
    }
    
    public InputMediaPhoto hasSpoiler(final boolean has_spoiler) {
        this.has_spoiler = has_spoiler;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.jpg";
    }
    
    public String getDefaultContentType() {
        return "image/jpeg";
    }
}
