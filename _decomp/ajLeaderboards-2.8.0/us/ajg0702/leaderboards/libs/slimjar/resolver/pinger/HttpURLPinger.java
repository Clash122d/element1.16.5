// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.pinger;

import java.util.Arrays;
import us.ajg0702.leaderboards.libs.slimjar.logging.LogDispatcher;
import java.util.Locale;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.logging.ProcessLogger;

public final class HttpURLPinger implements URLPinger
{
    private static final ProcessLogger LOGGER;
    private static final String SLIMJAR_USER_AGENT = "SlimjarApplication/* URL Validation Ping";
    private static final Collection<String> SUPPORTED_PROTOCOLS;
    
    @Override
    public boolean ping(final URL url) {
        final String urlStr = url.toString();
        HttpURLPinger.LOGGER.debug("Pinging {0}", urlStr);
        if (!this.isSupported(url)) {
            HttpURLPinger.LOGGER.debug("Protocol not supported for {0}", url.toString());
            return false;
        }
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection)url.openConnection();
            connection.addRequestProperty("User-Agent", "SlimjarApplication/* URL Validation Ping");
            connection.connect();
            final boolean result = connection.getResponseCode() == 200;
            HttpURLPinger.LOGGER.debug("Ping {1} for {0}", url.toString(), result ? "successful" : "failed");
            return connection.getResponseCode() == 200;
        }
        catch (final IOException e) {
            HttpURLPinger.LOGGER.debug("Ping failed for {0}", url.toString());
            return false;
        }
        finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }
    
    @Override
    public boolean isSupported(final URL url) {
        final String protocol = url.getProtocol().toUpperCase(Locale.ENGLISH);
        return HttpURLPinger.SUPPORTED_PROTOCOLS.contains(protocol);
    }
    
    static {
        LOGGER = LogDispatcher.getMediatingLogger();
        SUPPORTED_PROTOCOLS = Arrays.asList("HTTP", "HTTPS");
    }
}
