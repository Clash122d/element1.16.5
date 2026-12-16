// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

public enum OAuthGroupScope
{
    PHOTOS("photos"), 
    DOCS("docs"), 
    MESSAGES("messages"), 
    MANAGE("manage");
    
    private String value;
    
    private OAuthGroupScope(final String value) {
        this.value = value;
    }
    
    public String getValue() {
        return this.value;
    }
}
