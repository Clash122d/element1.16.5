// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.RequestsXtrMutual;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetRequestsNeedMutualResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("count_unread")
    private Integer countUnread;
    @SerializedName("items")
    @Required
    private List<RequestsXtrMutual> items;
    @SerializedName("last_viewed")
    private Integer lastViewed;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetRequestsNeedMutualResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getCountUnread() {
        return this.countUnread;
    }
    
    public GetRequestsNeedMutualResponse setCountUnread(final Integer countUnread) {
        this.countUnread = countUnread;
        return this;
    }
    
    public List<RequestsXtrMutual> getItems() {
        return this.items;
    }
    
    public GetRequestsNeedMutualResponse setItems(final List<RequestsXtrMutual> items) {
        this.items = items;
        return this;
    }
    
    public Integer getLastViewed() {
        return this.lastViewed;
    }
    
    public GetRequestsNeedMutualResponse setLastViewed(final Integer lastViewed) {
        this.lastViewed = lastViewed;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastViewed, this.count, this.countUnread, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetRequestsNeedMutualResponse getRequestsNeedMutualResponse = (GetRequestsNeedMutualResponse)o;
        return Objects.equals(this.lastViewed, getRequestsNeedMutualResponse.lastViewed) && Objects.equals(this.count, getRequestsNeedMutualResponse.count) && Objects.equals(this.countUnread, getRequestsNeedMutualResponse.countUnread) && Objects.equals(this.items, getRequestsNeedMutualResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetRequestsNeedMutualResponse{");
        sb.append("lastViewed=").append(this.lastViewed);
        sb.append(", count=").append(this.count);
        sb.append(", countUnread=").append(this.countUnread);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
