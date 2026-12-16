// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAccessAddReplyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to status replies denied";
    
    public ApiWallAccessAddReplyException(final Error error) {
        super(error.setErrorText("Access to status replies denied"));
    }
    
    public ApiWallAccessAddReplyException() {
        super(new Error().setErrorCode(ApiWallAccessAddReplyException.ERROR_CODE).setErrorText("Access to status replies denied"));
    }
    
    static {
        ERROR_CODE = 213;
    }
}
