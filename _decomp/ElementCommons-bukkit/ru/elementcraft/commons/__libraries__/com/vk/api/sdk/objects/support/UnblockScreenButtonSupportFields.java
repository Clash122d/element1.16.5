// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenButtonSupportFields implements UnblockScreenItem, Validable
{
    @SerializedName("id")
    private Number id;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenButtonSupportFieldsType type;
    
    public Number getId() {
        return this.id;
    }
    
    public UnblockScreenButtonSupportFields setId(final Number id) {
        this.id = id;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenButtonSupportFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenButtonSupportFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenButtonSupportFields setType(final UnblockScreenButtonSupportFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.text, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenButtonSupportFields unblockScreenButtonSupportFields = (UnblockScreenButtonSupportFields)o;
        return Objects.equals(this.id, unblockScreenButtonSupportFields.id) && Objects.equals(this.text, unblockScreenButtonSupportFields.text) && Objects.equals(this.type, unblockScreenButtonSupportFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenButtonSupportFields{");
        sb.append("id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
