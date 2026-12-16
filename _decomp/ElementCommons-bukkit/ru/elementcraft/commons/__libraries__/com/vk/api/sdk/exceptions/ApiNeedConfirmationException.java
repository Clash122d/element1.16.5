// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiNeedConfirmationException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Confirmation required";
    
    public ApiNeedConfirmationException(final Error error) {
        super(error.setErrorText("Confirmation required"));
    }
    
    public ApiNeedConfirmationException() {
        super(new Error().setErrorCode(ApiNeedConfirmationException.ERROR_CODE).setErrorText("Confirmation required"));
    }
    
    static {
        ERROR_CODE = 24;
    }
}
