// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdditionalSignupRequiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Additional signup required";
    
    public ApiAdditionalSignupRequiredException(final Error error) {
        super(error.setErrorText("Additional signup required"));
    }
    
    public ApiAdditionalSignupRequiredException() {
        super(new Error().setErrorCode(ApiAdditionalSignupRequiredException.ERROR_CODE).setErrorText("Additional signup required"));
    }
    
    static {
        ERROR_CODE = 41;
    }
}
