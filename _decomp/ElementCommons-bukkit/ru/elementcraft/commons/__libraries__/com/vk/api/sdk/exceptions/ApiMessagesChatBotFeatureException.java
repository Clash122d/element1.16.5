// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatBotFeatureException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This is a chat bot feature, change this status in settings";
    
    public ApiMessagesChatBotFeatureException(final Error error) {
        super(error.setErrorText("This is a chat bot feature, change this status in settings"));
    }
    
    public ApiMessagesChatBotFeatureException() {
        super(new Error().setErrorCode(ApiMessagesChatBotFeatureException.ERROR_CODE).setErrorText("This is a chat bot feature, change this status in settings"));
    }
    
    static {
        ERROR_CODE = 912;
    }
}
