// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.util.Objects;
import java.io.Serializable;

public class StickerSet implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String name;
    private String title;
    private Sticker.Type sticker_type;
    private Boolean contains_masks;
    private Sticker[] stickers;
    private PhotoSize thumbnail;
    
    public String name() {
        return this.name;
    }
    
    public String title() {
        return this.title;
    }
    
    public Sticker.Type stickerType() {
        return this.sticker_type;
    }
    
    @Deprecated
    public Boolean isAnimated() {
        return false;
    }
    
    @Deprecated
    public Boolean containsMasks() {
        return this.contains_masks;
    }
    
    public Sticker[] stickers() {
        return this.stickers;
    }
    
    public PhotoSize thumbnail() {
        return this.thumbnail;
    }
    
    @Deprecated
    public PhotoSize thumb() {
        return this.thumbnail();
    }
    
    @Deprecated
    public Boolean isVideo() {
        return false;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StickerSet that = (StickerSet)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.title, that.title) && this.sticker_type == that.sticker_type && Objects.equals(this.contains_masks, that.contains_masks) && Arrays.equals(this.stickers, that.stickers) && Objects.equals(this.thumbnail, that.thumbnail);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hash(this.name, this.title, this.sticker_type, this.contains_masks, this.thumbnail);
        result = 31 * result + Arrays.hashCode(this.stickers);
        return result;
    }
    
    @Override
    public String toString() {
        return "StickerSet{name='" + this.name + '\'' + ", title='" + this.title + '\'' + ", sticker_type=" + this.sticker_type + ", contains_masks=" + this.contains_masks + ", stickers=" + Arrays.toString(this.stickers) + ", thumbnail=" + this.thumbnail + '}';
    }
}
