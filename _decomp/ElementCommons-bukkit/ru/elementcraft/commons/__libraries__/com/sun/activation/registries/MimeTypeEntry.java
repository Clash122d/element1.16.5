// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.activation.registries;

public class MimeTypeEntry
{
    private String type;
    private String extension;
    
    public MimeTypeEntry(final String mime_type, final String file_ext) {
        this.type = mime_type;
        this.extension = file_ext;
    }
    
    public String getMIMEType() {
        return this.type;
    }
    
    public String getFileExtension() {
        return this.extension;
    }
    
    @Override
    public String toString() {
        return "MIMETypeEntry: " + this.type + ", " + this.extension;
    }
}
