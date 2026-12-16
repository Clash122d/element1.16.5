// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LastActivity implements Validable
{
    @SerializedName("online")
    @Required
    private BoolInt online;
    @SerializedName("time")
    @Required
    private Integer time;
    
    public boolean isOnline() {
        return this.online == BoolInt.YES;
    }
    
    public BoolInt getOnline() {
        return this.online;
    }
    
    public Integer getTime() {
        return this.time;
    }
    
    public LastActivity setTime(final Integer time) {
        this.time = time;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.online, this.time);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LastActivity lastActivity = (LastActivity)o;
        return Objects.equals(this.online, lastActivity.online) && Objects.equals(this.time, lastActivity.time);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LastActivity{");
        sb.append("online=").append(this.online);
        sb.append(", time=").append(this.time);
        sb.append('}');
        return sb.toString();
    }
}
