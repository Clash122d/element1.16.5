// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SetCounterItem implements Validable
{
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("result")
    @Required
    private BoolInt result;
    
    public Long getId() {
        return this.id;
    }
    
    public SetCounterItem setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public boolean isResult() {
        return this.result == BoolInt.YES;
    }
    
    public BoolInt getResult() {
        return this.result;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.result, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SetCounterItem setCounterItem = (SetCounterItem)o;
        return Objects.equals(this.result, setCounterItem.result) && Objects.equals(this.id, setCounterItem.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SetCounterItem{");
        sb.append("result=").append(this.result);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
