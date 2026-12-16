// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http;

import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.IStatus;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Status;
import java.util.Iterator;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.sockets.SecureServerSocketFactory;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.StringTokenizer;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.threading.DefaultAsyncRunner;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.DefaultTempFileManagerFactory;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.sockets.DefaultServerSocketFactory;
import java.net.Socket;
import java.io.Closeable;
import javax.net.ssl.KeyManagerFactory;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.KeyManager;
import java.security.KeyStore;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Properties;
import java.net.URL;
import java.util.logging.Level;
import java.util.HashMap;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.ITempFileManager;
import de.Keyle.MyPet.util.nanohttpd.util.IFactory;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.threading.IAsyncRunner;
import java.util.List;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.response.Response;
import de.Keyle.MyPet.util.nanohttpd.util.IHandler;
import java.io.IOException;
import de.Keyle.MyPet.util.nanohttpd.util.IFactoryThrowing;
import java.net.ServerSocket;
import java.util.Map;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public abstract class NanoHTTPD
{
    public static final String CONTENT_DISPOSITION_REGEX = "([ |\t]*Content-Disposition[ |\t]*:)(.*)";
    public static final Pattern CONTENT_DISPOSITION_PATTERN;
    public static final String CONTENT_TYPE_REGEX = "([ |\t]*content-type[ |\t]*:)(.*)";
    public static final Pattern CONTENT_TYPE_PATTERN;
    public static final String CONTENT_DISPOSITION_ATTRIBUTE_REGEX = "[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]";
    public static final Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN;
    public static final int SOCKET_READ_TIMEOUT = 5000;
    public static final String MIME_PLAINTEXT = "text/plain";
    public static final String MIME_HTML = "text/html";
    private static final String QUERY_STRING_PARAMETER = "NanoHttpd.QUERY_STRING";
    public static final Logger LOG;
    protected static Map<String, String> MIME_TYPES;
    public final String hostname;
    public final int myPort;
    private volatile ServerSocket myServerSocket;
    private IFactoryThrowing<ServerSocket, IOException> serverSocketFactory;
    private Thread myThread;
    private IHandler<IHTTPSession, Response> httpHandler;
    protected List<IHandler<IHTTPSession, Response>> interceptors;
    protected IAsyncRunner asyncRunner;
    private IFactory<ITempFileManager> tempFileManagerFactory;
    
    public static Map<String, String> mimeTypes() {
        if (NanoHTTPD.MIME_TYPES == null) {
            loadMimeTypes(NanoHTTPD.MIME_TYPES = new HashMap<String, String>(), "META-INF/nanohttpd/default-mimetypes.properties");
            loadMimeTypes(NanoHTTPD.MIME_TYPES, "META-INF/nanohttpd/mimetypes.properties");
            if (NanoHTTPD.MIME_TYPES.isEmpty()) {
                NanoHTTPD.LOG.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return NanoHTTPD.MIME_TYPES;
    }
    
    private static void loadMimeTypes(final Map<String, String> result, final String resourceName) {
        try {
            final Enumeration<URL> resources = NanoHTTPD.class.getClassLoader().getResources(resourceName);
            while (resources.hasMoreElements()) {
                final URL url = resources.nextElement();
                final Properties properties = new Properties();
                InputStream stream = null;
                try {
                    stream = url.openStream();
                    properties.load(stream);
                }
                catch (final IOException e) {
                    NanoHTTPD.LOG.log(Level.SEVERE, "could not load mimetypes from " + url, e);
                }
                finally {
                    safeClose(stream);
                }
                result.putAll((Map<? extends String, ? extends String>)properties);
            }
        }
        catch (final IOException e2) {
            NanoHTTPD.LOG.log(Level.INFO, "no mime types available at " + resourceName);
        }
    }
    
    public static SSLServerSocketFactory makeSSLSocketFactory(final KeyStore loadedKeyStore, final KeyManager[] keyManagers) throws IOException {
        SSLServerSocketFactory res = null;
        try {
            final TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(loadedKeyStore);
            final SSLContext ctx = SSLContext.getInstance("TLS");
            ctx.init(keyManagers, trustManagerFactory.getTrustManagers(), null);
            res = ctx.getServerSocketFactory();
        }
        catch (final Exception e) {
            throw new IOException(e.getMessage());
        }
        return res;
    }
    
    public static SSLServerSocketFactory makeSSLSocketFactory(final KeyStore loadedKeyStore, final KeyManagerFactory loadedKeyFactory) throws IOException {
        try {
            return makeSSLSocketFactory(loadedKeyStore, loadedKeyFactory.getKeyManagers());
        }
        catch (final Exception e) {
            throw new IOException(e.getMessage());
        }
    }
    
    public static SSLServerSocketFactory makeSSLSocketFactory(final String keyAndTrustStoreClasspathPath, final char[] passphrase) throws IOException {
        try {
            final KeyStore keystore = KeyStore.getInstance(KeyStore.getDefaultType());
            final InputStream keystoreStream = NanoHTTPD.class.getResourceAsStream(keyAndTrustStoreClasspathPath);
            if (keystoreStream == null) {
                throw new IOException("Unable to load keystore from classpath: " + keyAndTrustStoreClasspathPath);
            }
            keystore.load(keystoreStream, passphrase);
            final KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keystore, passphrase);
            return makeSSLSocketFactory(keystore, keyManagerFactory);
        }
        catch (final Exception e) {
            throw new IOException(e.getMessage());
        }
    }
    
    public static String getMimeTypeForFile(final String uri) {
        final int dot = uri.lastIndexOf(46);
        String mime = null;
        if (dot >= 0) {
            mime = mimeTypes().get(uri.substring(dot + 1).toLowerCase());
        }
        return (mime == null) ? "application/octet-stream" : mime;
    }
    
    public static final void safeClose(final Object closeable) {
        try {
            if (closeable != null) {
                if (closeable instanceof Closeable) {
                    ((Closeable)closeable).close();
                }
                else if (closeable instanceof Socket) {
                    ((Socket)closeable).close();
                }
                else {
                    if (!(closeable instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket)closeable).close();
                }
            }
        }
        catch (final IOException e) {
            NanoHTTPD.LOG.log(Level.SEVERE, "Could not close", e);
        }
    }
    
    public ServerSocket getMyServerSocket() {
        return this.myServerSocket;
    }
    
    public NanoHTTPD(final int port) {
        this(null, port);
    }
    
    public NanoHTTPD(final String hostname, final int port) {
        this.serverSocketFactory = new DefaultServerSocketFactory();
        this.interceptors = new ArrayList<IHandler<IHTTPSession, Response>>(4);
        this.hostname = hostname;
        this.myPort = port;
        this.setTempFileManagerFactory(new DefaultTempFileManagerFactory());
        this.setAsyncRunner(new DefaultAsyncRunner());
        this.httpHandler = new IHandler<IHTTPSession, Response>() {
            @Override
            public Response handle(final IHTTPSession input) {
                return NanoHTTPD.this.serve(input);
            }
        };
    }
    
    public void setHTTPHandler(final IHandler<IHTTPSession, Response> handler) {
        this.httpHandler = handler;
    }
    
    public void addHTTPInterceptor(final IHandler<IHTTPSession, Response> interceptor) {
        this.interceptors.add(interceptor);
    }
    
    public synchronized void closeAllConnections() {
        this.stop();
    }
    
    protected ClientHandler createClientHandler(final Socket finalAccept, final InputStream inputStream) {
        return new ClientHandler(this, inputStream, finalAccept);
    }
    
    protected ServerRunnable createServerRunnable(final int timeout) {
        return new ServerRunnable(this, timeout);
    }
    
    protected static Map<String, List<String>> decodeParameters(final Map<String, String> parms) {
        return decodeParameters(parms.get("NanoHttpd.QUERY_STRING"));
    }
    
    protected static Map<String, List<String>> decodeParameters(final String queryString) {
        final Map<String, List<String>> parms = new HashMap<String, List<String>>();
        if (queryString != null) {
            final StringTokenizer st = new StringTokenizer(queryString, "&");
            while (st.hasMoreTokens()) {
                final String e = st.nextToken();
                final int sep = e.indexOf(61);
                final String propertyName = (sep >= 0) ? decodePercent(e.substring(0, sep)).trim() : decodePercent(e).trim();
                if (!parms.containsKey(propertyName)) {
                    parms.put(propertyName, new ArrayList<String>());
                }
                final String propertyValue = (sep >= 0) ? decodePercent(e.substring(sep + 1)) : null;
                if (propertyValue != null) {
                    parms.get(propertyName).add(propertyValue);
                }
            }
        }
        return parms;
    }
    
    public static String decodePercent(final String str) {
        String decoded = null;
        try {
            decoded = URLDecoder.decode(str, "UTF8");
        }
        catch (final UnsupportedEncodingException ignored) {
            NanoHTTPD.LOG.log(Level.WARNING, "Encoding not supported, ignored", ignored);
        }
        return decoded;
    }
    
    public final int getListeningPort() {
        return (this.myServerSocket == null) ? -1 : this.myServerSocket.getLocalPort();
    }
    
    public final boolean isAlive() {
        return this.wasStarted() && !this.myServerSocket.isClosed() && this.myThread.isAlive();
    }
    
    public IFactoryThrowing<ServerSocket, IOException> getServerSocketFactory() {
        return this.serverSocketFactory;
    }
    
    public void setServerSocketFactory(final IFactoryThrowing<ServerSocket, IOException> serverSocketFactory) {
        this.serverSocketFactory = serverSocketFactory;
    }
    
    public String getHostname() {
        return this.hostname;
    }
    
    public IFactory<ITempFileManager> getTempFileManagerFactory() {
        return this.tempFileManagerFactory;
    }
    
    public void makeSecure(final SSLServerSocketFactory sslServerSocketFactory, final String[] sslProtocols) {
        this.serverSocketFactory = new SecureServerSocketFactory(sslServerSocketFactory, sslProtocols);
    }
    
    public Response handle(final IHTTPSession session) {
        for (final IHandler<IHTTPSession, Response> interceptor : this.interceptors) {
            final Response response = interceptor.handle(session);
            if (response != null) {
                return response;
            }
        }
        return this.httpHandler.handle(session);
    }
    
    @Deprecated
    protected Response serve(final IHTTPSession session) {
        return Response.newFixedLengthResponse(Status.NOT_FOUND, "text/plain", "Not Found");
    }
    
    public void setAsyncRunner(final IAsyncRunner asyncRunner) {
        this.asyncRunner = asyncRunner;
    }
    
    public void setTempFileManagerFactory(final IFactory<ITempFileManager> tempFileManagerFactory) {
        this.tempFileManagerFactory = tempFileManagerFactory;
    }
    
    public void start() throws IOException {
        this.start(5000);
    }
    
    public void start(final int timeout) throws IOException {
        this.start(timeout, true);
    }
    
    public void start(final int timeout, final boolean daemon) throws IOException {
        (this.myServerSocket = this.getServerSocketFactory().create()).setReuseAddress(true);
        final ServerRunnable serverRunnable = this.createServerRunnable(timeout);
        (this.myThread = new Thread(serverRunnable)).setDaemon(daemon);
        this.myThread.setName("NanoHttpd Main Listener");
        this.myThread.start();
        while (!serverRunnable.hasBinded() && serverRunnable.getBindException() == null) {
            try {
                Thread.sleep(10L);
            }
            catch (final Throwable t) {}
        }
        if (serverRunnable.getBindException() != null) {
            throw serverRunnable.getBindException();
        }
    }
    
    public void stop() {
        try {
            safeClose(this.myServerSocket);
            this.asyncRunner.closeAll();
            if (this.myThread != null) {
                this.myThread.join();
            }
        }
        catch (final Exception e) {
            NanoHTTPD.LOG.log(Level.SEVERE, "Could not stop all connections", e);
        }
    }
    
    public final boolean wasStarted() {
        return this.myServerSocket != null && this.myThread != null;
    }
    
    static {
        CONTENT_DISPOSITION_PATTERN = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
        CONTENT_TYPE_PATTERN = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
        CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
        LOG = Logger.getLogger(NanoHTTPD.class.getName());
    }
    
    public static final class ResponseException extends Exception
    {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Status status;
        
        public ResponseException(final Status status, final String message) {
            super(message);
            this.status = status;
        }
        
        public ResponseException(final Status status, final String message, final Exception e) {
            super(message, e);
            this.status = status;
        }
        
        public Status getStatus() {
            return this.status;
        }
    }
}
