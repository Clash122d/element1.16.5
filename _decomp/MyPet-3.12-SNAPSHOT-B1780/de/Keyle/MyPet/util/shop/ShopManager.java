// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.shop;

import java.util.Collections;
import java.util.Set;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import de.Keyle.MyPet.util.hooks.VaultHook;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import de.Keyle.MyPet.api.exceptions.InvalidSkilltreeException;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.configuration.file.YamlConfiguration;
import de.Keyle.MyPet.api.util.service.Load;
import de.Keyle.MyPet.api.util.service.ServiceName;
import de.Keyle.MyPet.api.util.service.types.ShopService;

@ServiceName("ShopManager")
@Load(Load.State.OnReady)
public class ShopManager implements ShopService
{
    YamlConfiguration config;
    protected Map<String, PetShop> shops;
    protected String defaultShop;
    
    public ShopManager() {
        this.shops = new HashMap<String, PetShop>();
        this.defaultShop = null;
    }
    
    @Override
    public boolean onEnable() {
        final File petConfigFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "pet-shops.yml");
        this.config = new YamlConfiguration();
        if (petConfigFile.exists()) {
            try {
                this.config.load(petConfigFile);
            }
            catch (final IOException | InvalidConfigurationException e) {
                e.printStackTrace();
            }
        }
        final ConfigurationSection shops = this.config.getConfigurationSection("Shops");
        if (shops != null) {
            this.shops.clear();
            for (final String name : shops.getKeys(false)) {
                final PetShop shop = new PetShop(name);
                try {
                    shop.load(shops.getConfigurationSection(name));
                    if (this.defaultShop == null && shop.isDefault()) {
                        this.defaultShop = name;
                    }
                    this.shops.put(name, shop);
                }
                catch (final InvalidSkilltreeException e2) {
                    MyPetApi.getMyPetLogger().warning("Your config file is invalid for shop:", name);
                    MyPetApi.getMyPetLogger().warning(e2.getMessage());
                }
                catch (final Exception e3) {
                    MyPetApi.getMyPetLogger().warning("Your config file is invalid for shop:", name);
                }
            }
        }
        return true;
    }
    
    @Override
    public void onDisable() {
    }
    
    @Override
    public void open(final String name, final Player player) {
        if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
            player.sendMessage(Translation.getString("Message.No.Economy", player));
            return;
        }
        final PetShop shop = this.shops.get(name);
        if (shop != null) {
            shop.open(player);
        }
        else {
            player.sendMessage(Translation.getString("Message.Shop.NotFound", player));
        }
    }
    
    @Override
    public void open(final Player player) {
        if (this.defaultShop != null) {
            this.open(this.defaultShop, player);
        }
        else {
            if (!MyPetApi.getPluginHookManager().isHookActive(VaultHook.class)) {
                player.sendMessage(Translation.getString("Message.No.Economy", player));
                return;
            }
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
        }
    }
    
    public PetShop getShop(final String name) {
        return this.shops.get(name);
    }
    
    @Override
    public String getDefaultShopName() {
        return this.defaultShop;
    }
    
    @Override
    public Set<String> getShopNames() {
        return Collections.unmodifiableSet((Set<? extends String>)this.shops.keySet());
    }
}
