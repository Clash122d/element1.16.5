// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostAttachment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemDigestFullItem extends ItemBase implements Validable
{
    @SerializedName("attachment")
    private WallpostAttachment attachment;
    @SerializedName("attachment_index")
    private Integer attachmentIndex;
    @SerializedName("badge_text")
    private String badgeText;
    @SerializedName("inner_type")
    @Required
    private ItemDigestFullItemInnerType innerType;
    @SerializedName("post")
    @Required
    private ItemWallpost post;
    @SerializedName("source_name")
    private String sourceName;
    @SerializedName("style")
    private ItemDigestFullItemStyle style;
    @SerializedName("text")
    private String text;
    
    public WallpostAttachment getAttachment() {
        return this.attachment;
    }
    
    public ItemDigestFullItem setAttachment(final WallpostAttachment attachment) {
        this.attachment = attachment;
        return this;
    }
    
    public Integer getAttachmentIndex() {
        return this.attachmentIndex;
    }
    
    public ItemDigestFullItem setAttachmentIndex(final Integer attachmentIndex) {
        this.attachmentIndex = attachmentIndex;
        return this;
    }
    
    public String getBadgeText() {
        return this.badgeText;
    }
    
    public ItemDigestFullItem setBadgeText(final String badgeText) {
        this.badgeText = badgeText;
        return this;
    }
    
    public ItemDigestFullItemInnerType getInnerType() {
        return this.innerType;
    }
    
    public ItemDigestFullItem setInnerType(final ItemDigestFullItemInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public ItemWallpost getPost() {
        return this.post;
    }
    
    public ItemDigestFullItem setPost(final ItemWallpost post) {
        this.post = post;
        return this;
    }
    
    public String getSourceName() {
        return this.sourceName;
    }
    
    public ItemDigestFullItem setSourceName(final String sourceName) {
        this.sourceName = sourceName;
        return this;
    }
    
    public ItemDigestFullItemStyle getStyle() {
        return this.style;
    }
    
    public ItemDigestFullItem setStyle(final ItemDigestFullItemStyle style) {
        this.style = style;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public ItemDigestFullItem setText(final String text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.attachment, this.post, this.attachmentIndex, this.innerType, this.style, this.text, this.sourceName, this.badgeText);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemDigestFullItem itemDigestFullItem = (ItemDigestFullItem)o;
        return Objects.equals(this.attachment, itemDigestFullItem.attachment) && Objects.equals(this.attachmentIndex, itemDigestFullItem.attachmentIndex) && Objects.equals(this.badgeText, itemDigestFullItem.badgeText) && Objects.equals(this.innerType, itemDigestFullItem.innerType) && Objects.equals(this.post, itemDigestFullItem.post) && Objects.equals(this.style, itemDigestFullItem.style) && Objects.equals(this.text, itemDigestFullItem.text) && Objects.equals(this.sourceName, itemDigestFullItem.sourceName);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemDigestFullItem{");
        sb.append("attachment=").append(this.attachment);
        sb.append(", attachmentIndex=").append(this.attachmentIndex);
        sb.append(", badgeText='").append(this.badgeText).append("'");
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", post=").append(this.post);
        sb.append(", style='").append(this.style).append("'");
        sb.append(", text='").append(this.text).append("'");
        sb.append(", sourceName='").append(this.sourceName).append("'");
        sb.append('}');
        return sb.toString();
    }
}
