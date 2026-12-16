// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMethodAdsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Permission to perform this action is allowed only for standalone and OpenAPI applications";
    
    public ApiMethodAdsException(final Error error) {
        super(error.setErrorText("Permission to perform this action is allowed only for standalone and OpenAPI applications"));
    }
    
    public ApiMethodAdsException() {
        super(new Error().setErrorCode(ApiMethodAdsException.ERROR_CODE).setErrorText("Permission to perform this action is allowed only for standalone and OpenAPI applications"));
    }
    
    static {
        ERROR_CODE = 21;
    }
}
