// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class DeleteResponse implements Validable
{
    @SerializedName("form_id")
    @Required
    private Integer formId;
    
    public Integer getFormId() {
        return this.formId;
    }
    
    public DeleteResponse setFormId(final Integer formId) {
        this.formId = formId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.formId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final DeleteResponse deleteResponse = (DeleteResponse)o;
        return Objects.equals(this.formId, deleteResponse.formId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("DeleteResponse{");
        sb.append("formId=").append(this.formId);
        sb.append('}');
        return sb.toString();
    }
}
