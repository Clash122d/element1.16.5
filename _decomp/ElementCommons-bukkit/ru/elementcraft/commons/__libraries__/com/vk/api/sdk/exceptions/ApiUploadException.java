// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiUploadException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Upload error";
    
    public ApiUploadException(final Error error) {
        super(error.setErrorText("Upload error"));
    }
    
    public ApiUploadException() {
        super(new Error().setErrorCode(ApiUploadException.ERROR_CODE).setErrorText("Upload error"));
    }
    
    static {
        ERROR_CODE = 22;
    }
}
