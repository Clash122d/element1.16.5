// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class OrdSubagent implements Validable
{
    @SerializedName("inn")
    private String inn;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("phone")
    @Required
    private String phone;
    @SerializedName("type")
    @Required
    private OrdClientType type;
    
    public String getInn() {
        return this.inn;
    }
    
    public OrdSubagent setInn(final String inn) {
        this.inn = inn;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public OrdSubagent setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public OrdSubagent setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public OrdClientType getType() {
        return this.type;
    }
    
    public OrdSubagent setType(final OrdClientType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.phone, this.inn, this.name, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final OrdSubagent ordSubagent = (OrdSubagent)o;
        return Objects.equals(this.phone, ordSubagent.phone) && Objects.equals(this.inn, ordSubagent.inn) && Objects.equals(this.name, ordSubagent.name) && Objects.equals(this.type, ordSubagent.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("OrdSubagent{");
        sb.append("phone='").append(this.phone).append("'");
        sb.append(", inn='").append(this.inn).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
