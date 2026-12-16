// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks.citizens;

import org.bukkit.Bukkit;
import net.citizensnpcs.api.trait.trait.Owner;
import de.Keyle.MyPet.util.hooks.VaultHook;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.MyPetApi;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import de.Keyle.MyPet.api.util.WalletType;
import net.citizensnpcs.api.trait.Trait;

public class WalletTrait extends Trait
{
    private double credit;
    private WalletType type;
    private String account;
    
    public WalletTrait() {
        super("mypet-wallet");
        this.credit = 0.0;
        this.type = WalletType.Private;
        this.account = "";
    }
    
    public void load(final DataKey key) throws NPCLoadException {
        String type = key.getString("type", "Private");
        if (type.equalsIgnoreCase("Owner")) {
            type = "Player";
        }
        final WalletType wt = WalletType.getByName(type);
        if (wt != null) {
            this.type = wt;
        }
        else {
            this.type = WalletType.Private;
        }
        this.account = key.getString("accountName", key.getString("account", ""));
        this.credit = key.getDouble("privateWallet", key.getDouble("credit", 0.0));
    }
    
    public void save(final DataKey key) {
        if (key.getString("walletTypeName") != null && !key.getString("walletTypeName").isEmpty()) {
            key.removeKey("walletTypeName");
        }
        if (key.getString("accountName") != null && !key.getString("accountName").isEmpty()) {
            key.removeKey("accountName");
        }
        if (key.getString("privateWallet") != null && !key.getString("privateWallet").isEmpty()) {
            key.removeKey("privateWallet");
        }
        key.setString("type", this.type.name());
        key.setString("account", this.account);
        key.setDouble("credit", this.credit);
    }
    
    public void setWalletType(final WalletType newType) {
        this.type = newType;
    }
    
    public void setAccount(final String accountName) {
        this.account = accountName;
    }
    
    public boolean deposit(final double amount) {
        if (amount <= 0.0) {
            return false;
        }
        switch (this.type) {
            case Private: {
                this.credit += amount;
                return true;
            }
            case Player: {
                if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
                    MyPetApi.getPlugin().getLogger().info(ChatColor.RED + "The MyPet-Wallet trait needs an economy plugin to use the \"Owner\" wallet type! (NPC: " + this.getNPC().getId() + ")");
                    return false;
                }
                return ((VaultHook)MyPetApi.getHookHelper().getEconomy()).getEconomy().depositPlayer(Bukkit.getOfflinePlayer(((Owner)this.npc.getTrait((Class)Owner.class)).getOwnerId()), amount).transactionSuccess();
            }
            case Bank: {
                if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
                    MyPetApi.getPlugin().getLogger().info(ChatColor.RED + "The MyPet-Wallet trait needs an economy plugin to use the \"Bank\" wallet type! (NPC: " + this.getNPC().getId() + ")");
                    return false;
                }
                return ((VaultHook)MyPetApi.getHookHelper().getEconomy()).getEconomy().isBankOwner(this.account, Bukkit.getOfflinePlayer(((Owner)this.npc.getTrait((Class)Owner.class)).getOwnerId())).transactionSuccess() && ((VaultHook)MyPetApi.getHookHelper().getEconomy()).getEconomy().bankDeposit(this.account, amount).transactionSuccess();
            }
            case None: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public String toString() {
        return "MyPetWalletTrait{type: " + this.type + ", credit: " + String.format("%1.4f", this.credit) + ", account: " + this.account + "}";
    }
}
