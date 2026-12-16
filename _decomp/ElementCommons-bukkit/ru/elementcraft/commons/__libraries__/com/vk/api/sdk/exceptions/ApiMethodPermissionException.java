// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMethodPermissionException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Permission to perform this action is denied for non-standalone applications";
    
    public ApiMethodPermissionException(final Error error) {
        super(error.setErrorText("Permission to perform this action is denied for non-standalone applications"));
    }
    
    public ApiMethodPermissionException() {
        super(new Error().setErrorCode(ApiMethodPermissionException.ERROR_CODE).setErrorText("Permission to perform this action is denied for non-standalone applications"));
    }
    
    static {
        ERROR_CODE = 20;
    }
}
