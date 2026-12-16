// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAccessRepliesException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to post comments denied";
    
    public ApiWallAccessRepliesException(final Error error) {
        super(error.setErrorText("Access to post comments denied"));
    }
    
    public ApiWallAccessRepliesException() {
        super(new Error().setErrorCode(ApiWallAccessRepliesException.ERROR_CODE).setErrorText("Access to post comments denied"));
    }
    
    static {
        ERROR_CODE = 212;
    }
}
