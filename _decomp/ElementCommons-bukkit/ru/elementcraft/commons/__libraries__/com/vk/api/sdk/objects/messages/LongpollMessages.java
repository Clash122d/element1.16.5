// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LongpollMessages implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("items")
    private List<Message> items;
    
    public Integer getCount() {
        return this.count;
    }
    
    public LongpollMessages setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<Message> getItems() {
        return this.items;
    }
    
    public LongpollMessages setItems(final List<Message> items) {
        this.items = items;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongpollMessages longpollMessages = (LongpollMessages)o;
        return Objects.equals(this.count, longpollMessages.count) && Objects.equals(this.items, longpollMessages.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LongpollMessages{");
        sb.append("count=").append(this.count);
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
