// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.LinkProductCategory;

public class MarketCategoryNested implements LinkProductCategory, Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("inner_type")
    @Required
    private MarketCategoryNestedInnerType innerType;
    @SerializedName("is_v2")
    private Boolean isV2;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("parent")
    private MarketCategoryNested parent;
    
    public Integer getId() {
        return this.id;
    }
    
    public MarketCategoryNested setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public MarketCategoryNestedInnerType getInnerType() {
        return this.innerType;
    }
    
    public MarketCategoryNested setInnerType(final MarketCategoryNestedInnerType innerType) {
        this.innerType = innerType;
        return this;
    }
    
    public Boolean getIsV2() {
        return this.isV2;
    }
    
    public MarketCategoryNested setIsV2(final Boolean isV2) {
        this.isV2 = isV2;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public MarketCategoryNested setName(final String name) {
        this.name = name;
        return this;
    }
    
    public MarketCategoryNested getParent() {
        return this.parent;
    }
    
    public MarketCategoryNested setParent(final MarketCategoryNested parent) {
        this.parent = parent;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.isV2, this.innerType, this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketCategoryNested marketCategoryNested = (MarketCategoryNested)o;
        return Objects.equals(this.parent, marketCategoryNested.parent) && Objects.equals(this.innerType, marketCategoryNested.innerType) && Objects.equals(this.name, marketCategoryNested.name) && Objects.equals(this.id, marketCategoryNested.id) && Objects.equals(this.isV2, marketCategoryNested.isV2);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketCategoryNested{");
        sb.append("parent=").append(this.parent);
        sb.append(", innerType='").append(this.innerType).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", isV2=").append(this.isV2);
        sb.append('}');
        return sb.toString();
    }
}
