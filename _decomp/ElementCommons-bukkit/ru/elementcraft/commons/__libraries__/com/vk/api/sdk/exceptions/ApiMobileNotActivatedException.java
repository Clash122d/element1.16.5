// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMobileNotActivatedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "The mobile number of the user is unknown";
    
    public ApiMobileNotActivatedException(final Error error) {
        super(error.setErrorText("The mobile number of the user is unknown"));
    }
    
    public ApiMobileNotActivatedException() {
        super(new Error().setErrorCode(ApiMobileNotActivatedException.ERROR_CODE).setErrorText("The mobile number of the user is unknown"));
    }
    
    static {
        ERROR_CODE = 146;
    }
}
