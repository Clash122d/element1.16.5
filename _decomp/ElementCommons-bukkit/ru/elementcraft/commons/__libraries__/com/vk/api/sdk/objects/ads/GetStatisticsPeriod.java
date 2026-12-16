// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetStatisticsPeriod implements EnumParam<String>
{
    @SerializedName("day")
    DAY("day"), 
    @SerializedName("month")
    MONTH("month"), 
    @SerializedName("overall")
    OVERALL("overall"), 
    @SerializedName("week")
    WEEK("week"), 
    @SerializedName("year")
    YEAR("year");
    
    private final String value;
    
    private GetStatisticsPeriod(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return this.value.toLowerCase();
    }
}
