// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsPermissionException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Permission denied. You have no access to operations specified with given object(s)";
    
    public ApiAdsPermissionException(final Error error) {
        super(error.setErrorText("Permission denied. You have no access to operations specified with given object(s)"));
    }
    
    public ApiAdsPermissionException() {
        super(new Error().setErrorCode(ApiAdsPermissionException.ERROR_CODE).setErrorText("Permission denied. You have no access to operations specified with given object(s)"));
    }
    
    static {
        ERROR_CODE = 600;
    }
}
