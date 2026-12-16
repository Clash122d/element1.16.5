// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LinksItem implements Validable
{
    @SerializedName("desc")
    private String desc;
    @SerializedName("edit_title")
    private BoolInt editTitle;
    @SerializedName("id")
    private Integer id;
    @SerializedName("image_processing")
    private BoolInt imageProcessing;
    @SerializedName("name")
    private String name;
    @SerializedName("photo_100")
    private URI photo100;
    @SerializedName("photo_50")
    private URI photo50;
    @SerializedName("url")
    private URI url;
    
    public String getDesc() {
        return this.desc;
    }
    
    public LinksItem setDesc(final String desc) {
        this.desc = desc;
        return this;
    }
    
    public boolean isEditTitle() {
        return this.editTitle == BoolInt.YES;
    }
    
    public BoolInt getEditTitle() {
        return this.editTitle;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public LinksItem setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public boolean isImageProcessing() {
        return this.imageProcessing == BoolInt.YES;
    }
    
    public BoolInt getImageProcessing() {
        return this.imageProcessing;
    }
    
    public String getName() {
        return this.name;
    }
    
    public LinksItem setName(final String name) {
        this.name = name;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public LinksItem setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public LinksItem setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public LinksItem setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo100, this.editTitle, this.name, this.photo50, this.id, this.imageProcessing, this.url, this.desc);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LinksItem linksItem = (LinksItem)o;
        return Objects.equals(this.editTitle, linksItem.editTitle) && Objects.equals(this.photo50, linksItem.photo50) && Objects.equals(this.imageProcessing, linksItem.imageProcessing) && Objects.equals(this.name, linksItem.name) && Objects.equals(this.id, linksItem.id) && Objects.equals(this.photo100, linksItem.photo100) && Objects.equals(this.url, linksItem.url) && Objects.equals(this.desc, linksItem.desc);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LinksItem{");
        sb.append("editTitle=").append(this.editTitle);
        sb.append(", photo50=").append(this.photo50);
        sb.append(", imageProcessing=").append(this.imageProcessing);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", url=").append(this.url);
        sb.append(", desc='").append(this.desc).append("'");
        sb.append('}');
        return sb.toString();
    }
}
