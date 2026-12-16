// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStatusNoAudioException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User disabled track name broadcast";
    
    public ApiStatusNoAudioException(final Error error) {
        super(error.setErrorText("User disabled track name broadcast"));
    }
    
    public ApiStatusNoAudioException() {
        super(new Error().setErrorCode(ApiStatusNoAudioException.ERROR_CODE).setErrorText("User disabled track name broadcast"));
    }
    
    static {
        ERROR_CODE = 221;
    }
}
