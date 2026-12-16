// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenSlidersFields implements UnblockScreenItem, Validable
{
    @SerializedName("items")
    private List<UnblockScreenSlidersFieldsItem> items;
    @SerializedName("type")
    @Required
    private UnblockScreenSlidersFieldsType type;
    
    public List<UnblockScreenSlidersFieldsItem> getItems() {
        return this.items;
    }
    
    public UnblockScreenSlidersFields setItems(final List<UnblockScreenSlidersFieldsItem> items) {
        this.items = items;
        return this;
    }
    
    public UnblockScreenSlidersFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenSlidersFields setType(final UnblockScreenSlidersFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenSlidersFields unblockScreenSlidersFields = (UnblockScreenSlidersFields)o;
        return Objects.equals(this.type, unblockScreenSlidersFields.type) && Objects.equals(this.items, unblockScreenSlidersFields.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenSlidersFields{");
        sb.append("type='").append(this.type).append("'");
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
