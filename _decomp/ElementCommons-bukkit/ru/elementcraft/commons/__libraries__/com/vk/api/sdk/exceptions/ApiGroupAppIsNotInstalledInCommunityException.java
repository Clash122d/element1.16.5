// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupAppIsNotInstalledInCommunityException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Application is not installed in community";
    
    public ApiGroupAppIsNotInstalledInCommunityException(final Error error) {
        super(error.setErrorText("Application is not installed in community"));
    }
    
    public ApiGroupAppIsNotInstalledInCommunityException() {
        super(new Error().setErrorCode(ApiGroupAppIsNotInstalledInCommunityException.ERROR_CODE).setErrorText("Application is not installed in community"));
    }
    
    static {
        ERROR_CODE = 711;
    }
}
