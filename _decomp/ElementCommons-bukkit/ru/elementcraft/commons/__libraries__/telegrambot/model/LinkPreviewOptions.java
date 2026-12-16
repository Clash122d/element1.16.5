// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class LinkPreviewOptions implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Boolean is_disabled;
    private String url;
    private Boolean prefer_small_media;
    private Boolean prefer_large_media;
    private Boolean show_above_text;
    
    public Boolean isDisabled() {
        return this.is_disabled;
    }
    
    public LinkPreviewOptions isDisabled(final boolean isDisabled) {
        this.is_disabled = isDisabled;
        return this;
    }
    
    public String url() {
        return this.url;
    }
    
    public LinkPreviewOptions url(final String url) {
        this.url = url;
        return this;
    }
    
    public Boolean preferSmallMedia() {
        return this.prefer_small_media;
    }
    
    public LinkPreviewOptions preferSmallMedia(final Boolean preferSmallMedia) {
        this.prefer_small_media = preferSmallMedia;
        return this;
    }
    
    public Boolean preferLargeMedia() {
        return this.prefer_large_media;
    }
    
    public LinkPreviewOptions preferLargeMedia(final Boolean preferLargeMedia) {
        this.prefer_large_media = preferLargeMedia;
        return this;
    }
    
    public Boolean showAboveText() {
        return this.show_above_text;
    }
    
    public LinkPreviewOptions showAboveText(final Boolean showAboveText) {
        this.show_above_text = showAboveText;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkPreviewOptions that = (LinkPreviewOptions)o;
        return Objects.equals(this.is_disabled, that.is_disabled) && Objects.equals(this.url, that.url) && Objects.equals(this.prefer_small_media, that.prefer_small_media) && Objects.equals(this.prefer_large_media, that.prefer_large_media) && Objects.equals(this.show_above_text, that.show_above_text);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.is_disabled, this.url, this.prefer_small_media, this.prefer_large_media, this.show_above_text);
    }
    
    @Override
    public String toString() {
        return "LinkPreviewOptions{is_disabled='" + this.is_disabled + "',url='" + this.url + "',prefer_small_media='" + this.prefer_small_media + "',prefer_large_media='" + this.prefer_large_media + "',show_above_text='" + this.show_above_text + "'" + '}';
    }
}
