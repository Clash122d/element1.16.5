// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAssertVotesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Assert votes";
    
    public ApiAssertVotesException(final Error error) {
        super(error.setErrorText("Assert votes"));
    }
    
    public ApiAssertVotesException() {
        super(new Error().setErrorCode(ApiAssertVotesException.ERROR_CODE).setErrorText("Assert votes"));
    }
    
    static {
        ERROR_CODE = 3305;
    }
}
