// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesEditExpiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't edit this message, because it's too old";
    
    public ApiMessagesEditExpiredException(final Error error) {
        super(error.setErrorText("Can't edit this message, because it's too old"));
    }
    
    public ApiMessagesEditExpiredException() {
        super(new Error().setErrorCode(ApiMessagesEditExpiredException.ERROR_CODE).setErrorText("Can't edit this message, because it's too old"));
    }
    
    static {
        ERROR_CODE = 909;
    }
}
