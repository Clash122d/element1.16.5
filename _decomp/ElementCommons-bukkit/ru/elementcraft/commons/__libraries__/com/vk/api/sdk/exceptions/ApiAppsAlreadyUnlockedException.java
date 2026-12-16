// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsAlreadyUnlockedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This achievement is already unlocked";
    
    public ApiAppsAlreadyUnlockedException(final Error error) {
        super(error.setErrorText("This achievement is already unlocked"));
    }
    
    public ApiAppsAlreadyUnlockedException() {
        super(new Error().setErrorCode(ApiAppsAlreadyUnlockedException.ERROR_CODE).setErrorText("This achievement is already unlocked"));
    }
    
    static {
        ERROR_CODE = 1251;
    }
}
