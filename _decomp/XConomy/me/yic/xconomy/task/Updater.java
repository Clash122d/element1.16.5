// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.task;

import java.util.List;
import java.io.InputStream;
import java.net.URLConnection;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.XConomy;
import java.util.Arrays;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import org.bukkit.scheduler.BukkitRunnable;

public class Updater extends BukkitRunnable
{
    public static boolean old;
    public static String newVersion;
    
    public void run() {
        try {
            final URL url = new URL("https://api.spigotmc.org/legacy/update.php?resource=75669");
            final URLConnection conn = url.openConnection();
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(60000);
            final InputStream is = conn.getInputStream();
            Updater.newVersion = new BufferedReader(new InputStreamReader(is)).readLine();
            is.close();
            final List<String> versionList = Arrays.asList(Updater.newVersion.split("\\."));
            final List<String> newVersionList = Arrays.asList(XConomy.getInstance().getDescription().getVersion().split("\\."));
            if (!compare(versionList, newVersionList)) {
                XConomy.getInstance().logger("\u5df2\u662f\u6700\u65b0\u7248\u672c", 0, null);
                return;
            }
            XConomy.getInstance().logger("\u53d1\u73b0\u65b0\u7248\u672c ", 0, Updater.newVersion);
            XConomy.getInstance().logger(null, 0, "https://www.spigotmc.org/resources/xconomy.75669/");
            if (XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("Chinese") | XConomyLoad.Config.LANGUAGE.equalsIgnoreCase("ChineseTW")) {
                XConomy.getInstance().logger(null, 0, "https://www.mcbbs.net/thread-962904-1-1.html");
            }
        }
        catch (final Exception exception) {
            XConomy.getInstance().logger("\u68c0\u67e5\u66f4\u65b0\u5931\u8d25", 0, null);
        }
    }
    
    private static boolean compare(final List<String> web, final List<String> pl) {
        int v1 = 0;
        int v2 = 0;
        for (int i = 0; i < 5; ++i) {
            if (web.size() >= i + 1) {
                v1 = Integer.parseInt(web.get(i));
            }
            if (pl.size() >= i + 1) {
                v2 = Integer.parseInt(pl.get(i));
            }
            if (v1 != v2) {
                break;
            }
        }
        final int result = Integer.compare(v1 - v2, 0);
        return result > 0 && (Updater.old = true);
    }
    
    static {
        Updater.old = false;
        Updater.newVersion = "none";
    }
}
