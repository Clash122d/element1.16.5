// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiVotesPermissionException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Permission denied. You must enable votes processing in application settings";
    
    public ApiVotesPermissionException(final Error error) {
        super(error.setErrorText("Permission denied. You must enable votes processing in application settings"));
    }
    
    public ApiVotesPermissionException() {
        super(new Error().setErrorCode(ApiVotesPermissionException.ERROR_CODE).setErrorText("Permission denied. You must enable votes processing in application settings"));
    }
    
    static {
        ERROR_CODE = 500;
    }
}
