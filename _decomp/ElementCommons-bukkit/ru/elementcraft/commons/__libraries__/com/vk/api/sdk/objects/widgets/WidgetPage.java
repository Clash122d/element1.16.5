// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.widgets;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.ObjectCount;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WidgetPage implements Validable
{
    @SerializedName("comments")
    private ObjectCount comments;
    @SerializedName("date")
    private Integer date;
    @SerializedName("description")
    private String description;
    @SerializedName("id")
    private Integer id;
    @SerializedName("likes")
    private ObjectCount likes;
    @SerializedName("page_id")
    private String pageId;
    @SerializedName("photo")
    private URI photo;
    @SerializedName("title")
    private String title;
    @SerializedName("url")
    private URI url;
    
    public ObjectCount getComments() {
        return this.comments;
    }
    
    public WidgetPage setComments(final ObjectCount comments) {
        this.comments = comments;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public WidgetPage setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public WidgetPage setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public WidgetPage setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public ObjectCount getLikes() {
        return this.likes;
    }
    
    public WidgetPage setLikes(final ObjectCount likes) {
        this.likes = likes;
        return this;
    }
    
    public String getPageId() {
        return this.pageId;
    }
    
    public WidgetPage setPageId(final String pageId) {
        this.pageId = pageId;
        return this;
    }
    
    public URI getPhoto() {
        return this.photo;
    }
    
    public WidgetPage setPhoto(final URI photo) {
        this.photo = photo;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public WidgetPage setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public WidgetPage setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.comments, this.description, this.photo, this.id, this.pageId, this.title, this.url, this.likes);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WidgetPage widgetPage = (WidgetPage)o;
        return Objects.equals(this.date, widgetPage.date) && Objects.equals(this.pageId, widgetPage.pageId) && Objects.equals(this.comments, widgetPage.comments) && Objects.equals(this.description, widgetPage.description) && Objects.equals(this.photo, widgetPage.photo) && Objects.equals(this.id, widgetPage.id) && Objects.equals(this.title, widgetPage.title) && Objects.equals(this.url, widgetPage.url) && Objects.equals(this.likes, widgetPage.likes);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WidgetPage{");
        sb.append("date=").append(this.date);
        sb.append(", pageId='").append(this.pageId).append("'");
        sb.append(", comments=").append(this.comments);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", photo=").append(this.photo);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", likes=").append(this.likes);
        sb.append('}');
        return sb.toString();
    }
}
