// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.AddCompanyGroupsMembersError;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddCompanyGroupsMembersResponse implements Validable
{
    @SerializedName("errors")
    @Required
    private List<AddCompanyGroupsMembersError> errors;
    
    public List<AddCompanyGroupsMembersError> getErrors() {
        return this.errors;
    }
    
    public AddCompanyGroupsMembersResponse setErrors(final List<AddCompanyGroupsMembersError> errors) {
        this.errors = errors;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.errors);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AddCompanyGroupsMembersResponse addCompanyGroupsMembersResponse = (AddCompanyGroupsMembersResponse)o;
        return Objects.equals(this.errors, addCompanyGroupsMembersResponse.errors);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddCompanyGroupsMembersResponse{");
        sb.append("errors=").append(this.errors);
        sb.append('}');
        return sb.toString();
    }
}
