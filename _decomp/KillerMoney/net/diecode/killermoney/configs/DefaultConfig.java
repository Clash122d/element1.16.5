// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.configs;

import java.util.Iterator;
import java.util.Set;
import org.bukkit.ChatColor;
import net.diecode.killermoney.functions.MessageHandler;
import net.diecode.killermoney.Logger;
import java.util.HashMap;
import org.bukkit.Material;
import org.bukkit.GameMode;
import java.util.ArrayList;
import net.diecode.killermoney.enums.MessageMethod;

public class DefaultConfig extends SuperConfig
{
    private static DefaultConfig instance;
    private static int configVersion;
    private static boolean checkUpdate;
    private static int decimalPlaces;
    private static MessageMethod messageMethod;
    private static boolean hookMobArena;
    private static boolean disableRewardsInArena;
    private static boolean antiFarmingSpawner;
    private static boolean antiFarmingSpawnerEgg;
    private static int limitResetTime;
    private static boolean reachedLimitMessage;
    private static final ArrayList<GameMode> allowedGameModes;
    private static boolean moneyItemDropEnabled;
    private static String moneyItemName;
    private static Material moneyItemMaterial;
    private static boolean moneyItemAnyonePickUp;
    private static final HashMap<String, Double> permBasedMoneyMultipliers;
    private static final HashMap<String, Double> permBasedLimitMultipliers;
    
    public DefaultConfig(final String fileName) {
        super(fileName);
        (DefaultConfig.instance = this).init();
    }
    
    private void init() {
        DefaultConfig.configVersion = getInstance().getConfig().getInt("Config-version");
    }
    
    @Override
    public void load() {
        this.reload();
        DefaultConfig.configVersion = getInstance().getConfig().getInt("Config-version");
        DefaultConfig.checkUpdate = this.getConfig().getBoolean("Check-update");
        DefaultConfig.decimalPlaces = this.getConfig().getInt("Global-settings.Money.Decimal-places");
        try {
            DefaultConfig.messageMethod = MessageMethod.valueOf(this.getConfig().getString("Global-settings.General.Message-method").toUpperCase());
        }
        catch (final Exception e) {
            DefaultConfig.messageMethod = MessageMethod.CHAT;
            Logger.warning("Invalid message method value. Using default \"CHAT\" value.");
        }
        if (DefaultConfig.messageMethod == MessageMethod.ACTION_BAR) {
            MessageHandler.initActionBar();
        }
        DefaultConfig.hookMobArena = this.getConfig().getBoolean("Hook.MobArena.Enabled");
        DefaultConfig.disableRewardsInArena = this.getConfig().getBoolean("Hook.MobArena.Disable-rewards-in-arena");
        DefaultConfig.antiFarmingSpawner = this.getConfig().getBoolean("Global-settings.Farming.Disable-spawner-farming");
        DefaultConfig.antiFarmingSpawnerEgg = this.getConfig().getBoolean("Global-settings.Farming.Disable-spawner-egg-farming");
        DefaultConfig.limitResetTime = this.getConfig().getInt("Global-settings.Limit.Reset-time");
        if (DefaultConfig.limitResetTime < 1) {
            DefaultConfig.limitResetTime = 24;
        }
        DefaultConfig.reachedLimitMessage = this.getConfig().getBoolean("Global-settings.Limit.Reached-limit-message");
        final String[] split;
        final String[] splitted = split = this.getConfig().getString("Global-settings.General.Allowed-gamemodes").replace(" ", "").split(",");
        for (int length = split.length, i = 0; i < length; ++i) {
            final String s = split[i];
            try {
                final GameMode gamemode = GameMode.valueOf(s.toUpperCase());
                if (!DefaultConfig.allowedGameModes.contains(gamemode)) {
                    DefaultConfig.allowedGameModes.add(gamemode);
                }
            }
            catch (final Exception e2) {
                Logger.warning("Invalid gamemode type: " + s.toUpperCase());
            }
        }
        DefaultConfig.moneyItemDropEnabled = this.getConfig().getBoolean("Global-settings.Money.Item-drop.Enabled");
        DefaultConfig.moneyItemName = ChatColor.translateAlternateColorCodes('&', this.getConfig().getString("Global-settings.Money.Item-drop.Item-name"));
        DefaultConfig.moneyItemAnyonePickUp = this.getConfig().getBoolean("Global-settings.Money.Item-drop.Anyone-can-pick-it-up");
        try {
            DefaultConfig.moneyItemMaterial = Material.valueOf(this.getConfig().getString("Global-settings.Money.Item-drop.Item-material"));
        }
        catch (final Exception e3) {
            Logger.warning("Invalid money item material. Using default: " + DefaultConfig.moneyItemMaterial.name());
        }
        Set<String> perms = this.getConfig().getConfigurationSection("Configurable-permissions.Money-multipliers").getKeys(false);
        for (String s2 : perms) {
            try {
                final double value = this.getConfig().getDouble("Configurable-permissions.Money-multipliers." + s2);
                DefaultConfig.permBasedMoneyMultipliers.put(s2, value);
            }
            catch (final Exception e4) {
                Logger.warning("Invalid money multiplier value at: " + s2);
            }
        }
        perms = this.getConfig().getConfigurationSection("Configurable-permissions.Limit-multipliers").getKeys(false);
        for (String s2 : perms) {
            try {
                final double value = this.getConfig().getDouble("Configurable-permissions.Limit-multipliers." + s2);
                DefaultConfig.permBasedLimitMultipliers.put(s2, value);
            }
            catch (final Exception e4) {
                Logger.warning("Invalid limit multiplier value at: " + s2);
            }
        }
    }
    
    public static DefaultConfig getInstance() {
        return DefaultConfig.instance;
    }
    
    public static int getConfigVersion() {
        return DefaultConfig.configVersion;
    }
    
    public static boolean isCheckUpdate() {
        return DefaultConfig.checkUpdate;
    }
    
    public static int getDecimalPlaces() {
        return DefaultConfig.decimalPlaces;
    }
    
    public static MessageMethod getMessageMethod() {
        return DefaultConfig.messageMethod;
    }
    
    public static void setMessageMethod(final MessageMethod messageMethod) {
        DefaultConfig.messageMethod = messageMethod;
    }
    
    public static boolean isHookMobArena() {
        return DefaultConfig.hookMobArena;
    }
    
    public static boolean isDisableRewardsInArena() {
        return DefaultConfig.disableRewardsInArena;
    }
    
    public static boolean isAntiFarmingSpawner() {
        return DefaultConfig.antiFarmingSpawner;
    }
    
    public static boolean isAntiFarmingSpawnerEgg() {
        return DefaultConfig.antiFarmingSpawnerEgg;
    }
    
    public static int getLimitResetTime() {
        return DefaultConfig.limitResetTime;
    }
    
    public static boolean isReachedLimitMessage() {
        return DefaultConfig.reachedLimitMessage;
    }
    
    public static ArrayList<GameMode> getAllowedGameModes() {
        return DefaultConfig.allowedGameModes;
    }
    
    public static boolean isMoneyItemDropEnabled() {
        return DefaultConfig.moneyItemDropEnabled;
    }
    
    public static String getMoneyItemName() {
        return DefaultConfig.moneyItemName;
    }
    
    public static Material getMoneyItemMaterial() {
        return DefaultConfig.moneyItemMaterial;
    }
    
    public static boolean isMoneyItemAnyonePickUp() {
        return DefaultConfig.moneyItemAnyonePickUp;
    }
    
    public static HashMap<String, Double> getPermBasedMoneyMultipliers() {
        return DefaultConfig.permBasedMoneyMultipliers;
    }
    
    public static HashMap<String, Double> getPermBasedLimitMultipliers() {
        return DefaultConfig.permBasedLimitMultipliers;
    }
    
    static {
        allowedGameModes = new ArrayList<GameMode>();
        DefaultConfig.moneyItemMaterial = Material.GOLD_INGOT;
        permBasedMoneyMultipliers = new HashMap<String, Double>();
        permBasedLimitMultipliers = new HashMap<String, Double>();
    }
}
