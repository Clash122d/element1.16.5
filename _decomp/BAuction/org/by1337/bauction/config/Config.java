// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.config;

import org.by1337.bauction.util.config.ConfigUtil;
import org.by1337.bauction.util.common.NumberUtil;
import java.util.Comparator;
import java.util.LinkedHashMap;
import org.by1337.bauction.boost.BoostManager;
import org.by1337.bauction.util.auction.Category;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.blib.util.NameKey;
import java.util.Map;
import org.by1337.blib.configuration.YamlContext;

public class Config
{
    private YamlContext message;
    private YamlContext sorting;
    private YamlContext config;
    private Map<NameKey, Sorting> sortingMap;
    private Map<NameKey, Category> categoryMap;
    private int maxSlots;
    private long defaultSellTime;
    private BoostManager boostManager;
    private boolean allowBuyCount;
    private int itemMaxSize;
    private int compressIfMoreThan;
    private int maximumUncompressedItemSize;
    private boolean logging;
    private String homeMenu;
    private String playerItemsViewMenu;
    private String lang;
    
    public Config() {
        this.reload();
    }
    
    public void reload() {
        this.loadConfigs();
        this.sortingMap = new LinkedHashMap<NameKey, Sorting>();
        this.categoryMap = new LinkedHashMap<NameKey, Category>();
        this.sorting.getMap("sorting", (Class)Sorting.class).values().stream().sorted(Sorting::compareTo).forEach(sorting1 -> this.sortingMap.put(sorting1.nameKey(), sorting1));
        this.sorting.getMap("categories", (Class)Category.class).values().stream().sorted(Category::compareTo).forEach(category -> this.categoryMap.put(category.nameKey(), category));
        this.maxSlots = this.config.getAsInteger("default-slots");
        this.defaultSellTime = NumberUtil.getTime(this.config.getAsString("default-offer-time"));
        this.boostManager = new BoostManager(this.config);
        this.allowBuyCount = this.config.getAsBoolean("allow-buy-count");
        this.allowBuyCount = this.config.getAsBoolean("allow-buy-count");
        this.itemMaxSize = this.config.getAsInteger("item-max-size", Integer.valueOf(70000));
        this.compressIfMoreThan = this.config.getAsInteger("compress-if-more-than", Integer.valueOf(30000));
        this.maximumUncompressedItemSize = this.config.getAsInteger("maximum-uncompressed-item-size", Integer.valueOf(350000));
        this.logging = this.config.getAsBoolean("logging", Boolean.valueOf(false));
        this.homeMenu = this.config.getAsString("home-menu");
        this.playerItemsViewMenu = this.config.getAsString("player-items-view-menu");
        this.lang = this.config.getAsString("lang", "en_us");
    }
    
    public void loadConfigs() {
        this.message = (YamlContext)ConfigUtil.load("message.yml");
        this.sorting = (YamlContext)ConfigUtil.load("sorting.yml");
        this.config = (YamlContext)ConfigUtil.load("config.yml");
        ConfigUtil.trySave("menu/README.yml1");
    }
    
    public YamlContext getMessage() {
        return this.message;
    }
    
    public YamlContext getSorting() {
        return this.sorting;
    }
    
    public YamlContext getConfig() {
        return this.config;
    }
    
    public Map<NameKey, Sorting> getSortingMap() {
        return this.sortingMap;
    }
    
    public Map<NameKey, Category> getCategoryMap() {
        return this.categoryMap;
    }
    
    public int getMaxSlots() {
        return this.maxSlots;
    }
    
    public long getDefaultSellTime() {
        return this.defaultSellTime;
    }
    
    public BoostManager getBoostManager() {
        return this.boostManager;
    }
    
    public boolean isAllowBuyCount() {
        return this.allowBuyCount;
    }
    
    public int getItemMaxSize() {
        return this.itemMaxSize;
    }
    
    public int getCompressIfMoreThan() {
        return this.compressIfMoreThan;
    }
    
    public int getMaximumUncompressedItemSize() {
        return this.maximumUncompressedItemSize;
    }
    
    public boolean isLogging() {
        return this.logging;
    }
    
    public String getHomeMenu() {
        return this.homeMenu;
    }
    
    public String getPlayerItemsViewMenu() {
        return this.playerItemsViewMenu;
    }
    
    public String getLang() {
        return this.lang;
    }
}
