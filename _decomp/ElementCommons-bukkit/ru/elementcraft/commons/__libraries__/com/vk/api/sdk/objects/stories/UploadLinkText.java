// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum UploadLinkText implements EnumParam<String>
{
    @SerializedName("to_store")
    TO_STORE("to_store"), 
    @SerializedName("vote")
    VOTE("vote"), 
    @SerializedName("more")
    MORE("more"), 
    @SerializedName("book")
    BOOK("book"), 
    @SerializedName("order")
    ORDER("order"), 
    @SerializedName("enroll")
    ENROLL("enroll"), 
    @SerializedName("fill")
    FILL("fill"), 
    @SerializedName("signup")
    SIGNUP("signup"), 
    @SerializedName("buy")
    BUY("buy"), 
    @SerializedName("ticket")
    TICKET("ticket"), 
    @SerializedName("write")
    WRITE("write"), 
    @SerializedName("open")
    OPEN("open"), 
    @SerializedName("learn_more")
    LEARN_MORE("learn_more"), 
    @SerializedName("view")
    VIEW("view"), 
    @SerializedName("go_to")
    GO_TO("go_to"), 
    @SerializedName("contact")
    CONTACT("contact"), 
    @SerializedName("watch")
    WATCH("watch"), 
    @SerializedName("play")
    PLAY("play"), 
    @SerializedName("install")
    INSTALL("install"), 
    @SerializedName("read")
    READ("read"), 
    @SerializedName("calendar")
    CALENDAR("calendar");
    
    private final String value;
    
    private UploadLinkText(final String value) {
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
