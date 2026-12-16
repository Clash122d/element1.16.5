// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.File;

public class InputFile
{
    private File file;
    private byte[] bytes;
    private String fileName;
    private String contentType;
    
    public InputFile(final File file, final String fileName, final String contentType) {
        this.file = file;
        this.fileName = fileName;
        this.contentType = contentType;
    }
    
    public InputFile(final byte[] bytes, final String fileName, final String contentType) {
        this.bytes = bytes;
        this.fileName = fileName;
        this.contentType = contentType;
    }
    
    public File getFile() {
        return this.file;
    }
    
    public byte[] getBytes() {
        return this.bytes;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public String getContentType() {
        return this.contentType;
    }
    
    void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    void setContentType(final String contentType) {
        this.contentType = contentType;
    }
}
