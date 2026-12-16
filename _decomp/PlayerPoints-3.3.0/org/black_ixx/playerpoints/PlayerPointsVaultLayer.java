// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints;

import org.black_ixx.playerpoints.models.Tuple;
import java.util.Collections;
import java.util.List;
import net.milkbowl.vault.economy.EconomyResponse;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.black_ixx.playerpoints.util.PointsUtils;
import org.black_ixx.playerpoints.manager.LocaleManager;
import net.milkbowl.vault.economy.Economy;

public class PlayerPointsVaultLayer implements Economy
{
    private final PlayerPoints plugin;
    private final LocaleManager localeManager;
    
    public PlayerPointsVaultLayer(final PlayerPoints plugin) {
        this.plugin = plugin;
        this.localeManager = plugin.getManager(LocaleManager.class);
    }
    
    public boolean isEnabled() {
        return this.plugin.isEnabled();
    }
    
    public String getName() {
        return this.plugin.getName();
    }
    
    public boolean hasBankSupport() {
        return false;
    }
    
    public int fractionalDigits() {
        return 0;
    }
    
    public String format(final double amount) {
        return PointsUtils.formatPoints((int)amount) + " " + ((amount == 1.0) ? this.currencyNameSingular() : this.currencyNamePlural());
    }
    
    public String currencyNamePlural() {
        return this.localeManager.getLocaleMessage("currency-plural");
    }
    
    public String currencyNameSingular() {
        return this.localeManager.getLocaleMessage("currency-singular");
    }
    
    public boolean hasAccount(final String playerName) {
        return true;
    }
    
    public boolean hasAccount(final OfflinePlayer player) {
        return true;
    }
    
    public boolean hasAccount(final String playerName, final String worldName) {
        return true;
    }
    
    public boolean hasAccount(final OfflinePlayer player, final String worldName) {
        return this.hasAccount(player);
    }
    
    public double getBalance(final String playerName) {
        final UUID uuid = this.handleTranslation(playerName);
        return (uuid != null) ? this.plugin.getAPI().look(uuid) : 0.0;
    }
    
    public double getBalance(final OfflinePlayer player) {
        return this.plugin.getAPI().look(player.getUniqueId());
    }
    
    public double getBalance(final String playerName, final String worldName) {
        return this.getBalance(playerName);
    }
    
    public double getBalance(final OfflinePlayer player, final String worldName) {
        return this.getBalance(player);
    }
    
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    public boolean has(final OfflinePlayer player, final double amount) {
        return this.getBalance(player) >= amount;
    }
    
    public boolean has(final String playerName, final String worldName, final double amount) {
        return this.has(playerName, amount);
    }
    
    public boolean has(final OfflinePlayer player, final String worldName, final double amount) {
        return this.has(player, amount);
    }
    
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        final int points = (int)amount;
        final UUID uuid = this.handleTranslation(playerName);
        if (uuid == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Invalid player");
        }
        final boolean result = this.plugin.getAPI().take(uuid, points);
        final int balance = this.plugin.getAPI().look(uuid);
        EconomyResponse response;
        if (result) {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        else {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.FAILURE, "Insufficient balance");
        }
        return response;
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final double amount) {
        final int points = (int)amount;
        final boolean result = this.plugin.getAPI().take(player.getUniqueId(), points);
        final int balance = this.plugin.getAPI().look(player.getUniqueId());
        EconomyResponse response;
        if (result) {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        else {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.FAILURE, "Insufficient balance");
        }
        return response;
    }
    
    public EconomyResponse withdrawPlayer(final String playerName, final String worldName, final double amount) {
        return this.withdrawPlayer(playerName, amount);
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.withdrawPlayer(player, amount);
    }
    
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        final int points = (int)amount;
        final UUID uuid = this.handleTranslation(playerName);
        if (uuid == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Invalid player");
        }
        final boolean result = this.plugin.getAPI().give(uuid, points);
        final int balance = this.plugin.getAPI().look(uuid);
        EconomyResponse response;
        if (result) {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        else {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.FAILURE, (String)null);
        }
        return response;
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer player, final double amount) {
        final int points = (int)amount;
        final boolean result = this.plugin.getAPI().give(player.getUniqueId(), points);
        final int balance = this.plugin.getAPI().look(player.getUniqueId());
        EconomyResponse response;
        if (result) {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        else {
            response = new EconomyResponse(amount, (double)balance, EconomyResponse.ResponseType.FAILURE, (String)null);
        }
        return response;
    }
    
    public EconomyResponse depositPlayer(final String playerName, final String worldName, final double amount) {
        return this.depositPlayer(playerName, amount);
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.depositPlayer(player, amount);
    }
    
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse createBank(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse isBankOwner(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public EconomyResponse isBankMember(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "PlayerPoints does not support banks");
    }
    
    public List<String> getBanks() {
        return Collections.emptyList();
    }
    
    public boolean createPlayerAccount(final String playerName) {
        return true;
    }
    
    public boolean createPlayerAccount(final OfflinePlayer player) {
        return true;
    }
    
    public boolean createPlayerAccount(final String playerName, final String worldName) {
        return this.createPlayerAccount(playerName);
    }
    
    public boolean createPlayerAccount(final OfflinePlayer player, final String world) {
        return true;
    }
    
    private UUID handleTranslation(final String name) {
        try {
            return UUID.fromString(name);
        }
        catch (final IllegalArgumentException e) {
            final Tuple<UUID, String> tuple = PointsUtils.getPlayerByName(name);
            if (tuple != null) {
                return tuple.getFirst();
            }
            return null;
        }
    }
}
