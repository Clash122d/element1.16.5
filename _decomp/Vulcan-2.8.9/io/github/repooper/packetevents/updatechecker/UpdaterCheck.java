// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.updatechecker;

import java.net.URLConnection;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class UpdaterCheck
{
    public String Vulcan_I(final Object[] array) {
        try {
            final String vulcan_Q = this.Vulcan_Q(new Object[0]);
            final String str = "\"name\":";
            final int fromIndex = vulcan_Q.indexOf(str) + str.length();
            return vulcan_Q.substring(fromIndex + 1, vulcan_Q.indexOf(",", fromIndex) - 1);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private String Vulcan_Q(final Object[] array) {
        final URLConnection openConnection = new URL("https://api.github.com/repos/retrooper/packetevents/releases/latest").openConnection();
        openConnection.addRequestProperty("User-Agent", "Mozilla/4.0");
        final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openConnection.getInputStream()));
        final String line = bufferedReader.readLine();
        bufferedReader.close();
        return line;
    }
}
