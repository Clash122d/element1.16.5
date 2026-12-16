// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupChangeCreatorException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot edit creator role";
    
    public ApiGroupChangeCreatorException(final Error error) {
        super(error.setErrorText("Cannot edit creator role"));
    }
    
    public ApiGroupChangeCreatorException() {
        super(new Error().setErrorCode(ApiGroupChangeCreatorException.ERROR_CODE).setErrorText("Cannot edit creator role"));
    }
    
    static {
        ERROR_CODE = 700;
    }
}
