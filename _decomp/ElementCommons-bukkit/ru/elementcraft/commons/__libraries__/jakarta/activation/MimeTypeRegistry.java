// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

public interface MimeTypeRegistry
{
    MimeTypeEntry getMimeTypeEntry(final String p0);
    
    default String getMIMETypeString(final String file_ext) {
        final MimeTypeEntry entry = this.getMimeTypeEntry(file_ext);
        if (entry != null) {
            return entry.getMIMEType();
        }
        return null;
    }
    
    void appendToRegistry(final String p0);
}
