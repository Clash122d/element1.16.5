// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import java.io.IOException;
import java.io.File;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.sql.SQLClass;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import net.milkbowl.vault.economy.EconomyResponse;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import net.milkbowl.vault.economy.Economy;

public class MyCommandEconomy implements Economy
{
    Main plugin;
    private final String name = "MyCommand Economy";
    public static String suffix;
    public static String Currency_name;
    Logger log;
    
    static {
        MyCommandEconomy.suffix = "$";
        MyCommandEconomy.Currency_name = "money";
    }
    
    public MyCommandEconomy(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public EconomyResponse bankBalance(final String arg0) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public EconomyResponse bankDeposit(final String arg0, final double arg1) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public EconomyResponse bankHas(final String arg0, final double arg1) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public EconomyResponse bankWithdraw(final String arg0, final double arg1) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public EconomyResponse createBank(final String arg0, final String arg1) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public EconomyResponse createBank(final String arg0, final OfflinePlayer arg1) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "bank not yet supported");
    }
    
    public boolean createPlayerAccount(final String arg0) {
        return false;
    }
    
    public boolean createPlayerAccount(final OfflinePlayer arg0) {
        return false;
    }
    
    public boolean createPlayerAccount(final String arg0, final String arg1) {
        return false;
    }
    
    public boolean createPlayerAccount(final OfflinePlayer arg0, final String arg1) {
        return false;
    }
    
    public String currencyNamePlural() {
        return "Money";
    }
    
    public String currencyNameSingular() {
        return "Money";
    }
    
    public EconomyResponse deleteBank(final String arg0) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, " Banks are not supported");
    }
    
    public EconomyResponse depositPlayer(final String arg0, final double arg1) {
        this.AddToPlayer(arg0, false, arg1);
        return new EconomyResponse(arg1, 0.0, EconomyResponse.ResponseType.SUCCESS, "transaction success");
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer arg0, final double arg1) {
        this.AddToPlayer(arg0.getName(), false, arg1);
        return new EconomyResponse(arg1, 0.0, EconomyResponse.ResponseType.SUCCESS, "transaction success");
    }
    
    public EconomyResponse depositPlayer(final String arg0, final String arg1, final double arg2) {
        return new EconomyResponse(arg2, 0.0, EconomyResponse.ResponseType.FAILURE, "per world economy is not supported");
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer arg0, final String arg1, final double arg2) {
        return new EconomyResponse(arg2, 0.0, EconomyResponse.ResponseType.SUCCESS, "per world economy is not supported");
    }
    
    public String format(final double arg0) {
        return String.valueOf(ScriptSystem.roundDoubleValue(arg0, ScriptSystem.round_double_digits)) + MyCommandEconomy.suffix;
    }
    
    public int fractionalDigits() {
        return 2;
    }
    
    public double getBalance(final String arg0) {
        return this.retrieveBalance(arg0, false);
    }
    
    public double getBalance(final OfflinePlayer arg0) {
        String PLAYER_NAME_OR_UUID = "";
        if (Main.USE_UUID_FOR_PLAYERDATA) {
            PLAYER_NAME_OR_UUID = String.valueOf(arg0.getUniqueId());
        }
        else {
            PLAYER_NAME_OR_UUID = arg0.getName();
        }
        return this.retrieveBalance(PLAYER_NAME_OR_UUID, true);
    }
    
    public double getBalance(final String arg0, final String arg1) {
        return this.retrieveBalance(arg0, false);
    }
    
    public double getBalance(final OfflinePlayer arg0, final String arg1) {
        String PLAYER_NAME_OR_UUID = "";
        if (Main.USE_UUID_FOR_PLAYERDATA) {
            PLAYER_NAME_OR_UUID = String.valueOf(arg0.getUniqueId());
        }
        else {
            PLAYER_NAME_OR_UUID = arg0.getName();
        }
        return this.retrieveBalance(PLAYER_NAME_OR_UUID, true);
    }
    
    public double retrieveBalance(String PLAYER_NAME_OR_UUID, final boolean skipname) {
        if (Main.USE_UUID_FOR_PLAYERDATA && !skipname) {
            if (PLAYER_NAME_OR_UUID.equalsIgnoreCase("CONSOLE")) {
                PLAYER_NAME_OR_UUID = "CONSOLE";
            }
            else {
                PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(PLAYER_NAME_OR_UUID).getUniqueId());
            }
        }
        if (SQLClass.SQL_USE) {
            final String result = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name);
            if (result != null) {
                try {
                    final double amount = Double.valueOf(result);
                    return amount;
                }
                catch (final NumberFormatException e) {
                    return 0.0;
                }
            }
            return 0.0;
        }
        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
        if (PlayerDataConfigurationFile == null) {
            return 0.0;
        }
        if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name)) {
            try {
                final double amount = PlayerDataConfigurationFile.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name);
                return amount;
            }
            catch (final NumberFormatException e) {
                this.log.info("[MyCmd] The amount value of the currency " + MyCommandEconomy.Currency_name + " isn't a number. Returned 0.");
                return 0.0;
            }
        }
        return 0.0;
    }
    
    public List<String> getBanks() {
        return null;
    }
    
    public String getName() {
        return "MyCommand Economy";
    }
    
    public boolean has(final String arg0, final double arg1) {
        return false;
    }
    
    public boolean has(final OfflinePlayer arg0, final double arg1) {
        return false;
    }
    
    public boolean has(final String arg0, final String arg1, final double arg2) {
        return false;
    }
    
    public boolean has(final OfflinePlayer arg0, final String arg1, final double arg2) {
        return false;
    }
    
    public boolean hasAccount(final String arg0) {
        final Player player = this.plugin.getServer().getPlayer(arg0);
        return player != null;
    }
    
    public boolean hasAccount(final OfflinePlayer arg0) {
        return false;
    }
    
    public boolean hasAccount(final String arg0, final String arg1) {
        return false;
    }
    
    public boolean hasAccount(final OfflinePlayer arg0, final String arg1) {
        return false;
    }
    
    public boolean hasBankSupport() {
        return false;
    }
    
    public EconomyResponse isBankMember(final String arg0, final String arg1) {
        return null;
    }
    
    public EconomyResponse isBankMember(final String arg0, final OfflinePlayer arg1) {
        return null;
    }
    
    public EconomyResponse isBankOwner(final String arg0, final String arg1) {
        return null;
    }
    
    public EconomyResponse isBankOwner(final String arg0, final OfflinePlayer arg1) {
        return null;
    }
    
    public boolean isEnabled() {
        return true;
    }
    
    public EconomyResponse withdrawPlayer(final String arg0, final double arg1) {
        final Double current_balance = this.retrieveBalance(arg0, false);
        if (current_balance >= arg1) {
            this.withdrawFromPlayer(arg0, false, arg1);
            return new EconomyResponse(arg1, this.retrieveBalance(arg0, false), EconomyResponse.ResponseType.SUCCESS, "transaction success");
        }
        return new EconomyResponse(arg1, 0.0, EconomyResponse.ResponseType.FAILURE, "Not enough money in account");
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer arg0, final double arg1) {
        final Double current_balance = this.retrieveBalance(arg0.getName(), false);
        if (current_balance >= arg1) {
            this.withdrawFromPlayer(arg0.getName(), false, arg1);
            return new EconomyResponse(arg1, this.retrieveBalance(arg0.getName(), false), EconomyResponse.ResponseType.SUCCESS, "transaction success");
        }
        return new EconomyResponse(arg1, 0.0, EconomyResponse.ResponseType.FAILURE, "Not enough money in account");
    }
    
    public EconomyResponse withdrawPlayer(final String arg0, final String arg1, final double arg2) {
        return new EconomyResponse(arg2, 0.0, EconomyResponse.ResponseType.FAILURE, "per world economy not supported");
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer arg0, final String arg1, final double arg2) {
        return new EconomyResponse(arg2, 0.0, EconomyResponse.ResponseType.FAILURE, "offline player not supported");
    }
    
    public void withdrawFromPlayer(String PLAYER_NAME_OR_UUID, final boolean skipname, final double toDraw) {
        if (Main.USE_UUID_FOR_PLAYERDATA && !skipname) {
            if (PLAYER_NAME_OR_UUID.equalsIgnoreCase("CONSOLE")) {
                PLAYER_NAME_OR_UUID = "CONSOLE";
            }
            else {
                PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(PLAYER_NAME_OR_UUID).getUniqueId());
            }
        }
        if (SQLClass.SQL_USE) {
            final String result = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name);
            if (result != null) {
                try {
                    Double amount = Double.valueOf(result);
                    amount -= toDraw;
                    if (amount % 1.0 == 0.0) {
                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name, String.valueOf(amount.longValue()));
                    }
                    else {
                        amount = ScriptSystem.roundDoubleValue(amount, ScriptSystem.round_double_digits);
                        SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name, String.valueOf(amount));
                    }
                }
                catch (final NumberFormatException e) {
                    this.log.info("[MyCmd] The amount value of the currency " + MyCommandEconomy.Currency_name + " isn't a number. Returned 0.");
                }
            }
            return;
        }
        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, false);
        if (PlayerDataConfigurationFile == null) {
            return;
        }
        if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name)) {
            try {
                Double amount = PlayerDataConfigurationFile.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name);
                amount -= toDraw;
                if (amount % 1.0 == 0.0) {
                    PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name, (Object)amount.longValue());
                }
                else {
                    amount = ScriptSystem.roundDoubleValue(amount, ScriptSystem.round_double_digits);
                    PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name, (Object)amount);
                }
                try {
                    final File PlayerDataFile = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                    PlayerDataConfigurationFile.save(PlayerDataFile);
                }
                catch (final IOException ex) {}
            }
            catch (final NumberFormatException e) {
                this.log.info("[MyCmd] The amount value of the currency " + MyCommandEconomy.Currency_name + " isn't a number. Returned 0.");
            }
        }
    }
    
    public void AddToPlayer(String PLAYER_NAME_OR_UUID, final boolean skipname, final double toAdd) {
        if (Main.USE_UUID_FOR_PLAYERDATA && !skipname) {
            if (PLAYER_NAME_OR_UUID.equalsIgnoreCase("CONSOLE")) {
                PLAYER_NAME_OR_UUID = "CONSOLE";
            }
            else {
                PLAYER_NAME_OR_UUID = String.valueOf(Bukkit.getOfflinePlayer(PLAYER_NAME_OR_UUID).getUniqueId());
            }
        }
        if (SQLClass.SQL_USE) {
            final String result = SQLClass.getPlayerDataSingleContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name);
            try {
                Double amount = 0.0;
                if (result != null) {
                    amount = Double.valueOf(result);
                }
                amount += toAdd;
                if (amount % 1.0 == 0.0) {
                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name, String.valueOf(amount.longValue()));
                }
                else {
                    amount = ScriptSystem.roundDoubleValue(amount, ScriptSystem.round_double_digits);
                    SQLClass.setPlayerDataContent(PLAYER_NAME_OR_UUID, MyCommandEconomy.Currency_name, String.valueOf(amount));
                }
                return;
            }
            catch (final NumberFormatException e) {
                this.log.info("[MyCmd] The amount value of the currency " + MyCommandEconomy.Currency_name + " isn't a number. Returned 0.");
                return;
            }
        }
        final FileConfiguration PlayerDataConfigurationFile = PlayerDataUtilities.getPlayerDataFilebyPlayer(PLAYER_NAME_OR_UUID, true);
        if (PlayerDataConfigurationFile == null) {
            return;
        }
        try {
            Double amount = 0.0;
            if (PlayerDataConfigurationFile.isSet(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name)) {
                amount = PlayerDataConfigurationFile.getDouble(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name);
            }
            amount += toAdd;
            if (amount % 1.0 == 0.0) {
                PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name, (Object)amount.longValue());
            }
            else {
                amount = ScriptSystem.roundDoubleValue(amount, ScriptSystem.round_double_digits);
                PlayerDataConfigurationFile.set(String.valueOf(PLAYER_NAME_OR_UUID) + "." + MyCommandEconomy.Currency_name, (Object)amount);
            }
            try {
                final File PlayerDataFile = new File(this.plugin.getDataFolder() + "/playerdata/", String.valueOf(PLAYER_NAME_OR_UUID) + ".yml");
                PlayerDataConfigurationFile.save(PlayerDataFile);
            }
            catch (final IOException ex) {}
        }
        catch (final NumberFormatException e) {
            this.log.info("[MyCmd] The amount value of the currency " + MyCommandEconomy.Currency_name + " isn't a number. Returned 0.");
        }
    }
}
