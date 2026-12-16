// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAsrFileIsTooBigException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Audio file is too big";
    
    public ApiAsrFileIsTooBigException(final Error error) {
        super(error.setErrorText("Audio file is too big"));
    }
    
    public ApiAsrFileIsTooBigException() {
        super(new Error().setErrorCode(ApiAsrFileIsTooBigException.ERROR_CODE).setErrorText("Audio file is too big"));
    }
    
    static {
        ERROR_CODE = 7702;
    }
}
