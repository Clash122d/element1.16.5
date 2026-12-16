// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum AddSnippetButton implements EnumParam<String>
{
    @SerializedName("buy")
    BUY("buy"), 
    @SerializedName("buy_ticket")
    BUY_TICKET("buy_ticket"), 
    @SerializedName("contact")
    CONTACT("contact"), 
    @SerializedName("create")
    CREATE("create"), 
    @SerializedName("enroll")
    ENROLL("enroll"), 
    @SerializedName("fill")
    FILL("fill"), 
    @SerializedName("go")
    GO("go"), 
    @SerializedName("help")
    HELP("help"), 
    @SerializedName("open")
    OPEN("open"), 
    @SerializedName("play")
    PLAY("play");
    
    private final String value;
    
    private AddSnippetButton(final String value) {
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
