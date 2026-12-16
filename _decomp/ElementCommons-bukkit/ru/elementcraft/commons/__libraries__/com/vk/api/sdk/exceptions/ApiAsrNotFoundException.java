// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAsrNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Task not found";
    
    public ApiAsrNotFoundException(final Error error) {
        super(error.setErrorText("Task not found"));
    }
    
    public ApiAsrNotFoundException() {
        super(new Error().setErrorCode(ApiAsrNotFoundException.ERROR_CODE).setErrorText("Task not found"));
    }
    
    static {
        ERROR_CODE = 7704;
    }
}
