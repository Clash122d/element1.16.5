// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessVideoException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access denied";
    
    public ApiAccessVideoException(final Error error) {
        super(error.setErrorText("Access denied"));
    }
    
    public ApiAccessVideoException() {
        super(new Error().setErrorCode(ApiAccessVideoException.ERROR_CODE).setErrorText("Access denied"));
    }
    
    static {
        ERROR_CODE = 204;
    }
}
