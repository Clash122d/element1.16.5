// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.handler;

import java.security.KeyStoreException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.net.ssl.SSLEngine;
import io.netty.handler.ssl.SslContext;
import java.io.InputStream;
import java.security.KeyStore;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisConnection;
import io.netty.handler.ssl.SslHandshakeCompletionEvent;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.ssl.SslHandler;
import io.netty.util.NetUtil;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.config.SslVerificationMode;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;
import java.util.Arrays;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.SslProvider;
import io.netty.channel.ChannelHandler;
import io.netty.channel.group.ChannelGroup;
import io.netty.bootstrap.Bootstrap;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClientConfig;
import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;

public class RedisChannelInitializer extends ChannelInitializer<Channel>
{
    private final RedisClientConfig config;
    private final RedisClient redisClient;
    private final Type type;
    private final ConnectionWatchdog connectionWatchdog;
    private final PingConnectionHandler pingConnectionHandler;
    
    public RedisChannelInitializer(final Bootstrap bootstrap, final RedisClientConfig config, final RedisClient redisClient, final ChannelGroup channels, final Type type) {
        this.config = config;
        this.redisClient = redisClient;
        this.type = type;
        if (config.getPingConnectionInterval() > 0) {
            this.pingConnectionHandler = new PingConnectionHandler(config);
        }
        else {
            this.pingConnectionHandler = null;
        }
        this.connectionWatchdog = new ConnectionWatchdog(bootstrap, channels, config.getTimer());
    }
    
    protected void initChannel(final Channel ch) throws Exception {
        this.initSsl(this.config, ch);
        if (this.type == Type.PLAIN) {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new RedisConnectionHandler(this.redisClient) });
        }
        else {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new RedisPubSubConnectionHandler(this.redisClient) });
        }
        ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)this.connectionWatchdog, (ChannelHandler)new CommandEncoder(this.config.getCommandMapper()), (ChannelHandler)CommandBatchEncoder.INSTANCE });
        if (this.type == Type.PLAIN) {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new CommandsQueue() });
        }
        else {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new CommandsQueuePubSub() });
        }
        if (this.pingConnectionHandler != null) {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)this.pingConnectionHandler });
        }
        if (this.type == Type.PLAIN) {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new CommandDecoder(this.config.getAddress().getScheme()) });
        }
        else {
            ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new CommandPubSubDecoder(this.config) });
        }
        ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new ErrorsLoggingHandler() });
        this.config.getNettyHook().afterChannelInitialization(ch);
    }
    
    private void initSsl(final RedisClientConfig config, final Channel ch) throws GeneralSecurityException, IOException {
        if (!config.getAddress().isSsl()) {
            return;
        }
        SslProvider provided = SslProvider.JDK;
        if (config.getSslProvider() == ru.elementcraft.commons.__libraries__.org.redisson.config.SslProvider.OPENSSL) {
            provided = SslProvider.OPENSSL;
        }
        final SslContextBuilder sslContextBuilder = SslContextBuilder.forClient().sslProvider(provided).keyStoreType(config.getSslKeystoreType());
        sslContextBuilder.protocols(config.getSslProtocols());
        if (config.getSslCiphers() != null) {
            sslContextBuilder.ciphers((Iterable)Arrays.asList(config.getSslCiphers()));
        }
        if (config.getSslTruststore() != null) {
            final KeyStore keyStore = this.getKeyStore(config);
            final InputStream stream = config.getSslTruststore().openStream();
            try {
                char[] password = null;
                if (config.getSslTruststorePassword() != null) {
                    password = config.getSslTruststorePassword().toCharArray();
                }
                keyStore.load(stream, password);
            }
            finally {
                stream.close();
            }
            final TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);
            sslContextBuilder.trustManager(trustManagerFactory);
        }
        if (config.getSslTrustManagerFactory() != null) {
            sslContextBuilder.trustManager(config.getSslTrustManagerFactory());
        }
        if (config.getSslKeystore() != null) {
            final KeyStore keyStore = this.getKeyStore(config);
            final InputStream stream = config.getSslKeystore().openStream();
            char[] password = null;
            if (config.getSslKeystorePassword() != null) {
                password = config.getSslKeystorePassword().toCharArray();
            }
            try {
                keyStore.load(stream, password);
            }
            finally {
                stream.close();
            }
            final KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keyStore, password);
            sslContextBuilder.keyManager(keyManagerFactory);
        }
        if (config.getSslKeyManagerFactory() != null) {
            sslContextBuilder.keyManager(config.getSslKeyManagerFactory());
        }
        final SSLParameters sslParams = new SSLParameters();
        if (config.getSslVerificationMode() == SslVerificationMode.STRICT) {
            sslParams.setEndpointIdentificationAlgorithm("HTTPS");
        }
        else if (config.getSslVerificationMode() == SslVerificationMode.CA_ONLY) {
            sslParams.setEndpointIdentificationAlgorithm("");
        }
        else if (config.getSslTruststore() == null) {
            sslContextBuilder.trustManager(InsecureTrustManagerFactory.INSTANCE);
        }
        final SslContext sslContext = sslContextBuilder.build();
        String hostname = config.getSslHostname();
        if (hostname == null || NetUtil.createByteArrayFromIpAddressString(hostname) != null) {
            hostname = config.getAddress().getHost();
        }
        final SSLEngine sslEngine = sslContext.newEngine(ch.alloc(), hostname, config.getAddress().getPort());
        sslEngine.setSSLParameters(sslParams);
        final SslHandler sslHandler = new SslHandler(sslEngine);
        ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)sslHandler });
        ch.pipeline().addLast(new ChannelHandler[] { (ChannelHandler)new ChannelInboundHandlerAdapter() {
                volatile boolean sslInitDone;
                
                public void channelActive(final ChannelHandlerContext ctx) throws Exception {
                    if (this.sslInitDone) {
                        super.channelActive(ctx);
                    }
                }
                
                public void userEventTriggered(final ChannelHandlerContext ctx, final Object evt) throws Exception {
                    if (!this.sslInitDone && evt instanceof SslHandshakeCompletionEvent) {
                        final SslHandshakeCompletionEvent e = (SslHandshakeCompletionEvent)evt;
                        if (e.isSuccess()) {
                            this.sslInitDone = true;
                            ctx.fireChannelActive();
                        }
                        else {
                            final RedisConnection connection = RedisConnection.getFrom(ctx.channel());
                            connection.closeAsync();
                            connection.getConnectionPromise().completeExceptionally(e.cause());
                        }
                    }
                    super.userEventTriggered(ctx, evt);
                }
            } });
    }
    
    private KeyStore getKeyStore(final RedisClientConfig config) throws KeyStoreException {
        if (config.getSslKeystoreType() != null) {
            return KeyStore.getInstance(config.getSslKeystoreType());
        }
        return KeyStore.getInstance(KeyStore.getDefaultType());
    }
    
    public enum Type
    {
        PUBSUB, 
        PLAIN;
    }
}
