// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatDisabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Chat was disabled";
    
    public ApiMessagesChatDisabledException(final Error error) {
        super(error.setErrorText("Chat was disabled"));
    }
    
    public ApiMessagesChatDisabledException() {
        super(new Error().setErrorCode(ApiMessagesChatDisabledException.ERROR_CODE).setErrorText("Chat was disabled"));
    }
    
    static {
        ERROR_CODE = 945;
    }
}
