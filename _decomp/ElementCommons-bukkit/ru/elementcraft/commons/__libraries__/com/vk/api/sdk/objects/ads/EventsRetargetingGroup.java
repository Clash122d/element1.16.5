// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class EventsRetargetingGroup implements Validable
{
    @SerializedName("id")
    private Integer id;
    @SerializedName("value")
    private List<Integer> value;
    
    public Integer getId() {
        return this.id;
    }
    
    public EventsRetargetingGroup setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public List<Integer> getValue() {
        return this.value;
    }
    
    public EventsRetargetingGroup setValue(final List<Integer> value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EventsRetargetingGroup eventsRetargetingGroup = (EventsRetargetingGroup)o;
        return Objects.equals(this.id, eventsRetargetingGroup.id) && Objects.equals(this.value, eventsRetargetingGroup.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("EventsRetargetingGroup{");
        sb.append("id=").append(this.id);
        sb.append(", value=").append(this.value);
        sb.append('}');
        return sb.toString();
    }
}
