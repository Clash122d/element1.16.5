// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenModalButtonFields implements UnblockScreenItem, Validable
{
    @SerializedName("id")
    private Number id;
    @SerializedName("label")
    private String label;
    @SerializedName("modal")
    private UnblockScreenModalButtonModalContent modal;
    @SerializedName("type")
    @Required
    private UnblockScreenModalButtonFieldsType type;
    
    public Number getId() {
        return this.id;
    }
    
    public UnblockScreenModalButtonFields setId(final Number id) {
        this.id = id;
        return this;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public UnblockScreenModalButtonFields setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public UnblockScreenModalButtonModalContent getModal() {
        return this.modal;
    }
    
    public UnblockScreenModalButtonFields setModal(final UnblockScreenModalButtonModalContent modal) {
        this.modal = modal;
        return this;
    }
    
    public UnblockScreenModalButtonFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenModalButtonFields setType(final UnblockScreenModalButtonFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.label, this.type, this.modal);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenModalButtonFields unblockScreenModalButtonFields = (UnblockScreenModalButtonFields)o;
        return Objects.equals(this.id, unblockScreenModalButtonFields.id) && Objects.equals(this.label, unblockScreenModalButtonFields.label) && Objects.equals(this.type, unblockScreenModalButtonFields.type) && Objects.equals(this.modal, unblockScreenModalButtonFields.modal);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenModalButtonFields{");
        sb.append("id=").append(this.id);
        sb.append(", label='").append(this.label).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", modal=").append(this.modal);
        sb.append('}');
        return sb.toString();
    }
}
