// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiActionFailedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unable to process action";
    
    public ApiActionFailedException(final Error error) {
        super(error.setErrorText("Unable to process action"));
    }
    
    public ApiActionFailedException() {
        super(new Error().setErrorCode(ApiActionFailedException.ERROR_CODE).setErrorText("Unable to process action"));
    }
    
    static {
        ERROR_CODE = 106;
    }
}
