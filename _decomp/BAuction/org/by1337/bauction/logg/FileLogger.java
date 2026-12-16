// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.logg;

import java.nio.charset.StandardCharsets;
import java.util.logging.LogRecord;
import java.util.logging.Level;
import org.by1337.bauction.api.event.EventBuyItemCount;
import org.bukkit.event.EventHandler;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Joiner;
import org.by1337.bauction.api.event.EventBuyItem;
import org.bukkit.Bukkit;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import java.util.logging.FileHandler;
import java.io.File;
import org.bukkit.event.Listener;

public class FileLogger implements Listener
{
    private final File logFolder;
    private FileHandler logHandler;
    
    public FileLogger(final File logFolder, final Plugin plugin) {
        (this.logFolder = logFolder).mkdirs();
        try {
            this.iniHandlers();
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
        Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    @EventHandler
    public void on(final EventBuyItem event) {
        this.log(String.format("Player %s[%s] bought %s[%s] from player %s[%s] for %s coins.", event.getBuyer().getNickName(), event.getBuyer().getUuid(), event.getSellItem().getMaterial(), Joiner.on(", ").join((Iterable)event.getSellItem().getTags()), event.getSellItem().getSellerName(), event.getSellItem().getSellerUuid(), event.getSellItem().getPrice()));
    }
    
    @EventHandler
    public void on(final EventBuyItemCount event) {
        this.log(String.format("Player %s[%s] bought %s[%s] from player %s[%s] for %s coins in the amount of %s", event.getBuyer().getNickName(), event.getBuyer().getUuid(), event.getSellItem().getMaterial(), Joiner.on(", ").join((Iterable)event.getSellItem().getTags()), event.getSellItem().getSellerName(), event.getSellItem().getSellerUuid(), event.getSellItem().getPriceForOne() * event.getCount(), event.getCount()));
    }
    
    public void log(final String log) {
        this.logHandler.publish(new LogRecord(Level.INFO, log));
    }
    
    private void iniHandlers() throws IOException {
        final File logFile = LogUtil.renameIfExist(new File(this.logFolder, "latest.log"), this.logFolder);
        (this.logHandler = new FileHandler(logFile.getPath())).setFormatter(LogUtil.getFormatter());
        this.logHandler.setLevel(Level.ALL);
        this.logHandler.setEncoding(StandardCharsets.UTF_8.name());
    }
    
    public void close() {
        this.logHandler.close();
        LogUtil.renameIfExist(new File(this.logFolder, "latest.log"), this.logFolder);
    }
}
