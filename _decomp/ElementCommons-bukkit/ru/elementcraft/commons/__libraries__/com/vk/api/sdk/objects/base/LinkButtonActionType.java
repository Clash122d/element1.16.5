// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum LinkButtonActionType implements EnumParam<String>
{
    @SerializedName("open_url")
    OPEN_URL("open_url"), 
    @SerializedName("market_clear_recent_queries")
    MARKET_CLEAR_RECENT_QUERIES("market_clear_recent_queries"), 
    @SerializedName("close_web_app")
    CLOSE_WEB_APP("close_web_app"), 
    @SerializedName("open_search_tab")
    OPEN_SEARCH_TAB("open_search_tab"), 
    @SerializedName("import_contacts")
    IMPORT_CONTACTS("import_contacts"), 
    @SerializedName("add_friends")
    ADD_FRIENDS("add_friends"), 
    @SerializedName("onboarding")
    ONBOARDING("onboarding"), 
    @SerializedName("show_filters")
    SHOW_FILTERS("show_filters");
    
    private final String value;
    
    private LinkButtonActionType(final String value) {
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
