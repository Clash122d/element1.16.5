// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ClickableStickers implements Validable
{
    @SerializedName("clickable_stickers")
    @Required
    private List<ClickableSticker> clickableStickers;
    @SerializedName("original_height")
    @Required
    private Integer originalHeight;
    @SerializedName("original_width")
    @Required
    private Integer originalWidth;
    
    public List<ClickableSticker> getClickableStickers() {
        return this.clickableStickers;
    }
    
    public ClickableStickers setClickableStickers(final List<ClickableSticker> clickableStickers) {
        this.clickableStickers = clickableStickers;
        return this;
    }
    
    public Integer getOriginalHeight() {
        return this.originalHeight;
    }
    
    public ClickableStickers setOriginalHeight(final Integer originalHeight) {
        this.originalHeight = originalHeight;
        return this;
    }
    
    public Integer getOriginalWidth() {
        return this.originalWidth;
    }
    
    public ClickableStickers setOriginalWidth(final Integer originalWidth) {
        this.originalWidth = originalWidth;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.originalHeight, this.clickableStickers, this.originalWidth);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClickableStickers clickableStickers = (ClickableStickers)o;
        return Objects.equals(this.originalWidth, clickableStickers.originalWidth) && Objects.equals(clickableStickers, clickableStickers.clickableStickers) && Objects.equals(this.originalHeight, clickableStickers.originalHeight);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ClickableStickers{");
        sb.append("originalWidth=").append(this.originalWidth);
        sb.append(", clickableStickers=").append(this.clickableStickers);
        sb.append(", originalHeight=").append(this.originalHeight);
        sb.append('}');
        return sb.toString();
    }
}
