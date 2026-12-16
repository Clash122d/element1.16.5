// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.gifts;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Layout implements Validable
{
    @SerializedName("build_id")
    private String buildId;
    @SerializedName("id")
    private Integer id;
    @SerializedName("is_stickers_style")
    private Boolean isStickersStyle;
    @SerializedName("keywords")
    private String keywords;
    @SerializedName("stickers_product_id")
    private Integer stickersProductId;
    @SerializedName("thumb_256")
    private URI thumb256;
    @SerializedName("thumb_48")
    private URI thumb48;
    @SerializedName("thumb_512")
    private URI thumb512;
    @SerializedName("thumb_96")
    private URI thumb96;
    
    public String getBuildId() {
        return this.buildId;
    }
    
    public Layout setBuildId(final String buildId) {
        this.buildId = buildId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Layout setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsStickersStyle() {
        return this.isStickersStyle;
    }
    
    public Layout setIsStickersStyle(final Boolean isStickersStyle) {
        this.isStickersStyle = isStickersStyle;
        return this;
    }
    
    public String getKeywords() {
        return this.keywords;
    }
    
    public Layout setKeywords(final String keywords) {
        this.keywords = keywords;
        return this;
    }
    
    public Integer getStickersProductId() {
        return this.stickersProductId;
    }
    
    public Layout setStickersProductId(final Integer stickersProductId) {
        this.stickersProductId = stickersProductId;
        return this;
    }
    
    public URI getThumb256() {
        return this.thumb256;
    }
    
    public Layout setThumb256(final URI thumb256) {
        this.thumb256 = thumb256;
        return this;
    }
    
    public URI getThumb48() {
        return this.thumb48;
    }
    
    public Layout setThumb48(final URI thumb48) {
        this.thumb48 = thumb48;
        return this;
    }
    
    public URI getThumb512() {
        return this.thumb512;
    }
    
    public Layout setThumb512(final URI thumb512) {
        this.thumb512 = thumb512;
        return this;
    }
    
    public URI getThumb96() {
        return this.thumb96;
    }
    
    public Layout setThumb96(final URI thumb96) {
        this.thumb96 = thumb96;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.keywords, this.thumb48, this.thumb512, this.thumb256, this.isStickersStyle, this.buildId, this.id, this.thumb96, this.stickersProductId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Layout layout = (Layout)o;
        return Objects.equals(this.thumb96, layout.thumb96) && Objects.equals(this.isStickersStyle, layout.isStickersStyle) && Objects.equals(this.keywords, layout.keywords) && Objects.equals(this.stickersProductId, layout.stickersProductId) && Objects.equals(this.buildId, layout.buildId) && Objects.equals(this.thumb48, layout.thumb48) && Objects.equals(this.id, layout.id) && Objects.equals(this.thumb512, layout.thumb512) && Objects.equals(this.thumb256, layout.thumb256);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Layout{");
        sb.append("thumb96=").append(this.thumb96);
        sb.append(", isStickersStyle=").append(this.isStickersStyle);
        sb.append(", keywords='").append(this.keywords).append("'");
        sb.append(", stickersProductId=").append(this.stickersProductId);
        sb.append(", buildId='").append(this.buildId).append("'");
        sb.append(", thumb48=").append(this.thumb48);
        sb.append(", id=").append(this.id);
        sb.append(", thumb512=").append(this.thumb512);
        sb.append(", thumb256=").append(this.thumb256);
        sb.append('}');
        return sb.toString();
    }
}
