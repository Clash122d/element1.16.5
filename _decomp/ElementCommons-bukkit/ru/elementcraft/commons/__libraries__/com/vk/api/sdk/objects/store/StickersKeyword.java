// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.StickerNew;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StickersKeyword implements Validable
{
    @SerializedName("promoted_stickers")
    private List<StickerNew> promotedStickers;
    @SerializedName("stickers")
    private List<StickersKeywordSticker> stickers;
    @SerializedName("user_stickers")
    private List<StickerNew> userStickers;
    @SerializedName("words")
    @Required
    private List<String> words;
    
    public List<StickerNew> getPromotedStickers() {
        return this.promotedStickers;
    }
    
    public StickersKeyword setPromotedStickers(final List<StickerNew> promotedStickers) {
        this.promotedStickers = promotedStickers;
        return this;
    }
    
    public List<StickersKeywordSticker> getStickers() {
        return this.stickers;
    }
    
    public StickersKeyword setStickers(final List<StickersKeywordSticker> stickers) {
        this.stickers = stickers;
        return this;
    }
    
    public List<StickerNew> getUserStickers() {
        return this.userStickers;
    }
    
    public StickersKeyword setUserStickers(final List<StickerNew> userStickers) {
        this.userStickers = userStickers;
        return this;
    }
    
    public List<String> getWords() {
        return this.words;
    }
    
    public StickersKeyword setWords(final List<String> words) {
        this.words = words;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.promotedStickers, this.userStickers, this.words, this.stickers);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StickersKeyword stickersKeyword = (StickersKeyword)o;
        return Objects.equals(this.promotedStickers, stickersKeyword.promotedStickers) && Objects.equals(this.userStickers, stickersKeyword.userStickers) && Objects.equals(this.words, stickersKeyword.words) && Objects.equals(this.stickers, stickersKeyword.stickers);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StickersKeyword{");
        sb.append("promotedStickers=").append(this.promotedStickers);
        sb.append(", userStickers=").append(this.userStickers);
        sb.append(", words='").append(this.words).append("'");
        sb.append(", stickers=").append(this.stickers);
        sb.append('}');
        return sb.toString();
    }
}
