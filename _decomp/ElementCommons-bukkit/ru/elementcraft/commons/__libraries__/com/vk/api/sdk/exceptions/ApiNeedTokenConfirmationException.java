// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiNeedTokenConfirmationException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Token confirmation required";
    
    public ApiNeedTokenConfirmationException(final Error error) {
        super(error.setErrorText("Token confirmation required"));
    }
    
    public ApiNeedTokenConfirmationException() {
        super(new Error().setErrorCode(ApiNeedTokenConfirmationException.ERROR_CODE).setErrorText("Token confirmation required"));
    }
    
    static {
        ERROR_CODE = 25;
    }
}
