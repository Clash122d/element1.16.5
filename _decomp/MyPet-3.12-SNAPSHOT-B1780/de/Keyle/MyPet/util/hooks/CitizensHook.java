// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.commands.admin.CommandOptionNpc;
import de.Keyle.MyPet.commands.CommandAdmin;
import net.citizensnpcs.api.CitizensAPI;
import de.Keyle.MyPet.util.hooks.citizens.ShopTrait;
import de.Keyle.MyPet.util.hooks.citizens.WalletTrait;
import de.Keyle.MyPet.util.hooks.citizens.StorageTrait;
import net.citizensnpcs.api.trait.TraitInfo;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.types.LeashHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusPlayerHook;
import de.Keyle.MyPet.api.util.hooks.types.PlayerVersusEntityHook;

@PluginHookName("Citizens")
public class CitizensHook implements PlayerVersusEntityHook, PlayerVersusPlayerHook, LeashHook
{
    public static double NPC_STORAGE_COSTS_FIXED;
    public static double NPC_STORAGE_COSTS_FACTOR;
    TraitInfo storageTrait;
    TraitInfo walletTrait;
    TraitInfo shopTrait;
    
    @Override
    public boolean onEnable() {
        this.storageTrait = TraitInfo.create((Class)StorageTrait.class).withName("mypet-storage");
        this.walletTrait = TraitInfo.create((Class)WalletTrait.class).withName("mypet-wallet");
        this.shopTrait = TraitInfo.create((Class)ShopTrait.class).withName("mypet-shop");
        CitizensAPI.getTraitFactory().registerTrait(this.storageTrait);
        CitizensAPI.getTraitFactory().registerTrait(this.walletTrait);
        CitizensAPI.getTraitFactory().registerTrait(this.shopTrait);
        CommandAdmin.COMMAND_OPTIONS.put("npc", new CommandOptionNpc());
        final Plugin npcPlugin = Bukkit.getPluginManager().getPlugin("MyPet-NPC");
        if (npcPlugin != null) {
            MyPetApi.getLogger().warning("MyPet-NPC is included into MyPet now. Please remove the MyPet-NPC plugin!");
            npcPlugin.setNaggable(false);
        }
        return true;
    }
    
    @Override
    public void onDisable() {
        try {
            if (CitizensAPI.hasImplementation()) {
                CitizensAPI.getTraitFactory().deregisterTrait(this.storageTrait);
                CitizensAPI.getTraitFactory().deregisterTrait(this.walletTrait);
                CitizensAPI.getTraitFactory().deregisterTrait(this.shopTrait);
            }
        }
        catch (final Error error) {}
    }
    
    @Override
    public void loadConfig(final ConfigurationSection config) {
        config.addDefault("Storage-Trait.Costs.Fixed", (Object)CitizensHook.NPC_STORAGE_COSTS_FIXED);
        config.addDefault("Storage-Trait.Costs.Factor", (Object)CitizensHook.NPC_STORAGE_COSTS_FACTOR);
        CitizensHook.NPC_STORAGE_COSTS_FACTOR = config.getDouble("Storage-Trait.Costs.Factor", 5.0);
        CitizensHook.NPC_STORAGE_COSTS_FIXED = config.getDouble("Storage-Trait.Costs.Fixed", 5.0);
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Entity defender) {
        try {
            if (CitizensAPI.getNPCRegistry().isNPC(defender)) {
                final NPC npc = CitizensAPI.getNPCRegistry().getNPC(defender);
                return npc == null || npc.data() == null || !(boolean)npc.data().get("protected", (Object)true);
            }
        }
        catch (final Throwable t) {}
        return true;
    }
    
    @Override
    public boolean canHurt(final Player attacker, final Player defender) {
        return this.canHurt(attacker, (Entity)defender);
    }
    
    @Override
    public boolean canLeash(final Player attacker, final Entity defender) {
        try {
            return !CitizensAPI.getNPCRegistry().isNPC(defender);
        }
        catch (final Throwable t) {
            return true;
        }
    }
    
    static {
        CitizensHook.NPC_STORAGE_COSTS_FIXED = 5.0;
        CitizensHook.NPC_STORAGE_COSTS_FACTOR = 1.0;
    }
}
