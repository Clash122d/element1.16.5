// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;

public final class TranslatableCaption implements Caption
{
    private final String key;
    
    public static Caption translatableCaption(final String key) {
        return new TranslatableCaption(key);
    }
    
    public static <C> CaptionProvider<C> translatableCaptionProvider() {
        return (caption, recipient) -> {
            if (caption instanceof TranslatableCaption) {
                return caption.key();
            }
            else {
                return null;
            }
        };
    }
    
    private TranslatableCaption(final String key) {
        this.key = key;
    }
    
    @Override
    public String key() {
        return this.key;
    }
}
