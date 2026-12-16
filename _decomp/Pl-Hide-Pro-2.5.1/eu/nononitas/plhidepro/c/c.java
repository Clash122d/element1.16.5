// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.c;

import eu.nononitas.plhidepro.PlHidePro;
import java.net.URLConnection;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class c
{
    private static final String b;
    public static String a;
    
    public static List<String> a(final boolean b) {
        final ArrayList list = new ArrayList();
        try {
            final URLConnection openConnection = new URL(c.b).openConnection();
            openConnection.setConnectTimeout(5000);
            final String line = new BufferedReader(new InputStreamReader(openConnection.getInputStream())).readLine();
            if (!line.equals(c.a) && !line.toLowerCase().contains("beta")) {
                list.add("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aUpdate available: §l§b" + line + "§r§a! You are on §l§b" + c.a + "§r§a!");
            }
            else if (b) {
                list.add("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§aNo updates available!");
            }
        }
        catch (final UnknownHostException | ConnectException | SocketTimeoutException ex) {
            list.add("§3Pl§7-§3Hide§7-§6Pro §8\u258e §r§cCan't check for an update. No Internet connection");
        }
        catch (final IOException ex2) {
            list.add("FileNotFound");
        }
        return list;
    }
    
    static {
        b = "https://api.spigotmc.org/legacy/update.php?resource=" + PlHidePro.RESOURCE_ID;
    }
}
