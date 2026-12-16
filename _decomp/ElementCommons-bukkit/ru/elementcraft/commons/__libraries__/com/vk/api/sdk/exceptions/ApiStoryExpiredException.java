// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiStoryExpiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Story has already expired";
    
    public ApiStoryExpiredException(final Error error) {
        super(error.setErrorText("Story has already expired"));
    }
    
    public ApiStoryExpiredException() {
        super(new Error().setErrorCode(ApiStoryExpiredException.ERROR_CODE).setErrorText("Story has already expired"));
    }
    
    static {
        ERROR_CODE = 1600;
    }
}
