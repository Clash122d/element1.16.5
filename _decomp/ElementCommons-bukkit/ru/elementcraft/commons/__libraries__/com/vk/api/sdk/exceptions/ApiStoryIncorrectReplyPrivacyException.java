// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStoryIncorrectReplyPrivacyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Incorrect reply privacy";
    
    public ApiStoryIncorrectReplyPrivacyException(final Error error) {
        super(error.setErrorText("Incorrect reply privacy"));
    }
    
    public ApiStoryIncorrectReplyPrivacyException() {
        super(new Error().setErrorCode(ApiStoryIncorrectReplyPrivacyException.ERROR_CODE).setErrorText("Incorrect reply privacy"));
    }
    
    static {
        ERROR_CODE = 1602;
    }
}
