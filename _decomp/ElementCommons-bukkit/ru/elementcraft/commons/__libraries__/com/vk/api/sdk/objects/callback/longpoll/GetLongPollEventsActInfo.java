// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;

public enum GetLongPollEventsActInfo implements EnumParam
{
    CHECK("a_check");
    
    private final String value;
    
    private GetLongPollEventsActInfo(final String value) {
        this.value = value;
    }
    
    @Override
    public String getValue() {
        return this.value;
    }
}
