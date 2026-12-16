// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;
import java.util.Map;

public class ApiExtendedException extends ApiException
{
    private Integer statusCode;
    private Map<String, String> headers;
    
    public ApiExtendedException(final Error error, final Integer statusCode, final Map<String, String> headers) {
        super(error);
        this.statusCode = statusCode;
        this.headers = headers;
    }
    
    public Integer getStatusCode() {
        return this.statusCode;
    }
    
    public Map<String, String> getHeaders() {
        return this.headers;
    }
}
