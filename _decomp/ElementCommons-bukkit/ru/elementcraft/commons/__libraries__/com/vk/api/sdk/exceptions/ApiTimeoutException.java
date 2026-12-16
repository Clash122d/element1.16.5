// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTimeoutException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Method execution was interrupted due to timeout";
    
    public ApiTimeoutException(final Error error) {
        super(error.setErrorText("Method execution was interrupted due to timeout"));
    }
    
    public ApiTimeoutException() {
        super(new Error().setErrorCode(ApiTimeoutException.ERROR_CODE).setErrorText("Method execution was interrupted due to timeout"));
    }
    
    static {
        ERROR_CODE = 36;
    }
}
