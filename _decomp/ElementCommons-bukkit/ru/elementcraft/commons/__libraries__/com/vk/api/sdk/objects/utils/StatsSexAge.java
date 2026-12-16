// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.utils;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StatsSexAge implements Validable
{
    @SerializedName("age_range")
    private String ageRange;
    @SerializedName("female")
    private Integer female;
    @SerializedName("male")
    private Integer male;
    
    public String getAgeRange() {
        return this.ageRange;
    }
    
    public StatsSexAge setAgeRange(final String ageRange) {
        this.ageRange = ageRange;
        return this;
    }
    
    public Integer getFemale() {
        return this.female;
    }
    
    public StatsSexAge setFemale(final Integer female) {
        this.female = female;
        return this;
    }
    
    public Integer getMale() {
        return this.male;
    }
    
    public StatsSexAge setMale(final Integer male) {
        this.male = male;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.ageRange, this.female, this.male);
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
        return Objects.equals(this.ageRange, statsSexAge.ageRange) && Objects.equals(this.female, statsSexAge.female) && Objects.equals(this.male, statsSexAge.male);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StatsSexAge{");
        sb.append("ageRange='").append(this.ageRange).append("'");
        sb.append(", female=").append(this.female);
        sb.append(", male=").append(this.male);
        sb.append('}');
        return sb.toString();
    }
}
