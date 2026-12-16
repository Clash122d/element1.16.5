// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.util;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URL;

public final class Connections
{
    private static final String SLIMJAR_USER_AGENT = "SlimjarApplication/* URLDependencyDownloader";
    
    private Connections() {
    }
    
    public static URLConnection createDownloadConnection(final URL url) throws IOException {
        final URLConnection connection = url.openConnection();
        if (connection instanceof HttpURLConnection) {
            final HttpURLConnection httpConnection = (HttpURLConnection)connection;
            connection.addRequestProperty("User-Agent", "SlimjarApplication/* URLDependencyDownloader");
            final int responseCode = httpConnection.getResponseCode();
            if (responseCode != 200) {
                throw new IOException("Could not download from" + url);
            }
        }
        return connection;
    }
    
    public static void tryDisconnect(final URLConnection urlConnection) {
        if (urlConnection instanceof HttpURLConnection) {
            ((HttpURLConnection)urlConnection).disconnect();
        }
    }
}
