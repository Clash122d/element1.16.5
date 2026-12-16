// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver.implementations;

import org.slf4j.LoggerFactory;
import java.net.SocketAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.URL;
import java.net.URI;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import java.io.ByteArrayOutputStream;
import org.apache.xml.security.utils.XMLUtils;
import java.nio.charset.StandardCharsets;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import java.util.Collections;
import java.util.Map;
import org.slf4j.Logger;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;

public class ResolverDirectHTTP extends ResourceResolverSpi
{
    private static final Logger LOG;
    private static final String[] properties;
    private static final int HttpProxyHost = 0;
    private static final int HttpProxyPort = 1;
    private static final int HttpProxyUser = 2;
    private static final int HttpProxyPass = 3;
    private static final int HttpBasicUser = 4;
    private static final int HttpBasicPass = 5;
    private final Map<String, String> resolverProperties;
    
    public ResolverDirectHTTP() {
        this.resolverProperties = Collections.emptyMap();
    }
    
    public ResolverDirectHTTP(final Map<String, String> resolverProperties) {
        this.resolverProperties = Collections.unmodifiableMap((Map<? extends String, ? extends String>)((resolverProperties != null) ? resolverProperties : Collections.emptyMap()));
    }
    
    @Override
    public XMLSignatureInput engineResolveURI(final ResourceResolverContext context) throws ResourceResolverException {
        try {
            final URI uriNew = getNewURI(context.uriToResolve, context.baseUri);
            final URL url = uriNew.toURL();
            URLConnection urlConnection = this.openConnection(url, context);
            final String auth = urlConnection.getHeaderField("WWW-Authenticate");
            if (auth != null && auth.startsWith("Basic")) {
                final String user = this.getProperty(context, ResolverDirectHTTP.properties[4]);
                final String pass = this.getProperty(context, ResolverDirectHTTP.properties[5]);
                if (user != null && pass != null) {
                    urlConnection = this.openConnection(url, context);
                    final String password = user + ":" + pass;
                    final String encodedPassword = XMLUtils.encodeToString(password.getBytes(StandardCharsets.ISO_8859_1));
                    urlConnection.setRequestProperty("Authorization", "Basic " + encodedPassword);
                }
            }
            final String mimeType = urlConnection.getHeaderField("Content-Type");
            final ByteArrayOutputStream baos = new ByteArrayOutputStream();
            Throwable x0 = null;
            try {
                final InputStream inputStream = urlConnection.getInputStream();
                Throwable x2 = null;
                try {
                    final byte[] buf = new byte[4096];
                    int read = 0;
                    int summarized = 0;
                    while ((read = inputStream.read(buf)) >= 0) {
                        baos.write(buf, 0, read);
                        summarized += read;
                    }
                    ResolverDirectHTTP.LOG.debug("Fetched {} bytes from URI {}", (Object)summarized, (Object)uriNew.toString());
                    final XMLSignatureInput result = new XMLSignatureInput(baos.toByteArray());
                    result.setSecureValidation(context.secureValidation);
                    result.setSourceURI(uriNew.toString());
                    result.setMIMEType(mimeType);
                    return result;
                }
                catch (final Throwable t) {
                    x2 = t;
                    throw t;
                }
                finally {
                    if (inputStream != null) {
                        $closeResource(x2, inputStream);
                    }
                }
            }
            catch (final Throwable t2) {
                x0 = t2;
                throw t2;
            }
            finally {
                $closeResource(x0, baos);
            }
        }
        catch (final URISyntaxException | IOException | IllegalArgumentException ex) {
            throw new ResourceResolverException(ex, context.uriToResolve, context.baseUri, "generic.EmptyMessage");
        }
    }
    
    private URLConnection openConnection(final URL url, final ResourceResolverContext context) throws IOException {
        final String proxyHostProp = this.getProperty(context, ResolverDirectHTTP.properties[0]);
        final String proxyPortProp = this.getProperty(context, ResolverDirectHTTP.properties[1]);
        final String proxyUser = this.getProperty(context, ResolverDirectHTTP.properties[2]);
        final String proxyPass = this.getProperty(context, ResolverDirectHTTP.properties[3]);
        Proxy proxy = null;
        if (proxyHostProp != null && proxyPortProp != null) {
            final int port = Integer.parseInt(proxyPortProp);
            proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyHostProp, port));
        }
        URLConnection urlConnection;
        if (proxy != null) {
            urlConnection = url.openConnection(proxy);
            if (proxyUser != null && proxyPass != null) {
                final String password = proxyUser + ":" + proxyPass;
                final String authString = "Basic " + XMLUtils.encodeToString(password.getBytes(StandardCharsets.ISO_8859_1));
                urlConnection.setRequestProperty("Proxy-Authorization", authString);
            }
        }
        else {
            urlConnection = url.openConnection();
        }
        return urlConnection;
    }
    
    @Override
    public boolean engineCanResolveURI(final ResourceResolverContext context) {
        if (context.uriToResolve == null) {
            ResolverDirectHTTP.LOG.debug("quick fail, uri == null");
            return false;
        }
        if (context.uriToResolve.isEmpty() || context.uriToResolve.charAt(0) == '#') {
            ResolverDirectHTTP.LOG.debug("quick fail for empty URIs and local ones");
            return false;
        }
        ResolverDirectHTTP.LOG.debug("I was asked whether I can resolve {}", (Object)context.uriToResolve);
        if (context.uriToResolve.startsWith("http:") || (context.baseUri != null && context.baseUri.startsWith("http:"))) {
            ResolverDirectHTTP.LOG.debug("I state that I can resolve {}", (Object)context.uriToResolve);
            return true;
        }
        ResolverDirectHTTP.LOG.debug("I state that I can't resolve {}", (Object)context.uriToResolve);
        return false;
    }
    
    private static URI getNewURI(final String uri, final String baseURI) throws URISyntaxException {
        URI newUri = null;
        if (baseURI == null || "".equals(baseURI)) {
            newUri = new URI(uri);
        }
        else {
            newUri = new URI(baseURI).resolve(uri);
        }
        if (newUri.getFragment() != null) {
            return new URI(newUri.getScheme(), newUri.getSchemeSpecificPart(), null);
        }
        return newUri;
    }
    
    private String getProperty(final ResourceResolverContext context, final String propertyName) {
        if (this.resolverProperties.containsKey(propertyName)) {
            return this.resolverProperties.get(propertyName);
        }
        return context.getProperties().get(propertyName);
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ResolverDirectHTTP.class);
        properties = new String[] { "http.proxy.host", "http.proxy.port", "http.proxy.username", "http.proxy.password", "http.basic.username", "http.basic.password" };
    }
}
