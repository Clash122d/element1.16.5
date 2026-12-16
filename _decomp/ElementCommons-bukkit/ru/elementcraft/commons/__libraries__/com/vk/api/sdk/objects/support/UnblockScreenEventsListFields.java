// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenEventsListFields implements UnblockScreenItem, Validable
{
    @SerializedName("header")
    private String header;
    @SerializedName("items")
    private List<UnblockScreenEventsListFieldsItem> items;
    @SerializedName("type")
    @Required
    private UnblockScreenEventsListFieldsType type;
    
    public String getHeader() {
        return this.header;
    }
    
    public UnblockScreenEventsListFields setHeader(final String header) {
        this.header = header;
        return this;
    }
    
    public List<UnblockScreenEventsListFieldsItem> getItems() {
        return this.items;
    }
    
    public UnblockScreenEventsListFields setItems(final List<UnblockScreenEventsListFieldsItem> items) {
        this.items = items;
        return this;
    }
    
    public UnblockScreenEventsListFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenEventsListFields setType(final UnblockScreenEventsListFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.header, this.type, this.items);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenEventsListFields unblockScreenEventsListFields = (UnblockScreenEventsListFields)o;
        return Objects.equals(this.header, unblockScreenEventsListFields.header) && Objects.equals(this.type, unblockScreenEventsListFields.type) && Objects.equals(this.items, unblockScreenEventsListFields.items);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenEventsListFields{");
        sb.append("header='").append(this.header).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", items=").append(this.items);
        sb.append('}');
        return sb.toString();
    }
}
