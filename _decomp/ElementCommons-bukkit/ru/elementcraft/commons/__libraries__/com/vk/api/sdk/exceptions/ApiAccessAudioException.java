// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessAudioException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access denied";
    
    public ApiAccessAudioException(final Error error) {
        super(error.setErrorText("Access denied"));
    }
    
    public ApiAccessAudioException() {
        super(new Error().setErrorCode(ApiAccessAudioException.ERROR_CODE).setErrorText("Access denied"));
    }
    
    static {
        ERROR_CODE = 201;
    }
}
