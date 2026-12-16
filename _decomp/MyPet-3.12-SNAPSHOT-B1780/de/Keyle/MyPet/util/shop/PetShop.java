// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.shop;

import java.util.Queue;
import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import java.util.ArrayDeque;
import de.Keyle.MyPet.api.util.configuration.Try;
import org.bukkit.configuration.ConfigurationSection;
import de.Keyle.MyPet.api.Configuration;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.HumanEntity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.EnumSelector;
import org.bukkit.Material;
import de.Keyle.MyPet.api.gui.IconMenuItem;
import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.api.gui.IconMenu;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.Event;
import de.Keyle.MyPet.api.event.MyPetCreateEvent;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import de.Keyle.MyPet.api.WorldGroup;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import org.bukkit.Bukkit;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import org.bukkit.scheduler.BukkitRunnable;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.util.hooks.VaultHook;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.entity.Player;
import java.util.HashMap;
import de.Keyle.MyPet.api.skill.skilltree.SkilltreeIcon;
import de.Keyle.MyPet.api.util.WalletType;
import java.util.Map;

public class PetShop
{
    protected String name;
    protected String displayName;
    protected Map<Integer, ShopMyPet> pets;
    protected WalletType wallet;
    protected int position;
    protected SkilltreeIcon icon;
    protected String walletOwner;
    protected boolean defaultShop;
    protected double privateWallet;
    
    public PetShop(final String name) {
        this.displayName = "Pet - Shop";
        this.pets = new HashMap<Integer, ShopMyPet>();
        this.wallet = WalletType.None;
        this.position = -1;
        this.icon = new SkilltreeIcon().setMaterial("chest");
        this.walletOwner = null;
        this.defaultShop = false;
        this.privateWallet = 0.0;
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
    
    public void open(final Player player) {
        if (!MyPetApi.getHookHelper().isEconomyEnabled()) {
            player.sendMessage(Translation.getString("Message.No.Economy", player));
            return;
        }
        final VaultHook economyHook = (VaultHook)MyPetApi.getHookHelper().getEconomy();
        final IconMenu shop = new IconMenu(Colorizer.setColors(this.displayName), event -> {
            if (this.pets.containsKey(event.getPosition())) {
                final ShopMyPet pet2 = this.pets.get(event.getPosition());
                if (pet2 != null) {
                    final Player p = event.getPlayer();
                    MyPetPlayer owner;
                    if (MyPetApi.getPlayerManager().isMyPetPlayer(p)) {
                        owner = MyPetApi.getPlayerManager().getMyPetPlayer(player);
                        if (owner.hasMyPet() && !Permissions.has(owner, "MyPet.shop.storage")) {
                            p.sendMessage(Translation.getString("Message.Command.Trade.Receiver.HasPet", player));
                            return;
                        }
                    }
                    else {
                        owner = null;
                    }
                    final BukkitRunnable confirmRunner = new BukkitRunnable() {
                        final /* synthetic */ Player val$player;
                        final /* synthetic */ ShopMyPet val$pet;
                        final /* synthetic */ VaultHook val$economyHook;
                        final /* synthetic */ Player val$p;
                        final /* synthetic */ MyPetPlayer val$owner;
                        
                        public void run() {
                            final IconMenu menu = new IconMenu(Util.formatText(Translation.getString("Message.Shop.Confirm.Title", this.val$player), this.val$pet.getPetName(), this.val$economyHook.getEconomy().format(this.val$pet.getPrice())), event1 -> {
                                final Object val$pet = this.val$pet;
                                final Object val$economyHook = this.val$economyHook;
                                final Object val$p = this.val$p;
                                final Object val$player = this.val$player;
                                final Object val$owner = this.val$owner;
                                if (event1.getPosition() == 3) {
                                    if (pet.getPrice() > 0.0) {
                                        if (economyHook.canPay(p.getUniqueId(), pet.getPrice())) {
                                            if (economyHook.getEconomy().withdrawPlayer((OfflinePlayer)p, pet.getPrice()).transactionSuccess()) {
                                                switch (PetShop.this.wallet) {
                                                    case Bank: {
                                                        economyHook.getEconomy().bankDeposit(PetShop.this.walletOwner, pet.getPrice());
                                                        break;
                                                    }
                                                    case Player: {
                                                        economyHook.getEconomy().depositPlayer(Bukkit.getOfflinePlayer(UUID.fromString(PetShop.this.walletOwner)), pet.getPrice());
                                                    }
                                                    case Private: {
                                                        PetShop.this.depositPrivate(pet.getPrice());
                                                        break;
                                                    }
                                                }
                                            }
                                            else {
                                                p.sendMessage(Translation.getString("Message.No.Money", player));
                                                return;
                                            }
                                        }
                                        else {
                                            p.sendMessage(Translation.getString("Message.Shop.NoMoney", player));
                                            return;
                                        }
                                    }
                                    MyPetPlayer petOwner;
                                    if (owner == null) {
                                        petOwner = MyPetApi.getPlayerManager().registerMyPetPlayer(player);
                                    }
                                    else {
                                        petOwner = owner;
                                    }
                                    pet.setOwner(petOwner);
                                    final StoredMyPet clonedPet = MyPetApi.getMyPetManager().getInactiveMyPetFromMyPet(pet);
                                    clonedPet.setOwner(petOwner);
                                    clonedPet.setWorldGroup(WorldGroup.getGroupByWorld(player.getWorld().getName()).getName());
                                    clonedPet.setUUID(null);
                                    MyPetApi.getRepository().addMyPet(clonedPet, new RepositoryCallback<Boolean>() {
                                        final /* synthetic */ Player val$p;
                                        final /* synthetic */ Player val$player;
                                        final /* synthetic */ StoredMyPet val$clonedPet;
                                        final /* synthetic */ VaultHook val$economyHook;
                                        final /* synthetic */ ShopMyPet val$pet;
                                        final /* synthetic */ MyPetPlayer val$petOwner;
                                        
                                        @Override
                                        public void callback(final Boolean value) {
                                            this.val$p.sendMessage(Util.formatText(Translation.getString("Message.Shop.Success", this.val$player), this.val$clonedPet.getPetName(), this.val$economyHook.getEconomy().format(this.val$pet.getPrice())));
                                            final MyPetCreateEvent createEvent = new MyPetCreateEvent(this.val$clonedPet, MyPetCreateEvent.Source.PetShop);
                                            Bukkit.getServer().getPluginManager().callEvent((Event)createEvent);
                                            if (this.val$petOwner.hasMyPet()) {
                                                this.val$p.sendMessage(Util.formatText(Translation.getString("Message.Shop.SuccessStorage", this.val$player), this.val$clonedPet.getPetName()));
                                            }
                                            else {
                                                this.val$petOwner.setMyPetForWorldGroup(WorldGroup.getGroupByWorld(this.val$player.getWorld().getName()), this.val$clonedPet.getUUID());
                                                MyPetApi.getRepository().updateMyPetPlayer(this.val$petOwner, null);
                                                final MyPet activePet = MyPetApi.getMyPetManager().activateMyPet(this.val$clonedPet).get();
                                                activePet.createEntity();
                                            }
                                        }
                                    });
                                }
                                event1.setWillClose(true);
                                event1.setWillDestroy(true);
                                return;
                            }, (Plugin)MyPetApi.getPlugin());
                            final IconMenuItem icon = new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "WOOL", "LIME_WOOL")).setData(5).setTitle(ChatColor.GREEN + Translation.getString("Name.Yes", this.val$player)).setLore(ChatColor.RESET + Util.formatText(Translation.getString("Message.Shop.Confirm.Yes", this.val$player), this.val$pet.getPetName(), this.val$economyHook.getEconomy().format(this.val$pet.getPrice())));
                            if (this.val$owner != null && this.val$owner.hasMyPet()) {
                                icon.addLoreLine("").addLoreLine(Translation.getString("Message.Shop.Confirm.SendStorage", this.val$player));
                            }
                            menu.setOption(3, icon);
                            menu.setOption(5, new IconMenuItem().setMaterial(EnumSelector.find(Material.class, "WOOL", "RED_WOOL")).setData(14).setTitle(ChatColor.RED + Translation.getString("Name.No", this.val$player)).setLore(ChatColor.RESET + Util.formatText(Translation.getString("Message.Shop.Confirm.No", this.val$player), this.val$pet.getPetName(), this.val$economyHook.getEconomy().format(this.val$pet.getPrice()))));
                            menu.open((HumanEntity)this.val$player);
                        }
                    };
                    if (owner != null && owner.hasMyPet()) {
                        MyPetApi.getRepository().getMyPets(owner, new RepositoryCallback<List<StoredMyPet>>() {
                            final /* synthetic */ Player val$player;
                            final /* synthetic */ Player val$p;
                            final /* synthetic */ BukkitRunnable val$confirmRunner;
                            
                            @Override
                            public void callback(final List<StoredMyPet> value) {
                                final int petCount = PetShop.this.getInactivePetCount(value, WorldGroup.getGroupByWorld(this.val$player.getWorld().getName()).getName()) - 1;
                                final int limit = PetShop.this.getMaxPetCount(this.val$p);
                                if (petCount >= limit) {
                                    this.val$p.sendMessage(Util.formatText(Translation.getString("Message.Command.Switch.Limit", this.val$player), limit));
                                    return;
                                }
                                this.val$confirmRunner.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
                            }
                        });
                    }
                    else {
                        confirmRunner.runTaskLater((Plugin)MyPetApi.getPlugin(), 5L);
                    }
                }
            }
            return;
        }, (Plugin)MyPetApi.getPlugin());
        final double balance = economyHook.getBalance((OfflinePlayer)player);
        for (final int pos : this.pets.keySet()) {
            final ShopMyPet pet = this.pets.get(pos);
            final IconMenuItem icon = pet.getIcon();
            final ChatColor canPay = (balance >= pet.getPrice()) ? ChatColor.GREEN : ChatColor.RED;
            icon.addLoreLine(ChatColor.RESET + "" + ChatColor.BLUE + Translation.getString("Name.Price", player) + ": " + canPay + economyHook.getEconomy().format(pet.getPrice()), 0);
            shop.setOption(pos, icon);
        }
        shop.open((HumanEntity)player);
    }
    
    public int getMaxPetCount(final Player p) {
        int maxPetCount = 0;
        if (Permissions.has(p, "MyPet.admin")) {
            maxPetCount = Configuration.Misc.MAX_STORED_PET_COUNT;
        }
        else {
            for (int i = Configuration.Misc.MAX_STORED_PET_COUNT; i > 0; --i) {
                if (Permissions.has(p, "MyPet.petstorage.limit." + i)) {
                    maxPetCount = i;
                    break;
                }
            }
        }
        return maxPetCount;
    }
    
    private int getInactivePetCount(final List<StoredMyPet> pets, final String worldGroup) {
        int inactivePetCount = 0;
        for (final StoredMyPet pet : pets) {
            if (!pet.getWorldGroup().equals(worldGroup)) {
                continue;
            }
            ++inactivePetCount;
        }
        return inactivePetCount;
    }
    
    public void depositPrivate(final double amount) {
        this.privateWallet += amount;
    }
    
    public boolean isDefault() {
        return this.defaultShop;
    }
    
    public void load(final ConfigurationSection section) {
        Try.tryToLoad("Name", () -> this.displayName = section.getString("Name", this.name));
        Try.tryToLoad("Default", () -> this.defaultShop = section.getBoolean("Default", false));
        Try.tryToLoad("Position", () -> this.position = section.getInt("Position", -1));
        Try.tryToLoad("Icon", () -> {
            if (section.contains("Icon")) {
                final ConfigurationSection iconSection = section.getConfigurationSection("Icon");
                final SkilltreeIcon icon = new SkilltreeIcon();
                Try.tryToLoad("Icon.Material", () -> {
                    if (iconSection.contains("Material")) {
                        icon.setMaterial(iconSection.getString("Material", "chest"));
                    }
                    return;
                });
                Try.tryToLoad("Icon.Glowing", () -> {
                    if (iconSection.contains("Glowing")) {
                        icon.setGlowing(iconSection.getBoolean("Glowing", false));
                    }
                    return;
                });
                this.icon = icon;
            }
            return;
        });
        Try.tryToLoad("Balance.Type", () -> {
            this.wallet = WalletType.getByName(section.getString("Balance.Type", ""));
            if (this.wallet == null) {
                this.wallet = WalletType.None;
            }
            switch (this.wallet) {
                case Bank:
                case Player: {
                    Try.tryToLoad("Display Name", () -> this.walletOwner = section.getString("Balance.Owner", (String)null));
                    break;
                }
            }
            return;
        });
        Try.tryToLoad("Pets", () -> {
            final ConfigurationSection pets = section.getConfigurationSection("Pets");
            if (pets == null) {
                MyPetApi.getLogger().warning(this.displayName + " shop failed to load! Please check your shop config.");
            }
            else {
                final ArrayDeque filler = new ArrayDeque<ShopMyPet>();
                pets.getKeys(false).iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String name = iterator.next();
                    Try.tryToLoad("Pets." + name, () -> {
                        final ShopMyPet pet2 = new ShopMyPet(name);
                        try {
                            pet2.load(pets.getConfigurationSection(name));
                            final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
                            converters.iterator();
                            final Iterator iterator2;
                            while (iterator2.hasNext()) {
                                final RepositoryMyPetConverterService converter = iterator2.next();
                                converter.convert(pet2);
                            }
                            if (Util.isBetween(0, 53, pet2.getPosition())) {
                                this.pets.put(pet2.getPosition(), pet2);
                            }
                            else {
                                filler.add(pet2);
                            }
                        }
                        catch (final MyPetTypeNotFoundException ex) {}
                        return;
                    });
                }
                int slot = 0;
                while (!filler.isEmpty() && slot < 54) {
                    if (this.pets.containsKey(slot)) {
                        ++slot;
                    }
                    else {
                        final ShopMyPet pet = (ShopMyPet)filler.poll();
                        this.pets.put(slot, pet);
                    }
                }
            }
        });
    }
    
    public int getPosition() {
        return this.position;
    }
    
    public void setPosition(final int position) {
        this.position = position;
    }
    
    public SkilltreeIcon getIcon() {
        return this.icon;
    }
    
    public void setIcon(final SkilltreeIcon icon) {
        this.icon = icon;
    }
}
