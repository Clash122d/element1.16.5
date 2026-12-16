// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events.CallbackEvent;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class BoardPostDelete implements Validable, CallbackEvent
{
    @SerializedName("deleter_id")
    private Long deleterId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("topic_id")
    @Required
    private Integer topicId;
    @SerializedName("topic_owner_id")
    @Required
    private Long topicOwnerId;
    
    public Long getDeleterId() {
        return this.deleterId;
    }
    
    public BoardPostDelete setDeleterId(final Long deleterId) {
        this.deleterId = deleterId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public BoardPostDelete setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getTopicId() {
        return this.topicId;
    }
    
    public BoardPostDelete setTopicId(final Integer topicId) {
        this.topicId = topicId;
        return this;
    }
    
    public Long getTopicOwnerId() {
        return this.topicOwnerId;
    }
    
    public BoardPostDelete setTopicOwnerId(final Long topicOwnerId) {
        this.topicOwnerId = topicOwnerId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.topicId, this.topicOwnerId, this.id, this.deleterId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final BoardPostDelete boardPostDelete = (BoardPostDelete)o;
        return Objects.equals(this.topicOwnerId, boardPostDelete.topicOwnerId) && Objects.equals(this.deleterId, boardPostDelete.deleterId) && Objects.equals(this.id, boardPostDelete.id) && Objects.equals(this.topicId, boardPostDelete.topicId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("BoardPostDelete{");
        sb.append("topicOwnerId=").append(this.topicOwnerId);
        sb.append(", deleterId=").append(this.deleterId);
        sb.append(", id=").append(this.id);
        sb.append(", topicId=").append(this.topicId);
        sb.append('}');
        return sb.toString();
    }
}
