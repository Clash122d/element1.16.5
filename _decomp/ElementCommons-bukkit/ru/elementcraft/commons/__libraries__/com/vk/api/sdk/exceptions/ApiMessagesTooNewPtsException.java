// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooNewPtsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Value of ts or pts is too new";
    
    public ApiMessagesTooNewPtsException(final Error error) {
        super(error.setErrorText("Value of ts or pts is too new"));
    }
    
    public ApiMessagesTooNewPtsException() {
        super(new Error().setErrorCode(ApiMessagesTooNewPtsException.ERROR_CODE).setErrorText("Value of ts or pts is too new"));
    }
    
    static {
        ERROR_CODE = 908;
    }
}
