// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAccessCommentException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to wall's comment denied";
    
    public ApiWallAccessCommentException(final Error error) {
        super(error.setErrorText("Access to wall's comment denied"));
    }
    
    public ApiWallAccessCommentException() {
        super(new Error().setErrorCode(ApiWallAccessCommentException.ERROR_CODE).setErrorText("Access to wall's comment denied"));
    }
    
    static {
        ERROR_CODE = 211;
    }
}
