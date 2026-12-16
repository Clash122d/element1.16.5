// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesForbiddenReactionException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This reaction has been disabled";
    
    public ApiMessagesForbiddenReactionException(final Error error) {
        super(error.setErrorText("This reaction has been disabled"));
    }
    
    public ApiMessagesForbiddenReactionException() {
        super(new Error().setErrorCode(ApiMessagesForbiddenReactionException.ERROR_CODE).setErrorText("This reaction has been disabled"));
    }
    
    static {
        ERROR_CODE = 1010;
    }
}
