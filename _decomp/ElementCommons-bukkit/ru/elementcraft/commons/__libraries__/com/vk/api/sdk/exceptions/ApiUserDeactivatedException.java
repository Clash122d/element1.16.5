// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUserDeactivatedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User is deactivated";
    
    public ApiUserDeactivatedException(final Error error) {
        super(error.setErrorText("User is deactivated"));
    }
    
    public ApiUserDeactivatedException() {
        super(new Error().setErrorCode(ApiUserDeactivatedException.ERROR_CODE).setErrorText("User is deactivated"));
    }
    
    static {
        ERROR_CODE = 3610;
    }
}
