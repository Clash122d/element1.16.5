// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatUserNoAccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You don't have access to this chat";
    
    public ApiMessagesChatUserNoAccessException(final Error error) {
        super(error.setErrorText("You don't have access to this chat"));
    }
    
    public ApiMessagesChatUserNoAccessException() {
        super(new Error().setErrorCode(ApiMessagesChatUserNoAccessException.ERROR_CODE).setErrorText("You don't have access to this chat"));
    }
    
    static {
        ERROR_CODE = 917;
    }
}
