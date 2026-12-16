// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallLinksForbiddenException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Hyperlinks are forbidden";
    
    public ApiWallLinksForbiddenException(final Error error) {
        super(error.setErrorText("Hyperlinks are forbidden"));
    }
    
    public ApiWallLinksForbiddenException() {
        super(new Error().setErrorCode(ApiWallLinksForbiddenException.ERROR_CODE).setErrorText("Hyperlinks are forbidden"));
    }
    
    static {
        ERROR_CODE = 222;
    }
}
