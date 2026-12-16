// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesDenySendException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't send messages for users without permission";
    
    public ApiMessagesDenySendException(final Error error) {
        super(error.setErrorText("Can't send messages for users without permission"));
    }
    
    public ApiMessagesDenySendException() {
        super(new Error().setErrorCode(ApiMessagesDenySendException.ERROR_CODE).setErrorText("Can't send messages for users without permission"));
    }
    
    static {
        ERROR_CODE = 901;
    }
}
