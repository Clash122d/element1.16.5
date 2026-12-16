// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiEmailConfirmationNeedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Email confirmation needed";
    
    public ApiEmailConfirmationNeedException(final Error error) {
        super(error.setErrorText("Email confirmation needed"));
    }
    
    public ApiEmailConfirmationNeedException() {
        super(new Error().setErrorCode(ApiEmailConfirmationNeedException.ERROR_CODE).setErrorText("Email confirmation needed"));
    }
    
    static {
        ERROR_CODE = 3304;
    }
}
