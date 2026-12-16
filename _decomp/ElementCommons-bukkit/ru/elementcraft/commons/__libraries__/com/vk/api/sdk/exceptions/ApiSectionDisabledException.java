// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiSectionDisabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This section is temporary unavailable";
    
    public ApiSectionDisabledException(final Error error) {
        super(error.setErrorText("This section is temporary unavailable"));
    }
    
    public ApiSectionDisabledException() {
        super(new Error().setErrorCode(ApiSectionDisabledException.ERROR_CODE).setErrorText("This section is temporary unavailable"));
    }
    
    static {
        ERROR_CODE = 43;
    }
}
