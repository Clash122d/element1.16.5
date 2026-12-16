// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class UploadException extends ApiExtendedException
{
    public UploadException(final Error error, final Integer statusCode) {
        super(error, statusCode, new HashMap<String, String>());
    }
    
    public UploadException(final Error error, final Integer statusCode, final Map<String, String> headers) {
        super(error, statusCode, headers);
    }
}
