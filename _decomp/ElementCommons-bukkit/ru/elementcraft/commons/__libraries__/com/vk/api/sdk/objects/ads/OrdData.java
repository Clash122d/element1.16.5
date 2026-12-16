// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OrdData implements Validable
{
    @SerializedName("client_name")
    @Required
    private String clientName;
    @SerializedName("client_type")
    @Required
    private OrdClientType clientType;
    @SerializedName("contract_date")
    @Required
    private String contractDate;
    @SerializedName("contract_number")
    @Required
    private String contractNumber;
    @SerializedName("contract_object")
    @Required
    private String contractObject;
    @SerializedName("contract_type")
    @Required
    private String contractType;
    @SerializedName("inn")
    private String inn;
    @SerializedName("phone")
    @Required
    private String phone;
    @SerializedName("subagent")
    private OrdSubagent subagent;
    @SerializedName("with_vat")
    @Required
    private Boolean withVat;
    
    public String getClientName() {
        return this.clientName;
    }
    
    public OrdData setClientName(final String clientName) {
        this.clientName = clientName;
        return this;
    }
    
    public OrdClientType getClientType() {
        return this.clientType;
    }
    
    public OrdData setClientType(final OrdClientType clientType) {
        this.clientType = clientType;
        return this;
    }
    
    public String getContractDate() {
        return this.contractDate;
    }
    
    public OrdData setContractDate(final String contractDate) {
        this.contractDate = contractDate;
        return this;
    }
    
    public String getContractNumber() {
        return this.contractNumber;
    }
    
    public OrdData setContractNumber(final String contractNumber) {
        this.contractNumber = contractNumber;
        return this;
    }
    
    public String getContractObject() {
        return this.contractObject;
    }
    
    public OrdData setContractObject(final String contractObject) {
        this.contractObject = contractObject;
        return this;
    }
    
    public String getContractType() {
        return this.contractType;
    }
    
    public OrdData setContractType(final String contractType) {
        this.contractType = contractType;
        return this;
    }
    
    public String getInn() {
        return this.inn;
    }
    
    public OrdData setInn(final String inn) {
        this.inn = inn;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public OrdData setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public OrdSubagent getSubagent() {
        return this.subagent;
    }
    
    public OrdData setSubagent(final OrdSubagent subagent) {
        this.subagent = subagent;
        return this;
    }
    
    public Boolean getWithVat() {
        return this.withVat;
    }
    
    public OrdData setWithVat(final Boolean withVat) {
        this.withVat = withVat;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.contractDate, this.clientType, this.phone, this.clientName, this.contractType, this.withVat, this.subagent, this.inn, this.contractNumber, this.contractObject);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OrdData ordData = (OrdData)o;
        return Objects.equals(this.contractType, ordData.contractType) && Objects.equals(this.withVat, ordData.withVat) && Objects.equals(this.contractDate, ordData.contractDate) && Objects.equals(this.contractNumber, ordData.contractNumber) && Objects.equals(this.phone, ordData.phone) && Objects.equals(this.contractObject, ordData.contractObject) && Objects.equals(this.subagent, ordData.subagent) && Objects.equals(this.inn, ordData.inn) && Objects.equals(this.clientType, ordData.clientType) && Objects.equals(this.clientName, ordData.clientName);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OrdData{");
        sb.append("contractType='").append(this.contractType).append("'");
        sb.append(", withVat=").append(this.withVat);
        sb.append(", contractDate='").append(this.contractDate).append("'");
        sb.append(", contractNumber='").append(this.contractNumber).append("'");
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", contractObject='").append(this.contractObject).append("'");
        sb.append(", subagent=").append(this.subagent);
        sb.append(", inn='").append(this.inn).append("'");
        sb.append(", clientType=").append(this.clientType);
        sb.append(", clientName='").append(this.clientName).append("'");
        sb.append('}');
        return sb.toString();
    }
}
