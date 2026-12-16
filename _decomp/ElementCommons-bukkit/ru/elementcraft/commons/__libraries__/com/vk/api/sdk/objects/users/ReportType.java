// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum ReportType implements EnumParam<String>
{
    @SerializedName("advertisement")
    ADVERTISEMENT("advertisement"), 
    @SerializedName("advertisment")
    ADVERTISMENT("advertisment"), 
    @SerializedName("fraud")
    FRAUD("fraud"), 
    @SerializedName("insult")
    INSULT("insult"), 
    @SerializedName("porn")
    PORN("porn"), 
    @SerializedName("spam")
    SPAM("spam");
    
    private final String value;
    
    private ReportType(final String value) {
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
