// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;

public abstract class AbstractMultipartRequest<T extends AbstractMultipartRequest<T>> extends AbstractSendRequest<T>
{
    private boolean isMultipart;
    private String fileName;
    private String contentType;
    
    public AbstractMultipartRequest(final Object chatId, final Object file) {
        super(chatId);
        if (file instanceof String) {
            this.isMultipart = false;
        }
        else if (file instanceof File) {
            this.isMultipart = true;
            this.fileName = ((File)file).getName();
        }
        else {
            if (!(file instanceof byte[])) {
                throw new IllegalArgumentException("Sending data should be String, File or byte[]");
            }
            this.isMultipart = true;
        }
        this.add(this.getFileParamName(), file);
    }
    
    public T fileName(final String fileName) {
        this.fileName = fileName;
        return (T)this.thisAsT;
    }
    
    public T contentType(final String contentType) {
        this.contentType = contentType;
        return (T)this.thisAsT;
    }
    
    protected T thumbnail(final Object thumbnail) {
        this.isMultipart = true;
        return (T)this.add("thumbnail", thumbnail);
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
    
    @Override
    public String getFileName() {
        if (this.fileName != null && !this.fileName.isEmpty()) {
            return this.fileName;
        }
        return this.getDefaultFileName();
    }
    
    @Override
    public String getContentType() {
        return (this.contentType != null && !this.contentType.isEmpty()) ? this.contentType : this.getDefaultContentType();
    }
    
    protected abstract String getDefaultFileName();
    
    protected abstract String getDefaultContentType();
    
    protected abstract String getFileParamName();
}
