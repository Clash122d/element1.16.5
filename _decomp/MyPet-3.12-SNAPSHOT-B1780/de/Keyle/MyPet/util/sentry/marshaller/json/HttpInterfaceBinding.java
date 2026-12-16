// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.util.Iterator;
import java.util.Collection;
import java.util.Map;
import java.io.IOException;
import com.fasterxml.jackson.core.JsonGenerator;
import de.Keyle.MyPet.util.sentry.event.interfaces.HttpInterface;

public class HttpInterfaceBinding implements InterfaceBinding<HttpInterface>
{
    public static final int MAX_BODY_LENGTH = 2048;
    private static final String URL = "url";
    private static final String METHOD = "method";
    private static final String DATA = "data";
    private static final String BODY = "body";
    private static final String QUERY_STRING = "query_string";
    private static final String COOKIES = "cookies";
    private static final String HEADERS = "headers";
    private static final String ENVIRONMENT = "env";
    private static final String ENV_REMOTE_ADDR = "REMOTE_ADDR";
    private static final String ENV_SERVER_NAME = "SERVER_NAME";
    private static final String ENV_SERVER_PORT = "SERVER_PORT";
    private static final String ENV_LOCAL_ADDR = "LOCAL_ADDR";
    private static final String ENV_LOCAL_NAME = "LOCAL_NAME";
    private static final String ENV_LOCAL_PORT = "LOCAL_PORT";
    private static final String ENV_SERVER_PROTOCOL = "SERVER_PROTOCOL";
    private static final String ENV_REQUEST_SECURE = "REQUEST_SECURE";
    private static final String ENV_REQUEST_ASYNC = "REQUEST_ASYNC";
    private static final String ENV_AUTH_TYPE = "AUTH_TYPE";
    private static final String ENV_REMOTE_USER = "REMOTE_USER";
    
    @Override
    public void writeInterface(final JsonGenerator generator, final HttpInterface httpInterface) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("url", httpInterface.getRequestUrl());
        generator.writeStringField("method", httpInterface.getMethod());
        generator.writeFieldName("data");
        this.writeData(generator, httpInterface.getParameters(), httpInterface.getBody());
        generator.writeStringField("query_string", httpInterface.getQueryString());
        generator.writeFieldName("cookies");
        this.writeCookies(generator, httpInterface.getCookies());
        generator.writeFieldName("headers");
        this.writeHeaders(generator, httpInterface.getHeaders());
        generator.writeFieldName("env");
        this.writeEnvironment(generator, httpInterface);
        generator.writeEndObject();
    }
    
    private void writeEnvironment(final JsonGenerator generator, final HttpInterface httpInterface) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("REMOTE_ADDR", httpInterface.getRemoteAddr());
        generator.writeStringField("SERVER_NAME", httpInterface.getServerName());
        generator.writeNumberField("SERVER_PORT", httpInterface.getServerPort());
        generator.writeStringField("LOCAL_ADDR", httpInterface.getLocalAddr());
        generator.writeStringField("LOCAL_NAME", httpInterface.getLocalName());
        generator.writeNumberField("LOCAL_PORT", httpInterface.getLocalPort());
        generator.writeStringField("SERVER_PROTOCOL", httpInterface.getProtocol());
        generator.writeBooleanField("REQUEST_SECURE", httpInterface.isSecure());
        generator.writeBooleanField("REQUEST_ASYNC", httpInterface.isAsyncStarted());
        generator.writeStringField("AUTH_TYPE", httpInterface.getAuthType());
        generator.writeStringField("REMOTE_USER", httpInterface.getRemoteUser());
        generator.writeEndObject();
    }
    
    private void writeHeaders(final JsonGenerator generator, final Map<String, Collection<String>> headers) throws IOException {
        generator.writeStartArray();
        for (final Map.Entry<String, Collection<String>> headerEntry : headers.entrySet()) {
            for (final String value : headerEntry.getValue()) {
                generator.writeStartArray();
                generator.writeString((String)headerEntry.getKey());
                generator.writeString(value);
                generator.writeEndArray();
            }
        }
        generator.writeEndArray();
    }
    
    private void writeCookies(final JsonGenerator generator, final Map<String, String> cookies) throws IOException {
        if (cookies.isEmpty()) {
            generator.writeNull();
            return;
        }
        generator.writeStartObject();
        for (final Map.Entry<String, String> cookie : cookies.entrySet()) {
            generator.writeStringField((String)cookie.getKey(), (String)cookie.getValue());
        }
        generator.writeEndObject();
    }
    
    private void writeData(final JsonGenerator generator, final Map<String, Collection<String>> parameterMap, final String body) throws IOException {
        if (parameterMap == null && body == null) {
            generator.writeNull();
            return;
        }
        if ((parameterMap == null || parameterMap.isEmpty()) && body != null) {
            generator.writeString(Util.trimString(body, 2048));
        }
        else {
            generator.writeStartObject();
            if (body != null) {
                generator.writeStringField("body", Util.trimString(body, 2048));
            }
            if (parameterMap != null) {
                for (final Map.Entry<String, Collection<String>> parameter : parameterMap.entrySet()) {
                    generator.writeArrayFieldStart((String)parameter.getKey());
                    for (final String parameterValue : parameter.getValue()) {
                        generator.writeString(parameterValue);
                    }
                    generator.writeEndArray();
                }
            }
            generator.writeEndObject();
        }
    }
}
