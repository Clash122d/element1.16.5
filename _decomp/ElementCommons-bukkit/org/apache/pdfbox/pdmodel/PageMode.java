// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

public enum PageMode
{
    USE_NONE("UseNone"), 
    USE_OUTLINES("UseOutlines"), 
    USE_THUMBS("UseThumbs"), 
    FULL_SCREEN("FullScreen"), 
    USE_OPTIONAL_CONTENT("UseOC"), 
    USE_ATTACHMENTS("UseAttachments");
    
    private final String value;
    
    public static PageMode fromString(final String value) {
        for (final PageMode instance : values()) {
            if (instance.value.equals(value)) {
                return instance;
            }
        }
        throw new IllegalArgumentException(value);
    }
    
    private PageMode(final String value) {
        this.value = value;
    }
    
    public String stringValue() {
        return this.value;
    }
}
