// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.docs;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Doc implements Validable
{
    @SerializedName("access_key")
    private String accessKey;
    @SerializedName("date")
    @Required
    private Integer date;
    @SerializedName("ext")
    @Required
    private String ext;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_licensed")
    private BoolInt isLicensed;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("preview")
    private DocPreview preview;
    @SerializedName("size")
    @Required
    private Integer size;
    @SerializedName("tags")
    private List<String> tags;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("type")
    @Required
    private Integer type;
    @SerializedName("url")
    private URI url;
    
    public String getAccessKey() {
        return this.accessKey;
    }
    
    public Doc setAccessKey(final String accessKey) {
        this.accessKey = accessKey;
        return this;
    }
    
    public Integer getDate() {
        return this.date;
    }
    
    public Doc setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public String getExt() {
        return this.ext;
    }
    
    public Doc setExt(final String ext) {
        this.ext = ext;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Doc setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public boolean isLicensed() {
        return this.isLicensed == BoolInt.YES;
    }
    
    public BoolInt getIsLicensed() {
        return this.isLicensed;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Doc setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public DocPreview getPreview() {
        return this.preview;
    }
    
    public Doc setPreview(final DocPreview preview) {
        this.preview = preview;
        return this;
    }
    
    public Integer getSize() {
        return this.size;
    }
    
    public Doc setSize(final Integer size) {
        this.size = size;
        return this;
    }
    
    public List<String> getTags() {
        return this.tags;
    }
    
    public Doc setTags(final List<String> tags) {
        this.tags = tags;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Doc setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getType() {
        return this.type;
    }
    
    public Doc setType(final Integer type) {
        this.type = type;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Doc setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.ext, this.preview, this.size, this.accessKey, this.isLicensed, this.id, this.ownerId, this.title, this.type, this.url, this.tags);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Doc doc = (Doc)o;
        return Objects.equals(this.date, doc.date) && Objects.equals(this.ext, doc.ext) && Objects.equals(this.preview, doc.preview) && Objects.equals(this.size, doc.size) && Objects.equals(this.ownerId, doc.ownerId) && Objects.equals(this.accessKey, doc.accessKey) && Objects.equals(this.isLicensed, doc.isLicensed) && Objects.equals(this.id, doc.id) && Objects.equals(this.title, doc.title) && Objects.equals(this.type, doc.type) && Objects.equals(this.url, doc.url) && Objects.equals(this.tags, doc.tags);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Doc{");
        sb.append("date=").append(this.date);
        sb.append(", ext='").append(this.ext).append("'");
        sb.append(", preview=").append(this.preview);
        sb.append(", size=").append(this.size);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", accessKey='").append(this.accessKey).append("'");
        sb.append(", isLicensed=").append(this.isLicensed);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", url=").append(this.url);
        sb.append(", tags='").append(this.tags).append("'");
        sb.append('}');
        return sb.toString();
    }
}
