// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import io.netty.util.concurrent.EventExecutor;
import io.netty.resolver.DefaultNameResolver;
import io.netty.util.concurrent.ImmediateEventExecutor;
import org.slf4j.LoggerFactory;
import java.util.Collections;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpUtils;
import io.netty.handler.codec.http.HttpHeaderNames;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.ReactiveStreamsBodyGenerator;
import io.netty.buffer.ByteBuf;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.channel.ChannelPoolPartitioning;
import java.nio.charset.Charset;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.proxy.ProxyServer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.Part;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator.BodyGenerator;
import java.io.InputStream;
import java.nio.ByteBuffer;
import io.netty.handler.codec.http.cookie.Cookie;
import java.util.ArrayList;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.UriEncoder;
import java.net.InetAddress;
import io.netty.resolver.NameResolver;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import org.slf4j.Logger;

public abstract class RequestBuilderBase<T extends RequestBuilderBase<T>>
{
    private static final Logger LOGGER;
    private static final Uri DEFAULT_REQUEST_URL;
    public static NameResolver<InetAddress> DEFAULT_NAME_RESOLVER;
    protected UriEncoder uriEncoder;
    protected List<Param> queryParams;
    protected SignatureCalculator signatureCalculator;
    protected String method;
    protected Uri uri;
    protected InetAddress address;
    protected InetAddress localAddress;
    protected HttpHeaders headers;
    protected ArrayList<Cookie> cookies;
    protected byte[] byteData;
    protected List<byte[]> compositeByteData;
    protected String stringData;
    protected ByteBuffer byteBufferData;
    protected InputStream streamData;
    protected BodyGenerator bodyGenerator;
    protected List<Param> formParams;
    protected List<Part> bodyParts;
    protected String virtualHost;
    protected ProxyServer proxyServer;
    protected Realm realm;
    protected File file;
    protected Boolean followRedirect;
    protected int requestTimeout;
    protected int readTimeout;
    protected long rangeOffset;
    protected Charset charset;
    protected ChannelPoolPartitioning channelPoolPartitioning;
    protected NameResolver<InetAddress> nameResolver;
    
    protected RequestBuilderBase(final String method, final boolean disableUrlEncoding) {
        this(method, disableUrlEncoding, true);
    }
    
    protected RequestBuilderBase(final String method, final boolean disableUrlEncoding, final boolean validateHeaders) {
        this.channelPoolPartitioning = ChannelPoolPartitioning.PerHostChannelPoolPartitioning.INSTANCE;
        this.nameResolver = RequestBuilderBase.DEFAULT_NAME_RESOLVER;
        this.method = method;
        this.uriEncoder = UriEncoder.uriEncoder(disableUrlEncoding);
        this.headers = (HttpHeaders)new DefaultHttpHeaders(validateHeaders);
    }
    
    protected RequestBuilderBase(final Request prototype) {
        this(prototype, false, false);
    }
    
    protected RequestBuilderBase(final Request prototype, final boolean disableUrlEncoding, final boolean validateHeaders) {
        this.channelPoolPartitioning = ChannelPoolPartitioning.PerHostChannelPoolPartitioning.INSTANCE;
        this.nameResolver = RequestBuilderBase.DEFAULT_NAME_RESOLVER;
        this.method = prototype.getMethod();
        this.uriEncoder = UriEncoder.uriEncoder(disableUrlEncoding);
        this.uri = prototype.getUri();
        this.address = prototype.getAddress();
        this.localAddress = prototype.getLocalAddress();
        (this.headers = (HttpHeaders)new DefaultHttpHeaders(validateHeaders)).add(prototype.getHeaders());
        if (MiscUtils.isNonEmpty(prototype.getCookies())) {
            this.cookies = new ArrayList<Cookie>(prototype.getCookies());
        }
        this.byteData = prototype.getByteData();
        this.compositeByteData = prototype.getCompositeByteData();
        this.stringData = prototype.getStringData();
        this.byteBufferData = prototype.getByteBufferData();
        this.streamData = prototype.getStreamData();
        this.bodyGenerator = prototype.getBodyGenerator();
        if (MiscUtils.isNonEmpty(prototype.getFormParams())) {
            this.formParams = new ArrayList<Param>(prototype.getFormParams());
        }
        if (MiscUtils.isNonEmpty(prototype.getBodyParts())) {
            this.bodyParts = new ArrayList<Part>(prototype.getBodyParts());
        }
        this.virtualHost = prototype.getVirtualHost();
        this.proxyServer = prototype.getProxyServer();
        this.realm = prototype.getRealm();
        this.file = prototype.getFile();
        this.followRedirect = prototype.getFollowRedirect();
        this.requestTimeout = prototype.getRequestTimeout();
        this.readTimeout = prototype.getReadTimeout();
        this.rangeOffset = prototype.getRangeOffset();
        this.charset = prototype.getCharset();
        this.channelPoolPartitioning = prototype.getChannelPoolPartitioning();
        this.nameResolver = prototype.getNameResolver();
    }
    
    private T asDerivedType() {
        return (T)this;
    }
    
    public T setUrl(final String url) {
        return this.setUri(Uri.create(url));
    }
    
    public T setUri(final Uri uri) {
        this.uri = uri;
        return this.asDerivedType();
    }
    
    public T setAddress(final InetAddress address) {
        this.address = address;
        return this.asDerivedType();
    }
    
    public T setLocalAddress(final InetAddress address) {
        this.localAddress = address;
        return this.asDerivedType();
    }
    
    public T setVirtualHost(final String virtualHost) {
        this.virtualHost = virtualHost;
        return this.asDerivedType();
    }
    
    public T clearHeaders() {
        this.headers.clear();
        return this.asDerivedType();
    }
    
    public T setHeader(final CharSequence name, final String value) {
        return this.setHeader(name, (Object)value);
    }
    
    public T setHeader(final CharSequence name, final Object value) {
        this.headers.set(name, value);
        return this.asDerivedType();
    }
    
    public T setHeader(final CharSequence name, final Iterable<?> values) {
        this.headers.set(name, (Iterable)values);
        return this.asDerivedType();
    }
    
    public T addHeader(final CharSequence name, final String value) {
        return this.addHeader(name, (Object)value);
    }
    
    public T addHeader(final CharSequence name, Object value) {
        if (value == null) {
            RequestBuilderBase.LOGGER.warn("Value was null, set to \"\"");
            value = "";
        }
        this.headers.add(name, value);
        return this.asDerivedType();
    }
    
    public T addHeader(final CharSequence name, final Iterable<?> values) {
        this.headers.add(name, (Iterable)values);
        return this.asDerivedType();
    }
    
    public T setHeaders(final HttpHeaders headers) {
        if (headers == null) {
            this.headers.clear();
        }
        else {
            this.headers = headers;
        }
        return this.asDerivedType();
    }
    
    public T setHeaders(final Map<? extends CharSequence, ? extends Iterable<?>> headers) {
        this.clearHeaders();
        if (headers != null) {
            headers.forEach((name, values) -> this.headers.add(name, values));
        }
        return this.asDerivedType();
    }
    
    public T setSingleHeaders(final Map<? extends CharSequence, ?> headers) {
        this.clearHeaders();
        if (headers != null) {
            headers.forEach((name, value) -> this.headers.add(name, value));
        }
        return this.asDerivedType();
    }
    
    private void lazyInitCookies() {
        if (this.cookies == null) {
            this.cookies = new ArrayList<Cookie>(3);
        }
    }
    
    public T setCookies(final Collection<Cookie> cookies) {
        this.cookies = new ArrayList<Cookie>(cookies);
        return this.asDerivedType();
    }
    
    public T addCookie(final Cookie cookie) {
        this.lazyInitCookies();
        this.cookies.add(cookie);
        return this.asDerivedType();
    }
    
    public T addOrReplaceCookie(final Cookie cookie) {
        final String cookieKey = cookie.name();
        boolean replace = false;
        int index = 0;
        this.lazyInitCookies();
        for (final Cookie c : this.cookies) {
            if (c.name().equals(cookieKey)) {
                replace = true;
                break;
            }
            ++index;
        }
        if (replace) {
            this.cookies.set(index, cookie);
        }
        else {
            this.cookies.add(cookie);
        }
        return this.asDerivedType();
    }
    
    public void resetCookies() {
        if (this.cookies != null) {
            this.cookies.clear();
        }
    }
    
    public void resetQuery() {
        this.queryParams = null;
        if (this.uri != null) {
            this.uri = this.uri.withNewQuery(null);
        }
    }
    
    public void resetFormParams() {
        this.formParams = null;
    }
    
    public void resetNonMultipartData() {
        this.byteData = null;
        this.compositeByteData = null;
        this.byteBufferData = null;
        this.stringData = null;
        this.streamData = null;
        this.bodyGenerator = null;
    }
    
    public void resetMultipartData() {
        this.bodyParts = null;
    }
    
    public T setBody(final File file) {
        this.file = file;
        return this.asDerivedType();
    }
    
    private void resetBody() {
        this.resetFormParams();
        this.resetNonMultipartData();
        this.resetMultipartData();
    }
    
    public T setBody(final byte[] data) {
        this.resetBody();
        this.byteData = data;
        return this.asDerivedType();
    }
    
    public T setBody(final List<byte[]> data) {
        this.resetBody();
        this.compositeByteData = data;
        return this.asDerivedType();
    }
    
    public T setBody(final String data) {
        this.resetBody();
        this.stringData = data;
        return this.asDerivedType();
    }
    
    public T setBody(final ByteBuffer data) {
        this.resetBody();
        this.byteBufferData = data;
        return this.asDerivedType();
    }
    
    public T setBody(final InputStream stream) {
        this.resetBody();
        this.streamData = stream;
        return this.asDerivedType();
    }
    
    public T setBody(final Publisher<ByteBuf> publisher) {
        return this.setBody(publisher, -1L);
    }
    
    public T setBody(final Publisher<ByteBuf> publisher, final long contentLength) {
        return this.setBody(new ReactiveStreamsBodyGenerator(publisher, contentLength));
    }
    
    public T setBody(final BodyGenerator bodyGenerator) {
        this.bodyGenerator = bodyGenerator;
        return this.asDerivedType();
    }
    
    public T addQueryParam(final String name, final String value) {
        if (this.queryParams == null) {
            this.queryParams = new ArrayList<Param>(1);
        }
        this.queryParams.add(new Param(name, value));
        return this.asDerivedType();
    }
    
    public T addQueryParams(final List<Param> params) {
        if (this.queryParams == null) {
            this.queryParams = params;
        }
        else {
            this.queryParams.addAll(params);
        }
        return this.asDerivedType();
    }
    
    public T setQueryParams(final Map<String, List<String>> map) {
        return this.setQueryParams(Param.map2ParamList(map));
    }
    
    public T setQueryParams(final List<Param> params) {
        if (this.uri != null && MiscUtils.isNonEmpty(this.uri.getQuery())) {
            this.uri = this.uri.withNewQuery(null);
        }
        this.queryParams = params;
        return this.asDerivedType();
    }
    
    public T addFormParam(final String name, final String value) {
        this.resetNonMultipartData();
        this.resetMultipartData();
        if (this.formParams == null) {
            this.formParams = new ArrayList<Param>(1);
        }
        this.formParams.add(new Param(name, value));
        return this.asDerivedType();
    }
    
    public T setFormParams(final Map<String, List<String>> map) {
        return this.setFormParams(Param.map2ParamList(map));
    }
    
    public T setFormParams(final List<Param> params) {
        this.resetNonMultipartData();
        this.resetMultipartData();
        this.formParams = params;
        return this.asDerivedType();
    }
    
    public T addBodyPart(final Part bodyPart) {
        this.resetFormParams();
        this.resetNonMultipartData();
        if (this.bodyParts == null) {
            this.bodyParts = new ArrayList<Part>();
        }
        this.bodyParts.add(bodyPart);
        return this.asDerivedType();
    }
    
    public T setBodyParts(final List<Part> bodyParts) {
        this.bodyParts = new ArrayList<Part>(bodyParts);
        return this.asDerivedType();
    }
    
    public T setProxyServer(final ProxyServer proxyServer) {
        this.proxyServer = proxyServer;
        return this.asDerivedType();
    }
    
    public T setProxyServer(final ProxyServer.Builder proxyServerBuilder) {
        this.proxyServer = proxyServerBuilder.build();
        return this.asDerivedType();
    }
    
    public T setRealm(final Realm.Builder realm) {
        this.realm = realm.build();
        return this.asDerivedType();
    }
    
    public T setRealm(final Realm realm) {
        this.realm = realm;
        return this.asDerivedType();
    }
    
    public T setFollowRedirect(final boolean followRedirect) {
        this.followRedirect = followRedirect;
        return this.asDerivedType();
    }
    
    public T setRequestTimeout(final int requestTimeout) {
        this.requestTimeout = requestTimeout;
        return this.asDerivedType();
    }
    
    public T setReadTimeout(final int readTimeout) {
        this.readTimeout = readTimeout;
        return this.asDerivedType();
    }
    
    public T setRangeOffset(final long rangeOffset) {
        this.rangeOffset = rangeOffset;
        return this.asDerivedType();
    }
    
    public T setMethod(final String method) {
        this.method = method;
        return this.asDerivedType();
    }
    
    public T setCharset(final Charset charset) {
        this.charset = charset;
        return this.asDerivedType();
    }
    
    public T setChannelPoolPartitioning(final ChannelPoolPartitioning channelPoolPartitioning) {
        this.channelPoolPartitioning = channelPoolPartitioning;
        return this.asDerivedType();
    }
    
    public T setNameResolver(final NameResolver<InetAddress> nameResolver) {
        this.nameResolver = nameResolver;
        return this.asDerivedType();
    }
    
    public T setSignatureCalculator(final SignatureCalculator signatureCalculator) {
        this.signatureCalculator = signatureCalculator;
        return this.asDerivedType();
    }
    
    private RequestBuilderBase<?> executeSignatureCalculator() {
        if (this.signatureCalculator == null) {
            return this;
        }
        final RequestBuilder rb = new RequestBuilder(this.method);
        if (this.formParams != null) {
            rb.setFormParams(this.formParams);
        }
        if (this.headers != null) {
            rb.headers.add(this.headers);
        }
        if (this.cookies != null) {
            rb.setCookies(this.cookies);
        }
        if (this.bodyParts != null) {
            rb.setBodyParts(this.bodyParts);
        }
        rb.uriEncoder = this.uriEncoder;
        rb.queryParams = this.queryParams;
        rb.uri = this.uri;
        rb.address = this.address;
        rb.localAddress = this.localAddress;
        rb.byteData = this.byteData;
        rb.compositeByteData = this.compositeByteData;
        rb.stringData = this.stringData;
        rb.byteBufferData = this.byteBufferData;
        rb.streamData = this.streamData;
        rb.bodyGenerator = this.bodyGenerator;
        rb.virtualHost = this.virtualHost;
        rb.proxyServer = this.proxyServer;
        rb.realm = this.realm;
        rb.file = this.file;
        rb.followRedirect = this.followRedirect;
        rb.requestTimeout = this.requestTimeout;
        rb.rangeOffset = this.rangeOffset;
        rb.charset = this.charset;
        rb.channelPoolPartitioning = this.channelPoolPartitioning;
        rb.nameResolver = this.nameResolver;
        final Request unsignedRequest = rb.build();
        this.signatureCalculator.calculateAndAddSignature(unsignedRequest, rb);
        return rb;
    }
    
    private void updateCharset() {
        final String contentTypeHeader = this.headers.get((CharSequence)HttpHeaderNames.CONTENT_TYPE);
        final Charset contentTypeCharset = HttpUtils.extractContentTypeCharsetAttribute(contentTypeHeader);
        this.charset = MiscUtils.withDefault(contentTypeCharset, MiscUtils.withDefault(this.charset, StandardCharsets.UTF_8));
        if (contentTypeHeader != null && contentTypeHeader.regionMatches(true, 0, "text/", 0, 5) && contentTypeCharset == null) {
            this.headers.set((CharSequence)HttpHeaderNames.CONTENT_TYPE, (Object)(contentTypeHeader + "; charset=" + this.charset.name()));
        }
    }
    
    private Uri computeUri() {
        Uri tempUri = this.uri;
        if (tempUri == null) {
            RequestBuilderBase.LOGGER.debug("setUrl hasn't been invoked. Using {}", (Object)RequestBuilderBase.DEFAULT_REQUEST_URL);
            tempUri = RequestBuilderBase.DEFAULT_REQUEST_URL;
        }
        else {
            Uri.validateSupportedScheme(tempUri);
        }
        return this.uriEncoder.encode(tempUri, this.queryParams);
    }
    
    public Request build() {
        this.updateCharset();
        final RequestBuilderBase<?> rb = this.executeSignatureCalculator();
        final Uri finalUri = rb.computeUri();
        final List<Cookie> cookiesCopy = (rb.cookies == null) ? Collections.emptyList() : new ArrayList<Cookie>(rb.cookies);
        final List<Param> formParamsCopy = (rb.formParams == null) ? Collections.emptyList() : new ArrayList<Param>(rb.formParams);
        final List<Part> bodyPartsCopy = (rb.bodyParts == null) ? Collections.emptyList() : new ArrayList<Part>(rb.bodyParts);
        return new DefaultRequest(rb.method, finalUri, rb.address, rb.localAddress, rb.headers, cookiesCopy, rb.byteData, rb.compositeByteData, rb.stringData, rb.byteBufferData, rb.streamData, rb.bodyGenerator, formParamsCopy, bodyPartsCopy, rb.virtualHost, rb.proxyServer, rb.realm, rb.file, rb.followRedirect, rb.requestTimeout, rb.readTimeout, rb.rangeOffset, rb.charset, rb.channelPoolPartitioning, rb.nameResolver);
    }
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)RequestBuilderBase.class);
        DEFAULT_REQUEST_URL = Uri.create("http://localhost");
        RequestBuilderBase.DEFAULT_NAME_RESOLVER = (NameResolver<InetAddress>)new DefaultNameResolver((EventExecutor)ImmediateEventExecutor.INSTANCE);
    }
}
