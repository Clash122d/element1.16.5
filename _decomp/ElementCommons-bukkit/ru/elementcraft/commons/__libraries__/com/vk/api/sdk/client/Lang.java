// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

public enum Lang
{
    RU("ru"), 
    UA("ua"), 
    BE("be"), 
    EN("en"), 
    ES("es"), 
    FI("fi"), 
    DE("de"), 
    IT("it");
    
    private final String value;
    
    private Lang(final String value) {
        this.value = value;
    }
    
    public String getValue() {
        return this.value;
    }
}
