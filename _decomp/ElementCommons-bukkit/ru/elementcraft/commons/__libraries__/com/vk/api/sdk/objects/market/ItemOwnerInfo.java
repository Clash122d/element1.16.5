// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Image;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemOwnerInfo implements Validable
{
    @SerializedName("avatar")
    private List<Image> avatar;
    @SerializedName("category")
    private String category;
    @SerializedName("category_url")
    private String categoryUrl;
    @SerializedName("is_corporated_market")
    private Boolean isCorporatedMarket;
    @SerializedName("market_type")
    private OwnerType marketType;
    @SerializedName("name")
    private String name;
    
    public List<Image> getAvatar() {
        return this.avatar;
    }
    
    public ItemOwnerInfo setAvatar(final List<Image> avatar) {
        this.avatar = avatar;
        return this;
    }
    
    public String getCategory() {
        return this.category;
    }
    
    public ItemOwnerInfo setCategory(final String category) {
        this.category = category;
        return this;
    }
    
    public String getCategoryUrl() {
        return this.categoryUrl;
    }
    
    public ItemOwnerInfo setCategoryUrl(final String categoryUrl) {
        this.categoryUrl = categoryUrl;
        return this;
    }
    
    public Boolean getIsCorporatedMarket() {
        return this.isCorporatedMarket;
    }
    
    public ItemOwnerInfo setIsCorporatedMarket(final Boolean isCorporatedMarket) {
        this.isCorporatedMarket = isCorporatedMarket;
        return this;
    }
    
    public OwnerType getMarketType() {
        return this.marketType;
    }
    
    public ItemOwnerInfo setMarketType(final OwnerType marketType) {
        this.marketType = marketType;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ItemOwnerInfo setName(final String name) {
        this.name = name;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isCorporatedMarket, this.name, this.categoryUrl, this.avatar, this.category, this.marketType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemOwnerInfo itemOwnerInfo = (ItemOwnerInfo)o;
        return Objects.equals(this.isCorporatedMarket, itemOwnerInfo.isCorporatedMarket) && Objects.equals(this.categoryUrl, itemOwnerInfo.categoryUrl) && Objects.equals(this.name, itemOwnerInfo.name) && Objects.equals(this.avatar, itemOwnerInfo.avatar) && Objects.equals(this.category, itemOwnerInfo.category) && Objects.equals(this.marketType, itemOwnerInfo.marketType);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemOwnerInfo{");
        sb.append("isCorporatedMarket=").append(this.isCorporatedMarket);
        sb.append(", categoryUrl='").append(this.categoryUrl).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", avatar=").append(this.avatar);
        sb.append(", category='").append(this.category).append("'");
        sb.append(", marketType=").append(this.marketType);
        sb.append('}');
        return sb.toString();
    }
}
