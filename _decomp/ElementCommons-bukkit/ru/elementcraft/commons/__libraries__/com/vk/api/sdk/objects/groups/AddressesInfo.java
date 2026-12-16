// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddressesInfo implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("is_enabled")
    @Required
    private Boolean isEnabled;
    @SerializedName("main_address")
    private Address mainAddress;
    @SerializedName("main_address_id")
    private Integer mainAddressId;
    
    public Integer getCount() {
        return this.count;
    }
    
    public AddressesInfo setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }
    
    public AddressesInfo setIsEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }
    
    public Address getMainAddress() {
        return this.mainAddress;
    }
    
    public AddressesInfo setMainAddress(final Address mainAddress) {
        this.mainAddress = mainAddress;
        return this;
    }
    
    public Integer getMainAddressId() {
        return this.mainAddressId;
    }
    
    public AddressesInfo setMainAddressId(final Integer mainAddressId) {
        this.mainAddressId = mainAddressId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mainAddressId, this.isEnabled, this.count, this.mainAddress);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddressesInfo addressesInfo = (AddressesInfo)o;
        return Objects.equals(this.isEnabled, addressesInfo.isEnabled) && Objects.equals(this.mainAddress, addressesInfo.mainAddress) && Objects.equals(this.count, addressesInfo.count) && Objects.equals(this.mainAddressId, addressesInfo.mainAddressId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddressesInfo{");
        sb.append("isEnabled=").append(this.isEnabled);
        sb.append(", mainAddress=").append(this.mainAddress);
        sb.append(", count=").append(this.count);
        sb.append(", mainAddressId=").append(this.mainAddressId);
        sb.append('}');
        return sb.toString();
    }
}
