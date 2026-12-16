// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiClientUpdateNeededException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Client update needed";
    
    public ApiClientUpdateNeededException(final Error error) {
        super(error.setErrorText("Client update needed"));
    }
    
    public ApiClientUpdateNeededException() {
        super(new Error().setErrorCode(ApiClientUpdateNeededException.ERROR_CODE).setErrorText("Client update needed"));
    }
    
    static {
        ERROR_CODE = 35;
    }
}
