// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability.util;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import java.util.Collections;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.Element;
import java.util.Collection;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.util.ReflectionHandler;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.earthbending.combo.EarthDomeOthers;
import com.projectkorra.projectkorra.util.ClickType;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import java.util.List;
import java.util.Map;

public class ComboManager
{
    private static final long CLEANUP_DELAY = 1200L;
    private static final Map<String, List<AbilityInformation>> RECENTLY_USED;
    private static final Map<String, ComboAbilityInfo> COMBO_ABILITIES;
    private static final Map<String, String> AUTHORS;
    private static final Map<String, String> DESCRIPTIONS;
    private static final Map<String, String> INSTRUCTIONS;
    
    public ComboManager() {
        ComboManager.COMBO_ABILITIES.clear();
        ComboManager.DESCRIPTIONS.clear();
        ComboManager.INSTRUCTIONS.clear();
        if (ConfigManager.defaultConfig.get().getBoolean("Abilities.Earth.EarthDome.Enabled")) {
            final ArrayList<AbilityInformation> earthDomeOthers = new ArrayList<AbilityInformation>();
            earthDomeOthers.add(new AbilityInformation("RaiseEarth", ClickType.RIGHT_CLICK_BLOCK));
            earthDomeOthers.add(new AbilityInformation("Shockwave", ClickType.LEFT_CLICK));
            ComboManager.COMBO_ABILITIES.put("EarthDomeOthers", new ComboAbilityInfo("EarthDomeOthers", earthDomeOthers, EarthDomeOthers.class));
        }
        startCleanupTask();
    }
    
    public static void addComboAbility(final Player player, final ClickType type) {
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        final String abilityName = bPlayer.getBoundAbilityName();
        if (abilityName == null) {
            return;
        }
        final AbilityInformation info = new AbilityInformation(abilityName, type, System.currentTimeMillis());
        addRecentAbility(player, info);
        final ComboAbilityInfo comboAbil = checkForValidCombo(player);
        if (comboAbil == null) {
            return;
        }
        if (!player.hasPermission("bending.ability." + comboAbil.getName())) {
            return;
        }
        Bukkit.getScheduler().runTaskLater((Plugin)ProjectKorra.plugin, () -> {
            final Object patt2980$temp = comboAbil.getComboType();
            if (patt2980$temp instanceof final Class clazz) {
                try {
                    ReflectionHandler.instantiateObject(clazz, player);
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
            else {
                final Object patt3288$temp = comboAbil.getComboType();
                if (patt3288$temp instanceof final ComboAbility comboAbility) {
                    comboAbility.createNewComboInstance(player);
                }
            }
        }, 1L);
    }
    
    public static void addRecentAbility(final Player player, final AbilityInformation info) {
        final List<AbilityInformation> list = ComboManager.RECENTLY_USED.computeIfAbsent(player.getName(), s -> new ArrayList());
        list.add(info);
    }
    
    public static ComboAbilityInfo checkForValidCombo(final Player player) {
        final List<AbilityInformation> playerCombo = getRecentlyUsedAbilities(player, 8);
        for (final ComboAbilityInfo customAbility : ComboManager.COMBO_ABILITIES.values()) {
            final List<AbilityInformation> abilityCombo = customAbility.getAbilities();
            final int size = abilityCombo.size();
            if (playerCombo.size() < size) {
                continue;
            }
            boolean isValid = true;
            for (int i = 1; i <= size; ++i) {
                final AbilityInformation playerInfo = playerCombo.get(playerCombo.size() - i);
                final AbilityInformation comboInfo = abilityCombo.get(abilityCombo.size() - i);
                if (!playerInfo.getAbilityName().equals(comboInfo.getAbilityName()) || playerInfo.getClickType() != ClickType.LEFT_CLICK_ENTITY || comboInfo.getClickType() != ClickType.LEFT_CLICK) {
                    if (!playerInfo.equalsWithoutTime(comboInfo)) {
                        isValid = false;
                        break;
                    }
                }
            }
            if (isValid) {
                return customAbility;
            }
        }
        return null;
    }
    
    public static void cleanupOldCombos() {
        ComboManager.RECENTLY_USED.clear();
    }
    
    public static List<AbilityInformation> getRecentlyUsedAbilities(final Player player, final int amount) {
        final String name = player.getName();
        final List<AbilityInformation> list = ComboManager.RECENTLY_USED.get(name);
        if (list == null) {
            return new ArrayList<AbilityInformation>();
        }
        if (list.size() < amount) {
            return new ArrayList<AbilityInformation>(list);
        }
        final List<AbilityInformation> tempList = new ArrayList<AbilityInformation>();
        for (int i = 0; i < amount; ++i) {
            tempList.add(0, list.get(list.size() - 1 - i));
        }
        return tempList;
    }
    
    public static List<String> getCombosForElement(final Element element) {
        final List<String> list = new ArrayList<String>();
        for (final String comboAbility : ComboManager.COMBO_ABILITIES.keySet()) {
            final CoreAbility coreAbility = CoreAbility.getAbility(comboAbility);
            if (coreAbility == null) {
                continue;
            }
            Element abilElement = coreAbility.getElement();
            if (abilElement instanceof final Element.SubElement subElement) {
                abilElement = subElement.getParentElement();
            }
            if (abilElement != element) {
                continue;
            }
            list.add(comboAbility);
        }
        Collections.sort(list);
        return list;
    }
    
    public static void startCleanupTask() {
        Bukkit.getScheduler().runTaskTimer((Plugin)ProjectKorra.plugin, ComboManager::cleanupOldCombos, 1L, 1200L);
    }
    
    public static long getCleanupDelay() {
        return 1200L;
    }
    
    public static Map<String, ComboAbilityInfo> getComboAbilities() {
        return ComboManager.COMBO_ABILITIES;
    }
    
    public static Map<String, String> getAuthors() {
        return ComboManager.AUTHORS;
    }
    
    public static Map<String, String> getDescriptions() {
        return ComboManager.DESCRIPTIONS;
    }
    
    public static Map<String, String> getInstructions() {
        return ComboManager.INSTRUCTIONS;
    }
    
    static {
        RECENTLY_USED = (Map)FastMap.newMap();
        COMBO_ABILITIES = (Map)FastMap.newMap();
        AUTHORS = (Map)FastMap.newMap();
        DESCRIPTIONS = (Map)FastMap.newMap();
        INSTRUCTIONS = (Map)FastMap.newMap();
    }
    
    public static class AbilityInformation
    {
        private String abilityName;
        private ClickType clickType;
        private long time;
        
        public AbilityInformation(final String name, final ClickType type) {
            this(name, type, 0L);
        }
        
        public boolean equalsWithoutTime(final AbilityInformation info) {
            return this.getAbilityName().equals(info.getAbilityName()) && this.getClickType().equals(info.getClickType());
        }
        
        @Override
        public String toString() {
            return this.abilityName + " " + String.valueOf(this.clickType) + " " + this.time;
        }
        
        @Generated
        public String getAbilityName() {
            return this.abilityName;
        }
        
        @Generated
        public ClickType getClickType() {
            return this.clickType;
        }
        
        @Generated
        public long getTime() {
            return this.time;
        }
        
        @Generated
        public void setAbilityName(final String abilityName) {
            this.abilityName = abilityName;
        }
        
        @Generated
        public void setClickType(final ClickType clickType) {
            this.clickType = clickType;
        }
        
        @Generated
        public void setTime(final long time) {
            this.time = time;
        }
        
        @Generated
        public AbilityInformation(final String abilityName, final ClickType clickType, final long time) {
            this.abilityName = abilityName;
            this.clickType = clickType;
            this.time = time;
        }
    }
    
    public static class ComboAbilityInfo
    {
        private String name;
        private List<AbilityInformation> abilities;
        private Object comboType;
        
        @Override
        public String toString() {
            return this.name;
        }
        
        @Generated
        public String getName() {
            return this.name;
        }
        
        @Generated
        public List<AbilityInformation> getAbilities() {
            return this.abilities;
        }
        
        @Generated
        public Object getComboType() {
            return this.comboType;
        }
        
        @Generated
        public void setName(final String name) {
            this.name = name;
        }
        
        @Generated
        public void setAbilities(final List<AbilityInformation> abilities) {
            this.abilities = abilities;
        }
        
        @Generated
        public void setComboType(final Object comboType) {
            this.comboType = comboType;
        }
        
        @Generated
        public ComboAbilityInfo(final String name, final List<AbilityInformation> abilities, final Object comboType) {
            this.name = name;
            this.abilities = abilities;
            this.comboType = comboType;
        }
    }
}
