// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.apache.http.message.BasicHeader;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.util.function.IntFunction;
import java.util.stream.IntStream;
import java.util.Arrays;
import java.util.function.Function;
import java.util.Objects;
import java.util.Collection;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import java.util.List;
import java.util.Map;

public abstract class AbstractQueryBuilder<T, R> extends ApiRequest<R>
{
    private final Map<String, String> params;
    private final List<Header> headers;
    private String method;
    
    public AbstractQueryBuilder(final VkApiClient client, final String method, final Type type) {
        super(client.getApiEndpoint() + method, client.getTransportClient(), client.getRetryAttemptsInternalServerErrorCount(), type);
        this.params = new HashMap<String, String>();
        this.headers = new ArrayList<Header>();
        this.method = method;
        this.version(client.getApiVersion());
    }
    
    public AbstractQueryBuilder(final VkApiClient client, final String endpoint, final String method, final Type type) {
        super(endpoint + method, client.getTransportClient(), client.getRetryAttemptsInternalServerErrorCount(), type);
        this.params = new HashMap<String, String>();
        this.headers = new ArrayList<Header>();
        this.version(client.getApiVersion());
    }
    
    private static String boolAsParam(final boolean param) {
        return param ? "1" : "0";
    }
    
    private static String mapToGetString(final Map<String, String> params) {
        return params.entrySet().stream().map(entry -> entry.getKey() + "=" + ((entry.getValue() != null) ? escape(entry.getValue()) : "")).collect((Collector<? super Object, ?, String>)Collectors.joining("&"));
    }
    
    private static String escape(final String data) {
        try {
            return URLEncoder.encode(data, "UTF-8");
        }
        catch (final UnsupportedEncodingException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected T accessToken(final String value) {
        return this.unsafeParam("access_token", value);
    }
    
    protected T clientSecret(final String value) {
        return this.unsafeParam("client_secret", value);
    }
    
    public T lang(final Lang value) {
        return this.unsafeParam("lang", value.getValue());
    }
    
    protected T version(final String value) {
        return this.unsafeParam("v", value);
    }
    
    public T captchaSid(final String value) {
        return this.unsafeParam("captcha_sid", value);
    }
    
    public T captchaKey(final String value) {
        return this.unsafeParam("captcha_key", value);
    }
    
    public T confirm(final Boolean value) {
        return this.unsafeParam("confirm", (boolean)value);
    }
    
    public T unsafeParam(final String key, final String value) {
        this.params.put(key, value);
        return this.getThis();
    }
    
    public T unsafeParam(final String key, final int value) {
        return this.unsafeParam(key, Integer.toString(value));
    }
    
    public T unsafeParam(final String key, final boolean value) {
        return this.unsafeParam(key, boolAsParam(value));
    }
    
    public T unsafeParam(final String key, final Collection<?> value) {
        return this.unsafeParam(key, value.stream().map((Function<?, ?>)Objects::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
    }
    
    public <U> T unsafeParam(final String key, final U... value) {
        return this.unsafeParam(key, Arrays.asList(value));
    }
    
    public T unsafeParam(final String key, final int[] value) {
        return this.unsafeParam(key, IntStream.of(value).mapToObj((IntFunction<?>)Integer::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
    }
    
    public T unsafeParam(final String key, final double value) {
        return this.unsafeParam(key, Double.toString(value));
    }
    
    public T unsafeParam(final String key, final float value) {
        return this.unsafeParam(key, Float.toString(value));
    }
    
    public T unsafeParam(final String key, final Long value) {
        return this.unsafeParam(key, Long.toString(value));
    }
    
    public T unsafeParam(final String key, final EnumParam value) {
        return this.unsafeParam(key, new Object[] { value.getValue() });
    }
    
    public T unsafeParam(final String key, final EnumParam... fields) {
        return this.unsafeParam(key, Arrays.stream(fields).map((Function<? super EnumParam, ?>)Object::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
    }
    
    public T unsafeParam(final String key, final List<? extends EnumParam> fields) {
        return this.unsafeParam(key, fields.stream().map((Function<? super Object, ?>)Object::toString).collect((Collector<? super Object, ?, String>)Collectors.joining(",")));
    }
    
    public T withHeader(final BasicHeader header) {
        this.headers.add(header);
        return this.getThis();
    }
    
    public T withHeaders(final List<BasicHeader> list) {
        this.headers.addAll(list);
        return this.getThis();
    }
    
    @Override
    protected String getBody() {
        return mapToGetString(this.build());
    }
    
    @Override
    protected Header[] getQueryHeaders() {
        final List<Header> result = new ArrayList<Header>(this.headers);
        return result.toArray(new Header[0]);
    }
    
    protected abstract T getThis();
    
    protected abstract Collection<String> essentialKeys();
    
    public Map<String, String> build() {
        if (!this.params.keySet().containsAll(this.essentialKeys())) {
            throw new IllegalArgumentException("Not all the keys are passed: essential keys are " + this.essentialKeys());
        }
        return Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.params);
    }
    
    public String getMethod() {
        return this.method;
    }
    
    public Map<String, String> getParams() {
        return this.params;
    }
    
    @Override
    public String toString() {
        return this.getMethod();
    }
}
