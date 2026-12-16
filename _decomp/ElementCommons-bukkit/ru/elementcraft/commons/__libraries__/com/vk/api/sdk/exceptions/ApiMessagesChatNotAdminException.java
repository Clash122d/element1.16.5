// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatNotAdminException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You are not admin of this chat";
    
    public ApiMessagesChatNotAdminException(final Error error) {
        super(error.setErrorText("You are not admin of this chat"));
    }
    
    public ApiMessagesChatNotAdminException() {
        super(new Error().setErrorCode(ApiMessagesChatNotAdminException.ERROR_CODE).setErrorText("You are not admin of this chat"));
    }
    
    static {
        ERROR_CODE = 925;
    }
}
