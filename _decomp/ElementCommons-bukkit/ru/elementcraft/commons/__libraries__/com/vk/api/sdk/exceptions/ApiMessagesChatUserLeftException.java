// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatUserLeftException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You left this chat";
    
    public ApiMessagesChatUserLeftException(final Error error) {
        super(error.setErrorText("You left this chat"));
    }
    
    public ApiMessagesChatUserLeftException() {
        super(new Error().setErrorCode(ApiMessagesChatUserLeftException.ERROR_CODE).setErrorText("You left this chat"));
    }
    
    static {
        ERROR_CODE = 922;
    }
}
