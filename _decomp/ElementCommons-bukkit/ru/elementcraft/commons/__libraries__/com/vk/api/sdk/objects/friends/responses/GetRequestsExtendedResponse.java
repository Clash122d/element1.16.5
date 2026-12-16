// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends.RequestsXtrMessage;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetRequestsExtendedResponse implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("count_unread")
    private Integer countUnread;
    @SerializedName("items")
    @Required
    private List<RequestsXtrMessage> items;
    @SerializedName("last_viewed")
    private Integer lastViewed;
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetRequestsExtendedResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getCountUnread() {
        return this.countUnread;
    }
    
    public GetRequestsExtendedResponse setCountUnread(final Integer countUnread) {
        this.countUnread = countUnread;
        return this;
    }
    
    public List<RequestsXtrMessage> getItems() {
        return this.items;
    }
    
    public GetRequestsExtendedResponse setItems(final List<RequestsXtrMessage> items) {
        this.items = items;
        return this;
    }
    
    public Integer getLastViewed() {
        return this.lastViewed;
    }
    
    public GetRequestsExtendedResponse setLastViewed(final Integer lastViewed) {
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
        final GetRequestsExtendedResponse getRequestsExtendedResponse = (GetRequestsExtendedResponse)o;
        return Objects.equals(this.lastViewed, getRequestsExtendedResponse.lastViewed) && Objects.equals(this.count, getRequestsExtendedResponse.count) && Objects.equals(this.countUnread, getRequestsExtendedResponse.countUnread) && Objects.equals(this.items, getRequestsExtendedResponse.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetRequestsExtendedResponse{");
        sb.append("lastViewed=").append(this.lastViewed);
        sb.append(", count=").append(this.count);
        sb.append(", countUnread=").append(this.countUnread);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
