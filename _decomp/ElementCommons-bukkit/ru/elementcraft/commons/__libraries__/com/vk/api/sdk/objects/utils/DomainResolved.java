// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DomainResolved implements Validable
{
    @SerializedName("group_id")
    private Long groupId;
    @SerializedName("object_id")
    private Integer objectId;
    @SerializedName("type")
    private DomainResolvedType type;
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public DomainResolved setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Integer getObjectId() {
        return this.objectId;
    }
    
    public DomainResolved setObjectId(final Integer objectId) {
        this.objectId = objectId;
        return this;
    }
    
    public DomainResolvedType getType() {
        return this.type;
    }
    
    public DomainResolved setType(final DomainResolvedType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.groupId, this.type, this.objectId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DomainResolved domainResolved = (DomainResolved)o;
        return Objects.equals(this.groupId, domainResolved.groupId) && Objects.equals(this.type, domainResolved.type) && Objects.equals(this.objectId, domainResolved.objectId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DomainResolved{");
        sb.append("groupId=").append(this.groupId);
        sb.append(", type=").append(this.type);
        sb.append(", objectId=").append(this.objectId);
        sb.append('}');
        return sb.toString();
    }
}
