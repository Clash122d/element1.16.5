// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsSexAge extends DemographicStatsPeriodItemBase implements Validable
{
    @SerializedName("value")
    private String value;
    
    public String getValue() {
        return this.value;
    }
    
    public StatsSexAge setValue(final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StatsSexAge statsSexAge = (StatsSexAge)o;
        return Objects.equals(this.value, statsSexAge.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsSexAge{");
        sb.append("value='").append(this.value).append("'");
        sb.append('}');
        return sb.toString();
    }
}
