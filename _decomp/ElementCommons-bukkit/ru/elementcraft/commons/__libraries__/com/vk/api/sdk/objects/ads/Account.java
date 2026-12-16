// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Account implements Validable
{
    @SerializedName("access_role")
    @Required
    private AccessRole accessRole;
    @SerializedName("account_id")
    @Required
    private Integer accountId;
    @SerializedName("account_name")
    @Required
    private String accountName;
    @SerializedName("account_status")
    @Required
    private BoolInt accountStatus;
    @SerializedName("account_type")
    @Required
    private AccountType accountType;
    @SerializedName("can_view_budget")
    @Required
    private Boolean canViewBudget;
    
    public AccessRole getAccessRole() {
        return this.accessRole;
    }
    
    public Account setAccessRole(final AccessRole accessRole) {
        this.accessRole = accessRole;
        return this;
    }
    
    public Integer getAccountId() {
        return this.accountId;
    }
    
    public Account setAccountId(final Integer accountId) {
        this.accountId = accountId;
        return this;
    }
    
    public String getAccountName() {
        return this.accountName;
    }
    
    public Account setAccountName(final String accountName) {
        this.accountName = accountName;
        return this;
    }
    
    public boolean isAccountStatus() {
        return this.accountStatus == BoolInt.YES;
    }
    
    public BoolInt getAccountStatus() {
        return this.accountStatus;
    }
    
    public AccountType getAccountType() {
        return this.accountType;
    }
    
    public Account setAccountType(final AccountType accountType) {
        this.accountType = accountType;
        return this;
    }
    
    public Boolean getCanViewBudget() {
        return this.canViewBudget;
    }
    
    public Account setCanViewBudget(final Boolean canViewBudget) {
        this.canViewBudget = canViewBudget;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.accountStatus, this.accountId, this.canViewBudget, this.accountName, this.accountType, this.accessRole);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Account account = (Account)o;
        return Objects.equals(this.accountType, account.accountType) && Objects.equals(this.accountId, account.accountId) && Objects.equals(this.accessRole, account.accessRole) && Objects.equals(this.accountName, account.accountName) && Objects.equals(this.accountStatus, account.accountStatus) && Objects.equals(this.canViewBudget, account.canViewBudget);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Account{");
        sb.append("accountType=").append(this.accountType);
        sb.append(", accountId=").append(this.accountId);
        sb.append(", accessRole=").append(this.accessRole);
        sb.append(", accountName='").append(this.accountName).append("'");
        sb.append(", accountStatus=").append(this.accountStatus);
        sb.append(", canViewBudget=").append(this.canViewBudget);
        sb.append('}');
        return sb.toString();
    }
}
