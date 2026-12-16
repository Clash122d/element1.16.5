// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CustomSnippet implements Validable
{
    @SerializedName("button")
    private CustomSnippetButton button;
    @SerializedName("description")
    private String description;
    @SerializedName("expired_at")
    private Integer expiredAt;
    @SerializedName("group_id")
    private List<Long> groupId;
    @SerializedName("hash")
    private List<String> hash;
    @SerializedName("image_url")
    private String imageUrl;
    @SerializedName("small_image_url")
    private String smallImageUrl;
    @SerializedName("snippet_id")
    private Integer snippetId;
    @SerializedName("title")
    private String title;
    @SerializedName("vk_ref")
    private List<String> vkRef;
    
    public CustomSnippetButton getButton() {
        return this.button;
    }
    
    public CustomSnippet setButton(final CustomSnippetButton button) {
        this.button = button;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public CustomSnippet setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getExpiredAt() {
        return this.expiredAt;
    }
    
    public CustomSnippet setExpiredAt(final Integer expiredAt) {
        this.expiredAt = expiredAt;
        return this;
    }
    
    public List<Long> getGroupId() {
        return this.groupId;
    }
    
    public CustomSnippet setGroupId(final List<Long> groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public List<String> getHash() {
        return this.hash;
    }
    
    public CustomSnippet setHash(final List<String> hash) {
        this.hash = hash;
        return this;
    }
    
    public String getImageUrl() {
        return this.imageUrl;
    }
    
    public CustomSnippet setImageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }
    
    public String getSmallImageUrl() {
        return this.smallImageUrl;
    }
    
    public CustomSnippet setSmallImageUrl(final String smallImageUrl) {
        this.smallImageUrl = smallImageUrl;
        return this;
    }
    
    public Integer getSnippetId() {
        return this.snippetId;
    }
    
    public CustomSnippet setSnippetId(final Integer snippetId) {
        this.snippetId = snippetId;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public CustomSnippet setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public List<String> getVkRef() {
        return this.vkRef;
    }
    
    public CustomSnippet setVkRef(final List<String> vkRef) {
        this.vkRef = vkRef;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.button, this.expiredAt, this.smallImageUrl, this.groupId, this.imageUrl, this.description, this.title, this.snippetId, this.vkRef, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CustomSnippet customSnippet = (CustomSnippet)o;
        return Objects.equals(this.button, customSnippet.button) && Objects.equals(this.snippetId, customSnippet.snippetId) && Objects.equals(this.smallImageUrl, customSnippet.smallImageUrl) && Objects.equals(this.groupId, customSnippet.groupId) && Objects.equals(this.vkRef, customSnippet.vkRef) && Objects.equals(this.imageUrl, customSnippet.imageUrl) && Objects.equals(this.description, customSnippet.description) && Objects.equals(this.expiredAt, customSnippet.expiredAt) && Objects.equals(this.title, customSnippet.title) && Objects.equals(this.hash, customSnippet.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CustomSnippet{");
        sb.append("button='").append(this.button).append("'");
        sb.append(", snippetId=").append(this.snippetId);
        sb.append(", smallImageUrl='").append(this.smallImageUrl).append("'");
        sb.append(", groupId=").append(this.groupId);
        sb.append(", vkRef='").append(this.vkRef).append("'");
        sb.append(", imageUrl='").append(this.imageUrl).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append(", expiredAt=").append(this.expiredAt);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
