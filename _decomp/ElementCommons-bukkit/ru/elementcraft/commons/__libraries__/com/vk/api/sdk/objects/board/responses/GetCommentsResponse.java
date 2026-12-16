// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls.Poll;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.TopicComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCommentsResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("items")
    @Required
    private List<TopicComment> items;
    @SerializedName("poll")
    private Poll poll;
    @SerializedName("real_offset")
    private Integer realOffset;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCommentsResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<TopicComment> getItems() {
        return this.items;
    }
    
    public GetCommentsResponse setItems(final List<TopicComment> items) {
        this.items = items;
        return this;
    }
    
    public Poll getPoll() {
        return this.poll;
    }
    
    public GetCommentsResponse setPoll(final Poll poll) {
        this.poll = poll;
        return this;
    }
    
    public Integer getRealOffset() {
        return this.realOffset;
    }
    
    public GetCommentsResponse setRealOffset(final Integer realOffset) {
        this.realOffset = realOffset;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.realOffset, this.count, this.poll, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCommentsResponse getCommentsResponse = (GetCommentsResponse)o;
        return Objects.equals(this.realOffset, getCommentsResponse.realOffset) && Objects.equals(this.count, getCommentsResponse.count) && Objects.equals(this.poll, getCommentsResponse.poll) && Objects.equals(this.items, getCommentsResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCommentsResponse{");
        sb.append("realOffset=").append(this.realOffset);
        sb.append(", count=").append(this.count);
        sb.append(", poll=").append(this.poll);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
