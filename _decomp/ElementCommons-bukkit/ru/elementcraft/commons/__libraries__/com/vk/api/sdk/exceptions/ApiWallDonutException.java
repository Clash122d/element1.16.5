// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallDonutException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Donut is disabled";
    
    public ApiWallDonutException(final Error error) {
        super(error.setErrorText("Donut is disabled"));
    }
    
    public ApiWallDonutException() {
        super(new Error().setErrorCode(ApiWallDonutException.ERROR_CODE).setErrorText("Donut is disabled"));
    }
    
    static {
        ERROR_CODE = 225;
    }
}
