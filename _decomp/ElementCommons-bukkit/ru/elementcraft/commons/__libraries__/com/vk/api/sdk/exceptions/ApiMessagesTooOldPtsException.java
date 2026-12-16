// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooOldPtsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Value of ts or pts is too old";
    
    public ApiMessagesTooOldPtsException(final Error error) {
        super(error.setErrorText("Value of ts or pts is too old"));
    }
    
    public ApiMessagesTooOldPtsException() {
        super(new Error().setErrorCode(ApiMessagesTooOldPtsException.ERROR_CODE).setErrorText("Value of ts or pts is too old"));
    }
    
    static {
        ERROR_CODE = 907;
    }
}
