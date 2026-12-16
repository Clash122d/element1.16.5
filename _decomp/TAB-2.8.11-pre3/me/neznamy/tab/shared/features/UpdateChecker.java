// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import me.neznamy.tab.shared.TAB;

public class UpdateChecker
{
    private final String currentRelease = "2.8.10";
    
    public UpdateChecker(final TAB tab) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final HttpURLConnection con = (HttpURLConnection)new URL("https://api.spigotmc.org/legacy/update.php?resource=57806").openConnection();
                    final BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
                    final String versionString = br.readLine();
                    br.close();
                    con.disconnect();
                    if (!versionString.equals("2.8.10")) {
                        tab.getPlatform().sendConsoleMessage("&a[TAB] Version " + versionString + " is out! Your version: " + tab.getPluginVersion(), true);
                        tab.getPlatform().sendConsoleMessage("&a[TAB] Get the update at https://www.spigotmc.org/resources/57806/", true);
                    }
                }
                catch (final Exception e) {
                    tab.debug("&cFailed to check for updates (" + e.getClass().getSimpleName() + ": " + e.getMessage() + ")");
                }
            }
        }).start();
    }
}
