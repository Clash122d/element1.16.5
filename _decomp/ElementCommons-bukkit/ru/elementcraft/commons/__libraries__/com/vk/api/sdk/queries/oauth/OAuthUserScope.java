// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum OAuthUserScope implements EnumParam
{
    NOTIFY("notify"), 
    FRIENDS("friends"), 
    PHOTOS("photos"), 
    AUDIO("audio"), 
    VIDEO("video"), 
    DOCS("docs"), 
    NOTES("notes"), 
    PAGES("pages"), 
    STATUS("status"), 
    WALL("wall"), 
    GROUPS("groups"), 
    MESSAGES("messages"), 
    EMAIL("email"), 
    NOTIFICATIONS("notifications"), 
    STATS("stats"), 
    ADS("ads"), 
    OFFLINE("offline"), 
    MARKET("market");
    
    private String value;
    
    private OAuthUserScope(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
}
