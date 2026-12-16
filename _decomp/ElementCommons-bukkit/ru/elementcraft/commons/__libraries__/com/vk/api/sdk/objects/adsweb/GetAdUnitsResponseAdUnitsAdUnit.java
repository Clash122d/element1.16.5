// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.adsweb;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetAdUnitsResponseAdUnitsAdUnit implements Validable
{
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("site_id")
    @Required
    private Integer siteId;
    
    public Integer getId() {
        return this.id;
    }
    
    public GetAdUnitsResponseAdUnitsAdUnit setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public GetAdUnitsResponseAdUnitsAdUnit setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getSiteId() {
        return this.siteId;
    }
    
    public GetAdUnitsResponseAdUnitsAdUnit setSiteId(final Integer siteId) {
        this.siteId = siteId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.siteId, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetAdUnitsResponseAdUnitsAdUnit getAdUnitsResponseAdUnitsAdUnit = (GetAdUnitsResponseAdUnitsAdUnit)o;
        return Objects.equals(this.name, getAdUnitsResponseAdUnitsAdUnit.name) && Objects.equals(this.siteId, getAdUnitsResponseAdUnitsAdUnit.siteId) && Objects.equals(this.id, getAdUnitsResponseAdUnitsAdUnit.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetAdUnitsResponseAdUnitsAdUnit{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", siteId=").append(this.siteId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
