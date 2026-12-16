// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class AddCompanyMembersResponse implements Validable
{
    @SerializedName("errors")
    @Required
    private List<String> errors;
    
    public List<String> getErrors() {
        return this.errors;
    }
    
    public AddCompanyMembersResponse setErrors(final List<String> errors) {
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
        final AddCompanyMembersResponse addCompanyMembersResponse = (AddCompanyMembersResponse)o;
        return Objects.equals(this.errors, addCompanyMembersResponse.errors);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("AddCompanyMembersResponse{");
        sb.append("errors='").append(this.errors).append("'");
        sb.append('}');
        return sb.toString();
    }
}
