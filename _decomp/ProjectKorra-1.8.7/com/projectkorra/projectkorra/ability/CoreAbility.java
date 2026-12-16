// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import java.util.concurrent.ConcurrentSkipListMap;
import lombok.Generated;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.config.skills.SkillsGeneralConfig;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.event.AbilityEndEvent;
import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import java.util.HashMap;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ability.util.AddonAbilityLoader;
import java.io.File;
import com.projectkorra.projectkorra.ability.util.AbilityLoader;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import java.io.IOException;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.com.google.common.reflect.ClassPath;
import sun.reflect.ReflectionFactory;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashSet;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.Element;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.AbilityProgressEvent;
import org.bukkit.Bukkit;
import java.util.Iterator;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthTrembling;
import com.projectkorra.projectkorra.airbending.elementcraft.AirRazor;
import com.projectkorra.projectkorra.waterbending.elementcraft.SnowballShoot;
import com.projectkorra.projectkorra.firebending.elementcraft.FireBullet;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.Set;

public abstract class CoreAbility implements Ability
{
    private static final Set<CoreAbility> INSTANCES;
    private static final Map<Class<? extends CoreAbility>, Map<UUID, Map<Integer, CoreAbility>>> INSTANCES_BY_PLAYER;
    private static final Map<Class<? extends CoreAbility>, Set<CoreAbility>> INSTANCES_BY_CLASS;
    private static final Map<String, CoreAbility> ABILITIES_BY_NAME;
    private static final Map<Class<? extends CoreAbility>, CoreAbility> ABILITIES_BY_CLASS;
    private static final double DEFAULT_COLLISION_RADIUS = 0.3;
    private static final List<String> ADDON_PLUGINS;
    private static int idCounter;
    protected Player player;
    protected BendingPlayer bPlayer;
    private boolean started;
    private boolean removed;
    private boolean hidden;
    private int id;
    private long startTime;
    private long startTick;
    private long progressDelayTime;
    
    public CoreAbility() {
        this.progressDelayTime = 0L;
    }
    
    public CoreAbility(final Player player) {
        this.progressDelayTime = 0L;
        if (player == null) {
            throw new IllegalArgumentException("try construct ability with NULL player");
        }
        this.player = player;
        this.bPlayer = BendingPlayer.getBendingPlayer(player);
        this.startTime = System.currentTimeMillis();
        this.started = false;
        this.id = CoreAbility.idCounter;
        this.startTick = this.getCurrentTick();
        if (CoreAbility.idCounter == Integer.MAX_VALUE) {
            CoreAbility.idCounter = Integer.MIN_VALUE;
        }
        else {
            ++CoreAbility.idCounter;
        }
    }
    
    public static <T extends CoreAbility & Upgradeable> List<T> getDefaultAbilities() {
        return List.of((T)getAbilityCasted((Class<E>)FireBullet.class), (T)getAbilityCasted((Class<E>)SnowballShoot.class), (T)getAbilityCasted((Class<E>)AirRazor.class), (T)getAbilityCasted((Class<E>)EarthTrembling.class));
    }
    
    public static List<String> getRemoveOnTeleportAbilities() {
        return List.of("EarthArmor", "PlantArmor", "WaterArms", "WaterBubble");
    }
    
    public static void progressAll() {
        for (final Set<CoreAbility> setAbils : CoreAbility.INSTANCES_BY_CLASS.values()) {
            for (final CoreAbility abil : setAbils) {
                if (abil instanceof final PassiveAbility passiveAbility) {
                    if (!passiveAbility.canProgress(abil)) {
                        continue;
                    }
                    if (!abil.getPlayer().isOnline()) {
                        abil.remove();
                    }
                    else {
                        if (abil.getPlayer().isDead()) {
                            continue;
                        }
                        handleProgress(abil);
                    }
                }
                else if (abil.getPlayer().isDead()) {
                    abil.remove();
                }
                else if (!abil.getPlayer().isOnline()) {
                    abil.remove();
                }
                else {
                    handleProgress(abil);
                }
            }
        }
    }
    
    private static void handleProgress(final Ability ability) {
        try {
            if (!ability.canProgress()) {
                return;
            }
            ability.progress();
            Bukkit.getServer().getPluginManager().callEvent((Event)new AbilityProgressEvent(ability));
        }
        catch (final Throwable e) {
            e.printStackTrace();
            try {
                ability.remove();
            }
            catch (final Throwable e2) {
                e2.printStackTrace();
                try {
                    ability.remove0();
                }
                catch (final Throwable e3) {
                    e3.printStackTrace();
                }
            }
        }
    }
    
    public static void removeAll() {
        for (final Set<CoreAbility> setAbils : CoreAbility.INSTANCES_BY_CLASS.values()) {
            for (final CoreAbility abil : setAbils) {
                abil.remove();
            }
        }
        for (final CoreAbility coreAbility : CoreAbility.ABILITIES_BY_NAME.values()) {
            if (coreAbility instanceof final AddonAbility addon) {
                addon.stop();
            }
        }
    }
    
    public static <T extends CoreAbility> T getAbility(final Player player, final Class<T> clazz) {
        final Collection<T> abilities = getAbilities(player, clazz);
        final Iterator<T> iterator = abilities.iterator();
        if (iterator.hasNext()) {
            return iterator.next();
        }
        return null;
    }
    
    public static <T extends CoreAbility> T getAbility(final Player player, final String abilityName) {
        if (player == null || abilityName == null || abilityName.isEmpty()) {
            return null;
        }
        final UUID playerId = player.getUniqueId();
        for (final Map<UUID, Map<Integer, CoreAbility>> playerAbilities : CoreAbility.INSTANCES_BY_PLAYER.values()) {
            if (playerAbilities == null) {
                continue;
            }
            final Map<Integer, CoreAbility> abilities = playerAbilities.get(playerId);
            if (abilities == null) {
                continue;
            }
            for (final CoreAbility ability : abilities.values()) {
                if (ability != null && abilityName.equalsIgnoreCase(ability.getName())) {
                    return (T)ability;
                }
            }
        }
        return null;
    }
    
    public static <T extends CoreAbility, S extends T> T getAbilitySuper(final Player player, final Class<T> clazz1, final Class<S> clazz2) {
        final Collection<T> abilitiesSuper = getAbilitiesSuper(player, clazz1, clazz2);
        final Iterator<T> iterator = abilitiesSuper.iterator();
        if (iterator.hasNext()) {
            return iterator.next();
        }
        return null;
    }
    
    public static CoreAbility getAbility(final String abilityName) {
        return (abilityName != null) ? CoreAbility.ABILITIES_BY_NAME.get(abilityName.toLowerCase()) : null;
    }
    
    public static CoreAbility getAbility(final Class<? extends CoreAbility> clazz) {
        return (clazz != null) ? CoreAbility.ABILITIES_BY_CLASS.get(clazz) : null;
    }
    
    public static <T extends CoreAbility> T getAbilityCasted(final Class<T> clazz) {
        return (T)((clazz != null) ? ((T)clazz.cast(CoreAbility.ABILITIES_BY_CLASS.get(clazz))) : null);
    }
    
    public static ArrayList<CoreAbility> getAbilities() {
        return new ArrayList<CoreAbility>(CoreAbility.ABILITIES_BY_CLASS.values());
    }
    
    public static ArrayList<CoreAbility> getAbilitiesByName() {
        return new ArrayList<CoreAbility>(CoreAbility.ABILITIES_BY_NAME.values());
    }
    
    public static <T extends CoreAbility> Collection<T> getAbilities(final Class<T> clazz) {
        if (clazz == null) {
            return (Collection<T>)Collections.emptySet();
        }
        final Set<CoreAbility> abilities = CoreAbility.INSTANCES_BY_CLASS.get(clazz);
        if (abilities == null || abilities.isEmpty()) {
            return (Collection<T>)Collections.emptySet();
        }
        return (Collection<T>)abilities;
    }
    
    public static <T extends CoreAbility, S extends T> Collection<T> getAbilitiesSuper(final Class<T> clazz1, final Class<S> clazz2) {
        if (clazz1 == null || clazz2 == null) {
            return (Collection<T>)Collections.emptySet();
        }
        Set<CoreAbility> abilities = CoreAbility.INSTANCES_BY_CLASS.get(clazz1);
        if (abilities == null || abilities.isEmpty()) {
            abilities = CoreAbility.INSTANCES_BY_CLASS.get(clazz2);
            if (abilities == null || abilities.isEmpty()) {
                return (Collection<T>)Collections.emptySet();
            }
        }
        return (Collection<T>)abilities;
    }
    
    public static <T extends CoreAbility> Collection<T> getAbilities(final Player player, final Class<T> clazz) {
        if (player == null || clazz == null) {
            return (Collection<T>)Collections.emptySet();
        }
        final Map<UUID, Map<Integer, CoreAbility>> players = CoreAbility.INSTANCES_BY_PLAYER.get(clazz);
        if (players == null || players.isEmpty()) {
            return (Collection<T>)Collections.emptySet();
        }
        final Map<Integer, CoreAbility> abilities = players.get(player.getUniqueId());
        if (abilities == null || abilities.isEmpty()) {
            return (Collection<T>)Collections.emptySet();
        }
        return (Collection<T>)abilities.values();
    }
    
    public static <T extends CoreAbility> Collection<T> getAbilities(final Player player, final String abilityName) {
        if (player == null || abilityName == null || abilityName.isEmpty()) {
            return (Collection<T>)Collections.emptySet();
        }
        final UUID playerId = player.getUniqueId();
        List<T> result = null;
        for (final Map<UUID, Map<Integer, CoreAbility>> playerAbilities : CoreAbility.INSTANCES_BY_PLAYER.values()) {
            if (playerAbilities == null) {
                continue;
            }
            final Map<Integer, CoreAbility> abilities = playerAbilities.get(playerId);
            if (abilities == null) {
                continue;
            }
            for (final CoreAbility ability : abilities.values()) {
                if (ability != null && abilityName.equalsIgnoreCase(ability.getName())) {
                    if (result == null) {
                        result = new ArrayList<T>(2);
                    }
                    result.add((T)ability);
                }
            }
        }
        return (Collection<T>)((result != null) ? result : Collections.emptySet());
    }
    
    public static <T extends CoreAbility, S extends T> Collection<T> getAbilitiesSuper(final Player player, final Class<T> clazz1, final Class<S> clazz2) {
        if (player == null || clazz1 == null || clazz2 == null) {
            return (Collection<T>)Collections.emptySet();
        }
        Map<UUID, Map<Integer, CoreAbility>> players = CoreAbility.INSTANCES_BY_PLAYER.get(clazz1);
        if (players == null || players.isEmpty()) {
            players = CoreAbility.INSTANCES_BY_PLAYER.get(clazz2);
            if (players == null || players.isEmpty()) {
                return (Collection<T>)Collections.emptySet();
            }
        }
        final Map<Integer, CoreAbility> abilities = players.get(player.getUniqueId());
        if (abilities == null || abilities.isEmpty()) {
            return (Collection<T>)Collections.emptySet();
        }
        return (Collection<T>)abilities.values();
    }
    
    public static Collection<CoreAbility> getAbilitiesByInstances() {
        return CoreAbility.INSTANCES;
    }
    
    public static List<CoreAbility> getAbilitiesByElement(final Element element) {
        final ArrayList<CoreAbility> abilities = new ArrayList<CoreAbility>();
        if (element != null) {
            for (final CoreAbility ability : getAbilities()) {
                if (ability.getElement() == element) {
                    abilities.add(ability);
                }
                else {
                    if (!(ability.getElement() instanceof Element.SubElement)) {
                        continue;
                    }
                    final Element parentElement = ((Element.SubElement)ability.getElement()).getParentElement();
                    if (parentElement != element) {
                        continue;
                    }
                    abilities.add(ability);
                }
            }
        }
        return abilities;
    }
    
    public static List<String> getAddonPlugins() {
        return CoreAbility.ADDON_PLUGINS;
    }
    
    public static <T extends CoreAbility> boolean hasAbility(final Player player, final Class<T> clazz) {
        return getAbility(player, clazz) != null;
    }
    
    public static <T extends CoreAbility, S extends T> boolean hasAbilitySuper(final Player player, final Class<T> clazz1, final Class<S> clazz2) {
        return getAbilitySuper(player, clazz1, clazz2) != null;
    }
    
    public static <T extends CoreAbility> void unloadAbility(final Class<T> clazz) {
        if (!CoreAbility.ABILITIES_BY_CLASS.containsKey(clazz)) {
            return;
        }
        final String name = CoreAbility.ABILITIES_BY_CLASS.get(clazz).getName();
        for (final CoreAbility abil : CoreAbility.INSTANCES) {
            if (abil.getName().equals(name)) {
                abil.remove();
            }
        }
        CoreAbility.ABILITIES_BY_CLASS.remove(clazz);
        CoreAbility.ABILITIES_BY_NAME.remove(name);
        ProjectKorra.log.info("Unloaded ability: " + name);
    }
    
    public static Set<Player> getPlayers(final Class<? extends CoreAbility> clazz) {
        final HashSet<Player> players = new HashSet<Player>();
        if (clazz != null) {
            final Map<UUID, Map<Integer, CoreAbility>> uuidMap = CoreAbility.INSTANCES_BY_PLAYER.get(clazz);
            if (uuidMap != null) {
                for (final UUID uuid : uuidMap.keySet()) {
                    final Player uuidPlayer = Bukkit.getPlayer(uuid);
                    if (uuidPlayer != null) {
                        players.add(uuidPlayer);
                    }
                }
            }
        }
        return players;
    }
    
    public static void registerAbilities() {
        CoreAbility.ABILITIES_BY_NAME.clear();
        CoreAbility.ABILITIES_BY_CLASS.clear();
        registerPluginAbilities(ProjectKorra.plugin, "com.projectkorra");
        registerAddonAbilities("/Abilities/");
    }
    
    @Deprecated
    public static void legacyRegisterPluginAbilities(final JavaPlugin plugin, final String packagePrefix) {
        final List<String> disabled = new ArrayList<String>();
        if (plugin == null) {
            return;
        }
        final Class<? extends JavaPlugin> pluginClass = plugin.getClass();
        final ClassLoader loader = pluginClass.getClassLoader();
        final ReflectionFactory rf = ReflectionFactory.getReflectionFactory();
        try {
            for (ClassPath.ClassInfo info : ClassPath.from(loader).getAllClasses()) {
                if (!info.getPackageName().startsWith(packagePrefix)) {
                    continue;
                }
                Class<?> clazz = null;
                try {
                    clazz = info.load();
                    if (!CoreAbility.class.isAssignableFrom(clazz) || clazz.isInterface() || Modifier.isAbstract(clazz.getModifiers())) {
                        continue;
                    }
                    if (clazz.equals(FakeAbility.class)) {
                        continue;
                    }
                    final Constructor<?> objDef = CoreAbility.class.getDeclaredConstructor((Class<?>[])new Class[0]);
                    final Constructor<?> intConstr = rf.newConstructorForSerialization(clazz, objDef);
                    final CoreAbility ability = (CoreAbility)clazz.cast(intConstr.newInstance(new Object[0]));
                    if (ability == null || ability.getName() == null) {
                        continue;
                    }
                    if (!ability.isEnabled() && !disabled.contains(ability.getName())) {
                        plugin.getLogger().info(ability.getName() + " is disabled because isEnabled false by class");
                        disabled.add(ability.getName());
                    }
                    else {
                        final String name = ability.getName();
                        CoreAbility.ABILITIES_BY_NAME.put(ability.getName().toLowerCase(), ability);
                        CoreAbility.ABILITIES_BY_CLASS.put(ability.getClass(), ability);
                        if (ability instanceof final ComboAbility combo) {
                            if (combo.getCombination() != null) {
                                ComboManager.getComboAbilities().put(name, new ComboManager.ComboAbilityInfo(name, combo.getCombination(), combo));
                                ComboManager.getDescriptions().put(name, ability.getDescription());
                                ComboManager.getInstructions().put(name, ability.getInstructions());
                                String author = "";
                                if (ability instanceof final AddonAbility addonAbility) {
                                    author = addonAbility.getAuthor();
                                }
                                ComboManager.getAuthors().put(name, author);
                            }
                        }
                        if (ability instanceof final MultiAbility multiAbil) {
                            MultiAbilityManager.multiAbilityList.add(new MultiAbilityManager.MultiAbilityInfo(name, multiAbil.getMultiAbilities()));
                        }
                        if (ability instanceof PassiveAbility) {
                            ability.setHiddenAbility(true);
                            PassiveManager.getPassives().put(name, ability);
                        }
                        if (!(ability instanceof AddonAbility)) {
                            continue;
                        }
                        final AddonAbility addon = (AddonAbility)ability;
                        addon.load();
                    }
                }
                catch (final Exception | Error e) {
                    e.printStackTrace();
                }
            }
        }
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    public static void registerPluginAbilities(final JavaPlugin plugin, final String packageBase) {
        final AbilityLoader<CoreAbility> abilityLoader = new AbilityLoader<CoreAbility>(plugin, packageBase);
        final List<CoreAbility> loadedAbilities = abilityLoader.load(CoreAbility.class, CoreAbility.class);
        final String entry = plugin.getName() + "::" + packageBase;
        if (!CoreAbility.ADDON_PLUGINS.contains(entry)) {
            CoreAbility.ADDON_PLUGINS.add(entry);
        }
        for (CoreAbility coreAbil : loadedAbilities) {
            if (!coreAbil.isEnabled()) {
                plugin.getLogger().info(coreAbil.getName() + " is disabled because isEnabled false in registerPluginAbilities");
            }
            else {
                final String name = coreAbil.getName();
                if (name == null) {
                    plugin.getLogger().warning("Ability " + coreAbil.getClass().getName() + " has no name?");
                }
                else {
                    try {
                        CoreAbility.ABILITIES_BY_NAME.put(name.toLowerCase(), coreAbil);
                        CoreAbility.ABILITIES_BY_CLASS.put(coreAbil.getClass(), coreAbil);
                        if (coreAbil instanceof final ComboAbility combo) {
                            if (combo.getCombination() != null) {
                                ComboManager.getComboAbilities().put(name, new ComboManager.ComboAbilityInfo(name, combo.getCombination(), combo));
                                ComboManager.getDescriptions().put(name, coreAbil.getDescription());
                                ComboManager.getInstructions().put(name, coreAbil.getInstructions());
                            }
                        }
                        if (coreAbil instanceof final MultiAbility multiAbil) {
                            MultiAbilityManager.multiAbilityList.add(new MultiAbilityManager.MultiAbilityInfo(name, multiAbil.getMultiAbilities()));
                        }
                        if (!(coreAbil instanceof PassiveAbility)) {
                            continue;
                        }
                        coreAbil.setHiddenAbility(true);
                        PassiveManager.getPassives().put(name, coreAbil);
                        if (!PassiveManager.getPassiveClasses().containsKey(coreAbil)) {
                            PassiveManager.getPassiveClasses().put((PassiveAbility)coreAbil, coreAbil.getClass());
                        }
                        PassiveManager.getPassiveClasses().put((PassiveAbility)coreAbil, coreAbil.getClass());
                    }
                    catch (final Exception | Error e) {
                        plugin.getLogger().warning("The ability " + coreAbil.getName() + " was not able to load, if this message shows again please remove it!");
                        e.printStackTrace();
                        CoreAbility.ABILITIES_BY_NAME.remove(name.toLowerCase());
                        CoreAbility.ABILITIES_BY_CLASS.remove(coreAbil.getClass());
                    }
                }
            }
        }
    }
    
    public static void registerAddonAbilities(final String folder) {
        final ProjectKorra plugin = ProjectKorra.plugin;
        final File path = new File(plugin.getDataFolder().toString() + folder);
        if (!path.exists()) {
            path.mkdir();
            return;
        }
        final AddonAbilityLoader<CoreAbility> abilityLoader = new AddonAbilityLoader<CoreAbility>((Plugin)plugin, path);
        final List<CoreAbility> loadedAbilities = abilityLoader.load(CoreAbility.class, CoreAbility.class);
        for (CoreAbility coreAbil : loadedAbilities) {
            if (coreAbil instanceof final AddonAbility addon) {
                if (!coreAbil.isEnabled()) {
                    plugin.getLogger().info(coreAbil.getName() + " is disabled because isEnabled false in registerAddonAbilities");
                }
                else {
                    final String name = coreAbil.getName();
                    try {
                        addon.load();
                        CoreAbility.ABILITIES_BY_NAME.put(name.toLowerCase(), coreAbil);
                        CoreAbility.ABILITIES_BY_CLASS.put(coreAbil.getClass(), coreAbil);
                        if (coreAbil instanceof final ComboAbility combo) {
                            if (combo.getCombination() != null) {
                                ComboManager.getComboAbilities().put(name, new ComboManager.ComboAbilityInfo(name, combo.getCombination(), combo));
                                ComboManager.getDescriptions().put(name, coreAbil.getDescription());
                                ComboManager.getInstructions().put(name, coreAbil.getInstructions());
                                ComboManager.getAuthors().put(name, addon.getAuthor());
                            }
                        }
                        if (coreAbil instanceof final MultiAbility multiAbil) {
                            MultiAbilityManager.multiAbilityList.add(new MultiAbilityManager.MultiAbilityInfo(name, multiAbil.getMultiAbilities()));
                        }
                        if (!(coreAbil instanceof PassiveAbility)) {
                            continue;
                        }
                        coreAbil.setHiddenAbility(true);
                        PassiveManager.getPassives().put(name, coreAbil);
                        if (PassiveManager.getPassiveClasses().containsKey(coreAbil)) {
                            continue;
                        }
                        PassiveManager.getPassiveClasses().put((PassiveAbility)coreAbil, coreAbil.getClass());
                    }
                    catch (final Exception | Error e) {
                        plugin.getLogger().warning("The ability " + coreAbil.getName() + " was not able to load, if this message shows again please remove it!");
                        e.printStackTrace();
                        addon.stop();
                        CoreAbility.ABILITIES_BY_NAME.remove(name.toLowerCase());
                        CoreAbility.ABILITIES_BY_CLASS.remove(coreAbil.getClass());
                    }
                }
            }
            else {
                plugin.getLogger().warning(coreAbil.getName() + " is an addon ability and must implement the AddonAbility interface");
            }
        }
    }
    
    public static FileConfiguration getConfig() {
        return ConfigManager.getConfig();
    }
    
    public static FileConfiguration getLanguageConfig() {
        return ConfigManager.languageConfig.get();
    }
    
    public static String getDebugString() {
        final StringBuilder sb = new StringBuilder();
        int playerCounter = 0;
        final HashMap<String, Integer> classCounter = new HashMap<String, Integer>();
        for (final Map<UUID, Map<Integer, CoreAbility>> map1 : CoreAbility.INSTANCES_BY_PLAYER.values()) {
            ++playerCounter;
            for (final Map<Integer, CoreAbility> map2 : map1.values()) {
                for (final CoreAbility coreAbil : map2.values()) {
                    final String simpleName = coreAbil.getClass().getSimpleName();
                    if (classCounter.containsKey(simpleName)) {
                        classCounter.put(simpleName, classCounter.get(simpleName) + 1);
                    }
                    else {
                        classCounter.put(simpleName, 1);
                    }
                }
            }
        }
        for (final Set<CoreAbility> set : CoreAbility.INSTANCES_BY_CLASS.values()) {
            for (final CoreAbility coreAbil2 : set) {
                final String simpleName2 = coreAbil2.getClass().getSimpleName();
                if (classCounter.containsKey(simpleName2)) {
                    classCounter.put(simpleName2, classCounter.get(simpleName2) + 1);
                }
                else {
                    classCounter.put(simpleName2, 1);
                }
            }
        }
        sb.append("Class->UUID's in memory: ").append(playerCounter).append("\n");
        sb.append("Abilities in memory:\n");
        for (final String className : classCounter.keySet()) {
            sb.append(className).append(": ").append(classCounter.get(className)).append("\n");
        }
        return sb.toString();
    }
    
    public static double getDefaultCollisionRadius() {
        return 0.3;
    }
    
    @Override
    public boolean canProgress() {
        if (this instanceof Upgradeable) {
            final boolean isLearned = ProjectKorra.getSkillUpgradeService().isLearned(this.getPlayer(), this);
            if (!isLearned) {
                return false;
            }
        }
        final long delay = this.getProgressDelay();
        if (delay <= 0L) {
            return true;
        }
        if (System.currentTimeMillis() - this.progressDelayTime > delay) {
            this.progressDelayTime = System.currentTimeMillis();
            return true;
        }
        return false;
    }
    
    public long getProgressDelay() {
        return 0L;
    }
    
    public final void start() {
        if (!this.isEnabled()) {
            return;
        }
        if (this.player == null) {
            return;
        }
        if (this.bPlayer == null) {
            return;
        }
        final AbilityStartEvent event = new AbilityStartEvent(this.bPlayer, this);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            this.remove();
            return;
        }
        this.started = true;
        this.startTime = System.currentTimeMillis();
        final Class<? extends CoreAbility> clazz = this.getClass();
        final UUID uuid = this.player.getUniqueId();
        if (!CoreAbility.INSTANCES_BY_PLAYER.containsKey(clazz)) {
            CoreAbility.INSTANCES_BY_PLAYER.put(clazz, new ConcurrentHashMap<UUID, Map<Integer, CoreAbility>>());
        }
        if (!CoreAbility.INSTANCES_BY_PLAYER.get(clazz).containsKey(uuid)) {
            CoreAbility.INSTANCES_BY_PLAYER.get(clazz).put((Object)uuid, (Object)new ConcurrentHashMap());
        }
        if (!CoreAbility.INSTANCES_BY_CLASS.containsKey(clazz)) {
            CoreAbility.INSTANCES_BY_CLASS.put(clazz, Collections.newSetFromMap(new ConcurrentHashMap<CoreAbility, Boolean>()));
        }
        ((Map)CoreAbility.INSTANCES_BY_PLAYER.get(clazz).get(uuid)).put(this.id, this);
        CoreAbility.INSTANCES_BY_CLASS.get(clazz).add(this);
        CoreAbility.INSTANCES.add(this);
        this.bPlayer.addActiveAbility(this);
    }
    
    @Override
    public void remove() {
        this.remove0();
    }
    
    @Override
    public void remove0() {
        if (this.player == null) {
            return;
        }
        Bukkit.getPluginManager().callEvent((Event)new AbilityEndEvent(this));
        this.removed = true;
        final Map<UUID, Map<Integer, CoreAbility>> classMap = CoreAbility.INSTANCES_BY_PLAYER.get(this.getClass());
        if (classMap != null) {
            final Map<Integer, CoreAbility> playerMap = classMap.get(this.player.getUniqueId());
            if (playerMap != null) {
                playerMap.remove(this.id);
                if (playerMap.isEmpty()) {
                    classMap.remove(this.player.getUniqueId());
                }
            }
            if (classMap.isEmpty()) {
                CoreAbility.INSTANCES_BY_PLAYER.remove(this.getClass());
            }
        }
        if (CoreAbility.INSTANCES_BY_CLASS.containsKey(this.getClass())) {
            CoreAbility.INSTANCES_BY_CLASS.get(this.getClass()).remove(this);
        }
        CoreAbility.INSTANCES.remove(this);
        this.bPlayer.removeActiveAbility(this);
    }
    
    public long getCurrentTick() {
        return this.player.getWorld().getFullTime();
    }
    
    public BendingPlayer getBendingPlayer() {
        return this.bPlayer;
    }
    
    @Override
    public boolean isHiddenAbility() {
        return this.hidden;
    }
    
    public void setHiddenAbility(final boolean hidden) {
        this.hidden = hidden;
    }
    
    @Override
    public boolean isEnabled() {
        if (this instanceof AddonAbility) {
            return true;
        }
        String elementName = this.getElement().getName();
        if (this.getElement() instanceof final Element.SubElement subElement) {
            elementName = subElement.getParentElement().getName();
        }
        String tag;
        if (this instanceof ComboAbility) {
            tag = "Abilities." + elementName + "." + elementName + "Combo." + this.getName() + ".Enabled";
        }
        else if (this instanceof PassiveAbility) {
            tag = "Abilities." + elementName + ".Passive." + this.getName() + ".Enabled";
        }
        else {
            tag = "Abilities." + elementName + "." + this.getName() + ".Enabled";
        }
        return !getConfig().isBoolean(tag) || getConfig().getBoolean(tag);
    }
    
    @Override
    public String getInstructions() {
        String elementName = this.getElement().getName();
        if (this.getElement() instanceof final Element.SubElement subElement) {
            elementName = subElement.getParentElement().getName();
        }
        return ConfigManager.languageConfig.get().contains("Abilities." + elementName + "." + this.getName() + ".Instructions") ? ConfigManager.languageConfig.get().getString("Abilities." + elementName + "." + this.getName() + ".Instructions") : "";
    }
    
    @Override
    public String getDescription() {
        String elementName = this.getElement().getName();
        if (this.getElement() instanceof final Element.SubElement subElement) {
            elementName = subElement.getParentElement().getName();
        }
        if (this instanceof PassiveAbility) {
            return ConfigManager.languageConfig.get().getString("Abilities." + elementName + ".Passive." + this.getName() + ".Description");
        }
        if (this instanceof ComboAbility) {
            return ConfigManager.languageConfig.get().getString("Abilities." + elementName + ".Combo." + this.getName() + ".Description");
        }
        return ConfigManager.languageConfig.get().getString("Abilities." + elementName + "." + this.getName() + ".Description");
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    public void setPlayer(final Player target) {
        if (target == this.player) {
            return;
        }
        final Class<? extends CoreAbility> clazz = this.getClass();
        Map<UUID, Map<Integer, CoreAbility>> classMap = CoreAbility.INSTANCES_BY_PLAYER.get(clazz);
        if (classMap != null) {
            final Map<Integer, CoreAbility> playerMap = classMap.get(this.player.getUniqueId());
            if (playerMap != null) {
                playerMap.remove(this.id);
                if (playerMap.isEmpty()) {
                    classMap.remove(this.player.getUniqueId());
                }
            }
            if (classMap.isEmpty()) {
                CoreAbility.INSTANCES_BY_PLAYER.remove(this.getClass());
            }
        }
        if (!CoreAbility.INSTANCES_BY_PLAYER.containsKey(clazz)) {
            CoreAbility.INSTANCES_BY_PLAYER.put(clazz, new ConcurrentHashMap<UUID, Map<Integer, CoreAbility>>());
        }
        classMap = CoreAbility.INSTANCES_BY_PLAYER.get(clazz);
        if (!classMap.containsKey(target.getUniqueId())) {
            classMap.put(target.getUniqueId(), new ConcurrentHashMap<Integer, CoreAbility>());
        }
        classMap.get(target.getUniqueId()).put(this.getId(), this);
        this.player = target;
        final BendingPlayer newBendingPlayer = BendingPlayer.getBendingPlayer(target);
        if (newBendingPlayer != null) {
            this.bPlayer = newBendingPlayer;
        }
    }
    
    public boolean isPlayerCanBend() {
        if (!this.bPlayer.canBend(this)) {
            return false;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return false;
        }
        final boolean isSkill = this instanceof Upgradeable;
        if (isSkill) {
            final boolean isLearned = ProjectKorra.getSkillUpgradeService().isLearned(this.player, this);
            return isLearned;
        }
        return true;
    }
    
    public boolean trySetCooldown() {
        if (!this.isPlayerCanBend()) {
            return false;
        }
        if (this instanceof final Upgradeable upgradeable) {
            if (upgradeable.getSkillType() == SkillType.U) {
                final int skillCost = SkillsGeneralConfig.getInstance().getUltimateSkillCost();
                if (this.player.getLevel() < skillCost) {
                    return false;
                }
                this.player.setLevel(this.player.getLevel() - skillCost);
                this.bPlayer.addCooldown("ultimate", this.getCooldown());
            }
        }
        this.bPlayer.addCooldown(this);
        return true;
    }
    
    public boolean isCollidable() {
        return true;
    }
    
    public double getCollisionRadius() {
        return 0.3;
    }
    
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            this.remove();
        }
    }
    
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        locations.add(this.getLocation());
        return locations;
    }
    
    public SkillConfig<?> getSkillConfig() {
        return null;
    }
    
    @Generated
    public boolean isStarted() {
        return this.started;
    }
    
    @Generated
    public boolean isRemoved() {
        return this.removed;
    }
    
    @Generated
    public int getId() {
        return this.id;
    }
    
    @Generated
    public long getStartTime() {
        return this.startTime;
    }
    
    @Generated
    public long getStartTick() {
        return this.startTick;
    }
    
    static {
        INSTANCES = Collections.newSetFromMap(new ConcurrentHashMap<CoreAbility, Boolean>());
        INSTANCES_BY_PLAYER = new ConcurrentHashMap<Class<? extends CoreAbility>, Map<UUID, Map<Integer, CoreAbility>>>();
        INSTANCES_BY_CLASS = new ConcurrentHashMap<Class<? extends CoreAbility>, Set<CoreAbility>>();
        ABILITIES_BY_NAME = new ConcurrentSkipListMap<String, CoreAbility>();
        ABILITIES_BY_CLASS = new ConcurrentHashMap<Class<? extends CoreAbility>, CoreAbility>();
        ADDON_PLUGINS = new ArrayList<String>();
        CoreAbility.idCounter = Integer.MIN_VALUE;
    }
}
