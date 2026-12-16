// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUserServiceDeactivatedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Service is deactivated for user";
    
    public ApiUserServiceDeactivatedException(final Error error) {
        super(error.setErrorText("Service is deactivated for user"));
    }
    
    public ApiUserServiceDeactivatedException() {
        super(new Error().setErrorCode(ApiUserServiceDeactivatedException.ERROR_CODE).setErrorText("Service is deactivated for user"));
    }
    
    static {
        ERROR_CODE = 3611;
    }
}
