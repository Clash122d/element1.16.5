// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesEditKindDisallowedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't edit this kind of message";
    
    public ApiMessagesEditKindDisallowedException(final Error error) {
        super(error.setErrorText("Can't edit this kind of message"));
    }
    
    public ApiMessagesEditKindDisallowedException() {
        super(new Error().setErrorCode(ApiMessagesEditKindDisallowedException.ERROR_CODE).setErrorText("Can't edit this kind of message"));
    }
    
    static {
        ERROR_CODE = 920;
    }
}
