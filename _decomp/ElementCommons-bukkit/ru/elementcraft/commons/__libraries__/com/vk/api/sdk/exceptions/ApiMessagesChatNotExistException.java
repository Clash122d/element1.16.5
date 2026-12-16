// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatNotExistException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Chat does not exist";
    
    public ApiMessagesChatNotExistException(final Error error) {
        super(error.setErrorText("Chat does not exist"));
    }
    
    public ApiMessagesChatNotExistException() {
        super(new Error().setErrorCode(ApiMessagesChatNotExistException.ERROR_CODE).setErrorText("Chat does not exist"));
    }
    
    static {
        ERROR_CODE = 927;
    }
}
