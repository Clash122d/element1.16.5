// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import java.util.Iterator;
import de.Keyle.MyPet.commands.admin.CommandOptionCreate;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.exceptions.MyPetTypeNotFoundException;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.ArrayList;
import de.Keyle.MyPet.util.shop.ShopMyPet;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.util.UUID;
import de.Keyle.MyPet.api.WorldGroup;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.event.inventory.ClickType;
import org.black_ixx.bossshop.core.BSBuy;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;
import java.util.List;
import org.black_ixx.bossshop.core.rewards.BSRewardType;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("BossShopPro")
public class BossShopProHook implements PluginHook
{
    @Override
    public boolean onEnable() {
        new MyPetReward().register();
        return true;
    }
    
    @Override
    public void onDisable() {
        try {
            final Field FIELD_TYPES = BSRewardType.class.getDeclaredField("types");
            FIELD_TYPES.setAccessible(true);
            final List<BSRewardType> types = (List<BSRewardType>)FIELD_TYPES.get(null);
            types.removeIf(type -> type.getClass().getName().equals("MyPetReward"));
        }
        catch (final NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }
    
    class MyPetReward extends BSRewardType
    {
        public void enableType() {
        }
        
        public Object createObject(final Object o, final boolean force_final_state) {
            return o;
        }
        
        public boolean validityCheck(final String item_name, final Object o) {
            return true;
        }
        
        public boolean canBuy(final Player p, final BSBuy buy, final boolean message_if_no_success, final Object reward, final ClickType clickType) {
            if (MyPetApi.getPlayerManager().isMyPetPlayer(p)) {
                final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(p);
                if (owner.hasMyPet() && !Permissions.has(owner, "MyPet.shop.storage")) {
                    p.sendMessage(Translation.getString("Message.Command.Trade.Receiver.HasPet", p));
                    return false;
                }
            }
            return true;
        }
        
        public void giveReward(final Player p, final BSBuy buy, final Object reward, final ClickType clickType) {
            final ShopMyPet pet = this.parsePet(reward);
            MyPetPlayer petOwner;
            if (MyPetApi.getPlayerManager().isMyPetPlayer(p)) {
                petOwner = MyPetApi.getPlayerManager().getMyPetPlayer(p);
            }
            else {
                petOwner = MyPetApi.getPlayerManager().registerMyPetPlayer(p);
            }
            pet.setOwner(petOwner);
            final StoredMyPet clonedPet = MyPetApi.getMyPetManager().getInactiveMyPetFromMyPet(pet);
            clonedPet.setOwner(petOwner);
            clonedPet.setWorldGroup(WorldGroup.getGroupByWorld(p.getWorld().getName()).getName());
            clonedPet.setUUID(null);
            MyPetApi.getRepository().addMyPet(clonedPet, new RepositoryCallback<Boolean>() {
                @Override
                public void callback(final Boolean value) {
                    if (petOwner.hasMyPet()) {
                        p.sendMessage(Util.formatText(Translation.getString("Message.Shop.SuccessStorage", p), clonedPet.getPetName()));
                    }
                    else {
                        petOwner.setMyPetForWorldGroup(WorldGroup.getGroupByWorld(p.getWorld().getName()), clonedPet.getUUID());
                        MyPetApi.getRepository().updateMyPetPlayer(petOwner, null);
                        final MyPet activePet = MyPetApi.getMyPetManager().activateMyPet(clonedPet).get();
                        activePet.createEntity();
                    }
                }
            });
        }
        
        public String getDisplayReward(final Player p, final BSBuy buy, final Object reward, final ClickType clickType) {
            final ShopMyPet pet = this.parsePet(reward);
            return pet.getPetName();
        }
        
        public String[] createNames() {
            return new String[] { "mypet" };
        }
        
        public boolean mightNeedShopUpdate() {
            return true;
        }
        
        protected ShopMyPet parsePet(final Object o) {
            final ShopMyPet pet = new ShopMyPet("" + o.hashCode());
            String[] optionsArray = null;
            if (o instanceof ArrayList) {
                for (final Object os : (ArrayList)o) {
                    if (os instanceof String) {
                        final String setting = os.toString();
                        if (setting.toLowerCase().startsWith("name:")) {
                            pet.setPetName(setting.substring(5));
                        }
                        else if (setting.toLowerCase().startsWith("skilltree:")) {
                            final String skilltreeName = setting.substring(10);
                            final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skilltreeName);
                            pet.setSkilltree(skilltree);
                        }
                        else if (setting.toLowerCase().startsWith("pettype:")) {
                            try {
                                pet.setPetType(MyPetType.byName(setting.substring(8)));
                            }
                            catch (final MyPetTypeNotFoundException e) {
                                MyPetApi.getLogger().info("[BossShop] " + setting.substring(9) + " is not a valid pet type!");
                            }
                        }
                        else {
                            if (!setting.toLowerCase().startsWith("exp:")) {
                                continue;
                            }
                            final String exp = setting.substring(4);
                            if (!Util.isDouble(exp)) {
                                continue;
                            }
                            pet.setExp(Double.parseDouble(exp));
                        }
                    }
                    else {
                        if (!(os instanceof ArrayList)) {
                            continue;
                        }
                        final ArrayList options = (ArrayList)os;
                        if (options.size() <= 0) {
                            continue;
                        }
                        optionsArray = new String[options.size()];
                        for (int i = 0; i < options.size(); ++i) {
                            optionsArray[i] = options.get(i).toString();
                        }
                    }
                }
            }
            if (optionsArray != null) {
                final TagCompound compound = new TagCompound();
                CommandOptionCreate.createInfo(pet.getPetType(), optionsArray, compound);
                pet.setInfo(compound);
            }
            return pet;
        }
    }
}
