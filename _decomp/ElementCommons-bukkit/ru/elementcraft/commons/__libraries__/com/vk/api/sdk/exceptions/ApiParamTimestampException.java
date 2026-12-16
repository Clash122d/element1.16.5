// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamTimestampException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid timestamp";
    
    public ApiParamTimestampException(final Error error) {
        super(error.setErrorText("Invalid timestamp"));
    }
    
    public ApiParamTimestampException() {
        super(new Error().setErrorCode(ApiParamTimestampException.ERROR_CODE).setErrorText("Invalid timestamp"));
    }
    
    static {
        ERROR_CODE = 150;
    }
}
