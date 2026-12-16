// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CompanyMember implements Validable
{
    @SerializedName("company_id")
    @Required
    private Integer companyId;
    @SerializedName("groups")
    private List<Integer> groups;
    @SerializedName("groups_count")
    @Required
    private Integer groupsCount;
    @SerializedName("products")
    private List<CompanyMemberProduct> products;
    @SerializedName("products_count")
    @Required
    private Integer productsCount;
    @SerializedName("reporter_url")
    @Required
    private String reporterUrl;
    @SerializedName("role")
    @Required
    private Integer role;
    @SerializedName("role_name")
    @Required
    private String roleName;
    @SerializedName("ts")
    @Required
    private Integer ts;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Integer getCompanyId() {
        return this.companyId;
    }
    
    public CompanyMember setCompanyId(final Integer companyId) {
        this.companyId = companyId;
        return this;
    }
    
    public List<Integer> getGroups() {
        return this.groups;
    }
    
    public CompanyMember setGroups(final List<Integer> groups) {
        this.groups = groups;
        return this;
    }
    
    public Integer getGroupsCount() {
        return this.groupsCount;
    }
    
    public CompanyMember setGroupsCount(final Integer groupsCount) {
        this.groupsCount = groupsCount;
        return this;
    }
    
    public List<CompanyMemberProduct> getProducts() {
        return this.products;
    }
    
    public CompanyMember setProducts(final List<CompanyMemberProduct> products) {
        this.products = products;
        return this;
    }
    
    public Integer getProductsCount() {
        return this.productsCount;
    }
    
    public CompanyMember setProductsCount(final Integer productsCount) {
        this.productsCount = productsCount;
        return this;
    }
    
    public String getReporterUrl() {
        return this.reporterUrl;
    }
    
    public CompanyMember setReporterUrl(final String reporterUrl) {
        this.reporterUrl = reporterUrl;
        return this;
    }
    
    public Integer getRole() {
        return this.role;
    }
    
    public CompanyMember setRole(final Integer role) {
        this.role = role;
        return this;
    }
    
    public String getRoleName() {
        return this.roleName;
    }
    
    public CompanyMember setRoleName(final String roleName) {
        this.roleName = roleName;
        return this;
    }
    
    public Integer getTs() {
        return this.ts;
    }
    
    public CompanyMember setTs(final Integer ts) {
        this.ts = ts;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public CompanyMember setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.companyId, this.groupsCount, this.role, this.roleName, this.groups, this.productsCount, this.userId, this.reporterUrl, this.products, this.ts);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompanyMember companyMember = (CompanyMember)o;
        return Objects.equals(this.roleName, companyMember.roleName) && Objects.equals(this.role, companyMember.role) && Objects.equals(this.companyId, companyMember.companyId) && Objects.equals(this.userId, companyMember.userId) && Objects.equals(this.groupsCount, companyMember.groupsCount) && Objects.equals(this.reporterUrl, companyMember.reporterUrl) && Objects.equals(this.groups, companyMember.groups) && Objects.equals(this.productsCount, companyMember.productsCount) && Objects.equals(this.products, companyMember.products) && Objects.equals(this.ts, companyMember.ts);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CompanyMember{");
        sb.append("roleName='").append(this.roleName).append("'");
        sb.append(", role=").append(this.role);
        sb.append(", companyId=").append(this.companyId);
        sb.append(", userId=").append(this.userId);
        sb.append(", groupsCount=").append(this.groupsCount);
        sb.append(", reporterUrl='").append(this.reporterUrl).append("'");
        sb.append(", groups=").append(this.groups);
        sb.append(", productsCount=").append(this.productsCount);
        sb.append(", products=").append(this.products);
        sb.append(", ts=").append(this.ts);
        sb.append('}');
        return sb.toString();
    }
}
