// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections.http;

import java.util.Objects;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.shadow.google.gson.JsonSyntaxException;
import net.skinsrestorer.shared.exception.DataRequestExceptionShared;
import net.skinsrestorer.shadow.google.gson.Gson;
import java.util.List;
import java.util.Map;

public final class HttpResponse
{
    private final int statusCode;
    private final String body;
    private final Map<String, List<String>> headers;
    private static final Gson GSON;
    
    public HttpResponse(final int statusCode, final String body, final Map<String, List<String>> headers) {
        this.statusCode = statusCode;
        this.body = body;
        this.headers = headers;
    }
    
    public <T> T getBodyAs(final Class<T> clazz) throws DataRequestException {
        try {
            return HttpResponse.GSON.fromJson(this.body, clazz);
        }
        catch (final JsonSyntaxException e) {
            throw new DataRequestExceptionShared(e);
        }
    }
    
    public int statusCode() {
        return this.statusCode;
    }
    
    public String body() {
        return this.body;
    }
    
    public Map<String, List<String>> headers() {
        return this.headers;
    }
    
    static {
        GSON = new Gson();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HttpResponse)) {
            return false;
        }
        final HttpResponse httpResponse = (HttpResponse)o;
        return this.statusCode == httpResponse.statusCode && Objects.equals(this.body, httpResponse.body) && Objects.equals(this.headers, httpResponse.headers);
    }
    
    @Override
    public int hashCode() {
        return ((0 * 31 + Integer.hashCode(this.statusCode)) * 31 + Objects.hashCode(this.body)) * 31 + Objects.hashCode(this.headers);
    }
    
    @Override
    public String toString() {
        return String.format("%s[statusCode=%s, body=%s, headers=%s]", this.getClass().getSimpleName(), Integer.toString(this.statusCode), Objects.toString(this.body), Objects.toString(this.headers));
    }
}
