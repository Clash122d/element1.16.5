// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenEventsListFieldsItem implements Validable
{
    @SerializedName("date")
    private String date;
    @SerializedName("reason")
    private String reason;
    
    public String getDate() {
        return this.date;
    }
    
    public UnblockScreenEventsListFieldsItem setDate(final String date) {
        this.date = date;
        return this;
    }
    
    public String getReason() {
        return this.reason;
    }
    
    public UnblockScreenEventsListFieldsItem setReason(final String reason) {
        this.reason = reason;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.reason);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenEventsListFieldsItem unblockScreenEventsListFieldsItem = (UnblockScreenEventsListFieldsItem)o;
        return Objects.equals(this.date, unblockScreenEventsListFieldsItem.date) && Objects.equals(this.reason, unblockScreenEventsListFieldsItem.reason);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenEventsListFieldsItem{");
        sb.append("date='").append(this.date).append("'");
        sb.append(", reason='").append(this.reason).append("'");
        sb.append('}');
        return sb.toString();
    }
}
