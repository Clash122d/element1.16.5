// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiIpIsNotAllowedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "IP is not allowed";
    
    public ApiIpIsNotAllowedException(final Error error) {
        super(error.setErrorText("IP is not allowed"));
    }
    
    public ApiIpIsNotAllowedException() {
        super(new Error().setErrorCode(ApiIpIsNotAllowedException.ERROR_CODE).setErrorText("IP is not allowed"));
    }
    
    static {
        ERROR_CODE = 42;
    }
}
