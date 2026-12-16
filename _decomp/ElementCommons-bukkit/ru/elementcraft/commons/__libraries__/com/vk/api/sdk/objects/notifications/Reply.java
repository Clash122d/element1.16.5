// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.notifications;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Reply implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("id")
    private Integer id;
    @SerializedName("text")
    private Integer text;
    
    public Integer getDate() {
        return this.date;
    }
    
    public Reply setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Reply setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Integer getText() {
        return this.text;
    }
    
    public Reply setText(final Integer text) {
        this.text = text;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.id, this.text);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Reply reply = (Reply)o;
        return Objects.equals(this.date, reply.date) && Objects.equals(this.id, reply.id) && Objects.equals(this.text, reply.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Reply{");
        sb.append("date=").append(this.date);
        sb.append(", id=").append(this.id);
        sb.append(", text=").append(this.text);
        sb.append('}');
        return sb.toString();
    }
}
