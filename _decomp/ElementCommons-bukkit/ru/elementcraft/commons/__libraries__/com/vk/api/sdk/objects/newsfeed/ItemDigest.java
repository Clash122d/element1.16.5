// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemDigest extends ItemBase implements NewsfeedItem, Validable
{
    @SerializedName("feed_id")
    private String feedId;
    @SerializedName("footer")
    private ItemDigestFooter footer;
    @SerializedName("header")
    private ItemDigestHeader header;
    @SerializedName("items")
    private List<ItemDigestItem> items;
    @SerializedName("main_post_ids")
    private List<String> mainPostIds;
    @SerializedName("template")
    private ItemDigestTemplate template;
    
    public String getFeedId() {
        return this.feedId;
    }
    
    public ItemDigest setFeedId(final String feedId) {
        this.feedId = feedId;
        return this;
    }
    
    public ItemDigestFooter getFooter() {
        return this.footer;
    }
    
    public ItemDigest setFooter(final ItemDigestFooter footer) {
        this.footer = footer;
        return this;
    }
    
    public ItemDigestHeader getHeader() {
        return this.header;
    }
    
    public ItemDigest setHeader(final ItemDigestHeader header) {
        this.header = header;
        return this;
    }
    
    public List<ItemDigestItem> getItems() {
        return this.items;
    }
    
    public ItemDigest setItems(final List<ItemDigestItem> items) {
        this.items = items;
        return this;
    }
    
    public List<String> getMainPostIds() {
        return this.mainPostIds;
    }
    
    public ItemDigest setMainPostIds(final List<String> mainPostIds) {
        this.mainPostIds = mainPostIds;
        return this;
    }
    
    public ItemDigestTemplate getTemplate() {
        return this.template;
    }
    
    public ItemDigest setTemplate(final ItemDigestTemplate template) {
        this.template = template;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.template, this.mainPostIds, this.footer, this.feedId, this.header, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemDigest itemDigest = (ItemDigest)o;
        return Objects.equals(this.template, itemDigest.template) && Objects.equals(this.mainPostIds, itemDigest.mainPostIds) && Objects.equals(this.footer, itemDigest.footer) && Objects.equals(this.header, itemDigest.header) && Objects.equals(this.items, itemDigest.items) && Objects.equals(this.feedId, itemDigest.feedId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemDigest{");
        sb.append("template='").append(this.template).append("'");
        sb.append(", mainPostIds='").append(this.mainPostIds).append("'");
        sb.append(", footer=").append(this.footer);
        sb.append(", header=").append(this.header);
        sb.append(", items=").append(this.items);
        sb.append(", feedId='").append(this.feedId).append("'");
        sb.append('}');
        return sb.toString();
    }
}
