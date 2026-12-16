// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesUserBlockedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't send messages for users from blacklist";
    
    public ApiMessagesUserBlockedException(final Error error) {
        super(error.setErrorText("Can't send messages for users from blacklist"));
    }
    
    public ApiMessagesUserBlockedException() {
        super(new Error().setErrorCode(ApiMessagesUserBlockedException.ERROR_CODE).setErrorText("Can't send messages for users from blacklist"));
    }
    
    static {
        ERROR_CODE = 900;
    }
}
