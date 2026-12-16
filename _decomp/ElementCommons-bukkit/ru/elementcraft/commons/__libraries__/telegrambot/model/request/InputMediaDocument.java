// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import java.io.Serializable;

public class InputMediaDocument extends InputMedia<InputMediaDocument> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Boolean disable_content_type_detection;
    
    public InputMediaDocument(final String media) {
        super("document", media);
    }
    
    public InputMediaDocument(final File media) {
        super("document", media);
    }
    
    public InputMediaDocument(final byte[] media) {
        super("document", media);
    }
    
    public InputMediaDocument disableContentTypeDetection(final boolean disableContentTypeDetection) {
        this.disable_content_type_detection = disableContentTypeDetection;
        return this;
    }
    
    public String getDefaultFileName() {
        return "file.txt";
    }
    
    public String getDefaultContentType() {
        return "text/plain";
    }
}
