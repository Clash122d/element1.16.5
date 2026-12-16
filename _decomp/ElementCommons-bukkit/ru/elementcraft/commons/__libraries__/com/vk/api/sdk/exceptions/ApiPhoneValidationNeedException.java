// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPhoneValidationNeedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Phone validation needed";
    
    public ApiPhoneValidationNeedException(final Error error) {
        super(error.setErrorText("Phone validation needed"));
    }
    
    public ApiPhoneValidationNeedException() {
        super(new Error().setErrorCode(ApiPhoneValidationNeedException.ERROR_CODE).setErrorText("Phone validation needed"));
    }
    
    static {
        ERROR_CODE = 3301;
    }
}
