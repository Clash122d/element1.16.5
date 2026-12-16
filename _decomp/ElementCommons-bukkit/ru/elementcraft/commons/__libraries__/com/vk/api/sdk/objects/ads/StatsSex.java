// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsSex extends DemographicStatsPeriodItemBase implements Validable
{
    @SerializedName("value")
    private StatsSexValue value;
    
    public StatsSexValue getValue() {
        return this.value;
    }
    
    public StatsSex setValue(final StatsSexValue value) {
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
        final StatsSex statsSex = (StatsSex)o;
        return Objects.equals(this.value, statsSex.value);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsSex{");
        sb.append("value=").append(this.value);
        sb.append('}');
        return sb.toString();
    }
}
