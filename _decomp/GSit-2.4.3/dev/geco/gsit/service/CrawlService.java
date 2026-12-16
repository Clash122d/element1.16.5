// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import dev.geco.gsit.api.event.PlayerStopCrawlEvent;
import dev.geco.gsit.api.event.PrePlayerStopCrawlEvent;
import dev.geco.gsit.api.event.PlayerCrawlEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import dev.geco.gsit.api.event.PrePlayerCrawlEvent;
import java.util.Iterator;
import dev.geco.gsit.object.GStopReason;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import dev.geco.gsit.object.IGCrawl;
import java.util.UUID;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;

public class CrawlService
{
    private final GSitMain gSitMain;
    private final boolean available;
    private final HashMap<UUID, IGCrawl> crawls;
    private int crawlUsageCount;
    private long crawlUsageNanoTime;
    
    public CrawlService(final GSitMain gSitMain) {
        this.crawls = new HashMap<UUID, IGCrawl>();
        this.crawlUsageCount = 0;
        this.crawlUsageNanoTime = 0L;
        this.gSitMain = gSitMain;
        this.available = gSitMain.getVersionManager().isNewerOrVersion(18, 0);
    }
    
    public boolean isAvailable() {
        return this.available;
    }
    
    public HashMap<UUID, IGCrawl> getAllCrawls() {
        return this.crawls;
    }
    
    public boolean isPlayerCrawling(final Player player) {
        return this.crawls.containsKey(player.getUniqueId());
    }
    
    public IGCrawl getCrawlByPlayer(final Player player) {
        return this.crawls.get(player.getUniqueId());
    }
    
    public void removeAllCrawls() {
        for (final IGCrawl crawl : new ArrayList(this.crawls.values())) {
            this.stopCrawl(crawl, GStopReason.PLUGIN);
        }
    }
    
    public IGCrawl startCrawl(final Player player) {
        final PrePlayerCrawlEvent prePlayerCrawlEvent = new PrePlayerCrawlEvent(player);
        Bukkit.getPluginManager().callEvent((Event)prePlayerCrawlEvent);
        if (prePlayerCrawlEvent.isCancelled()) {
            return null;
        }
        if (this.gSitMain.getConfigService().CUSTOM_MESSAGE) {
            this.gSitMain.getMessageService().sendActionBarMessage(player, "Messages.action-crawl-info", new Object[0]);
        }
        final IGCrawl crawl = this.gSitMain.getEntityUtil().createCrawl(player);
        crawl.start();
        this.crawls.put(player.getUniqueId(), crawl);
        ++this.crawlUsageCount;
        Bukkit.getPluginManager().callEvent((Event)new PlayerCrawlEvent(crawl));
        return crawl;
    }
    
    public boolean stopCrawl(final IGCrawl crawl, final GStopReason stopReason) {
        final PrePlayerStopCrawlEvent prePlayerStopCrawlEvent = new PrePlayerStopCrawlEvent(crawl, stopReason);
        Bukkit.getPluginManager().callEvent((Event)prePlayerStopCrawlEvent);
        if (prePlayerStopCrawlEvent.isCancelled() && stopReason.isCancellable()) {
            return false;
        }
        this.crawls.remove(crawl.getPlayer().getUniqueId());
        crawl.stop();
        Bukkit.getPluginManager().callEvent((Event)new PlayerStopCrawlEvent(crawl, stopReason));
        this.crawlUsageNanoTime += crawl.getLifetimeInNanoSeconds();
        return true;
    }
    
    public int getCrawlUsageCount() {
        return this.crawlUsageCount;
    }
    
    public long getCrawlUsageTimeInSeconds() {
        return this.crawlUsageNanoTime / 1000000000L;
    }
    
    public void resetCrawlUsageStats() {
        this.crawlUsageCount = 0;
        this.crawlUsageNanoTime = 0L;
    }
}
