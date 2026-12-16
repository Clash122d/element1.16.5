// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.HashMap;
import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import de.Keyle.MyPet.util.sentry.buffer.DiskBuffer;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.util.Collection;
import de.Keyle.MyPet.util.sentry.marshaller.json.JsonMarshaller;
import de.Keyle.MyPet.util.sentry.event.interfaces.HttpInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.HttpInterfaceBinding;
import de.Keyle.MyPet.util.sentry.marshaller.json.DebugMetaInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.DebugMetaInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.UserInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.UserInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.MessageInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.MessageInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.ExceptionInterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.ExceptionInterface;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.InterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.StackTraceInterface;
import de.Keyle.MyPet.util.sentry.marshaller.json.StackTraceInterfaceBinding;
import java.io.OutputStream;
import de.Keyle.MyPet.util.sentry.connection.OutputStreamConnection;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;
import de.Keyle.MyPet.util.sentry.connection.EventSampler;
import java.net.URL;
import de.Keyle.MyPet.util.sentry.connection.RandomEventSampler;
import java.net.Authenticator;
import de.Keyle.MyPet.util.sentry.connection.ProxyAuthenticator;
import java.net.SocketAddress;
import java.net.Proxy;
import java.net.InetSocketAddress;
import de.Keyle.MyPet.util.sentry.connection.HttpConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.BlockingDeque;
import de.Keyle.MyPet.util.sentry.connection.AsyncConnection;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.LinkedBlockingDeque;
import de.Keyle.MyPet.util.sentry.buffer.Buffer;
import de.Keyle.MyPet.util.sentry.connection.BufferedConnection;
import java.util.Set;
import java.util.Iterator;
import de.Keyle.MyPet.util.sentry.jvmti.FrameCache;
import de.Keyle.MyPet.util.sentry.context.ContextManager;
import de.Keyle.MyPet.util.sentry.connection.Connection;
import de.Keyle.MyPet.util.sentry.context.ThreadLocalContextManager;
import de.Keyle.MyPet.util.sentry.connection.NoopConnection;
import de.Keyle.MyPet.util.sentry.event.helper.ContextBuilderHelper;
import de.Keyle.MyPet.util.sentry.event.helper.EventBuilderHelper;
import de.Keyle.MyPet.util.sentry.event.helper.HttpEventBuilderHelper;
import de.Keyle.MyPet.util.sentry.dsn.Dsn;
import de.Keyle.MyPet.util.sentry.config.Lookup;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.Map;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class DefaultSentryClientFactory extends SentryClientFactory
{
    public static final String NAIVE_PROTOCOL = "naive";
    public static final String COMPRESSION_OPTION = "compression";
    public static final String MAX_MESSAGE_LENGTH_OPTION = "maxmessagelength";
    public static final String CONNECTION_TIMEOUT_OPTION = "timeout";
    public static final int CONNECTION_TIMEOUT_DEFAULT;
    public static final String READ_TIMEOUT_OPTION = "readtimeout";
    public static final int READ_TIMEOUT_DEFAULT;
    public static final String BUFFER_ENABLED_OPTION = "buffer.enabled";
    public static final boolean BUFFER_ENABLED_DEFAULT = true;
    public static final String BUFFER_DIR_OPTION = "buffer.dir";
    public static final String BUFFER_SIZE_OPTION = "buffer.size";
    public static final int BUFFER_SIZE_DEFAULT = 10;
    public static final String BUFFER_FLUSHTIME_OPTION = "buffer.flushtime";
    public static final long BUFFER_FLUSHTIME_DEFAULT = 60000L;
    public static final String BUFFER_GRACEFUL_SHUTDOWN_OPTION = "buffer.gracefulshutdown";
    public static final String BUFFER_SHUTDOWN_TIMEOUT_OPTION = "buffer.shutdowntimeout";
    public static final long BUFFER_SHUTDOWN_TIMEOUT_DEFAULT;
    public static final String ASYNC_OPTION = "async";
    public static final String ASYNC_GRACEFUL_SHUTDOWN_OPTION = "async.gracefulshutdown";
    public static final String ASYNC_THREADS_OPTION = "async.threads";
    public static final String ASYNC_PRIORITY_OPTION = "async.priority";
    public static final String ASYNC_QUEUE_SIZE_OPTION = "async.queuesize";
    public static final String ASYNC_QUEUE_OVERFLOW_OPTION = "async.queue.overflow";
    public static final String ASYNC_QUEUE_DISCARDOLD = "discardold";
    public static final String ASYNC_QUEUE_DISCARDNEW = "discardnew";
    public static final String ASYNC_QUEUE_SYNC = "sync";
    public static final String ASYNC_QUEUE_OVERFLOW_DEFAULT = "discardold";
    public static final String ASYNC_SHUTDOWN_TIMEOUT_OPTION = "async.shutdowntimeout";
    public static final long ASYNC_SHUTDOWN_TIMEOUT_DEFAULT;
    public static final String IN_APP_FRAMES_OPTION = "stacktrace.app.packages";
    public static final String HIDE_COMMON_FRAMES_OPTION = "stacktrace.hidecommon";
    public static final String SAMPLE_RATE_OPTION = "sample.rate";
    public static final String HTTP_PROXY_HOST_OPTION = "http.proxy.host";
    public static final String HTTP_PROXY_PORT_OPTION = "http.proxy.port";
    public static final String HTTP_PROXY_USER_OPTION = "http.proxy.user";
    public static final String HTTP_PROXY_PASS_OPTION = "http.proxy.password";
    public static final int QUEUE_SIZE_DEFAULT = 50;
    public static final int HTTP_PROXY_PORT_DEFAULT = 80;
    public static final String RELEASE_OPTION = "release";
    public static final String DIST_OPTION = "dist";
    public static final String ENVIRONMENT_OPTION = "environment";
    public static final String SERVERNAME_OPTION = "servername";
    public static final String TAGS_OPTION = "tags";
    @Deprecated
    public static final String EXTRATAGS_OPTION = "extratags";
    public static final String MDCTAGS_OPTION = "mdctags";
    public static final String EXTRA_OPTION = "extra";
    public static final String UNCAUGHT_HANDLER_ENABLED_OPTION = "uncaught.handler.enabled";
    private static final Logger logger;
    private static final String FALSE;
    private static final Map<String, RejectedExecutionHandler> REJECT_EXECUTION_HANDLERS;
    
    public DefaultSentryClientFactory() {
        this(Lookup.getDefault());
    }
    
    public DefaultSentryClientFactory(final Lookup lookup) {
        super(lookup);
    }
    
    @Override
    public SentryClient createSentryClient(final Dsn dsn) {
        try {
            final SentryClient sentryClient = new SentryClient(this.createConnection(dsn), this.getContextManager(dsn));
            try {
                Class.forName("javax.servlet.ServletRequestListener", false, this.getClass().getClassLoader());
                sentryClient.addBuilderHelper(new HttpEventBuilderHelper());
            }
            catch (final ClassNotFoundException e) {
                DefaultSentryClientFactory.logger.debug("The current environment doesn't provide access to servlets, or provides an unsupported version.");
            }
            sentryClient.addBuilderHelper(new ContextBuilderHelper(sentryClient));
            return this.configureSentryClient(sentryClient, dsn);
        }
        catch (final RuntimeException e2) {
            DefaultSentryClientFactory.logger.error("Failed to initialize sentry, falling back to no-op client", e2);
            return new SentryClient(new NoopConnection(), new ThreadLocalContextManager());
        }
    }
    
    protected SentryClient configureSentryClient(final SentryClient sentryClient, final Dsn dsn) {
        final String release = this.getRelease(dsn);
        if (release != null) {
            sentryClient.setRelease(release);
        }
        final String dist = this.getDist(dsn);
        if (dist != null) {
            sentryClient.setDist(dist);
        }
        final String environment = this.getEnvironment(dsn);
        if (environment != null) {
            sentryClient.setEnvironment(environment);
        }
        final String serverName = this.getServerName(dsn);
        if (serverName != null) {
            sentryClient.setServerName(serverName);
        }
        final Map<String, String> tags = this.getTags(dsn);
        if (!tags.isEmpty()) {
            for (final Map.Entry<String, String> tagEntry : tags.entrySet()) {
                sentryClient.addTag(tagEntry.getKey(), tagEntry.getValue());
            }
        }
        final Set<String> mdcTags = this.getMdcTags(dsn);
        if (!mdcTags.isEmpty()) {
            for (final String mdcTag : mdcTags) {
                sentryClient.addMdcTag(mdcTag);
            }
        }
        final Map<String, String> extra = this.getExtra(dsn);
        if (!extra.isEmpty()) {
            for (final Map.Entry<String, String> extraEntry : extra.entrySet()) {
                sentryClient.addExtra(extraEntry.getKey(), extraEntry.getValue());
            }
        }
        if (this.getUncaughtHandlerEnabled(dsn)) {
            sentryClient.setupUncaughtExceptionHandler();
        }
        for (final String inAppPackage : this.getInAppFrames(dsn)) {
            FrameCache.addAppPackage(inAppPackage);
        }
        return sentryClient;
    }
    
    protected Connection createConnection(final Dsn dsn) {
        final String protocol = dsn.getProtocol();
        Connection connection;
        if (protocol.equalsIgnoreCase("http") || protocol.equalsIgnoreCase("https")) {
            DefaultSentryClientFactory.logger.debug("Using an {} connection to Sentry.", protocol.toUpperCase());
            connection = this.createHttpConnection(dsn);
        }
        else if (protocol.equalsIgnoreCase("out")) {
            DefaultSentryClientFactory.logger.debug("Using StdOut to send events.");
            connection = this.createStdOutConnection(dsn);
        }
        else {
            if (!protocol.equalsIgnoreCase("noop")) {
                throw new IllegalStateException("Couldn't create a connection for the protocol '" + protocol + "'");
            }
            DefaultSentryClientFactory.logger.debug("Using noop to send events.");
            connection = new NoopConnection();
        }
        BufferedConnection bufferedConnection = null;
        if (this.getBufferEnabled(dsn)) {
            final Buffer eventBuffer = this.getBuffer(dsn);
            if (eventBuffer != null) {
                final long flushtime = this.getBufferFlushtime(dsn);
                final boolean gracefulShutdown = this.getBufferedConnectionGracefulShutdownEnabled(dsn);
                final Long shutdownTimeout = this.getBufferedConnectionShutdownTimeout(dsn);
                bufferedConnection = (BufferedConnection)(connection = new BufferedConnection(connection, eventBuffer, flushtime, gracefulShutdown, shutdownTimeout));
            }
        }
        if (this.getAsyncEnabled(dsn)) {
            connection = this.createAsyncConnection(dsn, connection);
        }
        if (bufferedConnection != null) {
            connection = bufferedConnection.wrapConnectionWithBufferWriter(connection);
        }
        return connection;
    }
    
    protected Connection createAsyncConnection(final Dsn dsn, final Connection connection) {
        final int maxThreads = this.getAsyncThreads(dsn);
        final int priority = this.getAsyncPriority(dsn);
        final int queueSize = this.getAsyncQueueSize(dsn);
        BlockingDeque<Runnable> queue;
        if (queueSize == -1) {
            queue = new LinkedBlockingDeque<Runnable>();
        }
        else {
            queue = new LinkedBlockingDeque<Runnable>(queueSize);
        }
        final ExecutorService executorService = new ThreadPoolExecutor(maxThreads, maxThreads, 0L, TimeUnit.MILLISECONDS, queue, new DaemonThreadFactory(priority), this.getRejectedExecutionHandler(dsn));
        final boolean gracefulShutdown = this.getAsyncGracefulShutdownEnabled(dsn);
        final long shutdownTimeout = this.getAsyncShutdownTimeout(dsn);
        return new AsyncConnection(connection, executorService, gracefulShutdown, shutdownTimeout);
    }
    
    protected Connection createHttpConnection(final Dsn dsn) {
        final URL sentryApiUrl = HttpConnection.getSentryApiUrl(dsn.getUri(), dsn.getProjectId());
        final String proxyHost = this.getProxyHost(dsn);
        final String proxyUser = this.getProxyUser(dsn);
        final String proxyPass = this.getProxyPass(dsn);
        final int proxyPort = this.getProxyPort(dsn);
        Proxy proxy = null;
        if (proxyHost != null) {
            final InetSocketAddress proxyAddr = new InetSocketAddress(proxyHost, proxyPort);
            proxy = new Proxy(Proxy.Type.HTTP, proxyAddr);
            if (proxyUser != null && proxyPass != null) {
                Authenticator.setDefault(new ProxyAuthenticator(proxyUser, proxyPass));
            }
        }
        final Double sampleRate = this.getSampleRate(dsn);
        EventSampler eventSampler = null;
        if (sampleRate != null) {
            eventSampler = new RandomEventSampler(sampleRate);
        }
        final HttpConnection httpConnection = new HttpConnection(sentryApiUrl, dsn.getPublicKey(), dsn.getSecretKey(), proxy, eventSampler);
        final Marshaller marshaller = this.createMarshaller(dsn);
        httpConnection.setMarshaller(marshaller);
        final int timeout = this.getTimeout(dsn);
        httpConnection.setConnectionTimeout(timeout);
        final int readTimeout = this.getReadTimeout(dsn);
        httpConnection.setReadTimeout(readTimeout);
        final boolean bypassSecurityEnabled = this.getBypassSecurityEnabled(dsn);
        httpConnection.setBypassSecurity(bypassSecurityEnabled);
        return httpConnection;
    }
    
    protected Connection createStdOutConnection(final Dsn dsn) {
        final OutputStreamConnection stdOutConnection = new OutputStreamConnection(System.out);
        stdOutConnection.setMarshaller(this.createMarshaller(dsn));
        return stdOutConnection;
    }
    
    protected Marshaller createMarshaller(final Dsn dsn) {
        final int maxMessageLength = this.getMaxMessageLength(dsn);
        final JsonMarshaller marshaller = this.createJsonMarshaller(maxMessageLength);
        final StackTraceInterfaceBinding stackTraceBinding = new StackTraceInterfaceBinding();
        stackTraceBinding.setRemoveCommonFramesWithEnclosing(this.getHideCommonFramesEnabled(dsn));
        stackTraceBinding.setInAppFrames(this.getInAppFrames(dsn));
        marshaller.addInterfaceBinding(StackTraceInterface.class, (InterfaceBinding<SentryInterface>)stackTraceBinding);
        marshaller.addInterfaceBinding(ExceptionInterface.class, (InterfaceBinding<SentryInterface>)new ExceptionInterfaceBinding(stackTraceBinding));
        marshaller.addInterfaceBinding(MessageInterface.class, (InterfaceBinding<SentryInterface>)new MessageInterfaceBinding(maxMessageLength));
        marshaller.addInterfaceBinding(UserInterface.class, (InterfaceBinding<SentryInterface>)new UserInterfaceBinding());
        marshaller.addInterfaceBinding(DebugMetaInterface.class, (InterfaceBinding<SentryInterface>)new DebugMetaInterfaceBinding());
        final HttpInterfaceBinding httpBinding = new HttpInterfaceBinding();
        marshaller.addInterfaceBinding(HttpInterface.class, (InterfaceBinding<SentryInterface>)httpBinding);
        marshaller.setCompression(this.getCompressionEnabled(dsn));
        return marshaller;
    }
    
    protected JsonMarshaller createJsonMarshaller(final int maxMessageLength) {
        return new JsonMarshaller(maxMessageLength);
    }
    
    protected ContextManager getContextManager(final Dsn dsn) {
        return new ThreadLocalContextManager();
    }
    
    protected Collection<String> getInAppFrames(final Dsn dsn) {
        final String inAppFramesOption = this.lookup.get("stacktrace.app.packages", dsn);
        if (Util.isNullOrEmpty(inAppFramesOption)) {
            if (inAppFramesOption == null) {
                DefaultSentryClientFactory.logger.warn("No 'stacktrace.app.packages' was configured, this option is highly recommended as it affects stacktrace grouping and display on Sentry. See documentation: https://docs.sentry.io/clients/java/config/#in-application-stack-frames");
            }
            return (Collection<String>)Collections.emptyList();
        }
        final List<String> inAppPackages = new ArrayList<String>();
        for (final String inAppPackage : inAppFramesOption.split(",")) {
            if (!inAppPackage.trim().equals("")) {
                inAppPackages.add(inAppPackage);
            }
        }
        return inAppPackages;
    }
    
    protected boolean getAsyncEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("async", dsn));
    }
    
    protected RejectedExecutionHandler getRejectedExecutionHandler(final Dsn dsn) {
        String overflowName = "discardold";
        final String asyncQueueOverflowOption = this.lookup.get("async.queue.overflow", dsn);
        if (!Util.isNullOrEmpty(asyncQueueOverflowOption)) {
            overflowName = asyncQueueOverflowOption.toLowerCase();
        }
        final RejectedExecutionHandler handler = DefaultSentryClientFactory.REJECT_EXECUTION_HANDLERS.get(overflowName);
        if (handler == null) {
            final String options = Arrays.toString(DefaultSentryClientFactory.REJECT_EXECUTION_HANDLERS.keySet().toArray());
            throw new RuntimeException("RejectedExecutionHandler not found: '" + overflowName + "', valid choices are: " + options);
        }
        return handler;
    }
    
    protected long getBufferedConnectionShutdownTimeout(final Dsn dsn) {
        return Util.parseLong(this.lookup.get("buffer.shutdowntimeout", dsn), DefaultSentryClientFactory.BUFFER_SHUTDOWN_TIMEOUT_DEFAULT);
    }
    
    protected boolean getBufferedConnectionGracefulShutdownEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("buffer.gracefulshutdown", dsn));
    }
    
    protected long getBufferFlushtime(final Dsn dsn) {
        return Util.parseLong(this.lookup.get("buffer.flushtime", dsn), 60000L);
    }
    
    protected long getAsyncShutdownTimeout(final Dsn dsn) {
        return Util.parseLong(this.lookup.get("async.shutdowntimeout", dsn), DefaultSentryClientFactory.ASYNC_SHUTDOWN_TIMEOUT_DEFAULT);
    }
    
    protected boolean getAsyncGracefulShutdownEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("async.gracefulshutdown", dsn));
    }
    
    protected int getAsyncQueueSize(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("async.queuesize", dsn), 50);
    }
    
    protected int getAsyncPriority(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("async.priority", dsn), 1);
    }
    
    protected int getAsyncThreads(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("async.threads", dsn), Runtime.getRuntime().availableProcessors());
    }
    
    protected boolean getBypassSecurityEnabled(final Dsn dsn) {
        return dsn.getProtocolSettings().contains("naive");
    }
    
    protected Double getSampleRate(final Dsn dsn) {
        return Util.parseDouble(this.lookup.get("sample.rate", dsn), null);
    }
    
    protected int getProxyPort(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("http.proxy.port", dsn), 80);
    }
    
    protected String getProxyHost(final Dsn dsn) {
        return this.lookup.get("http.proxy.host", dsn);
    }
    
    protected String getProxyUser(final Dsn dsn) {
        return this.lookup.get("http.proxy.user", dsn);
    }
    
    protected String getProxyPass(final Dsn dsn) {
        return this.lookup.get("http.proxy.password", dsn);
    }
    
    protected String getRelease(final Dsn dsn) {
        return this.lookup.get("release", dsn);
    }
    
    protected String getDist(final Dsn dsn) {
        return this.lookup.get("dist", dsn);
    }
    
    protected String getEnvironment(final Dsn dsn) {
        return this.lookup.get("environment", dsn);
    }
    
    protected String getServerName(final Dsn dsn) {
        return this.lookup.get("servername", dsn);
    }
    
    protected Map<String, String> getTags(final Dsn dsn) {
        return Util.parseTags(this.lookup.get("tags", dsn));
    }
    
    @Deprecated
    protected Set<String> getExtraTags(final Dsn dsn) {
        return this.getMdcTags(dsn);
    }
    
    protected Set<String> getMdcTags(final Dsn dsn) {
        String val = this.lookup.get("mdctags", dsn);
        if (Util.isNullOrEmpty(val)) {
            val = this.lookup.get("extratags", dsn);
            if (!Util.isNullOrEmpty(val)) {
                DefaultSentryClientFactory.logger.warn("The 'extratags' option is deprecated, please use the 'mdctags' option instead.");
            }
        }
        return Util.parseMdcTags(val);
    }
    
    protected Map<String, String> getExtra(final Dsn dsn) {
        return Util.parseExtra(this.lookup.get("extra", dsn));
    }
    
    protected boolean getCompressionEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("compression", dsn));
    }
    
    protected boolean getHideCommonFramesEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("stacktrace.hidecommon", dsn));
    }
    
    protected int getMaxMessageLength(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("maxmessagelength", dsn), 1000);
    }
    
    protected int getTimeout(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("timeout", dsn), DefaultSentryClientFactory.CONNECTION_TIMEOUT_DEFAULT);
    }
    
    protected int getReadTimeout(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("readtimeout", dsn), DefaultSentryClientFactory.READ_TIMEOUT_DEFAULT);
    }
    
    protected boolean getBufferEnabled(final Dsn dsn) {
        final String bufferEnabled = this.lookup.get("buffer.enabled", dsn);
        return bufferEnabled == null || Boolean.parseBoolean(bufferEnabled);
    }
    
    protected Buffer getBuffer(final Dsn dsn) {
        final String bufferDir = this.lookup.get("buffer.dir", dsn);
        if (bufferDir != null) {
            return new DiskBuffer(new File(bufferDir), this.getBufferSize(dsn));
        }
        return null;
    }
    
    protected int getBufferSize(final Dsn dsn) {
        return Util.parseInteger(this.lookup.get("buffer.size", dsn), 10);
    }
    
    protected boolean getUncaughtHandlerEnabled(final Dsn dsn) {
        return !DefaultSentryClientFactory.FALSE.equalsIgnoreCase(this.lookup.get("uncaught.handler.enabled", dsn));
    }
    
    static {
        CONNECTION_TIMEOUT_DEFAULT = (int)TimeUnit.SECONDS.toMillis(1L);
        READ_TIMEOUT_DEFAULT = (int)TimeUnit.SECONDS.toMillis(5L);
        BUFFER_SHUTDOWN_TIMEOUT_DEFAULT = TimeUnit.SECONDS.toMillis(1L);
        ASYNC_SHUTDOWN_TIMEOUT_DEFAULT = TimeUnit.SECONDS.toMillis(1L);
        logger = LoggerFactory.getLogger(DefaultSentryClientFactory.class);
        FALSE = Boolean.FALSE.toString();
        (REJECT_EXECUTION_HANDLERS = new HashMap<String, RejectedExecutionHandler>()).put("sync", new ThreadPoolExecutor.CallerRunsPolicy());
        DefaultSentryClientFactory.REJECT_EXECUTION_HANDLERS.put("discardnew", new ThreadPoolExecutor.DiscardPolicy());
        DefaultSentryClientFactory.REJECT_EXECUTION_HANDLERS.put("discardold", new ThreadPoolExecutor.DiscardOldestPolicy());
    }
    
    protected static final class DaemonThreadFactory implements ThreadFactory
    {
        private static final AtomicInteger POOL_NUMBER;
        private final ThreadGroup group;
        private final AtomicInteger threadNumber;
        private final String namePrefix;
        private final int priority;
        
        private DaemonThreadFactory(final int priority) {
            this.threadNumber = new AtomicInteger(1);
            final SecurityManager s = System.getSecurityManager();
            this.group = ((s != null) ? s.getThreadGroup() : Thread.currentThread().getThreadGroup());
            this.namePrefix = "sentry-pool-" + DaemonThreadFactory.POOL_NUMBER.getAndIncrement() + "-thread-";
            this.priority = priority;
        }
        
        @Override
        public Thread newThread(final Runnable r) {
            final Thread t = new Thread(this.group, r, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (!t.isDaemon()) {
                t.setDaemon(true);
            }
            if (t.getPriority() != this.priority) {
                t.setPriority(this.priority);
            }
            return t;
        }
        
        static {
            POOL_NUMBER = new AtomicInteger(1);
        }
    }
}
