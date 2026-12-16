// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessCommentException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to comment denied";
    
    public ApiAccessCommentException(final Error error) {
        super(error.setErrorText("Access to comment denied"));
    }
    
    public ApiAccessCommentException() {
        super(new Error().setErrorCode(ApiAccessCommentException.ERROR_CODE).setErrorText("Access to comment denied"));
    }
    
    static {
        ERROR_CODE = 183;
    }
}
