// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Not found";
    
    public ApiNotFoundException(final Error error) {
        super(error.setErrorText("Not found"));
    }
    
    public ApiNotFoundException() {
        super(new Error().setErrorCode(ApiNotFoundException.ERROR_CODE).setErrorText("Not found"));
    }
    
    static {
        ERROR_CODE = 104;
    }
}
