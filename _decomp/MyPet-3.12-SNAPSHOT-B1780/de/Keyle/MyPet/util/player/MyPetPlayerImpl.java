// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.player;

import org.bukkit.entity.AnimalTamer;
import java.util.Objects;
import org.bukkit.OfflinePlayer;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import java.util.List;
import de.Keyle.MyPet.api.compat.ParticleCompat;
import de.Keyle.MyPet.api.entity.MyPetType;
import de.Keyle.MyPet.api.util.hooks.types.LeashHook;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.Configuration;
import org.bukkit.Location;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.util.nbt.TagFloat;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.util.nbt.TagByte;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.Util;
import org.bukkit.entity.Player;
import java.util.Optional;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.api.WorldGroup;
import java.util.HashMap;
import com.google.common.collect.HashBiMap;
import de.Keyle.MyPet.api.player.DonateCheck;
import java.util.Map;
import de.Keyle.MyPet.util.nbt.TagCompound;
import com.google.common.collect.BiMap;
import java.util.UUID;
import de.Keyle.MyPet.api.player.MyPetPlayer;

public class MyPetPlayerImpl implements MyPetPlayer
{
    protected String lastKnownPlayerName;
    protected String lastLanguage;
    protected UUID mojangUUID;
    protected final UUID internalUUID;
    protected boolean onlineMode;
    protected boolean captureHelperMode;
    protected int captureHelperTimer;
    protected boolean autoRespawn;
    protected boolean showHealthBar;
    protected int autoRespawnMin;
    protected float petLivingSoundVolume;
    protected BiMap<String, UUID> petWorldUUID;
    protected BiMap<UUID, String> petUUIDWorld;
    protected TagCompound extendedInfo;
    Map<String, Long> sentMessages;
    private volatile DonateCheck.DonationRank rank;
    private boolean donationChecked;
    
    public MyPetPlayerImpl(final UUID internalUUID, final String playerName) {
        this.lastLanguage = "en_US";
        this.mojangUUID = null;
        this.onlineMode = false;
        this.captureHelperMode = false;
        this.captureHelperTimer = 90;
        this.autoRespawn = false;
        this.showHealthBar = false;
        this.autoRespawnMin = 1;
        this.petLivingSoundVolume = 1.0f;
        this.petWorldUUID = (BiMap<String, UUID>)HashBiMap.create();
        this.petUUIDWorld = (BiMap<UUID, String>)this.petWorldUUID.inverse();
        this.extendedInfo = new TagCompound();
        this.sentMessages = new HashMap<String, Long>();
        this.rank = DonateCheck.DonationRank.None;
        this.donationChecked = false;
        this.internalUUID = internalUUID;
        this.lastKnownPlayerName = playerName;
    }
    
    public MyPetPlayerImpl(final UUID internalUUID, final UUID mojangUUID) {
        this.lastLanguage = "en_US";
        this.mojangUUID = null;
        this.onlineMode = false;
        this.captureHelperMode = false;
        this.captureHelperTimer = 90;
        this.autoRespawn = false;
        this.showHealthBar = false;
        this.autoRespawnMin = 1;
        this.petLivingSoundVolume = 1.0f;
        this.petWorldUUID = (BiMap<String, UUID>)HashBiMap.create();
        this.petUUIDWorld = (BiMap<UUID, String>)this.petWorldUUID.inverse();
        this.extendedInfo = new TagCompound();
        this.sentMessages = new HashMap<String, Long>();
        this.rank = DonateCheck.DonationRank.None;
        this.donationChecked = false;
        this.internalUUID = internalUUID;
        this.mojangUUID = mojangUUID;
    }
    
    public MyPetPlayerImpl(final UUID internalUUID, final UUID mojangUUID, final String playerName) {
        this.lastLanguage = "en_US";
        this.mojangUUID = null;
        this.onlineMode = false;
        this.captureHelperMode = false;
        this.captureHelperTimer = 90;
        this.autoRespawn = false;
        this.showHealthBar = false;
        this.autoRespawnMin = 1;
        this.petLivingSoundVolume = 1.0f;
        this.petWorldUUID = (BiMap<String, UUID>)HashBiMap.create();
        this.petUUIDWorld = (BiMap<UUID, String>)this.petWorldUUID.inverse();
        this.extendedInfo = new TagCompound();
        this.sentMessages = new HashMap<String, Long>();
        this.rank = DonateCheck.DonationRank.None;
        this.donationChecked = false;
        this.internalUUID = internalUUID;
        this.mojangUUID = mojangUUID;
        this.lastKnownPlayerName = playerName;
    }
    
    public void setOnlineMode(final boolean mode) {
        this.onlineMode = mode;
    }
    
    public void setLastKnownName(final String name) {
        if (name != null) {
            this.lastKnownPlayerName = name;
        }
    }
    
    @Override
    public String getName() {
        return this.lastKnownPlayerName;
    }
    
    @Override
    public boolean hasCustomData() {
        return this.autoRespawn || this.autoRespawnMin != 1 || this.captureHelperMode || this.extendedInfo.getCompoundData().size() > 0 || this.petWorldUUID.size() > 0 || this.showHealthBar || this.petLivingSoundVolume < 1.0f;
    }
    
    @Override
    public void setAutoRespawnEnabled(final boolean flag) {
        this.autoRespawn = flag;
    }
    
    @Override
    public boolean hasAutoRespawnEnabled() {
        return this.autoRespawn;
    }
    
    @Override
    public void setAutoRespawnMin(final int value) {
        this.autoRespawnMin = value;
    }
    
    @Override
    public int getAutoRespawnMin() {
        return this.autoRespawnMin;
    }
    
    @Override
    public float getPetLivingSoundVolume() {
        return this.petLivingSoundVolume;
    }
    
    @Override
    public void setPetLivingSoundVolume(final float volume) {
        this.petLivingSoundVolume = Math.min(Math.max(volume, 0.0f), 1.0f);
    }
    
    @Override
    public boolean isHealthBarActive() {
        return this.showHealthBar;
    }
    
    @Override
    public void setHealthBarActive(final boolean showHealthBar) {
        this.showHealthBar = showHealthBar;
    }
    
    @Override
    public boolean isCaptureHelperActive() {
        return this.captureHelperMode;
    }
    
    @Override
    public void setCaptureHelperActive(final boolean captureHelperMode) {
        this.captureHelperMode = captureHelperMode;
        if (captureHelperMode) {
            this.captureHelperTimer = 90;
        }
    }
    
    @Override
    public void setMyPetForWorldGroup(final String worldGroup, final UUID myPetUUID) {
        if (worldGroup == null || worldGroup.equals("")) {
            return;
        }
        if (myPetUUID == null) {
            this.petWorldUUID.remove((Object)worldGroup);
        }
        else {
            try {
                this.petWorldUUID.put((Object)worldGroup, (Object)myPetUUID);
            }
            catch (final IllegalArgumentException ex) {}
        }
    }
    
    @Override
    public void setMyPetForWorldGroup(final WorldGroup worldGroup, final UUID myPetUUID) {
        if (worldGroup == null) {
            return;
        }
        if (myPetUUID == null) {
            this.petWorldUUID.remove((Object)worldGroup.getName());
        }
        else {
            try {
                this.petWorldUUID.put((Object)worldGroup.getName(), (Object)myPetUUID);
            }
            catch (final IllegalArgumentException ex) {}
        }
    }
    
    @Override
    public UUID getMyPetForWorldGroup(final String worldGroup) {
        return (UUID)this.petWorldUUID.get((Object)worldGroup);
    }
    
    @Override
    public UUID getMyPetForWorldGroup(final WorldGroup worldGroup) {
        return (UUID)this.petWorldUUID.get((Object)worldGroup.getName());
    }
    
    @Override
    public BiMap<String, UUID> getMyPetsForWorldGroups() {
        return this.petWorldUUID;
    }
    
    @Override
    public String getWorldGroupForMyPet(final UUID petUUID) {
        return (String)this.petUUIDWorld.get((Object)petUUID);
    }
    
    @Override
    public boolean hasMyPetInWorldGroup(final String worldGroup) {
        return this.petWorldUUID.containsKey((Object)worldGroup);
    }
    
    @Override
    public boolean hasMyPetInWorldGroup(final WorldGroup worldGroup) {
        return this.petWorldUUID.containsKey((Object)worldGroup.getName());
    }
    
    @Override
    public void setExtendedInfo(final TagCompound compound) {
        if (this.extendedInfo.getCompoundData().size() == 0) {
            this.extendedInfo = compound;
        }
    }
    
    @Override
    public void addExtendedInfo(final String key, final TagBase tag) {
        this.extendedInfo.getCompoundData().put(key, tag);
    }
    
    @Override
    public Optional<TagBase> getExtendedInfo(final String key) {
        if (this.extendedInfo.getCompoundData().containsKey(key)) {
            return Optional.ofNullable(this.extendedInfo.getCompoundData().get(key));
        }
        return Optional.empty();
    }
    
    @Override
    public TagCompound getExtendedInfo() {
        return this.extendedInfo;
    }
    
    @Override
    public boolean isOnline() {
        final Player p = this.getPlayer();
        return p != null && p.isOnline();
    }
    
    @Override
    public UUID getPlayerUUID() {
        if (this.onlineMode) {
            return this.mojangUUID;
        }
        return Util.getOfflinePlayerUUID(this.getName());
    }
    
    @Override
    public UUID getInternalUUID() {
        return this.internalUUID;
    }
    
    @Override
    public UUID getOfflineUUID() {
        return Util.getOfflinePlayerUUID(this.getName());
    }
    
    public void setMojangUUID(final UUID uuid) {
        if (uuid != null) {
            this.mojangUUID = uuid;
        }
    }
    
    @Override
    public UUID getMojangUUID() {
        return this.mojangUUID;
    }
    
    @Override
    public String getLanguage() {
        if (this.isOnline()) {
            this.lastLanguage = MyPetApi.getPlatformHelper().getPlayerLanguage(this.getPlayer());
        }
        return this.lastLanguage;
    }
    
    @Override
    public boolean isMyPetAdmin() {
        return this.isOnline() && Permissions.has(this.getPlayer(), "MyPet.admin", false);
    }
    
    @Override
    public boolean hasMyPet() {
        return MyPetApi.getMyPetManager().hasActiveMyPet(this);
    }
    
    @Override
    public MyPet getMyPet() {
        return MyPetApi.getMyPetManager().getMyPet(this);
    }
    
    @Override
    public Player getPlayer() {
        return Bukkit.getPlayer(this.getPlayerUUID());
    }
    
    @Override
    public void sendMessage(final String message) {
        if (this.isOnline()) {
            this.getPlayer().sendMessage(message);
        }
    }
    
    @Override
    public boolean sendMessage(final String message, final int cooldown) {
        final long currentTime = System.currentTimeMillis();
        if (!this.sentMessages.containsKey(message)) {
            this.sentMessages.put(message, currentTime + cooldown);
            this.sendMessage(message);
            return true;
        }
        if (currentTime >= this.sentMessages.get(message)) {
            this.sentMessages.put(message, currentTime + cooldown);
            this.sendMessage(message);
            return true;
        }
        return false;
    }
    
    @Override
    public DonateCheck.DonationRank getDonationRank() {
        return this.rank;
    }
    
    @Override
    public void checkForDonation() {
        if (!this.donationChecked) {
            this.donationChecked = true;
            Bukkit.getScheduler().runTaskLaterAsynchronously((Plugin)MyPetApi.getPlugin(), () -> this.rank = DonateCheck.getDonationRank(this), 60L);
        }
    }
    
    @Override
    public TagCompound save() {
        final TagCompound playerNBT = new TagCompound();
        final TagCompound settingsTag = new TagCompound();
        settingsTag.getCompoundData().put("AutoRespawn", new TagByte(this.hasAutoRespawnEnabled()));
        settingsTag.getCompoundData().put("AutoRespawnMin", new TagInt(this.getAutoRespawnMin()));
        settingsTag.getCompoundData().put("CaptureMode", new TagByte(this.isCaptureHelperActive()));
        settingsTag.getCompoundData().put("HealthBar", new TagByte(this.isHealthBarActive()));
        settingsTag.getCompoundData().put("PetLivingSoundVolume", new TagFloat(this.getPetLivingSoundVolume()));
        playerNBT.getCompoundData().put("Settings", settingsTag);
        playerNBT.getCompoundData().put("ExtendedInfo", this.getExtendedInfo());
        final TagCompound playerUUIDTag = new TagCompound();
        if (this.mojangUUID != null) {
            playerUUIDTag.getCompoundData().put("Mojang-UUID", new TagString(this.mojangUUID.toString()));
        }
        playerUUIDTag.getCompoundData().put("Name", new TagString(this.getName()));
        playerUUIDTag.getCompoundData().put("Internal-UUID", new TagString(this.internalUUID.toString()));
        playerNBT.getCompoundData().put("UUID", playerUUIDTag);
        final TagCompound multiWorldCompound = new TagCompound();
        for (final String worldGroupName : this.petWorldUUID.keySet()) {
            multiWorldCompound.getCompoundData().put(worldGroupName, new TagString(((UUID)this.petWorldUUID.get((Object)worldGroupName)).toString()));
        }
        playerNBT.getCompoundData().put("MultiWorld", multiWorldCompound);
        return playerNBT;
    }
    
    @Override
    public void load(final TagCompound myplayerNBT) {
        if (myplayerNBT.containsKeyAs("UUID", TagCompound.class)) {
            final TagCompound uuidTag = myplayerNBT.getAs("UUID", TagCompound.class);
            if (uuidTag.getCompoundData().containsKey("Mojang-UUID")) {
                this.mojangUUID = UUID.fromString(uuidTag.getAs("Mojang-UUID", TagString.class).getStringData());
            }
            if (uuidTag.getCompoundData().containsKey("Name") && this.lastKnownPlayerName == null) {
                this.lastKnownPlayerName = uuidTag.getAs("Name", TagString.class).getStringData();
            }
        }
        if (myplayerNBT.getCompoundData().containsKey("Settings")) {
            final TagCompound settingsTag = myplayerNBT.getAs("Settings", TagCompound.class);
            if (settingsTag.getCompoundData().containsKey("AutoRespawn")) {
                this.setAutoRespawnEnabled(settingsTag.getAs("AutoRespawn", TagByte.class).getBooleanData());
            }
            if (settingsTag.getCompoundData().containsKey("AutoRespawnMin")) {
                this.setAutoRespawnMin(settingsTag.getAs("AutoRespawnMin", TagInt.class).getIntData());
            }
            if (settingsTag.containsKeyAs("CaptureMode", TagByte.class)) {
                this.setCaptureHelperActive(settingsTag.getAs("CaptureMode", TagByte.class).getBooleanData());
            }
            if (settingsTag.getCompoundData().containsKey("HealthBar")) {
                this.setHealthBarActive(settingsTag.getAs("HealthBar", TagByte.class).getBooleanData());
            }
            if (settingsTag.getCompoundData().containsKey("PetLivingSoundVolume")) {
                this.setPetLivingSoundVolume(settingsTag.getAs("PetLivingSoundVolume", TagFloat.class).getFloatData());
            }
        }
        else {
            if (myplayerNBT.getCompoundData().containsKey("Name") && this.lastKnownPlayerName == null) {
                this.lastKnownPlayerName = myplayerNBT.getAs("Name", TagString.class).getStringData();
            }
            if (myplayerNBT.getCompoundData().containsKey("AutoRespawn")) {
                this.setAutoRespawnEnabled(myplayerNBT.getAs("AutoRespawn", TagByte.class).getBooleanData());
            }
            if (myplayerNBT.getCompoundData().containsKey("AutoRespawnMin")) {
                this.setAutoRespawnMin(myplayerNBT.getAs("AutoRespawnMin", TagInt.class).getIntData());
            }
            if (myplayerNBT.containsKeyAs("CaptureMode", TagString.class)) {
                if (!myplayerNBT.getAs("CaptureMode", TagString.class).getStringData().equals("Deactivated")) {
                    this.setCaptureHelperActive(true);
                }
            }
            else if (myplayerNBT.containsKeyAs("CaptureMode", TagByte.class)) {
                this.setCaptureHelperActive(myplayerNBT.getAs("CaptureMode", TagByte.class).getBooleanData());
            }
            if (myplayerNBT.getCompoundData().containsKey("HealthBar")) {
                this.setHealthBarActive(myplayerNBT.getAs("HealthBar", TagByte.class).getBooleanData());
            }
            if (myplayerNBT.getCompoundData().containsKey("PetLivingSoundVolume")) {
                this.setPetLivingSoundVolume(myplayerNBT.getAs("PetLivingSoundVolume", TagFloat.class).getFloatData());
            }
        }
        if (myplayerNBT.getCompoundData().containsKey("ExtendedInfo")) {
            this.setExtendedInfo(myplayerNBT.getAs("ExtendedInfo", TagCompound.class));
        }
        if (myplayerNBT.getCompoundData().containsKey("MultiWorld")) {
            final TagCompound worldGroups = myplayerNBT.getAs("MultiWorld", TagCompound.class);
            for (final String worldGroupName : worldGroups.getCompoundData().keySet()) {
                final String petUUID = worldGroups.getAs(worldGroupName, TagString.class).getStringData();
                this.setMyPetForWorldGroup(worldGroupName, UUID.fromString(petUUID));
            }
        }
    }
    
    @Override
    public void schedule() {
        if (!this.isOnline()) {
            return;
        }
        final long currentTime = System.currentTimeMillis();
        this.sentMessages.keySet().removeIf(message -> currentTime >= this.sentMessages.get(message));
        if (this.hasMyPet()) {
            final MyPet myPet = this.getMyPet();
            final Player p = this.getPlayer();
            if (myPet.getStatus() == MyPet.PetState.Here) {
                if (myPet.getLocation().get().getWorld() != p.getLocation().getWorld() || MyPetApi.getPlatformHelper().distance(myPet.getLocation().get(), p.getLocation()) > 40.0) {
                    myPet.removePet(Configuration.Misc.RECALL_PET_AFTER_DESPAWN);
                    if (!MyPetApi.getCompatUtil().getMinecraftVersion().startsWith("1.8")) {
                        if (!p.isGliding()) {
                            myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Despawn", myPet.getOwner()), myPet.getPetName()));
                        }
                    }
                    else {
                        myPet.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Despawn", myPet.getOwner()), myPet.getPetName()));
                    }
                }
                if (!Configuration.Misc.DISABLE_ALL_ACTIONBAR_MESSAGES && this.showHealthBar) {
                    String msg = myPet.getPetName() + ChatColor.RESET + ": ";
                    if (myPet.getHealth() > myPet.getMaxHealth() / 3.0 * 2.0) {
                        msg += ChatColor.GREEN;
                    }
                    else if (myPet.getHealth() > myPet.getMaxHealth() / 3.0) {
                        msg += ChatColor.YELLOW;
                    }
                    else {
                        msg += ChatColor.RED;
                    }
                    msg = msg + String.format("%1.2f", myPet.getHealth()) + ChatColor.WHITE + "/" + String.format("%1.2f", myPet.getMaxHealth());
                    MyPetApi.getPlatformHelper().sendMessageActionBar(this.getPlayer(), msg);
                }
            }
            else if (myPet.getStatus() == MyPet.PetState.Despawned && myPet.wantsToRespawn() && !p.isFlying()) {
                final boolean velocity = p.getVelocity().getY() >= 0.0;
                final boolean fall = p.getFallDistance() == 0.0f;
                if (velocity || fall || p.isOnGround()) {
                    boolean spawn = true;
                    if (velocity) {
                        spawn = !p.isInsideVehicle();
                        if (spawn && MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.9") >= 0) {
                            spawn = !p.isGliding();
                        }
                    }
                    if (spawn && fall) {
                        final String name = p.getWorld().getBlockAt(p.getLocation().subtract(0.0, 0.5, 0.0)).getType().name();
                        switch (name) {
                            case "AIR":
                            case "CAVE_AIR":
                            case "VOID_AIR":
                            case "WATER":
                            case "STATIONARY_WATER":
                            case "LAVA":
                            case "STATIONARY_LAVA": {
                                spawn = false;
                                break;
                            }
                        }
                    }
                    if (spawn && myPet.createEntity() == MyPet.SpawnFlags.Success) {
                        p.sendMessage(Util.formatText(Translation.getString("Message.Command.Call.Success", p), myPet.getPetName()));
                    }
                }
            }
        }
        if (this.isCaptureHelperActive()) {
            if (this.captureHelperTimer-- <= 0) {
                this.setCaptureHelperActive(false);
            }
            final Player p2 = this.getPlayer();
            final List<Entity> entities = p2.getNearbyEntities(7.0, 7.0, 7.0);
            int count = 0;
        Label_1043:
            for (final Entity entity : entities) {
                if (entity instanceof LivingEntity && !(entity instanceof Player) && !(entity instanceof MyPetBukkitEntity) && MyPetApi.getMyPetInfo().isLeashableEntityType(entity.getType())) {
                    for (final LeashHook hook : MyPetApi.getPluginHookManager().getHooks((Class<? extends LeashHook>)LeashHook.class)) {
                        if (!hook.canLeash(p2, entity)) {
                            continue Label_1043;
                        }
                    }
                    if (!MyPetApi.getHookHelper().canHurt(p2, entity)) {
                        continue;
                    }
                    if (!Permissions.has(this, "MyPet.leash." + MyPetType.byEntityTypeName(entity.getType().name()))) {
                        continue;
                    }
                    final Location l = entity.getLocation();
                    l.add(0.0, ((LivingEntity)entity).getEyeHeight(true) + 1.0, 0.0);
                    if (this.checkTamable((LivingEntity)entity, p2)) {
                        MyPetApi.getPlatformHelper().playParticleEffect(p2, l, ParticleCompat.ITEM_CRACK.get(), 0.0f, 0.0f, 0.0f, 0.02f, 20, 100, ParticleCompat.LIME_GREEN_WOOL_DATA);
                    }
                    else {
                        MyPetApi.getPlatformHelper().playParticleEffect(p2, l, ParticleCompat.ITEM_CRACK.get(), 0.0f, 0.0f, 0.0f, 0.02f, 20, 100, ParticleCompat.RED_WOOL_DATA);
                    }
                    if (count++ > 20) {
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    protected boolean checkTamable(final LivingEntity leashTarget, final Player p) {
        for (final Settings flagSettings : MyPetApi.getMyPetInfo().getLeashFlagSettings(MyPetType.byEntityTypeName(leashTarget.getType().name()))) {
            final String flagName = flagSettings.getName();
            final LeashFlag flag = MyPetApi.getLeashFlagManager().getLeashFlag(flagName);
            if (flag != null && (flag.ignoredByHelper() || !flag.check(p, leashTarget, 0.0, flagSettings))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Player) {
            final Player player = (Player)obj;
            return this.getPlayerUUID().equals(player.getUniqueId()) || Util.stringsEqual(this.getName(), player.getName(), false);
        }
        if (obj instanceof OfflinePlayer) {
            final OfflinePlayer offlinePlayer = (OfflinePlayer)obj;
            return Objects.equals(this.getPlayer().getUniqueId(), offlinePlayer.getUniqueId()) || Util.stringsEqual(offlinePlayer.getName(), this.getName(), false);
        }
        if (obj instanceof AnimalTamer) {
            final AnimalTamer animalTamer = (AnimalTamer)obj;
            return Util.stringsEqual(animalTamer.getName(), this.getName(), false);
        }
        if (obj instanceof MyPetPlayerImpl) {
            return this == obj;
        }
        return MyPetApi.getPlatformHelper().comparePlayerWithEntity(this, obj);
    }
    
    @Override
    public String toString() {
        return "MyPetPlayer{name=" + this.getName() + ", internal-uuid=" + this.internalUUID + ", mojang-uuid=" + this.mojangUUID + "}";
    }
}
