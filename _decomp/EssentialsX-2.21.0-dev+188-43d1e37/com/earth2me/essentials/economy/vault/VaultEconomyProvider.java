// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.economy.vault;

import java.util.Collections;
import java.util.List;
import com.earth2me.essentials.config.EssentialsUserConfiguration;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.io.File;
import com.earth2me.essentials.OfflinePlayerStub;
import org.bukkit.entity.Player;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.api.NoLoanPermittedException;
import net.milkbowl.vault.economy.EconomyResponse;
import com.earth2me.essentials.api.UserDoesNotExistException;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import com.google.common.base.Charsets;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.utils.AdventureUtil;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.utils.NumberUtil;
import java.math.BigDecimal;
import com.earth2me.essentials.Essentials;
import net.milkbowl.vault.economy.Economy;

public class VaultEconomyProvider implements Economy
{
    private static final String WARN_NPC_RECREATE_1 = "Account creation was requested for NPC user {0}, but an account file with UUID {1} already exists.";
    private static final String WARN_NPC_RECREATE_2 = "Essentials will create a new account as requested by the other plugin, but this is almost certainly a bug and should be reported.";
    private final Essentials ess;
    
    public VaultEconomyProvider(final Essentials essentials) {
        this.ess = essentials;
    }
    
    public boolean isEnabled() {
        return this.ess.isEnabled();
    }
    
    public String getName() {
        return "EssentialsX Economy";
    }
    
    public boolean hasBankSupport() {
        return false;
    }
    
    public int fractionalDigits() {
        return -1;
    }
    
    public String format(final double amount) {
        return AdventureUtil.miniToLegacy(NumberUtil.displayCurrency(BigDecimal.valueOf(amount), this.ess));
    }
    
    public String currencyNamePlural() {
        return this.currencyNameSingular();
    }
    
    public String currencyNameSingular() {
        return this.ess.getSettings().getCurrencySymbol();
    }
    
    public boolean hasAccount(final String playerName) {
        return com.earth2me.essentials.api.Economy.playerExists(playerName) || com.earth2me.essentials.api.Economy.playerExists(UUID.nameUUIDFromBytes(("NPC:" + StringUtil.safeString(playerName)).getBytes(Charsets.UTF_8)));
    }
    
    public boolean hasAccount(final OfflinePlayer player) {
        return com.earth2me.essentials.api.Economy.playerExists(player.getUniqueId());
    }
    
    public boolean hasAccount(final String playerName, final String worldName) {
        return this.hasAccount(playerName);
    }
    
    public boolean hasAccount(final OfflinePlayer player, final String worldName) {
        return this.hasAccount(player);
    }
    
    public double getBalance(final String playerName) {
        try {
            return this.getDoubleValue(com.earth2me.essentials.api.Economy.getMoneyExact(playerName));
        }
        catch (final UserDoesNotExistException e) {
            this.createPlayerAccount(playerName);
            return this.getDoubleValue(this.ess.getSettings().getStartingBalance());
        }
    }
    
    public double getBalance(final OfflinePlayer player) {
        try {
            return this.getDoubleValue(com.earth2me.essentials.api.Economy.getMoneyExact(player.getUniqueId()));
        }
        catch (final UserDoesNotExistException e) {
            this.createPlayerAccount(player);
            return this.getDoubleValue(this.ess.getSettings().getStartingBalance());
        }
    }
    
    private double getDoubleValue(final BigDecimal value) {
        double amount = value.doubleValue();
        if (new BigDecimal(amount).compareTo(value) > 0) {
            amount = Math.nextAfter(amount, Double.NEGATIVE_INFINITY);
        }
        return amount;
    }
    
    public double getBalance(final String playerName, final String world) {
        return this.getBalance(playerName);
    }
    
    public double getBalance(final OfflinePlayer player, final String world) {
        return this.getBalance(player);
    }
    
    public boolean has(final String playerName, final double amount) {
        try {
            return com.earth2me.essentials.api.Economy.hasEnough(playerName, amount);
        }
        catch (final UserDoesNotExistException e) {
            return false;
        }
    }
    
    public boolean has(final OfflinePlayer player, final double amount) {
        try {
            return com.earth2me.essentials.api.Economy.hasEnough(player.getUniqueId(), BigDecimal.valueOf(amount));
        }
        catch (final UserDoesNotExistException e) {
            return false;
        }
    }
    
    public boolean has(final String playerName, final String worldName, final double amount) {
        return this.has(playerName, amount);
    }
    
    public boolean has(final OfflinePlayer player, final String worldName, final double amount) {
        return this.has(player, amount);
    }
    
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        if (playerName == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Player name cannot be null!");
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds!");
        }
        try {
            com.earth2me.essentials.api.Economy.subtract(playerName, amount);
            return new EconomyResponse(amount, this.getBalance(playerName), EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        catch (final UserDoesNotExistException e) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "User does not exist!");
        }
        catch (final NoLoanPermittedException e2) {
            return new EconomyResponse(0.0, this.getBalance(playerName), EconomyResponse.ResponseType.FAILURE, "Loan was not permitted!");
        }
        catch (final MaxMoneyException e3) {
            return new EconomyResponse(0.0, this.getBalance(playerName), EconomyResponse.ResponseType.FAILURE, "User goes over maximum money limit!");
        }
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final double amount) {
        if (player == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Player cannot be null!");
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds!");
        }
        try {
            com.earth2me.essentials.api.Economy.subtract(player.getUniqueId(), BigDecimal.valueOf(amount));
            return new EconomyResponse(amount, this.getBalance(player), EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        catch (final UserDoesNotExistException e) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "User does not exist!");
        }
        catch (final NoLoanPermittedException e2) {
            return new EconomyResponse(0.0, this.getBalance(player), EconomyResponse.ResponseType.FAILURE, "Loan was not permitted!");
        }
        catch (final MaxMoneyException e3) {
            return new EconomyResponse(0.0, this.getBalance(player), EconomyResponse.ResponseType.FAILURE, "User goes over maximum money limit!");
        }
    }
    
    public EconomyResponse withdrawPlayer(final String playerName, final String worldName, final double amount) {
        return this.withdrawPlayer(playerName, amount);
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.withdrawPlayer(player, amount);
    }
    
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        if (playerName == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Player name can not be null.");
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative funds");
        }
        try {
            com.earth2me.essentials.api.Economy.add(playerName, amount);
            return new EconomyResponse(amount, this.getBalance(playerName), EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        catch (final UserDoesNotExistException e) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "User does not exist!");
        }
        catch (final NoLoanPermittedException e2) {
            return new EconomyResponse(0.0, this.getBalance(playerName), EconomyResponse.ResponseType.FAILURE, "Loan was not permitted!");
        }
        catch (final MaxMoneyException e3) {
            return new EconomyResponse(0.0, this.getBalance(playerName), EconomyResponse.ResponseType.FAILURE, "User goes over maximum money limit!");
        }
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer player, final double amount) {
        if (player == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Player can not be null.");
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative funds");
        }
        try {
            com.earth2me.essentials.api.Economy.add(player.getUniqueId(), BigDecimal.valueOf(amount));
            return new EconomyResponse(amount, this.getBalance(player), EconomyResponse.ResponseType.SUCCESS, (String)null);
        }
        catch (final UserDoesNotExistException e) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "User does not exist!");
        }
        catch (final NoLoanPermittedException e2) {
            return new EconomyResponse(0.0, this.getBalance(player), EconomyResponse.ResponseType.FAILURE, "Loan was not permitted!");
        }
        catch (final MaxMoneyException e3) {
            return new EconomyResponse(0.0, this.getBalance(player), EconomyResponse.ResponseType.FAILURE, "User goes over maximum money limit!");
        }
    }
    
    public EconomyResponse depositPlayer(final String playerName, final String worldName, final double amount) {
        return this.depositPlayer(playerName, amount);
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.depositPlayer(player, amount);
    }
    
    public boolean createPlayerAccount(final String playerName) {
        return !this.hasAccount(playerName) && com.earth2me.essentials.api.Economy.createNPC(playerName);
    }
    
    public boolean createPlayerAccount(final OfflinePlayer player) {
        if (this.hasAccount(player)) {
            return false;
        }
        if (player.getUniqueId().version() != 3 && player.getUniqueId().version() != 2) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("Vault requested a player account creation for a v4 UUID: " + player);
            }
            Player userPlayer;
            if (player instanceof Player) {
                userPlayer = (Player)player;
            }
            else {
                final OfflinePlayerStub essPlayer = new OfflinePlayerStub(player.getUniqueId(), this.ess.getServer());
                essPlayer.setName(player.getName());
                userPlayer = (Player)essPlayer;
            }
            this.ess.getUsers().getUser(userPlayer);
            return true;
        }
        final File folder = new File(this.ess.getDataFolder(), "userdata");
        if (!folder.exists() && !folder.mkdirs()) {
            throw new RuntimeException("Error while creating userdata directory!");
        }
        final File npcFile = new File(folder, player.getUniqueId() + ".yml");
        if (npcFile.exists()) {
            this.ess.getLogger().log(Level.SEVERE, MessageFormat.format("Account creation was requested for NPC user {0}, but an account file with UUID {1} already exists.", player.getName(), player.getUniqueId().toString()), new RuntimeException());
            this.ess.getLogger().log(Level.SEVERE, "Essentials will create a new account as requested by the other plugin, but this is almost certainly a bug and should be reported.");
        }
        final EssentialsUserConfiguration npcConfig = new EssentialsUserConfiguration(player.getName(), player.getUniqueId(), npcFile);
        npcConfig.load();
        npcConfig.setProperty("npc", true);
        npcConfig.setProperty("last-account-name", player.getName());
        npcConfig.setProperty("money", this.ess.getSettings().getStartingBalance());
        npcConfig.blockingSave();
        this.ess.getUsers().addCachedNpcName(player.getUniqueId(), player.getName());
        this.ess.getUsers().getUser(player.getUniqueId());
        return true;
    }
    
    public boolean createPlayerAccount(final String playerName, final String worldName) {
        return this.createPlayerAccount(playerName);
    }
    
    public boolean createPlayerAccount(final OfflinePlayer player, final String worldName) {
        return this.createPlayerAccount(player);
    }
    
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse createBank(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse isBankOwner(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public EconomyResponse isBankMember(final String name, final OfflinePlayer player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "EssentialsX does not support bank accounts!");
    }
    
    public List<String> getBanks() {
        return Collections.emptyList();
    }
}
