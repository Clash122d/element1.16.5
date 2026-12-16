// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPollsAnswerIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid answer id";
    
    public ApiPollsAnswerIdException(final Error error) {
        super(error.setErrorText("Invalid answer id"));
    }
    
    public ApiPollsAnswerIdException() {
        super(new Error().setErrorCode(ApiPollsAnswerIdException.ERROR_CODE).setErrorText("Invalid answer id"));
    }
    
    static {
        ERROR_CODE = 252;
    }
}
