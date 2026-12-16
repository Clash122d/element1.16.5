// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsEmptyFilterParamsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Empty filter params";
    
    public ApiAppsEmptyFilterParamsException(final Error error) {
        super(error.setErrorText("Empty filter params"));
    }
    
    public ApiAppsEmptyFilterParamsException() {
        super(new Error().setErrorCode(ApiAppsEmptyFilterParamsException.ERROR_CODE).setErrorText("Empty filter params"));
    }
    
    static {
        ERROR_CODE = 11003;
    }
}
