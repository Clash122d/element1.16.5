// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.VideoFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.link.TargetObject;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinkNoProduct implements Validable
{
    @SerializedName("application")
    private LinkApplication application;
    @SerializedName("button")
    private LinkButton button;
    @SerializedName("caption")
    private String caption;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    private String id;
    @SerializedName("is_external")
    private Boolean isExternal;
    @SerializedName("is_favorite")
    private Boolean isFavorite;
    @SerializedName("photo")
    private Photo photo;
    @SerializedName("preview_page")
    private String previewPage;
    @SerializedName("preview_url")
    private URI previewUrl;
    @SerializedName("rating")
    private LinkRating rating;
    @SerializedName("target_object")
    private TargetObject targetObject;
    @SerializedName("title")
    private String title;
    @SerializedName("url")
    @Required
    private String url;
    @SerializedName("video")
    private VideoFull video;
    
    public LinkApplication getApplication() {
        return this.application;
    }
    
    public LinkNoProduct setApplication(final LinkApplication application) {
        this.application = application;
        return this;
    }
    
    public LinkButton getButton() {
        return this.button;
    }
    
    public LinkNoProduct setButton(final LinkButton button) {
        this.button = button;
        return this;
    }
    
    public String getCaption() {
        return this.caption;
    }
    
    public LinkNoProduct setCaption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public LinkNoProduct setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public LinkNoProduct setId(final String id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsExternal() {
        return this.isExternal;
    }
    
    public LinkNoProduct setIsExternal(final Boolean isExternal) {
        this.isExternal = isExternal;
        return this;
    }
    
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }
    
    public LinkNoProduct setIsFavorite(final Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    
    public Photo getPhoto() {
        return this.photo;
    }
    
    public LinkNoProduct setPhoto(final Photo photo) {
        this.photo = photo;
        return this;
    }
    
    public String getPreviewPage() {
        return this.previewPage;
    }
    
    public LinkNoProduct setPreviewPage(final String previewPage) {
        this.previewPage = previewPage;
        return this;
    }
    
    public URI getPreviewUrl() {
        return this.previewUrl;
    }
    
    public LinkNoProduct setPreviewUrl(final URI previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }
    
    public LinkRating getRating() {
        return this.rating;
    }
    
    public LinkNoProduct setRating(final LinkRating rating) {
        this.rating = rating;
        return this;
    }
    
    public TargetObject getTargetObject() {
        return this.targetObject;
    }
    
    public LinkNoProduct setTargetObject(final TargetObject targetObject) {
        this.targetObject = targetObject;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public LinkNoProduct setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public LinkNoProduct setUrl(final String url) {
        this.url = url;
        return this;
    }
    
    public VideoFull getVideo() {
        return this.video;
    }
    
    public LinkNoProduct setVideo(final VideoFull video) {
        this.video = video;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.targetObject, this.previewUrl, this.isExternal, this.rating, this.caption, this.description, this.photo, this.video, this.title, this.url, this.previewPage, this.button, this.application, this.id, this.isFavorite);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinkNoProduct linkNoProduct = (LinkNoProduct)o;
        return Objects.equals(this.isFavorite, linkNoProduct.isFavorite) && Objects.equals(this.previewPage, linkNoProduct.previewPage) && Objects.equals(this.targetObject, linkNoProduct.targetObject) && Objects.equals(this.rating, linkNoProduct.rating) && Objects.equals(this.caption, linkNoProduct.caption) && Objects.equals(this.description, linkNoProduct.description) && Objects.equals(this.isExternal, linkNoProduct.isExternal) && Objects.equals(this.photo, linkNoProduct.photo) && Objects.equals(this.video, linkNoProduct.video) && Objects.equals(this.title, linkNoProduct.title) && Objects.equals(this.url, linkNoProduct.url) && Objects.equals(this.button, linkNoProduct.button) && Objects.equals(this.application, linkNoProduct.application) && Objects.equals(this.previewUrl, linkNoProduct.previewUrl) && Objects.equals(this.id, linkNoProduct.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinkNoProduct{");
        sb.append("isFavorite=").append(this.isFavorite);
        sb.append(", previewPage='").append(this.previewPage).append("'");
        sb.append(", targetObject=").append(this.targetObject);
        sb.append(", rating=").append(this.rating);
        sb.append(", caption='").append(this.caption).append("'");
        sb.append(", description='").append(this.description).append("'");
        sb.append(", isExternal=").append(this.isExternal);
        sb.append(", photo=").append(this.photo);
        sb.append(", video=").append(this.video);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url='").append(this.url).append("'");
        sb.append(", button=").append(this.button);
        sb.append(", application=").append(this.application);
        sb.append(", previewUrl=").append(this.previewUrl);
        sb.append(", id='").append(this.id).append("'");
        sb.append('}');
        return sb.toString();
    }
}
