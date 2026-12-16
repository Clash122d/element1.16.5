// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFaveAliexpressTagException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't set AliExpress tag to this type of object";
    
    public ApiFaveAliexpressTagException(final Error error) {
        super(error.setErrorText("Can't set AliExpress tag to this type of object"));
    }
    
    public ApiFaveAliexpressTagException() {
        super(new Error().setErrorCode(ApiFaveAliexpressTagException.ERROR_CODE).setErrorText("Can't set AliExpress tag to this type of object"));
    }
    
    static {
        ERROR_CODE = 3800;
    }
}
