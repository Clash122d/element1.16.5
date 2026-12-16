// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWeightedFloodException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Permission denied. You have requested too many actions this day. Try later.";
    
    public ApiWeightedFloodException(final Error error) {
        super(error.setErrorText("Permission denied. You have requested too many actions this day. Try later."));
    }
    
    public ApiWeightedFloodException() {
        super(new Error().setErrorCode(ApiWeightedFloodException.ERROR_CODE).setErrorText("Permission denied. You have requested too many actions this day. Try later."));
    }
    
    static {
        ERROR_CODE = 601;
    }
}
