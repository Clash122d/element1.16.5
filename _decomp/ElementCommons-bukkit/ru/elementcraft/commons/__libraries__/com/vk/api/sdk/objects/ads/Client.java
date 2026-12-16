// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Client implements Validable
{
    @SerializedName("all_limit")
    @Required
    private String allLimit;
    @SerializedName("day_limit")
    @Required
    private String dayLimit;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("ord_data")
    private OrdData ordData;
    
    public String getAllLimit() {
        return this.allLimit;
    }
    
    public Client setAllLimit(final String allLimit) {
        this.allLimit = allLimit;
        return this;
    }
    
    public String getDayLimit() {
        return this.dayLimit;
    }
    
    public Client setDayLimit(final String dayLimit) {
        this.dayLimit = dayLimit;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Client setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Client setName(final String name) {
        this.name = name;
        return this;
    }
    
    public OrdData getOrdData() {
        return this.ordData;
    }
    
    public Client setOrdData(final OrdData ordData) {
        this.ordData = ordData;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.dayLimit, this.allLimit, this.ordData, this.name, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Client client = (Client)o;
        return Objects.equals(this.allLimit, client.allLimit) && Objects.equals(this.dayLimit, client.dayLimit) && Objects.equals(this.name, client.name) && Objects.equals(this.id, client.id) && Objects.equals(this.ordData, client.ordData);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Client{");
        sb.append("allLimit='").append(this.allLimit).append("'");
        sb.append(", dayLimit='").append(this.dayLimit).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", ordData=").append(this.ordData);
        sb.append('}');
        return sb.toString();
    }
}
