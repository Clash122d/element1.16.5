// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import java.util.Iterator;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import org.bukkit.entity.Player;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.RegisteredServiceProvider;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.economy.Economy;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.PermissionGroupHook;
import de.Keyle.MyPet.api.util.hooks.types.EconomyHook;

@PluginHookName("Vault")
public class VaultHook implements EconomyHook, PermissionGroupHook
{
    public static boolean USE_ECONOMY;
    private Economy economy;
    private Permission permission;
    
    public VaultHook() {
        this.economy = null;
        this.permission = null;
    }
    
    @Override
    public boolean onEnable() {
        boolean enabled = false;
        if (VaultHook.USE_ECONOMY) {
            final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)Bukkit.getServer().getServicesManager().getRegistration((Class)Economy.class);
            if (economyProvider != null) {
                this.economy = (Economy)economyProvider.getProvider();
                enabled = true;
            }
        }
        final RegisteredServiceProvider<Permission> permissionProvider = (RegisteredServiceProvider<Permission>)Bukkit.getServer().getServicesManager().getRegistration((Class)Permission.class);
        if (permissionProvider != null) {
            this.permission = (Permission)permissionProvider.getProvider();
            enabled = true;
            MyPetApi.getLeashFlagManager().registerLeashFlag(new PermissionGroupFlag());
        }
        return enabled;
    }
    
    @Override
    public void onDisable() {
        MyPetApi.getLeashFlagManager().removeFlag("PermissionGroup");
        this.economy = null;
        this.permission = null;
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("Economy", (Object)VaultHook.USE_ECONOMY);
        VaultHook.USE_ECONOMY = config.getBoolean("Economy", true);
    }
    
    @Override
    public String getActivationMessage() {
        String message = "";
        if (this.economy != null) {
            try {
                message = message + " (Economy: " + this.economy.getName() + ")";
            }
            catch (final UnsupportedOperationException e) {
                message = message + " (Economy: " + this.economy.getClass().getName() + ")";
            }
        }
        if (this.permission != null) {
            try {
                message = message + " (Permissions: " + this.permission.getName() + ")";
            }
            catch (final UnsupportedOperationException e) {
                message = message + " (Permissions: " + this.permission.getClass().getName() + ")";
            }
        }
        return message;
    }
    
    @Override
    public boolean canPay(final MyPetPlayer petOwner, final double costs) {
        return this.canPay((OfflinePlayer)petOwner.getPlayer(), costs);
    }
    
    @Override
    public boolean canPay(final UUID playerUUID, final double costs) {
        return this.canPay(Bukkit.getOfflinePlayer(playerUUID), costs);
    }
    
    @Override
    public boolean canPay(final OfflinePlayer player, final double costs) {
        if (this.checkEconomy()) {
            try {
                return this.economy.has(player, costs);
            }
            catch (final Throwable t) {}
        }
        return false;
    }
    
    @Override
    public boolean transfer(final MyPetPlayer from, final MyPetPlayer to, final double costs) {
        return this.transfer((OfflinePlayer)from.getPlayer(), (OfflinePlayer)to.getPlayer(), costs);
    }
    
    @Override
    public boolean transfer(final UUID from, final UUID to, final double costs) {
        return this.transfer(Bukkit.getOfflinePlayer(from), Bukkit.getOfflinePlayer(to), costs);
    }
    
    @Override
    public boolean transfer(final OfflinePlayer from, final OfflinePlayer to, final double costs) {
        if (this.checkEconomy() && this.economy.has(from, costs)) {
            try {
                return this.economy.withdrawPlayer(from, costs).transactionSuccess() && this.economy.depositPlayer(to, costs).transactionSuccess();
            }
            catch (final Throwable t) {}
        }
        return false;
    }
    
    @Override
    public boolean pay(final MyPetPlayer petOwner, final double costs) {
        return this.pay((OfflinePlayer)petOwner.getPlayer(), costs);
    }
    
    @Override
    public boolean pay(final UUID playerUUID, final double costs) {
        return this.pay(Bukkit.getOfflinePlayer(playerUUID), costs);
    }
    
    @Override
    public boolean pay(final OfflinePlayer player, final double costs) {
        if (this.checkEconomy() && this.economy.has(player, costs)) {
            try {
                return this.economy.withdrawPlayer(player, costs).transactionSuccess();
            }
            catch (final Throwable t) {}
        }
        return false;
    }
    
    @Override
    public double getBalance(final OfflinePlayer player) {
        try {
            return this.economy.getBalance(player);
        }
        catch (final Exception e) {
            return 0.0;
        }
    }
    
    @Override
    public String currencyNameSingular() {
        if (this.checkEconomy()) {
            try {
                return this.economy.currencyNameSingular();
            }
            catch (final Throwable t) {}
        }
        return "";
    }
    
    @Override
    public String format(final double amount) {
        if (this.checkEconomy()) {
            try {
                return this.economy.format(amount);
            }
            catch (final Throwable t) {}
        }
        return "" + amount;
    }
    
    @Override
    public boolean checkEconomy() {
        return this.economy != null;
    }
    
    public boolean checkPermissions() {
        return this.economy != null;
    }
    
    public Economy getEconomy() {
        return this.economy;
    }
    
    @Override
    public boolean isInGroup(final Player player, final String group) {
        return this.checkPermissions() && this.permission.hasGroupSupport() && this.permission.playerInGroup(player.getWorld().getName(), (OfflinePlayer)player, group);
    }
    
    @Override
    public boolean isInGroup(final Player player, final String group, final String world) {
        return this.checkPermissions() && this.permission.hasGroupSupport() && this.permission.playerInGroup(world, (OfflinePlayer)player, group);
    }
    
    static {
        VaultHook.USE_ECONOMY = true;
    }
    
    @LeashFlagName("PermissionGroup")
    public class PermissionGroupFlag implements LeashFlag
    {
        @Override
        public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
            String world = null;
            String group = null;
            for (final Setting setting : settings.all()) {
                if (setting.getKey().equalsIgnoreCase("world")) {
                    world = setting.getValue();
                }
                else {
                    group = setting.getValue();
                }
            }
            if (group == null) {
                return true;
            }
            if (world != null) {
                return VaultHook.this.isInGroup(player, group, world);
            }
            return VaultHook.this.isInGroup(player, group);
        }
    }
}
