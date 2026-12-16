// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability.util;

import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.HashMap;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Map;

public class MultiAbilityManager
{
    public static Map<Player, Map<Integer, String>> playerAbilities;
    public static Map<Player, Integer> playerSlot;
    public static Map<Player, String> playerBoundAbility;
    public static List<MultiAbilityInfo> multiAbilityList;
    
    public MultiAbilityManager() {
        manage();
    }
    
    public static void bindMultiAbility(final Player player, final String multiAbility) {
        final BindChangeEvent event = new BindChangeEvent(player, multiAbility, true);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        if (MultiAbilityManager.playerAbilities.containsKey(player)) {
            unbindMultiAbility(player);
        }
        MultiAbilityManager.playerSlot.put(player, player.getInventory().getHeldItemSlot());
        MultiAbilityManager.playerBoundAbility.put(player, multiAbility);
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        final Map<Integer, String> currAbilities = new HashMap<Integer, String>();
        final Iterator<Integer> iterator = bPlayer.getActualAbilities().keySet().iterator();
        int i = 0;
        while (iterator.hasNext()) {
            i = iterator.next();
            currAbilities.put(i, bPlayer.getActualAbilities().get(i));
        }
        MultiAbilityManager.playerAbilities.put(player, currAbilities);
        final List<MultiAbilityInfoSub> modes = getMultiAbility(multiAbility).getAbilities();
        bPlayer.getActualAbilities().clear();
        for (i = 0; i < modes.size(); ++i) {
            if (!player.hasPermission("bending.ability." + multiAbility + "." + modes.get(i).getName())) {
                bPlayer.getActualAbilities().put(Integer.valueOf(i + 1), String.valueOf(modes.get(i).getAbilityColor()) + String.valueOf(ChatColor.STRIKETHROUGH) + modes.get(i).getName());
            }
            else {
                bPlayer.getActualAbilities().put(Integer.valueOf(i + 1), String.valueOf(modes.get(i).getAbilityColor()) + modes.get(i).getName());
            }
        }
        if (player.isOnline()) {
            bPlayer.addCooldown("MAM_Setup", 1L);
            player.getInventory().setHeldItemSlot(0);
        }
    }
    
    public static String getBoundMultiAbility(final Player player) {
        return MultiAbilityManager.playerBoundAbility.get(player);
    }
    
    public static MultiAbilityInfo getMultiAbility(final String multiAbility) {
        for (final MultiAbilityInfo ma : MultiAbilityManager.multiAbilityList) {
            if (ma.getName().equalsIgnoreCase(multiAbility)) {
                return ma;
            }
        }
        return null;
    }
    
    public static boolean hasMultiAbilityBound(final Player player) {
        return MultiAbilityManager.playerAbilities.containsKey(player);
    }
    
    public static boolean hasMultiAbilityBound(final Player player, final String multiAbility) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        return bPlayer != null && MultiAbilityManager.playerAbilities.containsKey(player) && (MultiAbilityManager.playerBoundAbility.get(player).equals(multiAbility) || bPlayer.getBoundAbility() == null);
    }
    
    public static void manage() {
        new BukkitRunnable() {
            public void run() {
                MultiAbilityManager.scrollHotbarSlots();
            }
        }.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
    }
    
    public static void remove(final Player player) {
        MultiAbilityManager.playerAbilities.remove(player);
        MultiAbilityManager.playerBoundAbility.remove(player);
        MultiAbilityManager.playerSlot.remove(player);
    }
    
    public static void removeAll() {
        MultiAbilityManager.playerAbilities.clear();
        MultiAbilityManager.playerSlot.clear();
        MultiAbilityManager.playerBoundAbility.clear();
    }
    
    public static void scrollHotbarSlots() {
        for (final Player player : MultiAbilityManager.playerAbilities.keySet()) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                continue;
            }
            if (!MultiAbilityManager.playerBoundAbility.containsKey(player) || bPlayer.getBoundAbility() != null || !MultiAbilityManager.multiAbilityList.contains(getMultiAbility(MultiAbilityManager.playerBoundAbility.get(player))) || player.getInventory().getHeldItemSlot() < getMultiAbility(MultiAbilityManager.playerBoundAbility.get(player)).getAbilities().size()) {
                continue;
            }
            player.getInventory().setHeldItemSlot(getMultiAbility(MultiAbilityManager.playerBoundAbility.get(player)).getAbilities().size() - 1);
        }
    }
    
    public static void unbindMultiAbility(final Player player) {
        final Map<Integer, String> prevBinds = MultiAbilityManager.playerAbilities.get(player);
        if (prevBinds != null) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer == null) {
                return;
            }
            int lastNonNull = -1;
            for (int i = 1; i < 10; ++i) {
                if (prevBinds.get(i) != null) {
                    lastNonNull = i;
                }
                bPlayer.getActualAbilities().put(i, prevBinds.get(i));
            }
            if (lastNonNull > -1) {
                GeneralMethods.saveAbility(bPlayer, lastNonNull, prevBinds.get(lastNonNull));
            }
            if (player.isOnline()) {
                bPlayer.addCooldown("MAM_Setup", 1L);
            }
            MultiAbilityManager.playerAbilities.remove(player);
        }
        final Integer slot = MultiAbilityManager.playerSlot.get(player);
        if (slot != null) {
            if (player.isOnline()) {
                player.getInventory().setHeldItemSlot((int)slot);
            }
            MultiAbilityManager.playerSlot.remove(player);
        }
        else if (player.isOnline()) {
            player.getInventory().setHeldItemSlot(0);
        }
        MultiAbilityManager.playerBoundAbility.remove(player);
    }
    
    static {
        MultiAbilityManager.playerAbilities = new ConcurrentHashMap<Player, Map<Integer, String>>();
        MultiAbilityManager.playerSlot = new ConcurrentHashMap<Player, Integer>();
        MultiAbilityManager.playerBoundAbility = new ConcurrentHashMap<Player, String>();
        MultiAbilityManager.multiAbilityList = new ArrayList<MultiAbilityInfo>();
    }
    
    public static class MultiAbilityInfo
    {
        private String name;
        private List<MultiAbilityInfoSub> abilities;
        
        public MultiAbilityInfo(final String name, final List<MultiAbilityInfoSub> abilities) {
            this.name = name;
            this.abilities = abilities;
        }
        
        public List<MultiAbilityInfoSub> getAbilities() {
            return this.abilities;
        }
        
        public void setAbilities(final List<MultiAbilityInfoSub> abilities) {
            this.abilities = abilities;
        }
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String name) {
            this.name = name;
        }
    }
    
    public static class MultiAbilityInfoSub
    {
        private String name;
        private Element element;
        
        public MultiAbilityInfoSub(final String name, final Element element) {
            this.name = name;
            this.element = element;
        }
        
        public Element getElement() {
            return this.element;
        }
        
        public void setElement(final Element element) {
            this.element = element;
        }
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String name) {
            this.name = name;
        }
        
        public ChatColor getAbilityColor() {
            return (this.element != null) ? this.element.getColor() : null;
        }
    }
}
