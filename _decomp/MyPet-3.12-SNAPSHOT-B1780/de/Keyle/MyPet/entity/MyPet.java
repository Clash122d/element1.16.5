// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import de.Keyle.MyPet.api.event.MyPetFeedEvent;
import de.Keyle.MyPet.api.util.ConfigItem;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import de.Keyle.MyPet.api.event.MyPetLevelEvent;
import de.Keyle.MyPet.api.entity.EntitySize;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagByte;
import de.Keyle.MyPet.util.nbt.TagLong;
import de.Keyle.MyPet.util.nbt.TagDouble;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.api.event.MyPetExhaustionEvent;
import de.Keyle.MyPet.api.entity.ai.movement.MyPetRandomStroll;
import de.Keyle.MyPet.api.util.Scheduler;
import org.bukkit.OfflinePlayer;
import de.Keyle.MyPet.api.player.Permissions;
import de.Keyle.MyPet.api.util.hooks.PluginHook;
import de.Keyle.MyPet.util.hooks.VaultHook;
import de.Keyle.MyPet.skill.skills.BackpackImpl;
import de.Keyle.MyPet.api.entity.MyPetMinecraftEntity;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.util.hooks.WorldGuardHook;
import org.bukkit.scoreboard.Team;
import org.apache.commons.lang.RandomStringUtils;
import java.util.Random;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import de.Keyle.MyPet.api.event.MyPetCallEvent;
import org.bukkit.block.BlockFace;
import de.Keyle.MyPet.api.entity.MyPetFlyingEntity;
import de.Keyle.MyPet.api.WorldGroup;
import de.Keyle.MyPet.api.event.MyPetStatusEvent;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import de.Keyle.MyPet.api.event.MyPetSelectSkilltreeEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.event.MyPetNameEvent;
import de.Keyle.MyPet.api.util.NameFilter;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.skill.skills.LifeImpl;
import de.Keyle.MyPet.util.nbt.TagShort;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import de.Keyle.MyPet.skill.skills.RangedImpl;
import de.Keyle.MyPet.api.skill.skilltree.Skill;
import de.Keyle.MyPet.skill.skills.DamageImpl;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Location;
import java.util.Optional;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.Configuration;
import de.Keyle.MyPet.api.entity.MyPetType;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagBase;
import de.Keyle.MyPet.util.nbt.TagInt;
import de.Keyle.MyPet.api.skill.MyPetExperience;
import de.Keyle.MyPet.api.skill.Skills;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.UUID;
import de.Keyle.MyPet.api.entity.MyPetBukkitEntity;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.NBTStorage;

public abstract class MyPet implements de.Keyle.MyPet.api.entity.MyPet, NBTStorage
{
    protected final MyPetPlayer petOwner;
    protected MyPetBukkitEntity bukkitEntity;
    protected String petName;
    protected double health;
    protected int respawnTime;
    protected int hungerTime;
    protected double saturation;
    protected UUID uuid;
    protected String worldGroup;
    protected TagCompound storage;
    protected PetState status;
    protected boolean wantsToRespawn;
    protected Skilltree skilltree;
    protected Skills skills;
    protected MyPetExperience experience;
    protected long lastUsed;
    
    @Override
    public void setExp(final double exp) {
        this.getExperience().setExp(exp);
    }
    
    @Override
    public TagCompound getInfo() {
        final TagCompound tag = this.writeExtendedInfo();
        this.storage.put("level", new TagInt(this.getExperience().getLevel()));
        tag.put("storage", this.storage);
        return tag;
    }
    
    @Override
    public void setInfo(final TagCompound info) {
        this.readExtendedInfo(info);
        if (info.containsKey("storage")) {
            final TagCompound storage = info.getAs("storage", TagCompound.class).clone();
            for (final String key : storage.getCompoundData().keySet()) {
                this.storage.put(key, storage.get(key));
            }
        }
    }
    
    @Override
    public void setOwner(final MyPetPlayer owner) {
        throw new UnsupportedOperationException("You can't change the owner for an active MyPet!");
    }
    
    @Override
    public void setPetType(final MyPetType petType) {
        throw new UnsupportedOperationException("You can't change the type for an active MyPet!");
    }
    
    @Override
    public void setSkills(final TagCompound skills) {
    }
    
    protected MyPet(final MyPetPlayer petOwner) {
        this.respawnTime = 0;
        this.saturation = 100.0;
        this.uuid = null;
        this.worldGroup = "";
        this.storage = new TagCompound();
        this.status = PetState.Despawned;
        this.wantsToRespawn = false;
        this.skilltree = null;
        this.lastUsed = -1L;
        if (petOwner == null) {
            throw new IllegalArgumentException("Owner must not be null.");
        }
        this.petOwner = petOwner;
        this.skills = new Skills(this);
        this.experience = new MyPetExperience(this);
        this.hungerTime = Configuration.HungerSystem.HUNGER_SYSTEM_TIME;
        this.petName = Translation.getString("Name." + this.getPetType().name(), petOwner);
    }
    
    @Override
    public Optional<MyPetBukkitEntity> getEntity() {
        if (this.getStatus() == PetState.Here) {
            return Optional.of(this.bukkitEntity);
        }
        return Optional.empty();
    }
    
    public double getYSpawnOffset() {
        return 0.0;
    }
    
    @Override
    public Optional<Location> getLocation() {
        if (this.status == PetState.Here) {
            return Optional.of(this.bukkitEntity.getLocation());
        }
        if (this.petOwner.isOnline()) {
            return Optional.of(this.petOwner.getPlayer().getLocation());
        }
        return Optional.empty();
    }
    
    public void setLocation(final Location loc) {
        if (this.status == PetState.Here && MyPetApi.getPlatformHelper().canSpawn(loc, this.bukkitEntity.getHandle())) {
            this.bukkitEntity.teleport(loc);
        }
    }
    
    @Override
    public double getDamage() {
        return this.getSkills().has(DamageImpl.class) ? this.getSkills().get(DamageImpl.class).getDamage().getValue().doubleValue() : 0.0;
    }
    
    @Override
    public double getRangedDamage() {
        return this.getSkills().has(RangedImpl.class) ? this.getSkills().get(RangedImpl.class).getDamage().getValue().doubleValue() : 0.0;
    }
    
    @Override
    public boolean isPassiv() {
        return this.getDamage() == 0.0 && this.getRangedDamage() == 0.0;
    }
    
    @Override
    public boolean hasTarget() {
        return this.getStatus() == PetState.Here && this.bukkitEntity.getHandle().hasTarget();
    }
    
    @Override
    public double getExp() {
        return this.getExperience().getExp();
    }
    
    @Override
    public MyPetExperience getExperience() {
        return this.experience;
    }
    
    public TagCompound writeExtendedInfo() {
        final TagCompound newTag = new TagCompound();
        newTag.put("Version", new TagShort(RepositoryMyPetConverterService.Version.valueOf(MyPetApi.getCompatUtil().getInternalVersion()).ordinal()));
        return newTag;
    }
    
    public void readExtendedInfo(final TagCompound info) {
    }
    
    @Override
    public double getMaxHealth() {
        return MyPetApi.getMyPetInfo().getStartHP(this.getPetType()) + (this.skills.isActive(LifeImpl.class) ? this.skills.get(LifeImpl.class).getLife().getValue().doubleValue() : 0.0);
    }
    
    @Override
    public double getHealth() {
        double health;
        if (this.status == PetState.Here) {
            health = this.bukkitEntity.getHealth();
        }
        else {
            health = this.health;
        }
        if (health > this.getMaxHealth()) {
            this.setHealth(Double.MAX_VALUE);
            health = this.getMaxHealth();
        }
        return health;
    }
    
    @Override
    public void setHealth(double health) {
        final double maxHealth = this.getMaxHealth();
        health = Math.min(health, maxHealth);
        if (this.status == PetState.Here) {
            this.bukkitEntity.setHealth(health);
        }
        else {
            this.health = health;
        }
    }
    
    @Override
    public double getSaturation() {
        switch (this.getPetType()) {
            case Giant:
            case Ghast: {
                return 100.0;
            }
            default: {
                if (Configuration.HungerSystem.USE_HUNGER_SYSTEM) {
                    return this.saturation;
                }
                return 100.0;
            }
        }
    }
    
    @Override
    public void setSaturation(final double value) {
        switch (this.getPetType()) {
            case Giant:
            case Ghast: {
                this.saturation = 100.0;
                return;
            }
            default: {
                if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                    this.saturation = Math.max(1.0, Math.min(100.0, value));
                    this.hungerTime = Configuration.HungerSystem.HUNGER_SYSTEM_TIME;
                }
                else {
                    MyPetApi.getLogger().warning("Saturation was set to an invalid number!\n" + Util.stackTraceToString());
                }
            }
        }
    }
    
    @Override
    public void decreaseSaturation(final double value) {
        switch (this.getPetType()) {
            case Giant:
            case Ghast: {
                this.saturation = 100.0;
                return;
            }
            default: {
                if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                    this.saturation = Math.max(1.0, Math.min(100.0, this.saturation - value));
                }
                else {
                    MyPetApi.getLogger().warning("Saturation was decreased by an invalid number!\n" + Util.stackTraceToString());
                }
            }
        }
    }
    
    @Override
    public String getPetName() {
        return this.petName;
    }
    
    @Override
    public void setPetName(String newName) {
        if (!NameFilter.isClean(newName)) {
            newName = Translation.getString("Name." + this.getPetType().name(), this.getOwner().getLanguage());
        }
        if (!this.petName.equals(newName)) {
            final MyPetNameEvent event = new MyPetNameEvent(this, newName);
            Bukkit.getPluginManager().callEvent((Event)event);
            newName = event.getNewName();
        }
        this.petName = newName;
        if (this.status == PetState.Here && Configuration.Name.Tag.SHOW) {
            this.getEntity().ifPresent(entity -> entity.getHandle().updateNameTag());
        }
    }
    
    @Override
    public abstract MyPetType getPetType();
    
    @Override
    public int getRespawnTime() {
        return this.respawnTime;
    }
    
    @Override
    public void setRespawnTime(final int time) {
        this.respawnTime = Math.max(time, 0);
        if (this.respawnTime > 0) {
            this.updateStatus(PetState.Dead);
        }
    }
    
    @Override
    public boolean autoAssignSkilltree() {
        if (this.skilltree == null && this.petOwner.isOnline()) {
            if (Configuration.Skilltree.RANDOM_SKILLTREE_ASSIGNMENT) {
                return this.setSkilltree(MyPetApi.getSkilltreeManager().getRandomSkilltree(this), MyPetSelectSkilltreeEvent.Source.Auto);
            }
            if (Configuration.Skilltree.AUTOMATIC_SKILLTREE_ASSIGNMENT) {
                final List<Skilltree> skilltrees = new ArrayList<Skilltree>(MyPetApi.getSkilltreeManager().getOrderedSkilltrees());
                for (final Skilltree skilltree : skilltrees) {
                    if (skilltree.getMobTypes().contains(this.getPetType()) && skilltree.checkRequirements(this)) {
                        return this.setSkilltree(skilltree, MyPetSelectSkilltreeEvent.Source.Auto);
                    }
                }
                return false;
            }
            this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Skilltree.SelectionPrompt", this.getOwner()), this.getPetName()), 120000);
        }
        return true;
    }
    
    @Override
    public Skilltree getSkilltree() {
        return this.skilltree;
    }
    
    @Override
    public TagCompound getSkillInfo() {
        final TagCompound skillsNBT = new TagCompound();
        final Collection<Skill> skillList = this.getSkills().all();
        if (skillList.size() > 0) {
            for (final Skill skill : skillList) {
                if (skill instanceof NBTStorage) {
                    final NBTStorage storageSkill = (NBTStorage)skill;
                    final TagCompound s = storageSkill.save();
                    if (s == null) {
                        continue;
                    }
                    skillsNBT.getCompoundData().put(skill.getName(), s);
                }
            }
        }
        return skillsNBT;
    }
    
    @Override
    public Skills getSkills() {
        return this.skills;
    }
    
    @Override
    public PetState getStatus() {
        if (this.status == PetState.Here) {
            if (this.bukkitEntity == null || this.bukkitEntity.getHandle() == null) {
                this.updateStatus(PetState.Despawned);
            }
            else if (this.bukkitEntity.getHealth() <= 0.0 || this.bukkitEntity.isDead()) {
                this.updateStatus(PetState.Dead);
            }
        }
        return this.status;
    }
    
    @Override
    public void setStatus(final PetState status) {
        if (status == PetState.Here) {
            if (this.status == PetState.Dead) {
                this.respawnPet();
            }
            else if (this.status == PetState.Despawned) {
                this.createEntity();
            }
        }
        else if (status == PetState.Dead) {
            this.updateStatus(PetState.Dead);
        }
        else if (this.status == PetState.Here) {
            this.removePet();
        }
    }
    
    protected void updateStatus(final PetState status) {
        if (this.status != status) {
            this.status = status;
            Bukkit.getPluginManager().callEvent((Event)new MyPetStatusEvent(this, status));
        }
    }
    
    @Override
    public UUID getUUID() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID();
        }
        return this.uuid;
    }
    
    @Override
    public void setUUID(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Override
    public void setLastUsed(final long date) {
        this.lastUsed = date;
    }
    
    @Override
    public long getLastUsed() {
        return this.lastUsed;
    }
    
    @Override
    public String getWorldGroup() {
        return this.worldGroup;
    }
    
    @Override
    public void setWorldGroup(String worldGroup) {
        if (worldGroup == null) {
            return;
        }
        if (WorldGroup.getGroupByName(worldGroup) == null) {
            worldGroup = "default";
        }
        this.worldGroup = worldGroup;
        this.experience.setMaxLevel(Configuration.LevelSystem.Experience.LEVEL_CAP);
    }
    
    @Override
    public SpawnFlags createEntity() {
        this.lastUsed = System.currentTimeMillis();
        if (this.status != PetState.Here && this.getOwner().isOnline()) {
            final Player owner = this.getOwner().getPlayer();
            if (owner.isDead()) {
                this.updateStatus(PetState.Despawned);
                return SpawnFlags.OwnerDead;
            }
            if (owner.getGameMode().name().equals("SPECTATOR")) {
                return SpawnFlags.Spectator;
            }
            if (this.respawnTime <= 0) {
                Location loc = this.petOwner.getPlayer().getLocation();
                if (!WorldGroup.getGroupByWorld(loc.getWorld().getName()).getName().equals(this.getWorldGroup())) {
                    return SpawnFlags.WrongWorldGroup;
                }
                final int ownerX = owner.getLocation().getChunk().getX();
                final int ownerZ = owner.getLocation().getChunk().getZ();
                if (!owner.getWorld().isChunkLoaded(ownerX, ownerZ)) {
                    return SpawnFlags.InvalidPosition;
                }
                if (owner.isFlying() && !(this instanceof MyPetFlyingEntity)) {
                    boolean groundFound = false;
                    for (int i = 10; i >= 0; --i) {
                        final Block b = loc.getBlock();
                        if (b.getRelative(BlockFace.DOWN).getType().isSolid()) {
                            groundFound = true;
                            break;
                        }
                        loc = loc.subtract(0.0, 1.0, 0.0);
                    }
                    if (!groundFound) {
                        return SpawnFlags.Flying;
                    }
                }
                final MyPetCallEvent event = new MyPetCallEvent(this);
                Bukkit.getServer().getPluginManager().callEvent((Event)event);
                if (event.isCancelled()) {
                    return SpawnFlags.NotAllowed;
                }
                if (!MyPetApi.getHookHelper().isPetAllowed(this.getOwner())) {
                    return SpawnFlags.NotAllowed;
                }
                final MyPetMinecraftEntity minecraftEntity = MyPetApi.getEntityRegistry().createMinecraftEntity(this, loc.getWorld());
                if (minecraftEntity == null) {
                    this.updateStatus(PetState.Despawned);
                    return SpawnFlags.Canceled;
                }
                (this.bukkitEntity = minecraftEntity.getBukkitEntity()).setMetadata("MyPet", (MetadataValue)new FixedMetadataValue((Plugin)MyPetApi.getPlugin(), (Object)true));
                if (MyPetApi.getCompatUtil().compareWithMinecraftVersion("1.10") >= 0) {
                    final Random r = new Random(this.petOwner.getInternalUUID().toString().hashCode());
                    final String random = RandomStringUtils.random(10, 0, 0, true, true, (char[])null, r);
                    Team t;
                    if (owner.getScoreboard().getTeam("MyPet-" + random) != null) {
                        t = owner.getScoreboard().getTeam("MyPet-" + random);
                    }
                    else {
                        t = owner.getScoreboard().registerNewTeam("MyPet-" + random);
                        t.setOption(Team.Option.COLLISION_RULE, Team.OptionStatus.NEVER);
                    }
                    for (final String entry : t.getEntries()) {
                        try {
                            t.removeEntry(entry);
                        }
                        catch (final IllegalStateException ex) {}
                    }
                    t.addEntry(minecraftEntity.getUniqueID().toString());
                }
                if (this.getYSpawnOffset() > 0.0) {
                    loc = loc.add(0.0, this.getYSpawnOffset(), 0.0);
                }
                loc.setPitch(0.0f);
                loc.setYaw(0.0f);
                final Location origin = loc.clone();
                boolean positionFound = false;
                loc.subtract(1.0, 0.0, 1.0);
                for (double x = 0.0; x <= 2.0; x += 0.5) {
                    for (double z = 0.0; z <= 2.0; z += 0.5) {
                        if (x != 1.0 && z != 1.0) {
                            minecraftEntity.setLocation(loc);
                            if (MyPetApi.getPlatformHelper().canSpawn(loc, minecraftEntity)) {
                                final Block b2 = loc.getBlock();
                                if (b2.getRelative(BlockFace.DOWN).getType().isSolid()) {
                                    positionFound = true;
                                    break;
                                }
                            }
                        }
                        loc.add(0.0, 0.0, 0.5);
                    }
                    if (positionFound) {
                        break;
                    }
                    loc.subtract(0.0, 0.0, 2.0);
                    loc.add(0.5, 0.0, 0.0);
                }
                if (!positionFound) {
                    minecraftEntity.setLocation(origin);
                    if (!MyPetApi.getPlatformHelper().canSpawn(origin, minecraftEntity)) {
                        this.updateStatus(PetState.Despawned);
                        return SpawnFlags.NoSpace;
                    }
                }
                final WorldGuardHook wgHook = MyPetApi.getPluginHookManager().getHook((Class<? extends WorldGuardHook>)WorldGuardHook.class);
                if (wgHook != null) {
                    wgHook.fixMissingEntityType(loc.getWorld(), true);
                }
                if (MyPetApi.getEntityRegistry().spawnMinecraftEntity(minecraftEntity, loc.getWorld())) {
                    if (wgHook != null) {
                        wgHook.fixMissingEntityType(loc.getWorld(), false);
                    }
                    this.updateStatus(PetState.Here);
                    if (this.worldGroup == null || this.worldGroup.equals("")) {
                        this.setWorldGroup(WorldGroup.getGroupByWorld(loc.getWorld().getName()).getName());
                    }
                    this.autoAssignSkilltree();
                    this.wantsToRespawn = false;
                    return SpawnFlags.Success;
                }
                if (wgHook != null) {
                    wgHook.fixMissingEntityType(loc.getWorld(), false);
                }
                return SpawnFlags.Canceled;
            }
        }
        if (this.status == PetState.Dead) {
            return SpawnFlags.Dead;
        }
        return SpawnFlags.AlreadyHere;
    }
    
    @Override
    public void removePet() {
        if (this.status == PetState.Here) {
            this.health = this.bukkitEntity.getHealth();
            this.updateStatus(PetState.Despawned);
            this.bukkitEntity.removeEntity();
            this.bukkitEntity = null;
            this.getSkills().get(BackpackImpl.class).closeInventory();
        }
    }
    
    @Override
    public void removePet(final boolean wantToRespawn) {
        this.wantsToRespawn = wantToRespawn;
        this.removePet();
    }
    
    public void respawnPet() {
        if (this.status != PetState.Here && this.getOwner().isOnline()) {
            this.updateStatus(PetState.Despawned);
            this.respawnTime = 0;
            switch (this.createEntity()) {
                case Success: {
                    this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Respawn", this.petOwner), this.petName));
                    break;
                }
                case Canceled: {
                    this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Prevent", this.petOwner), this.petName));
                    break;
                }
                case NoSpace: {
                    this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.NoSpace", this.petOwner), this.petName));
                    break;
                }
                case Flying: {
                    this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Spawn.Flying", this.petOwner), this.petName));
                    break;
                }
            }
            if (Configuration.HungerSystem.USE_HUNGER_SYSTEM) {
                this.setHealth((int)Math.ceil(this.getMaxHealth() / 100.0 * (this.saturation + 1.0 - this.saturation % 10.0)));
            }
            else {
                this.setHealth(this.getMaxHealth());
            }
        }
    }
    
    @Override
    public MyPetPlayer getOwner() {
        return this.petOwner;
    }
    
    @Override
    public void setWantsToRespawn(final boolean wantsToRespawn) {
        this.wantsToRespawn = wantsToRespawn;
    }
    
    @Override
    public boolean wantsToRespawn() {
        return this.wantsToRespawn;
    }
    
    @Override
    public void schedule() {
        if (this.status != PetState.Despawned && this.getOwner().isOnline()) {
            if (this.status == PetState.Dead) {
                if (!Configuration.Respawn.DISABLE_AUTO_RESPAWN) {
                    --this.respawnTime;
                }
                if (this.respawnTime <= 0) {
                    this.respawnPet();
                }
                else if (MyPetApi.getPluginHookManager().isHookActive(VaultHook.class) && this.getOwner().hasAutoRespawnEnabled() && this.respawnTime <= this.getOwner().getAutoRespawnMin() && Permissions.has(this.getOwner().getPlayer(), "MyPet.user.respawn")) {
                    final double cost = this.respawnTime * Configuration.Respawn.COSTS_FACTOR + Configuration.Respawn.COSTS_FIXED;
                    final VaultHook vaultHook = MyPetApi.getPluginHookManager().getHook((Class<? extends VaultHook>)VaultHook.class);
                    if (vaultHook.canPay((OfflinePlayer)this.getOwner().getPlayer(), cost)) {
                        vaultHook.pay((OfflinePlayer)this.getOwner().getPlayer(), cost);
                        this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Command.Respawn.Paid", this.petOwner.getLanguage()), this.petName, cost + " " + vaultHook.currencyNameSingular()));
                        this.respawnTime = 0;
                    }
                }
            }
            if (this.status == PetState.Here) {
                for (final Skill skill : this.skills.all()) {
                    if (skill instanceof Scheduler) {
                        ((Scheduler)skill).schedule();
                    }
                }
                if (this.bukkitEntity.getHandle().getPathfinder().hasGoal("RandomStroll")) {
                    ((MyPetRandomStroll)this.bukkitEntity.getHandle().getPathfinder().getGoal("RandomStroll")).schedule();
                }
                else if (this.bukkitEntity.getHandle().getPathfinder().hasGoal("RandomSwim")) {
                    ((MyPetRandomStroll)this.bukkitEntity.getHandle().getPathfinder().getGoal("RandomSwim")).schedule();
                }
                else if (this.bukkitEntity.getHandle().getPathfinder().hasGoal("RandomFly")) {
                    ((MyPetRandomStroll)this.bukkitEntity.getHandle().getPathfinder().getGoal("RandomFly")).schedule();
                }
                if (Configuration.HungerSystem.USE_HUNGER_SYSTEM) {
                    if (this.saturation > 1.0 && --this.hungerTime <= 0) {
                        this.hungerTime = Configuration.HungerSystem.HUNGER_SYSTEM_TIME;
                        final MyPetExhaustionEvent event = new MyPetExhaustionEvent(this);
                        Bukkit.getServer().getPluginManager().callEvent((Event)event);
                        this.trySelfFeeding();
                        if (!event.isCancelled()) {
                            --this.saturation;
                            if (this.saturation == 66.0) {
                                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Hunger.Rumbling", this.getOwner()), this.getPetName()));
                            }
                            else if (this.saturation == 33.0) {
                                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Hunger.Hungry", this.getOwner()), this.getPetName()));
                            }
                            else if (this.saturation == 1.0) {
                                this.getOwner().sendMessage(Util.formatText(Translation.getString("Message.Hunger.Starving", this.getOwner()), this.getPetName()));
                            }
                        }
                    }
                    if (this.saturation == 1.0 && (this.getHealth() >= 2.0 || Configuration.HungerSystem.HUNGER_SYSTEM_CAN_KILL) && this.bukkitEntity.getTicksLived() >= Configuration.HungerSystem.HUNGER_SYSTEM_TIME_BEFORE_DAMAGE * 20.0) {
                        this.getEntity().ifPresent(entity -> {
                            double leDamage = Configuration.HungerSystem.HUNGER_SYSTEM_FIXED + entity.getMyPet().getMaxHealth() * Configuration.HungerSystem.HUNGER_SYSTEM_FACTOR;
                            if (leDamage >= entity.getHealth() && !Configuration.HungerSystem.HUNGER_SYSTEM_CAN_KILL) {
                                leDamage = entity.getHealth() - 1.0;
                            }
                            entity.damage(leDamage);
                        });
                    }
                }
            }
        }
    }
    
    @Override
    public void load(final TagCompound myPetNBT) {
    }
    
    @Override
    public TagCompound save() {
        final TagCompound petNBT = new TagCompound();
        petNBT.getCompoundData().put("UUID", new TagString(this.getUUID().toString()));
        petNBT.getCompoundData().put("Type", new TagString(this.getPetType().name()));
        petNBT.getCompoundData().put("Health", new TagDouble(this.getHealth()));
        petNBT.getCompoundData().put("Respawntime", new TagInt(this.respawnTime));
        petNBT.getCompoundData().put("Hunger", new TagDouble(this.saturation));
        petNBT.getCompoundData().put("Name", new TagString(this.petName));
        petNBT.getCompoundData().put("WorldGroup", new TagString(this.worldGroup));
        petNBT.getCompoundData().put("Exp", new TagDouble(this.getExp()));
        petNBT.getCompoundData().put("LastUsed", new TagLong(this.lastUsed));
        petNBT.getCompoundData().put("Info", this.writeExtendedInfo());
        petNBT.getCompoundData().put("Internal-Owner-UUID", new TagString(this.petOwner.getInternalUUID().toString()));
        petNBT.getCompoundData().put("Wants-To-Respawn", new TagByte(this.wantsToRespawn));
        if (this.skilltree != null) {
            petNBT.getCompoundData().put("Skilltree", new TagString(this.skilltree.getName()));
        }
        final TagCompound skillsNBT = new TagCompound();
        final Collection<Skill> skillList = this.getSkills().all();
        if (skillList.size() > 0) {
            for (final Skill skill : skillList) {
                if (skill instanceof NBTStorage) {
                    final NBTStorage storageSkill = (NBTStorage)skill;
                    final TagCompound s = storageSkill.save();
                    if (s == null) {
                        continue;
                    }
                    skillsNBT.getCompoundData().put(skill.getName(), s);
                }
            }
        }
        petNBT.getCompoundData().put("Skills", skillsNBT);
        return petNBT;
    }
    
    @Override
    public String toString() {
        return "MyPet{owner=" + this.getOwner().getName() + ", name=" + ChatColor.stripColor(this.petName) + ", exp=" + this.experience.getExp() + "/" + this.experience.getRequiredExp() + ", lv=" + this.experience.getLevel() + ", status=" + this.status.name() + ", skilltree=" + this.skilltree.getName() + ", worldgroup=" + this.worldGroup + "}";
    }
    
    public static float[] getEntitySize(final Class<? extends MyPetMinecraftEntity> entityMyPetClass) {
        final EntitySize es = entityMyPetClass.getAnnotation(EntitySize.class);
        if (es != null) {
            return new float[] { es.height(), es.width() };
        }
        return new float[] { 0.0f, 0.0f };
    }
    
    @Override
    public boolean setSkilltree(final Skilltree skilltree, final MyPetSelectSkilltreeEvent.Source source) {
        if (skilltree == null || this.skilltree == skilltree) {
            return false;
        }
        if (skilltree.getRequiredLevel() > 1 && this.getExperience().getLevel() < skilltree.getRequiredLevel()) {
            return false;
        }
        this.skilltree = skilltree;
        Bukkit.getServer().getPluginManager().callEvent((Event)new MyPetLevelEvent(this, this.experience.getLevel()));
        final MyPetSelectSkilltreeEvent selectEvent = new MyPetSelectSkilltreeEvent(this, skilltree, source);
        Bukkit.getServer().getPluginManager().callEvent((Event)selectEvent);
        return true;
    }
    
    @Override
    public boolean setSkilltree(final Skilltree skilltree) {
        if (skilltree == null || this.skilltree == skilltree) {
            return false;
        }
        if (skilltree.getRequiredLevel() > 1 && this.getExperience().getLevel() < skilltree.getRequiredLevel()) {
            return false;
        }
        this.skilltree = skilltree;
        Bukkit.getServer().getPluginManager().callEvent((Event)new MyPetLevelEvent(this, this.experience.getLevel()));
        return true;
    }
    
    public void trySelfFeeding() {
        if (!this.getSkills().has(BackpackImpl.class)) {
            return;
        }
        if (!Configuration.HungerSystem.FEED_FROM_INVENTORY) {
            return;
        }
        double foodSaturation = Configuration.HungerSystem.HUNGER_SYSTEM_SATURATION_PER_FEED;
        if (foodSaturation + this.saturation > 100.0) {
            return;
        }
        final Inventory bukkitInventory = this.getSkills().get(BackpackImpl.class).getInventory().getBukkitInventory();
        final List<ConfigItem> foodList = MyPetApi.getMyPetInfo().getFood(this.getPetType());
        for (final ConfigItem foodItem : foodList) {
            if (bukkitInventory.contains(foodItem.getItem().getType())) {
                final ItemStack item = bukkitInventory.getItem(bukkitInventory.first(foodItem.getItem().getType()));
                final MyPetFeedEvent feedEvent = new MyPetFeedEvent(this, item, foodSaturation, MyPetFeedEvent.Result.Self_Feed);
                Bukkit.getPluginManager().callEvent((Event)feedEvent);
                if (!feedEvent.isCancelled()) {
                    foodSaturation = feedEvent.getSaturation();
                    this.setSaturation(this.getSaturation() + foodSaturation);
                    item.setAmount(item.getAmount() - 1);
                }
            }
        }
    }
}
