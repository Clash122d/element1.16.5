// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker.CompanyMember;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetCompanyMembersResponse implements Validable
{
    @SerializedName("company_members")
    @Required
    private List<CompanyMember> companyMembers;
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("profiles")
    private List<UserFull> profiles;
    
    public List<CompanyMember> getCompanyMembers() {
        return this.companyMembers;
    }
    
    public GetCompanyMembersResponse setCompanyMembers(final List<CompanyMember> companyMembers) {
        this.companyMembers = companyMembers;
        return this;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public GetCompanyMembersResponse setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public List<UserFull> getProfiles() {
        return this.profiles;
    }
    
    public GetCompanyMembersResponse setProfiles(final List<UserFull> profiles) {
        this.profiles = profiles;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.count, this.profiles, this.companyMembers);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetCompanyMembersResponse getCompanyMembersResponse = (GetCompanyMembersResponse)o;
        return Objects.equals(this.companyMembers, getCompanyMembersResponse.companyMembers) && Objects.equals(this.count, getCompanyMembersResponse.count) && Objects.equals(this.profiles, getCompanyMembersResponse.profiles);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetCompanyMembersResponse{");
        sb.append("companyMembers=").append(this.companyMembers);
        sb.append(", count=").append(this.count);
        sb.append(", profiles=").append(this.profiles);
        sb.append('}');
        return sb.toString();
    }
}
