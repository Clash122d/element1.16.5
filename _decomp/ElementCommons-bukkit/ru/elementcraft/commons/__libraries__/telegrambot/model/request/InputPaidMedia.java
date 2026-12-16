// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;
import ru.elementcraft.commons.__libraries__.telegrambot.AttachName;
import java.util.HashMap;
import java.util.Map;
import java.io.Serializable;

public abstract class InputPaidMedia implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final String type;
    private final String media;
    protected transient Map<String, Object> attachments;
    private transient InputFile inputFile;
    private transient String inputFileAttachId;
    private transient String fileName;
    private transient String contentType;
    
    InputPaidMedia(final String type, final Object media) {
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
    
    public String getFileName() {
        return (this.fileName != null && !this.fileName.isEmpty()) ? this.fileName : this.getDefaultFileName();
    }
    
    public String getContentType() {
        return (this.contentType != null && !this.contentType.isEmpty()) ? this.contentType : this.getDefaultContentType();
    }
    
    protected abstract String getDefaultFileName();
    
    protected abstract String getDefaultContentType();
}
