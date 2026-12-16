// 
// Decompiled by Procyon v0.6.0
// 

package me.onlyfire.firefreeze.backend;

import java.nio.channels.ReadableByteChannel;
import org.bukkit.plugin.Plugin;
import java.io.IOException;
import java.io.FileOutputStream;
import java.nio.channels.Channels;
import java.net.URL;
import org.bukkit.Bukkit;
import java.io.File;
import me.onlyfire.firefreeze.Firefreeze;

public class SQLiteDownloader
{
    public void download() {
        final File file = new File(String.valueOf(Firefreeze.getInstance().getDataFolder()) + "/database/sqlite-jdbc-3.30.1.jar");
        if (!file.exists()) {
            Bukkit.getConsoleSender().sendMessage("§e[FireFreeze] SQLite Driver not found! Downloading...");
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)Firefreeze.getInstance(), () -> {
                try {
                    final ReadableByteChannel readableByteChannel = Channels.newChannel(new URL("https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.32.3.2/sqlite-jdbc-3.32.3.2.jar").openStream());
                    final FileOutputStream outputStream = new FileOutputStream(String.valueOf(Firefreeze.getInstance().getDataFolder()) + "/database/sqlite-jdbc-3.30.1.jar");
                    outputStream.getChannel().transferFrom(readableByteChannel, 0L, Long.MAX_VALUE);
                }
                catch (final IOException e) {
                    Bukkit.getConsoleSender().sendMessage("§c[FireFreeze] Error occurred while downloading the sqlite driver");
                    e.printStackTrace();
                }
                return;
            });
            Bukkit.getConsoleSender().sendMessage("§e[FireFreeze] Finished downloading the SQLite driver!");
        }
    }
}
