// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MarketItemBasicWithGroup extends MarketItemBasic implements Validable
{
    @SerializedName("group_link")
    private String groupLink;
    @SerializedName("group_name")
    private String groupName;
    @SerializedName("is_adult")
    private Boolean isAdult;
    @SerializedName("is_group_verified")
    private Boolean isGroupVerified;
    @SerializedName("is_owner")
    private Boolean isOwner;
    
    public String getGroupLink() {
        return this.groupLink;
    }
    
    public MarketItemBasicWithGroup setGroupLink(final String groupLink) {
        this.groupLink = groupLink;
        return this;
    }
    
    public String getGroupName() {
        return this.groupName;
    }
    
    public MarketItemBasicWithGroup setGroupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }
    
    public Boolean getIsAdult() {
        return this.isAdult;
    }
    
    public MarketItemBasicWithGroup setIsAdult(final Boolean isAdult) {
        this.isAdult = isAdult;
        return this;
    }
    
    public Boolean getIsGroupVerified() {
        return this.isGroupVerified;
    }
    
    public MarketItemBasicWithGroup setIsGroupVerified(final Boolean isGroupVerified) {
        this.isGroupVerified = isGroupVerified;
        return this;
    }
    
    public Boolean getIsOwner() {
        return this.isOwner;
    }
    
    public MarketItemBasicWithGroup setIsOwner(final Boolean isOwner) {
        this.isOwner = isOwner;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupName, this.isOwner, this.isGroupVerified, this.groupLink, this.isAdult);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MarketItemBasicWithGroup marketItemBasicWithGroup = (MarketItemBasicWithGroup)o;
        return Objects.equals(this.groupName, marketItemBasicWithGroup.groupName) && Objects.equals(this.isOwner, marketItemBasicWithGroup.isOwner) && Objects.equals(this.groupLink, marketItemBasicWithGroup.groupLink) && Objects.equals(this.isGroupVerified, marketItemBasicWithGroup.isGroupVerified) && Objects.equals(this.isAdult, marketItemBasicWithGroup.isAdult);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MarketItemBasicWithGroup{");
        sb.append("groupName='").append(this.groupName).append("'");
        sb.append(", isOwner=").append(this.isOwner);
        sb.append(", groupLink='").append(this.groupLink).append("'");
        sb.append(", isGroupVerified=").append(this.isGroupVerified);
        sb.append(", isAdult=").append(this.isAdult);
        sb.append('}');
        return sb.toString();
    }
}
