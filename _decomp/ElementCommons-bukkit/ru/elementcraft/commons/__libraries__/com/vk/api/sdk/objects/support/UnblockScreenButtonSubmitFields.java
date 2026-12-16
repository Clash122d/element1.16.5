// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenButtonSubmitFields implements UnblockScreenItem, Validable
{
    @SerializedName("disabled")
    private Boolean disabled;
    @SerializedName("id")
    private Number id;
    @SerializedName("target_screen")
    private String targetScreen;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenButtonSubmitFieldsType type;
    
    public Boolean getDisabled() {
        return this.disabled;
    }
    
    public UnblockScreenButtonSubmitFields setDisabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }
    
    public Number getId() {
        return this.id;
    }
    
    public UnblockScreenButtonSubmitFields setId(final Number id) {
        this.id = id;
        return this;
    }
    
    public String getTargetScreen() {
        return this.targetScreen;
    }
    
    public UnblockScreenButtonSubmitFields setTargetScreen(final String targetScreen) {
        this.targetScreen = targetScreen;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenButtonSubmitFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenButtonSubmitFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenButtonSubmitFields setType(final UnblockScreenButtonSubmitFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.disabled, this.targetScreen, this.id, this.text, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenButtonSubmitFields unblockScreenButtonSubmitFields = (UnblockScreenButtonSubmitFields)o;
        return Objects.equals(this.disabled, unblockScreenButtonSubmitFields.disabled) && Objects.equals(this.targetScreen, unblockScreenButtonSubmitFields.targetScreen) && Objects.equals(this.id, unblockScreenButtonSubmitFields.id) && Objects.equals(this.text, unblockScreenButtonSubmitFields.text) && Objects.equals(this.type, unblockScreenButtonSubmitFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenButtonSubmitFields{");
        sb.append("disabled=").append(this.disabled);
        sb.append(", targetScreen='").append(this.targetScreen).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
