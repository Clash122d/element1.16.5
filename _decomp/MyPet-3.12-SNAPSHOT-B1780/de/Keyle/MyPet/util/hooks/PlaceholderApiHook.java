// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.player.DonateCheck;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.Colorizer;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.BehaviorImpl;
import de.Keyle.MyPet.api.util.ConfigItem;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.Material;
import de.Keyle.MyPet.api.entity.MyPet;
import org.bukkit.event.EventHandler;
import me.clip.placeholderapi.events.PlaceholderHookUnloadEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.MyPetApi;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.HashMap;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.Map;
import de.Keyle.MyPet.api.util.hooks.PluginHookName;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

@PluginHookName("PlaceholderAPI")
public class PlaceholderApiHook implements PluginHook
{
    Map<String, PlaceHolder> placeHolders;
    PlaceholderExpansion myPetExpansion;
    
    public PlaceholderApiHook() {
        this.placeHolders = new HashMap<String, PlaceHolder>();
    }
    
    @Override
    public boolean onEnable() {
        final boolean loaded = this.registerParentPlaceHolder();
        if (loaded) {
            this.registerPlaceholder();
            final PlaceholderAPIPlugin plugin = MyPetApi.getPluginHookManager().getPluginInstance(PlaceholderAPIPlugin.class).get();
            if (Util.versionCompare(plugin.getDescription().getVersion(), "2.8.5") < 0) {
                Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)MyPetApi.getPlugin());
            }
        }
        return loaded;
    }
    
    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener)this);
        this.myPetExpansion = null;
    }
    
    @EventHandler
    public void on(final PlaceholderHookUnloadEvent event) {
        if (event.getHook() == this.myPetExpansion) {
            Bukkit.getScheduler().runTaskLater((Plugin)MyPetApi.getPlugin(), () -> this.myPetExpansion.register(), 0L);
        }
    }
    
    public void registerPlaceholder() {
        this.placeHolders.put("name", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getPetName();
            }
        });
        this.placeHolders.put("level", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getExperience().getLevel();
            }
        });
        this.placeHolders.put("exp", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return String.format("%.2f", pet.getExp());
            }
        });
        this.placeHolders.put("exp_long", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getExp();
            }
        });
        this.placeHolders.put("type", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getPetType().name();
            }
        });
        this.placeHolders.put("status", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getStatus().name();
            }
        });
        this.placeHolders.put("health", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return String.format("%.2f", pet.getHealth());
            }
        });
        this.placeHolders.put("health_long", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getHealth();
            }
        });
        this.placeHolders.put("health_max", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return String.format("%.2f", pet.getMaxHealth());
            }
        });
        this.placeHolders.put("health_max_long", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getMaxHealth();
            }
        });
        this.placeHolders.put("respawn_time", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getRespawnTime();
            }
        });
        this.placeHolders.put("saturation", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return String.format("%.2f", pet.getSaturation());
            }
        });
        this.placeHolders.put("saturation_long", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return "" + pet.getSaturation();
            }
        });
        this.placeHolders.put("petfood", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                final String foodString = String.join(", ", (Iterable<? extends CharSequence>)MyPetApi.getMyPetInfo().getFood(pet.getPetType()).stream().filter(configItem -> configItem.getItem() != null && configItem.getItem().getType() != Material.AIR).map(configItem -> configItem.getItem().getType().name()).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                return foodString;
            }
        });
        this.placeHolders.put("uuid", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getUUID().toString();
            }
        });
        this.placeHolders.put("behavior", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getSkills().has(BehaviorImpl.class) ? pet.getSkills().get(BehaviorImpl.class).getBehavior().name() : "Normal";
            }
        });
        this.placeHolders.put("skilltree_display", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return (pet.getSkilltree() != null) ? Colorizer.setColors(pet.getSkilltree().getDisplayName()) : "";
            }
        });
        this.placeHolders.put("skilltree_name", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return (pet.getSkilltree() != null) ? pet.getSkilltree().getName() : "";
            }
        });
        this.placeHolders.put("world_group", new PlaceHolder<MyPet>(MyPet.class) {
            @Override
            public String getValue(final MyPet pet) {
                return pet.getWorldGroup();
            }
        });
        this.placeHolders.put("player_is_premium", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.Premium) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_is_donator", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.Donator) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_is_creator", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.Creator) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_is_developer", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.Developer) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_is_translator", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.Translator) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_is_none", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return (player.getDonationRank() == DonateCheck.DonationRank.None) ? "yes" : "no";
            }
        });
        this.placeHolders.put("player_particle_rank", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return player.getDonationRank().name();
            }
        });
        this.placeHolders.put("player_language", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return player.getLanguage();
            }
        });
        this.placeHolders.put("player_uuid_internal", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return player.getInternalUUID().toString();
            }
        });
        this.placeHolders.put("has_pet", new PlaceHolder<Player>(Player.class) {
            @Override
            public String getValue(final Player player) {
                return (MyPetApi.getPlayerManager().isMyPetPlayer(player) && MyPetApi.getMyPetManager().hasActiveMyPet(player)) ? "yes" : "no";
            }
        });
        this.placeHolders.put("idle_volume", new PlaceHolder<MyPetPlayer>(MyPetPlayer.class) {
            @Override
            public String getValue(final MyPetPlayer player) {
                return Math.round(player.getPetLivingSoundVolume() * 100.0f) + "%";
            }
        });
    }
    
    public boolean registerParentPlaceHolder() {
        this.myPetExpansion = new PlaceholderExpansion() {
            public boolean canRegister() {
                return true;
            }
            
            public boolean persist() {
                return true;
            }
            
            public String getAuthor() {
                return MyPetApi.getPlugin().getDescription().getAuthors().toString();
            }
            
            public String getIdentifier() {
                return "mypet";
            }
            
            public String getPlugin() {
                return "MyPet";
            }
            
            public String getVersion() {
                return "1.0.4";
            }
            
            public String onPlaceholderRequest(final Player p, final String identifier) {
                if (p == null) {
                    return null;
                }
                if (!PlaceholderApiHook.this.placeHolders.containsKey(identifier)) {
                    return null;
                }
                final PlaceHolder placeHolder = PlaceholderApiHook.this.placeHolders.get(identifier);
                if (placeHolder.getHolderClass() == Player.class) {
                    return placeHolder.getValue(p);
                }
                if (placeHolder.getHolderClass() == MyPetPlayer.class && MyPetApi.getPlayerManager().isMyPetPlayer(p)) {
                    return placeHolder.getValue(MyPetApi.getPlayerManager().getMyPetPlayer(p));
                }
                if (placeHolder.getHolderClass() == MyPet.class && MyPetApi.getPlayerManager().isMyPetPlayer(p)) {
                    final MyPetPlayer petPlayer = MyPetApi.getPlayerManager().getMyPetPlayer(p);
                    if (petPlayer.hasMyPet()) {
                        return placeHolder.getValue(petPlayer.getMyPet());
                    }
                }
                return "";
            }
        };
        return this.myPetExpansion.register();
    }
    
    abstract class PlaceHolder<T>
    {
        Class<T> clazz;
        
        public PlaceHolder(final Class<T> clazz) {
            this.clazz = clazz;
        }
        
        public abstract String getValue(final T p0);
        
        public Class<T> getHolderClass() {
            return this.clazz;
        }
    }
}
