// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import java.util.Collection;
import java.util.ArrayList;
import me.yic.xconomy.XConomy;
import java.util.LinkedHashMap;
import java.util.List;
import java.math.BigDecimal;
import me.yic.xconomy.utils.UUIDMode;
import me.yic.xconomy.adapter.comp.CConfig;

public class DefaultConfig
{
    public static CConfig config;
    public boolean ISOLDCONFIG;
    public UUIDMode UUIDMODE;
    public boolean IMPORTMODE;
    public String LANGUAGE;
    public boolean CHECK_UPDATE;
    public int REFRESH_TIME;
    public boolean ECO_COMMAND;
    public boolean DISABLE_ESSENTIAL;
    public double INITIAL_BAL;
    public BigDecimal PAYMENT_TAX;
    public int RANKING_SIZE;
    public int LINES_PER_PAGE;
    public boolean DISABLE_CACHE;
    public boolean TRANSACTION_RECORD;
    public boolean PAY_TIPS;
    public boolean USERNAME_IGNORE_CASE;
    public boolean NON_PLAYER_ACCOUNT;
    public List<String> NON_PLAYER_ACCOUNT_SUBSTRING;
    public String SINGULAR_NAME;
    public String PLURAL_NAME;
    public boolean INTEGER_BAL;
    public String THOUSANDS_SEPARATOR;
    public String DISPLAY_FORMAT;
    public String MAX_NUMBER;
    public List<BigDecimal> FORMAT_BALANCE;
    public LinkedHashMap<BigDecimal, String> FORMAT_BALANCE_C;
    public SyncChannalType SYNCDATA_TYPE;
    public String SYNCDATA_SIGN;
    
    public DefaultConfig() {
        this.ISOLDCONFIG = false;
        this.UUIDMODE = UUIDMode.DEFAULT;
        this.IMPORTMODE = DefaultConfig.config.getBoolean("Importdata-mode");
        this.LANGUAGE = DefaultConfig.config.getString("Settings.language");
        this.CHECK_UPDATE = DefaultConfig.config.getBoolean("Settings.check-update");
        this.REFRESH_TIME = Math.max(DefaultConfig.config.getInt("Settings.refresh-time"), 30);
        this.ECO_COMMAND = DefaultConfig.config.getBoolean("Settings.eco-command");
        this.DISABLE_ESSENTIAL = DefaultConfig.config.getBoolean("Settings.disable-essentials");
        this.INITIAL_BAL = DefaultConfig.config.getDouble("Settings.initial-bal");
        this.PAYMENT_TAX = BigDecimal.ZERO;
        this.RANKING_SIZE = this.getrankingsize();
        this.LINES_PER_PAGE = DefaultConfig.config.getInt("Settings.lines-per-page");
        this.DISABLE_CACHE = DefaultConfig.config.getBoolean("Settings.disable-cache");
        this.TRANSACTION_RECORD = DefaultConfig.config.getBoolean("Settings.transaction-record");
        this.PAY_TIPS = false;
        this.USERNAME_IGNORE_CASE = DefaultConfig.config.getBoolean("Settings.username-ignore-case");
        this.NON_PLAYER_ACCOUNT = DefaultConfig.config.getBoolean("non-player-account.enable");
        this.NON_PLAYER_ACCOUNT_SUBSTRING = null;
        this.SINGULAR_NAME = DefaultConfig.config.getString("Currency.singular-name");
        this.PLURAL_NAME = DefaultConfig.config.getString("Currency.plural-name");
        this.INTEGER_BAL = DefaultConfig.config.getBoolean("Currency.integer-bal");
        this.THOUSANDS_SEPARATOR = DefaultConfig.config.getString("Currency.thousands-separator");
        this.DISPLAY_FORMAT = DefaultConfig.config.getString("Currency.display-format");
        this.MAX_NUMBER = DefaultConfig.config.getString("Currency.max-number");
        this.FORMAT_BALANCE = null;
        this.FORMAT_BALANCE_C = null;
        this.SYNCDATA_TYPE = SyncChannalType.OFF;
        this.SYNCDATA_SIGN = DefaultConfig.config.getString("SyncData.sign");
        this.setUUIDMode();
        this.setnonplayeraccount();
        this.setformatbalance();
        this.setpaytips();
    }
    
    private int getrankingsize() {
        return Math.min(DefaultConfig.config.getInt("Settings.ranking-size"), 100);
    }
    
    private void setUUIDMode() {
        if (DefaultConfig.config.getString("UUID-mode").equalsIgnoreCase("Online")) {
            this.UUIDMODE = UUIDMode.ONLINE;
        }
        else if (DefaultConfig.config.getString("UUID-mode").equalsIgnoreCase("Offline")) {
            this.UUIDMODE = UUIDMode.OFFLINE;
            this.USERNAME_IGNORE_CASE = false;
        }
        else if (DefaultConfig.config.getString("UUID-mode").equalsIgnoreCase("SemiOnline")) {
            this.UUIDMODE = UUIDMode.SEMIONLINE;
        }
        XConomy.getInstance().logger(null, 0, this.UUIDMODE.toString());
    }
    
    private void setformatbalance() {
        this.FORMAT_BALANCE = new ArrayList<BigDecimal>();
        try {
            this.FORMAT_BALANCE_C = DefaultConfig.config.getConfigurationSectionSort("Currency.format-balance");
            this.FORMAT_BALANCE.addAll(this.FORMAT_BALANCE_C.keySet());
        }
        catch (final Exception e) {
            e.printStackTrace();
            this.FORMAT_BALANCE = null;
            XConomy.getInstance().logger(null, 1, "Error getting balance custom format");
            return;
        }
        if (this.FORMAT_BALANCE.isEmpty()) {
            this.FORMAT_BALANCE = null;
            XConomy.getInstance().logger(null, 1, "Error getting balance custom format");
        }
    }
    
    private void setnonplayeraccount() {
        if (this.NON_PLAYER_ACCOUNT && DefaultConfig.config.getBoolean("non-player-account.whitelist.enable")) {
            this.NON_PLAYER_ACCOUNT_SUBSTRING = DefaultConfig.config.getStringList("non-player-account.whitelist.fields-list");
        }
    }
    
    public void setSyncData() {
        if (!DefaultConfig.config.contains("SyncData.enable")) {
            this.ISOLDCONFIG = true;
            return;
        }
        if (DefaultConfig.config.getBoolean("SyncData.enable")) {
            final String channeltype = DefaultConfig.config.getString("SyncData.channel-type");
            if (channeltype.equalsIgnoreCase("BungeeCord")) {
                this.SYNCDATA_TYPE = SyncChannalType.BUNGEECORD;
            }
            else if (channeltype.equalsIgnoreCase("Redis")) {
                this.SYNCDATA_TYPE = SyncChannalType.REDIS;
            }
        }
    }
    
    private void setpaytips() {
        if (this.TRANSACTION_RECORD) {
            this.PAY_TIPS = DefaultConfig.config.getBoolean("Settings.offline-pay-transfer-tips");
        }
    }
}
