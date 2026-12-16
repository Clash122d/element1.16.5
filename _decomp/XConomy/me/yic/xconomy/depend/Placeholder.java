// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend;

import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.info.PermissionINFO;
import java.math.BigDecimal;
import org.bukkit.ChatColor;
import java.util.Objects;
import me.yic.xconomy.lang.MessagesManager;
import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.info.MessageConfig;
import me.yic.xconomy.data.DataFormat;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import me.yic.xconomy.XConomy;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class Placeholder extends PlaceholderExpansion
{
    private final XConomy plugin;
    
    public Placeholder(final XConomy plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    public String getAuthor() {
        return "YiC";
    }
    
    @NotNull
    public String getIdentifier() {
        return "xconomy";
    }
    
    public String onRequest(final OfflinePlayer player, final String identifier) {
        if (identifier.equals("balance")) {
            final PlayerData pd = this.checkplayerdata(player);
            if (pd == null) {
                return "0.0";
            }
            final BigDecimal a = pd.getBalance();
            return DataFormat.shown(a);
        }
        else if (identifier.equals("balance_value")) {
            final PlayerData pd = this.checkplayerdata(player);
            if (pd == null) {
                return "0.0";
            }
            final BigDecimal bal = pd.getBalance();
            return bal.toString();
        }
        else if (identifier.equals("balance_formatted")) {
            final PlayerData pd = this.checkplayerdata(player);
            if (pd == null) {
                return "0.0";
            }
            final BigDecimal a = pd.getBalance();
            return DataFormat.PEshownf(a);
        }
        else if (identifier.contains("top_player_")) {
            final String index = identifier.substring(identifier.indexOf("top_player_") + 11);
            if (!this.isNumber(index)) {
                return "[XConomy]Invalid index";
            }
            if (this.outindex(index)) {
                return AdapterManager.translateColorCodes(MessageConfig.NO_DATA);
            }
            final int ii = Integer.parseInt(index) - 1;
            return Cache.baltop_papi.get(ii);
        }
        else if (identifier.contains("top_rank")) {
            if (identifier.contains("top_rank_")) {
                final String username = identifier.substring(identifier.indexOf("top_rank_") + 9);
                if (Cache.baltop_papi.contains(username)) {
                    final int ii = Cache.baltop_papi.indexOf(username) + 1;
                    return Integer.toString(ii);
                }
                return ChatColor.translateAlternateColorCodes('&', (String)Objects.requireNonNull(MessagesManager.messageFile.getString("top_out"), "[XConomy] message.yml error"));
            }
            else {
                if (Cache.baltop_papi.contains(player.getName())) {
                    final int ii2 = Cache.baltop_papi.indexOf(player.getName()) + 1;
                    return Integer.toString(ii2);
                }
                return ChatColor.translateAlternateColorCodes('&', (String)Objects.requireNonNull(MessagesManager.messageFile.getString("top_out"), "[XConomy] message.yml error"));
            }
        }
        else if (identifier.contains("top_balance_")) {
            String index = identifier.substring(identifier.indexOf("top_balance_") + 12);
            if (identifier.contains("top_balance_value")) {
                index = identifier.substring(identifier.indexOf("top_balance_value_") + 18);
            }
            else if (identifier.contains("top_balance_formatted")) {
                index = identifier.substring(identifier.indexOf("top_balance_formatted_") + 22);
            }
            if (!this.isNumber(index)) {
                return "[XConomy]Invalid index";
            }
            if (this.outindex(index)) {
                return AdapterManager.translateColorCodes(MessageConfig.NO_DATA);
            }
            final int indexInt = Integer.parseInt(index) - 1;
            final String name = Cache.baltop_papi.get(indexInt);
            final BigDecimal bal2 = Cache.baltop.get(name);
            if (identifier.contains("top_balance_value")) {
                return bal2.toString();
            }
            if (identifier.contains("top_balance_formatted")) {
                return DataFormat.PEshownf(bal2);
            }
            return DataFormat.shown(bal2);
        }
        else if (identifier.contains("paypermission")) {
            if (identifier.contains("_global")) {
                if (PermissionINFO.globalpayment) {
                    return "1";
                }
                return "0";
            }
            else {
                if (player == null) {
                    return "Error";
                }
                if (PermissionINFO.getPaymentPermission(player.getUniqueId()) == null) {
                    return "DEFAULT";
                }
                if (PermissionINFO.getPaymentPermission(player.getUniqueId())) {
                    return "1";
                }
                return "0";
            }
        }
        else if (identifier.equals("paytoggle")) {
            if (player == null) {
                return "Error";
            }
            if (PermissionINFO.getRPaymentPermission(player.getUniqueId())) {
                return "1";
            }
            return "0";
        }
        else {
            if (!identifier.contains("sum_balance")) {
                return null;
            }
            if (Cache.sumbalance == null) {
                return "0.0";
            }
            final BigDecimal bal3 = Cache.sumbalance;
            if (identifier.contains("sum_balance_value")) {
                return bal3.toString();
            }
            return DataFormat.shown(bal3);
        }
    }
    
    @NotNull
    public String getVersion() {
        return this.plugin.getDescription().getVersion();
    }
    
    public boolean persist() {
        return true;
    }
    
    public boolean canRegister() {
        return true;
    }
    
    private boolean isNumber(final String str) {
        return str.equals("10") || (!str.equals("0") && str.matches("[0-9]"));
    }
    
    private boolean outindex(final String str) {
        return Integer.parseInt(str) > Cache.baltop_papi.size();
    }
    
    private PlayerData checkplayerdata(final OfflinePlayer player) {
        if (player == null) {
            return null;
        }
        return DataCon.getPlayerData(player.getUniqueId());
    }
}
