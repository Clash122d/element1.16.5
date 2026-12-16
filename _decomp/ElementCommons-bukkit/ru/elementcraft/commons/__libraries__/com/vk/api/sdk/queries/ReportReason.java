// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries;

public enum ReportReason implements EnumParam
{
    SPAM("0"), 
    CHILD_PORN("1"), 
    EXTREMISM("2"), 
    VIOLINCE("3"), 
    DRUGS("4"), 
    ADULT_MATERIALS("5"), 
    INSULT("6");
    
    private final String value;
    
    private ReportReason(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
}
