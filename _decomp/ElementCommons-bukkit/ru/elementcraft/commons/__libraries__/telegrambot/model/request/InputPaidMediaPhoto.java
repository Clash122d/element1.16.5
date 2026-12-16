// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputPaidMediaPhoto extends InputPaidMedia implements Serializable
{
    private static final long serialVersionUID = 1L;
    
    public InputPaidMediaPhoto(final String media) {
        super("photo", media);
    }
    
    public InputPaidMediaPhoto(final File media) {
        super("photo", media);
    }
    
    public InputPaidMediaPhoto(final byte[] media) {
        super("photo", media);
    }
    
    public String getDefaultFileName() {
        return "file.jpg";
    }
    
    public String getDefaultContentType() {
        return "image/jpeg";
    }
}
