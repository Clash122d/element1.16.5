// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import org.bukkit.scheduler.BukkitRunnable;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ability.TargetableAbility;
import com.projectkorra.projectkorra.util.MovementHandler;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.earthbending.metal.MetalClips;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.waterbending.blood.Bloodbending;
import java.util.ArrayList;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.storage.DBConnection;
import java.util.concurrent.ForkJoinPool;
import java.util.HashMap;
import com.projectkorra.projectkorra.ability.AvatarAbility;
import com.projectkorra.projectkorra.ability.AdminAbility;
import org.bukkit.Location;
import com.projectkorra.projectkorra.event.AbilityCanBendCheckEvent;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.chiblocking.StanceAbility;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.event.ElementChangeDebugEvent;
import org.bukkit.event.Event;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import io.netty.util.internal.ConcurrentSet;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.list.FastList;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.CooldownModifier;
import com.projectkorra.projectkorra.ability.ChiAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.util.Cooldown;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Set;
import org.bukkit.Chunk;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentMap;
import lombok.Generated;
import java.util.logging.Logger;

public class BendingPlayer
{
    @Generated
    private static final Logger log;
    private static final ConcurrentMap<UUID, BendingPlayer> PLAYERS;
    private static final Map<Chunk, Set<BendingPlayer>> PLAYERS_BY_LOADED_CHUNKS;
    protected Player player;
    protected final UUID uuid;
    protected final String name;
    protected final List<Element> elements;
    protected final List<Element.SubElement> subelements;
    protected ConcurrentMap<String, Cooldown> cooldowns;
    protected ConcurrentMap<Element, Boolean> toggledElements;
    protected Map<Class<? extends CoreAbility>, Boolean> toggledPassiveAbilities;
    protected boolean permaRemoved;
    protected boolean toggled;
    protected boolean tremorSense;
    protected boolean illumination;
    protected boolean chiBlocked;
    protected long slowTime;
    protected ChiAbility stance;
    protected Map<Integer, String> abilities;
    private Map<Integer, String> tmpAbilities;
    private final List<CoreAbility> activeAbilities;
    private final Map<String, CooldownModifier> cooldownModifiers;
    private final Map<Class<? extends Ability>, Boolean> cachedCanBends;
    private final Set<Chunk> loadedChunks;
    private ControlImmunity cancelControlTask;
    private boolean cheats;
    
    public BendingPlayer(final UUID uuid, final String playerName) {
        this(uuid, playerName, (List<Element>)FastList.objects.create(), (List<Element.SubElement>)FastList.objects.create(), (Map<Integer, String>)FastMap.newMap(), false);
    }
    
    public BendingPlayer(final UUID uuid, final String playerName, final List<Element> elements, final List<Element.SubElement> subElements, final Map<Integer, String> abilities, final boolean permRemoved) {
        this.cooldowns = new ConcurrentHashMap<String, Cooldown>();
        this.toggledElements = new ConcurrentHashMap<Element, Boolean>();
        this.toggledPassiveAbilities = (Map<Class<? extends CoreAbility>, Boolean>)FastMap.newMap();
        this.toggled = true;
        this.tremorSense = true;
        this.illumination = true;
        this.chiBlocked = false;
        this.tmpAbilities = null;
        this.activeAbilities = (List<CoreAbility>)FastList.objects.create();
        this.cooldownModifiers = new ConcurrentHashMap<String, CooldownModifier>();
        this.cachedCanBends = (Map<Class<? extends Ability>, Boolean>)FastMap.newMap();
        this.loadedChunks = (Set<Chunk>)new ConcurrentSet();
        this.cancelControlTask = null;
        this.cheats = false;
        this.uuid = uuid;
        this.name = playerName;
        this.elements = elements;
        this.subelements = subElements;
        this.abilities = abilities;
        this.permaRemoved = permRemoved;
    }
    
    public static BendingPlayer getBendingPlayer(final OfflinePlayer oPlayer) {
        if (oPlayer == null) {
            return null;
        }
        return getBendingPlayer(oPlayer.getUniqueId());
    }
    
    public static BendingPlayer getBendingPlayer(final UUID uuid) {
        if (uuid == null) {
            return null;
        }
        return BendingPlayer.PLAYERS.get(uuid);
    }
    
    @Nullable
    public static BendingPlayer getBendingPlayer(final Player player) {
        if (player == null) {
            return null;
        }
        return getBendingPlayer(player.getUniqueId());
    }
    
    public static BendingPlayer getBendingPlayer(final String playerName) {
        if (playerName == null) {
            return null;
        }
        final Player player = Bukkit.getPlayer(playerName);
        final OfflinePlayer oPlayer = (player != null) ? Bukkit.getOfflinePlayer(player.getUniqueId()) : null;
        return getBendingPlayer(oPlayer);
    }
    
    @Deprecated
    public static Map<UUID, BendingPlayer> getPlayers() {
        return BendingPlayer.PLAYERS;
    }
    
    public static Set<BendingPlayer> getPlayersWhoSeeChunk(final Chunk chunk) {
        return Collections.unmodifiableSet((Set<? extends BendingPlayer>)BendingPlayer.PLAYERS_BY_LOADED_CHUNKS.getOrDefault(chunk, Set.of()));
    }
    
    public static void removeBendingPlayer(final UUID uuid) {
        BendingPlayer.PLAYERS.remove(uuid);
    }
    
    public static void addBendingPlayer(final BendingPlayer bendingPlayer) {
        BendingPlayer.PLAYERS.put(bendingPlayer.getUUID(), bendingPlayer);
    }
    
    public static Collection<BendingPlayer> getAllBendingPlayers() {
        return BendingPlayer.PLAYERS.values();
    }
    
    public void resetToggleElements() {
        this.toggledElements = new ConcurrentHashMap<Element, Boolean>();
        for (final Element e : Element.getAllElements()) {
            if (!e.equals(Element.AVATAR)) {
                this.toggledElements.put(e, true);
            }
        }
    }
    
    public void addCooldownModifier(final CooldownModifier cooldownModifier) {
        this.cooldownModifiers.put(cooldownModifier.getName(), cooldownModifier);
    }
    
    public void removeCooldownModifier(final String name) {
        this.cooldownModifiers.remove(name);
    }
    
    public Collection<CooldownModifier> getAllCooldownModifiers() {
        return this.cooldownModifiers.values();
    }
    
    public CooldownModifier getCooldownModifierByName(final String name) {
        return this.cooldownModifiers.get(name);
    }
    
    public void handleCooldowns() {
        double baseTick = 1.0;
        double modifier = 1.0;
        final Iterator<CooldownModifier> modifierIterator = this.cooldownModifiers.values().iterator();
        while (modifierIterator.hasNext()) {
            final CooldownModifier cooldownModifier = modifierIterator.next();
            if ((cooldownModifier.getUntil() - System.currentTimeMillis()) / 1000L > 0L) {
                modifier += cooldownModifier.getValue();
            }
            else {
                modifierIterator.remove();
            }
        }
        baseTick *= modifier;
        if (baseTick < 0.0) {
            baseTick = 0.0;
        }
        final Iterator<Map.Entry<String, Cooldown>> cooldownIterator = (Iterator<Map.Entry<String, Cooldown>>)this.cooldowns.entrySet().iterator();
        while (cooldownIterator.hasNext()) {
            final Map.Entry<String, Cooldown> entry = cooldownIterator.next();
            if (entry.getValue().takeCooldown(baseTick)) {
                cooldownIterator.remove();
            }
        }
    }
    
    public void addCooldown(final Ability ability, final long cooldown) {
        this.addCooldown(ability.getName(), cooldown);
    }
    
    public void addCooldown(final Ability ability) {
        this.addCooldown(ability.getName(), ability.getCooldown());
    }
    
    public void addCooldown(final String ability, final long cooldown) {
        if (cooldown <= 0L) {
            return;
        }
        final PlayerCooldownChangeEvent event = new PlayerCooldownChangeEvent(Bukkit.getPlayer(this.uuid), ability, cooldown, PlayerCooldownChangeEvent.Result.ADDED);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            this.cooldowns.put(ability, new Cooldown(event.getCooldown() / 50.0));
            final Player player = event.getPlayer();
            if (player == null) {
                return;
            }
            final String abilityName = event.getAbility();
            final BendingPlayer bPlayer = getBendingPlayer(player);
            if (bPlayer.getBoundAbility() != null && bPlayer.getBoundAbility().equals(CoreAbility.getAbility(abilityName))) {
                GeneralMethods.displayMovePreview(player);
            }
        }
    }
    
    public void addElement(final Element element) {
        if (element instanceof final Element.SubElement subElement) {
            this.addSubElement(subElement);
        }
        else {
            this.addElement0(element);
        }
    }
    
    private void addElement0(final Element element) {
        this.elements.add(element);
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, element, ElementChangeDebugEvent.Action.ADD, e));
        }
    }
    
    private void removeElement0(final Element element) {
        this.elements.remove(element);
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, element, ElementChangeDebugEvent.Action.REMOVE, e));
        }
    }
    
    public void removeElement(final Element element) {
        if (element instanceof final Element.SubElement subElement) {
            this.removeSubElement(subElement);
        }
        else {
            this.removeElement0(element);
        }
    }
    
    public void clearAllElement() {
        this.elements.clear();
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, null, ElementChangeDebugEvent.Action.CLEAR, e));
        }
    }
    
    public void clearAllSubElements() {
        this.subelements.clear();
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, null, ElementChangeDebugEvent.Action.CLEAR, e));
        }
    }
    
    public void clearElements() {
        this.clearAllElement();
        this.clearAllSubElements();
    }
    
    public boolean hasElements() {
        return !this.elements.isEmpty();
    }
    
    public boolean hasSubElements() {
        return !this.subelements.isEmpty();
    }
    
    public void addSubElement(final Element.SubElement subelement) {
        this.subelements.add(subelement);
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, subelement, ElementChangeDebugEvent.Action.ADD, e));
        }
    }
    
    public void removeSubElement(final Element.SubElement subelement) {
        this.subelements.remove(subelement);
        try {
            throw new IllegalStateException();
        }
        catch (final Throwable e) {
            Bukkit.getPluginManager().callEvent((Event)new ElementChangeDebugEvent(this.player, subelement, ElementChangeDebugEvent.Action.REMOVE, e));
        }
    }
    
    public Boolean canBendCached(final Class<? extends Ability> clazz) {
        return this.cachedCanBends.get(clazz);
    }
    
    public void updateCurrentCanBendCache() {
        for (final String abilityName : this.getAbilities().values()) {
            final CoreAbility currentAbility = CoreAbility.getAbility(abilityName);
            if (currentAbility == null) {
                continue;
            }
            this.cachedCanBends.put(currentAbility.getClass(), this.canBendIgnoreBindsCooldowns(currentAbility));
        }
    }
    
    public void blockChi() {
        this.chiBlocked = true;
    }
    
    public boolean canBeBloodbent() {
        if (this.isAvatarState()) {
            return this.isChiBlocked();
        }
        return !this.canBendIgnoreBindsCooldowns(CoreAbility.getAbility("Bloodbending")) || !this.isToggled();
    }
    
    public boolean canBend(final CoreAbility ability) {
        return this.canBend(ability, CanBendQuery.builder().build());
    }
    
    public boolean canBend(final CoreAbility ability, final CanBendQuery canBendQuery) {
        final CanBendResult canBendResult = this.canBendResult(ability, canBendQuery);
        return canBendResult.isAllowed();
    }
    
    @Deprecated
    public boolean canBend(final CoreAbility ability, final boolean ignoreBinds, final boolean ignoreCooldowns, final boolean ignoreRegion) {
        return this.canBend(ability, ignoreBinds, ignoreCooldowns, ignoreRegion, false);
    }
    
    @Deprecated
    public boolean canBend(final CoreAbility ability, final boolean ignoreBinds, final boolean ignoreCooldowns, final boolean ignoreRegion, final boolean ignoreGamemode) {
        return this.canBend(ability, ignoreBinds, ignoreCooldowns, ignoreRegion, ignoreGamemode, false);
    }
    
    @Deprecated
    public boolean canBend(final CoreAbility ability, final boolean ignoreBinds, final boolean ignoreCooldowns, final boolean ignoreRegion, final boolean ignoreGamemode, final boolean ignoreParalyze) {
        return this.canBendResult(ability, ignoreBinds, ignoreCooldowns, ignoreRegion, ignoreGamemode, ignoreParalyze).isAllowed();
    }
    
    @Deprecated
    public CanBendResult canBendResult(final CoreAbility ability, final boolean ignoreBinds, final boolean ignoreCooldowns, final boolean ignoreRegion, final boolean ignoreGamemode, final boolean ignoreParalyze) {
        return this.canBendResult(ability, CanBendQuery.builder().ignoreBinds(ignoreBinds).ignoreCooldowns(ignoreCooldowns).ignoreRegion(ignoreRegion).ignoreGamemode(ignoreGamemode).ignoreParalyze(ignoreParalyze).build());
    }
    
    public CanBendResult canBendResult(final CoreAbility ability, final CanBendQuery canBendQuery) {
        if (this.player == null || ability == null) {
            return CanBendResultType.OTHER;
        }
        final Location playerLoc = this.player.getLocation();
        if (!this.player.isOnline() || this.player.isDead()) {
            return CanBendResultType.OTHER;
        }
        if (Commands.isToggledForAll) {
            return CanBendResultType.TOGGLED_ALL;
        }
        if (!this.isToggled()) {
            return CanBendResultType.TOGGLED_BEND;
        }
        if (!this.isElementToggled(ability.getElement())) {
            return CanBendResultType.TOGGLED_ELEMENT;
        }
        if (!canBendQuery.isIgnoreGamemode() && this.player.getGameMode() == GameMode.SPECTATOR) {
            return CanBendResultType.GAME_MODE;
        }
        if (!this.canBind(ability)) {
            return CanBendResultType.BIND;
        }
        if (ability.getPlayer() != null && ability.getLocation() != null && ability.getLocation().getWorld() != this.player.getWorld()) {
            return CanBendResultType.OTHER;
        }
        if (!canBendQuery.isIgnoreCooldowns() && this.isOnCooldown(ability.getName())) {
            return CanBendResultType.COOLDOWN;
        }
        if (!canBendQuery.isIgnoreBinds() && !ChatColor.stripColor(ability.getName()).equalsIgnoreCase(this.getBoundAbilityName())) {
            return CanBendResultType.OTHER;
        }
        if (ConfigManager.getDisabledWorlds().contains(this.player.getWorld().getName())) {
            return CanBendResultType.WORLD;
        }
        if (!canBendQuery.isIgnoreCooldowns()) {
            final Cooldown cooldown = this.cooldowns.get(this.name);
            if (cooldown != null && cooldown.getTimeAdded() + ConfigManager.getGlobalCooldown() >= System.currentTimeMillis()) {
                return CanBendResultType.COOLDOWN;
            }
            this.cooldowns.remove(this.name);
        }
        if (!(ability instanceof StanceAbility)) {
            if (!canBendQuery.isIgnoreChiBlocked() && this.isChiBlocked()) {
                return CanBendResultType.CHI_BLOCKED;
            }
            if (!canBendQuery.isIgnoreParalyze() && this.isParalyzed()) {
                return CanBendResultType.PARALYZE;
            }
            if (!canBendQuery.isIgnoreMetalClips() && this.isControlledByMetalClips()) {
                return CanBendResultType.METAL_CLIPS;
            }
            if (!canBendQuery.isIgnoreBloodBent() && this.isBloodbent() && !ability.getName().equalsIgnoreCase("AvatarState")) {
                return CanBendResultType.BLOOD_BENT;
            }
        }
        if (!canBendQuery.isIgnoreRegion() && !ability.isIgnoredInRegion() && GeneralMethods.isRegionProtectedFromBuild(this.player, ability.getName(), playerLoc)) {
            return CanBendResultType.REGION;
        }
        if (ability instanceof FireAbility && ElementalAbility.isSolarEclipse(this.player.getWorld())) {
            return CanBendResultType.SOLAR_ECLIPSE;
        }
        if (ability instanceof WaterAbility && ElementalAbility.isLunarEclipse(this.player.getWorld())) {
            return CanBendResultType.LUNAR_ECLIPSE;
        }
        final AbilityCanBendCheckEvent event = new AbilityCanBendCheckEvent(ability, this.player);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        return event.getResult();
    }
    
    public boolean canBendIgnoreBinds(final CoreAbility ability) {
        return this.canBend(ability, true, false, false);
    }
    
    public boolean canBendIgnoreBindsCooldowns(final CoreAbility ability) {
        return this.canBend(ability, true, true, false);
    }
    
    public boolean canBendIgnoreCooldowns(final CoreAbility ability) {
        return this.canBend(ability, false, true, false);
    }
    
    public boolean canBendIgnoreRegion(final CoreAbility ability) {
        return this.canBend(ability, false, false, true);
    }
    
    public boolean canBendPassive(final CoreAbility ability) {
        if (ability == null) {
            return false;
        }
        final Element element = ability.getElement();
        return (!Commands.isToggledForAll || !ConfigManager.isTogglePassivesWithAllBending()) && this.isPassiveAbilityToggled(ability.getClass()) && element != null && this.player != null && this.player.hasPermission("bending." + element.getName() + ".passive") && this.hasElement(element) && !ConfigManager.getDisabledWorlds().contains(this.player.getWorld().getName()) && this.player.getGameMode() != GameMode.SPECTATOR;
    }
    
    public boolean canUsePassive(final CoreAbility ability) {
        return this.canUsePassive(ability, false);
    }
    
    public boolean canUsePassive(final CoreAbility ability, final boolean ignoreChiBlock) {
        if (ability == null) {
            return false;
        }
        final Element element = ability.getElement();
        return this.isToggled() && this.isElementToggled(element) && this.isPassiveAbilityToggled(ability.getClass()) && (ignoreChiBlock || !this.isChiBlocked()) && !this.isParalyzed() && !this.isBloodbent() && !GeneralMethods.isRegionProtectedFromBuild(this.player, this.player.getLocation()) && !this.isOnCooldown(ability);
    }
    
    public boolean canCurrentlyBendWithWeapons() {
        if (this.player == null) {
            return false;
        }
        if (this.getBoundAbility() != null && this.player.getInventory().getItemInMainHand() != null) {
            final boolean hasWeapon = GeneralMethods.isWeapon(this.player.getInventory().getItemInMainHand().getType());
            final boolean noWeaponElement = GeneralMethods.getElementsWithNoWeaponBending().contains(this.getBoundAbility().getElement());
            return !hasWeapon || !noWeaponElement;
        }
        return false;
    }
    
    public boolean canBeSlowed() {
        return System.currentTimeMillis() > this.slowTime;
    }
    
    public boolean canBind(final CoreAbility ability) {
        if (ability == null || this.player == null || !this.player.isOnline() || !ability.isEnabled()) {
            return false;
        }
        if (!this.player.hasPermission("bending.ability." + ability.getName())) {
            return false;
        }
        if (ability instanceof AdminAbility && !this.player.hasPermission("bending.adminability." + ability.getName())) {
            return false;
        }
        if (!this.hasElement(ability.getElement())) {
            if (ability instanceof final AvatarAbility avatarAbility) {
                if (!avatarAbility.requireAvatar()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public boolean canBloodbend() {
        return this.hasSubElement(Element.BLOOD);
    }
    
    public boolean canBloodbendAtAnytime() {
        return this.canBloodbend() && this.player != null && this.player.hasPermission("bending.water.bloodbending.anytime");
    }
    
    public boolean canCombustionbend() {
        return this.hasSubElement(Element.COMBUSTION);
    }
    
    public boolean canIcebend() {
        return this.hasSubElement(Element.ICE);
    }
    
    public boolean canLavabend() {
        return this.hasSubElement(Element.LAVA);
    }
    
    public boolean canLightningbend() {
        return this.hasSubElement(Element.LIGHTNING);
    }
    
    public boolean canMetalbend() {
        return this.hasSubElement(Element.METAL);
    }
    
    public boolean canPlantbend() {
        return this.hasSubElement(Element.PLANT);
    }
    
    public boolean canSandbend() {
        return this.hasSubElement(Element.SAND);
    }
    
    public boolean canUseFlight() {
        return this.hasSubElement(Element.FLIGHT);
    }
    
    public boolean canUseSpiritualProjection() {
        return this.hasSubElement(Element.SPIRITUAL);
    }
    
    public boolean canWaterHeal() {
        return this.hasSubElement(Element.HEALING);
    }
    
    @Deprecated
    public boolean canUseSubElement(final Element.SubElement sub) {
        return this.hasSubElement(sub);
    }
    
    public Map<Integer, String> getAbilities() {
        if (this.tmpAbilities != null) {
            return this.tmpAbilities;
        }
        return this.abilities;
    }
    
    public Map<Integer, String> getActualAbilities() {
        return (this.tmpAbilities == null) ? this.abilities : this.tmpAbilities;
    }
    
    public void clearAbilities() {
        this.abilities.clear();
        for (int i = 1; i <= 9; ++i) {
            GeneralMethods.saveAbility(this, i, null);
        }
    }
    
    public void setAbilities(final Map<Integer, String> abilities) {
        this.setAbilities(abilities, true);
    }
    
    public void setAbilities(final Map<Integer, String> abilities, final boolean updateDb) {
        this.abilities = abilities;
        if (updateDb) {
            final Map<Integer, String> tmp = new HashMap<Integer, String>(this.abilities);
            ForkJoinPool.commonPool().execute(() -> DBConnection.sql.savePlayerSlots(this.uuid, tmp));
        }
    }
    
    public void setAbilities() {
        this.setAbilities(this.abilities);
    }
    
    public void setAbilities(final boolean updateDb) {
        this.setAbilities(this.abilities, updateDb);
    }
    
    public CoreAbility getBoundAbility() {
        return CoreAbility.getAbility(this.getBoundAbilityName());
    }
    
    public String getBoundAbilityName() {
        if (this.player == null) {
            return "";
        }
        final int slot = this.player.getInventory().getHeldItemSlot() + 1;
        final String name = this.getAbilities().get(slot);
        return (name != null) ? name : "";
    }
    
    public long getCooldown(final String ability) {
        final Cooldown cooldown = this.cooldowns.get(ability);
        if (cooldown == null) {
            return -1L;
        }
        return cooldown.getCooldownInMiliseconds();
    }
    
    public long getCooldown(final Ability ability) {
        String cooldownName = ability.getName();
        if (ability instanceof final Upgradeable upgradeable) {
            if (upgradeable.getSkillType() == SkillType.U) {
                cooldownName = "ultimate";
            }
        }
        return this.getCooldown(cooldownName);
    }
    
    public long getCooldownInSeconds(final String ability) {
        final Cooldown cooldown = this.cooldowns.get(ability);
        if (cooldown == null) {
            return -1L;
        }
        return cooldown.getCooldownInSeconds();
    }
    
    public long getCooldownInSeconds(final Ability ability) {
        String cooldownName = ability.getName();
        if (ability instanceof final Upgradeable upgradeable) {
            if (upgradeable.getSkillType() == SkillType.U) {
                cooldownName = "ultimate";
            }
        }
        return this.getCooldownInSeconds(cooldownName);
    }
    
    public Map<String, Cooldown> getCooldowns() {
        return this.cooldowns;
    }
    
    public List<Element> getElements() {
        return new ArrayList<Element>(this.elements);
    }
    
    public String getName() {
        return this.name;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public ChiAbility getStance() {
        return this.stance;
    }
    
    public void setStance(final ChiAbility stance) {
        this.stance = stance;
    }
    
    public List<Element.SubElement> getSubElements() {
        return new ArrayList<Element.SubElement>(this.subelements);
    }
    
    public UUID getUUID() {
        return this.uuid;
    }
    
    public String getUUIDString() {
        return this.uuid.toString();
    }
    
    public boolean hasElement(final Element element) {
        return this.hasElement(element, true);
    }
    
    public boolean hasElement(final Element element, final boolean canCheckWithoutElement) {
        if (element == null) {
            return false;
        }
        if (element == Element.AVATAR) {
            return this.player != null && (this.player.hasPermission("bending.avatar") || this.player.hasPermission("bending.ability.AvatarState"));
        }
        if (element instanceof final Element.SubElement subElement) {
            return this.hasSubElement(subElement, canCheckWithoutElement);
        }
        return this.elements.contains(element) || (canCheckWithoutElement && element.canAccessWithoutElement(this.player));
    }
    
    public boolean hasSubElement(final Element.SubElement sub) {
        return this.hasSubElement(sub, true);
    }
    
    public boolean hasSubElement(final Element.SubElement sub, final boolean canCheckWithoutElement) {
        return sub != null && (this.subelements.contains(sub) || (canCheckWithoutElement && sub.canAccessWithoutElement(this.player)));
    }
    
    public boolean hasSubElementPermission(final Element.SubElement sub) {
        return sub != null && this.player != null && this.player.hasPermission("bending." + sub.getParentElement(this.player).getName().toLowerCase() + "." + sub.getName().toLowerCase() + sub.getType().getBending());
    }
    
    public boolean isAvatarState() {
        return false;
    }
    
    public boolean isBloodbent() {
        return Bloodbending.isBloodbent((Entity)this.player);
    }
    
    public boolean isBender() {
        return !this.elements.isEmpty();
    }
    
    public boolean isChiBlocked() {
        return this.chiBlocked;
    }
    
    public boolean isControlledByMetalClips() {
        return MetalClips.isControlled((LivingEntity)this.player);
    }
    
    public boolean isElementToggled(final Element element) {
        if (element == null) {
            return true;
        }
        final Boolean toggled = this.toggledElements.get(element);
        return toggled == null || toggled;
    }
    
    public boolean isOnCooldown(final String ability) {
        final Cooldown cooldown = this.cooldowns.get(ability);
        return cooldown != null && cooldown.getCooldown() > 0.0;
    }
    
    public boolean isOnCooldown(final Ability ability) {
        if (ability == null) {
            return true;
        }
        String cooldownName = ability.getName();
        if (ability instanceof final Upgradeable upgradeable) {
            if (upgradeable.getSkillType() == SkillType.U) {
                cooldownName = "ultimate";
            }
        }
        return this.isOnCooldown(cooldownName);
    }
    
    public boolean isParalyzed() {
        return this.player != null && this.player.hasMetadata("movement:stop");
    }
    
    public void removeAllPossibleControls() {
        final MovementHandler movementHandler = MovementHandler.getMovementHandlerByEntity((LivingEntity)this.player);
        if (movementHandler != null) {
            movementHandler.reset();
        }
        for (final CoreAbility ability : CoreAbility.getAbilitiesByInstances()) {
            if (ability instanceof final TargetableAbility targetableAbility) {
                if (!targetableAbility.getTargetedEntities().contains(this.player)) {
                    continue;
                }
                ability.remove();
            }
        }
        this.chiBlocked = false;
    }
    
    public boolean isUnderControlImmunity() {
        return this.cancelControlTask != null;
    }
    
    public void removeAllPossibleControls(final int maxTime) {
        this.removeAllPossibleControls();
        if (this.cancelControlTask != null) {
            this.cancelControlTask.setTime(0);
            this.cancelControlTask.setMaxTime(maxTime);
            return;
        }
        final ControlImmunity controlImmunity = new ControlImmunity(this);
        controlImmunity.setMaxTime(maxTime);
        controlImmunity.runTaskTimer((Plugin)ProjectKorra.plugin, 20L, 20L);
        this.cancelControlTask = controlImmunity;
    }
    
    public void cancelControlTask() {
        if (this.cancelControlTask == null) {
            return;
        }
        this.cancelControlTask.cancel();
        this.cancelControlTask = null;
    }
    
    public boolean isPermaRemoved() {
        return this.permaRemoved;
    }
    
    public void setPermaRemoved(final boolean permaRemoved) {
        this.permaRemoved = permaRemoved;
    }
    
    public boolean isToggled() {
        return this.toggled;
    }
    
    public boolean isTremorSensing() {
        return this.tremorSense;
    }
    
    public boolean isIlluminating() {
        return this.illumination;
    }
    
    public void removeCooldown(final CoreAbility ability) {
        if (ability != null) {
            this.removeCooldown(ability.getName());
        }
    }
    
    public void removeCooldown(final String ability) {
        if (Bukkit.getPlayer(this.uuid) == null) {
            return;
        }
        final PlayerCooldownChangeEvent event = new PlayerCooldownChangeEvent(Bukkit.getPlayer(this.uuid), ability, 0L, PlayerCooldownChangeEvent.Result.REMOVED);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (!event.isCancelled()) {
            this.cooldowns.remove(ability);
            final Player player = event.getPlayer();
            final String abilityName = event.getAbility();
            final BendingPlayer bPlayer = getBendingPlayer(player);
            if (bPlayer.getBoundAbility() != null && bPlayer.getBoundAbility().equals(CoreAbility.getAbility(abilityName))) {
                GeneralMethods.displayMovePreview(player);
            }
        }
    }
    
    public void setElement(final Element element) {
        this.clearAllElement();
        this.addElement0(element);
    }
    
    public void slow(final long cooldown) {
        this.slowTime = System.currentTimeMillis() + cooldown;
    }
    
    public void toggleBending() {
        this.toggled = !this.toggled;
        PassiveManager.registerPassives(this.player);
    }
    
    public void toggleElement(final Element element) {
        if (element == null) {
            return;
        }
        this.toggledElements.put(element, !this.toggledElements.get(element));
        PassiveManager.registerPassives(this.player);
    }
    
    public void toggleTremorSense() {
        this.tremorSense = !this.tremorSense;
    }
    
    public void toggleIllumination() {
        this.illumination = !this.illumination;
    }
    
    public void unblockChi() {
        this.chiBlocked = false;
    }
    
    public void addActiveAbility(final CoreAbility ability) {
        this.activeAbilities.add(ability);
    }
    
    public void removeActiveAbility(final CoreAbility ability) {
        this.activeAbilities.remove(ability);
    }
    
    public List<CoreAbility> getActiveAbilities() {
        return (List<CoreAbility>)FastList.objects.of((Collection)this.activeAbilities);
    }
    
    public boolean togglePassiveAbility(final Class<? extends CoreAbility> passiveAbility) {
        final boolean toggled = this.isPassiveAbilityToggled(passiveAbility);
        final boolean newValue = !toggled;
        this.toggledPassiveAbilities.put(passiveAbility, newValue);
        PassiveManager.togglePassive(this.player, passiveAbility, newValue);
        return newValue;
    }
    
    public boolean isPassiveAbilityToggled(final Class<? extends CoreAbility> passiveAbility) {
        return this.toggledPassiveAbilities.computeIfAbsent(passiveAbility, aClass -> true);
    }
    
    public void setToggledPassiveAbilities(final Map<Class<? extends CoreAbility>, Boolean> toggledPassiveAbilities) {
        Preconditions.checkState(toggledPassiveAbilities != null, (Object)"toggledPassiveAbilities is null");
        this.toggledPassiveAbilities = toggledPassiveAbilities;
    }
    
    public boolean isChunkLoaded(final Chunk chunk) {
        return this.loadedChunks.contains(chunk);
    }
    
    void removeLoadedChunk(final Chunk chunk) {
        final Set<BendingPlayer> players = BendingPlayer.PLAYERS_BY_LOADED_CHUNKS.get(chunk);
        if (players != null) {
            players.remove(this);
            if (players.isEmpty()) {
                BendingPlayer.PLAYERS_BY_LOADED_CHUNKS.remove(chunk);
            }
        }
        this.loadedChunks.remove(chunk);
    }
    
    void addLoadedChunk(final Chunk chunk) {
        BendingPlayer.PLAYERS_BY_LOADED_CHUNKS.computeIfAbsent(chunk, __ -> new ConcurrentSet()).add(this);
        this.loadedChunks.add(chunk);
    }
    
    @Generated
    public void setPlayer(final Player player) {
        this.player = player;
    }
    
    @Generated
    public void setCooldowns(final ConcurrentMap<String, Cooldown> cooldowns) {
        this.cooldowns = cooldowns;
    }
    
    @Generated
    public Map<Class<? extends CoreAbility>, Boolean> getToggledPassiveAbilities() {
        return this.toggledPassiveAbilities;
    }
    
    @Generated
    public void setToggled(final boolean toggled) {
        this.toggled = toggled;
    }
    
    @Generated
    public void setTremorSense(final boolean tremorSense) {
        this.tremorSense = tremorSense;
    }
    
    @Generated
    public void setIllumination(final boolean illumination) {
        this.illumination = illumination;
    }
    
    @Generated
    public Map<Integer, String> getTmpAbilities() {
        return this.tmpAbilities;
    }
    
    @Generated
    public void setTmpAbilities(final Map<Integer, String> tmpAbilities) {
        this.tmpAbilities = tmpAbilities;
    }
    
    @Generated
    public boolean isCheats() {
        return this.cheats;
    }
    
    @Generated
    public void setCheats(final boolean cheats) {
        this.cheats = cheats;
    }
    
    static {
        log = Logger.getLogger(BendingPlayer.class.getName());
        PLAYERS = new ConcurrentHashMap<UUID, BendingPlayer>();
        PLAYERS_BY_LOADED_CHUNKS = new ConcurrentHashMap<Chunk, Set<BendingPlayer>>();
    }
    
    private static class ControlImmunity extends BukkitRunnable
    {
        private final BendingPlayer bendingPlayer;
        private int time;
        private int maxTime;
        
        public void run() {
            if (this.time >= this.maxTime) {
                this.bendingPlayer.cancelControlTask();
                return;
            }
            this.bendingPlayer.removeAllPossibleControls();
            ++this.time;
        }
        
        @Generated
        public BendingPlayer getBendingPlayer() {
            return this.bendingPlayer;
        }
        
        @Generated
        public int getTime() {
            return this.time;
        }
        
        @Generated
        public int getMaxTime() {
            return this.maxTime;
        }
        
        @Generated
        public void setTime(final int time) {
            this.time = time;
        }
        
        @Generated
        public void setMaxTime(final int maxTime) {
            this.maxTime = maxTime;
        }
        
        @Generated
        public ControlImmunity(final BendingPlayer bendingPlayer) {
            this.time = 0;
            this.bendingPlayer = bendingPlayer;
        }
    }
}
