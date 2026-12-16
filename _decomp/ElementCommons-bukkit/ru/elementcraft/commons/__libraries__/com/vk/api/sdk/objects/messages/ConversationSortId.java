// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ConversationSortId implements Validable
{
    @SerializedName("major_id")
    @Required
    private Integer majorId;
    @SerializedName("minor_id")
    @Required
    private Integer minorId;
    
    public Integer getMajorId() {
        return this.majorId;
    }
    
    public ConversationSortId setMajorId(final Integer majorId) {
        this.majorId = majorId;
        return this;
    }
    
    public Integer getMinorId() {
        return this.minorId;
    }
    
    public ConversationSortId setMinorId(final Integer minorId) {
        this.minorId = minorId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.majorId, this.minorId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ConversationSortId conversationSortId = (ConversationSortId)o;
        return Objects.equals(this.minorId, conversationSortId.minorId) && Objects.equals(this.majorId, conversationSortId.majorId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ConversationSortId{");
        sb.append("minorId=").append(this.minorId);
        sb.append(", majorId=").append(this.majorId);
        sb.append('}');
        return sb.toString();
    }
}
