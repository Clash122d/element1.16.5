// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiEnabledInTestException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "In test mode application should be disabled or user should be authorized";
    
    public ApiEnabledInTestException(final Error error) {
        super(error.setErrorText("In test mode application should be disabled or user should be authorized"));
    }
    
    public ApiEnabledInTestException() {
        super(new Error().setErrorCode(ApiEnabledInTestException.ERROR_CODE).setErrorText("In test mode application should be disabled or user should be authorized"));
    }
    
    static {
        ERROR_CODE = 11;
    }
}
