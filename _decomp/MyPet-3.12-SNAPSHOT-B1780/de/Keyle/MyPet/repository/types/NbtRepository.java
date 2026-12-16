// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository.types;

import de.Keyle.MyPet.util.player.MyPetPlayerImpl;
import de.Keyle.MyPet.api.Util;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import de.Keyle.MyPet.entity.InactiveMyPet;
import java.util.ArrayList;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.List;
import java.util.Iterator;
import de.Keyle.MyPet.util.nbt.TagString;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.util.nbt.TagList;
import de.Keyle.MyPet.api.util.configuration.ConfigurationNBT;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import com.google.common.collect.HashMultimap;
import java.util.HashMap;
import com.google.common.collect.Multimap;
import de.Keyle.MyPet.util.nbt.TagCompound;
import java.util.UUID;
import java.util.Map;
import de.Keyle.MyPet.api.repository.Repository;

public class NbtRepository implements Repository
{
    protected Map<UUID, TagCompound> petTags;
    protected Map<UUID, TagCompound> playerTags;
    protected Multimap<UUID, UUID> petPlayerMultiMap;
    
    public NbtRepository() {
        this.petTags = new HashMap<UUID, TagCompound>();
        this.playerTags = new HashMap<UUID, TagCompound>();
        this.petPlayerMultiMap = (Multimap<UUID, UUID>)HashMultimap.create();
    }
    
    @Override
    public void disable() {
        this.petTags.clear();
        this.playerTags.clear();
        this.petPlayerMultiMap.clear();
    }
    
    @Override
    public void save() {
    }
    
    @Override
    public void cleanup(final long timestamp, final RepositoryCallback<Integer> callback) {
    }
    
    @Override
    public void init() {
        final File NBTPetFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "My.Pets");
        this.loadData(NBTPetFile);
    }
    
    private void loadData(final File f) {
        final ConfigurationNBT nbtConfiguration = new ConfigurationNBT(f);
        if (!nbtConfiguration.load()) {
            return;
        }
        if (nbtConfiguration.getNBTCompound().containsKeyAs("Players", TagList.class)) {
            final int playerCount = this.loadPlayers(nbtConfiguration.getNBTCompound().getAs("Players", TagList.class));
            MyPetApi.getLogger().info("[NBT] " + ChatColor.YELLOW + playerCount + ChatColor.RESET + " PetPlayer(s) loaded");
        }
        final int petCount = this.loadPets(nbtConfiguration.getNBTCompound().getAs("Pets", TagList.class));
        MyPetApi.getLogger().info("[NBT] " + ChatColor.YELLOW + petCount + ChatColor.RESET + " pet(s) loaded");
    }
    
    @Override
    public void countMyPets(final RepositoryCallback<Integer> callback) {
        callback.run(this.petTags.size());
    }
    
    @Override
    public void countMyPets(final MyPetType type, final RepositoryCallback<Integer> callback) {
        int counter = 0;
        for (final TagCompound petTag : this.petTags.values()) {
            if (petTag.getAs("Type", TagString.class).equals(type.name())) {
                ++counter;
            }
        }
        callback.run(counter);
    }
    
    @Override
    public List<StoredMyPet> getAllMyPets() {
        final List<MyPetPlayer> playerList = this.getAllMyPetPlayers();
        final Map<UUID, MyPetPlayer> owners = new HashMap<UUID, MyPetPlayer>();
        for (final MyPetPlayer player : playerList) {
            owners.put(player.getInternalUUID(), player);
        }
        final List<StoredMyPet> pets = new ArrayList<StoredMyPet>();
        for (final UUID petUUID : this.petTags.keySet()) {
            final TagCompound petTag = this.petTags.get(petUUID);
            if (petTag.containsKeyAs("Internal-Owner-UUID", TagString.class)) {
                final UUID ownerUUID = UUID.fromString(petTag.getAs("Internal-Owner-UUID", TagString.class).getStringData());
                if (!owners.containsKey(ownerUUID)) {
                    continue;
                }
                final InactiveMyPet myPet = new InactiveMyPet(owners.get(ownerUUID));
                myPet.load(petTag);
                pets.add(myPet);
            }
        }
        return pets;
    }
    
    @Override
    public void hasMyPets(final MyPetPlayer myPetPlayer, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(this.hasMyPets(myPetPlayer));
        }
    }
    
    public boolean hasMyPets(final MyPetPlayer myPetPlayer) {
        return this.hasMyPets(myPetPlayer.getInternalUUID());
    }
    
    public boolean hasMyPets(final UUID playerUUID) {
        return this.petPlayerMultiMap.containsKey((Object)playerUUID) && this.petPlayerMultiMap.get((Object)playerUUID).size() > 0;
    }
    
    @Override
    public void getMyPets(final MyPetPlayer owner, final RepositoryCallback<List<StoredMyPet>> callback) {
        if (callback != null) {
            final List<StoredMyPet> petList = new ArrayList<StoredMyPet>();
            for (final UUID petUUID : this.petPlayerMultiMap.get((Object)owner.getInternalUUID())) {
                if (this.petTags.containsKey(petUUID)) {
                    final InactiveMyPet myPet = new InactiveMyPet(owner);
                    myPet.load(this.petTags.get(petUUID));
                    final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
                    for (final RepositoryMyPetConverterService converter : converters) {
                        converter.convert(myPet);
                    }
                    petList.add(myPet);
                }
            }
            callback.run(petList);
        }
    }
    
    @Override
    public void getMyPet(final UUID uuid, final RepositoryCallback<StoredMyPet> callback) {
        if (callback != null && this.petTags.containsKey(uuid)) {
            final TagCompound petTag = this.petTags.get(uuid);
            if (!petTag.containsKeyAs("Internal-Owner-UUID", TagString.class)) {
                return;
            }
            final UUID ownerUUID = UUID.fromString(petTag.getAs("Internal-Owner-UUID", TagString.class).getStringData());
            if (!this.playerTags.containsKey(ownerUUID)) {
                return;
            }
            final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(ownerUUID);
            if (owner != null) {
                final InactiveMyPet myPet = new InactiveMyPet(owner);
                myPet.load(petTag);
                final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
                for (final RepositoryMyPetConverterService converter : converters) {
                    converter.convert(myPet);
                }
                callback.run(myPet);
            }
        }
    }
    
    @Override
    public void removeMyPet(final UUID uuid, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    @Override
    public void removeMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        this.removeMyPet(storedMyPet.getUUID(), callback);
    }
    
    @Override
    public void addMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    @Override
    public void updateMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    @Override
    public boolean savePet(final StoredMyPet storedMyPet) {
        return false;
    }
    
    private int loadPets(final TagList petList) {
        int petCount = 0;
        boolean oldPets = false;
        for (int i = 0; i < petList.getReadOnlyList().size(); ++i) {
            final TagCompound petTag = petList.getTagAs(i, (Class<? extends TagCompound>)TagCompound.class);
            if (petTag.containsKeyAs("Internal-Owner-UUID", TagString.class)) {
                final UUID ownerUUID = UUID.fromString(petTag.getAs("Internal-Owner-UUID", TagString.class).getStringData());
                if (!this.playerTags.containsKey(ownerUUID)) {
                    MyPetApi.getLogger().warning("Owner for a pet (" + petTag.getAs("Name", TagString.class) + " not found, pet loading skipped.");
                }
                else {
                    final UUID petUUID = this.getPetUUID(petTag);
                    this.petTags.put(petUUID, petTag);
                    this.petPlayerMultiMap.put((Object)ownerUUID, (Object)petUUID);
                    ++petCount;
                }
            }
            else {
                oldPets = true;
            }
        }
        if (oldPets) {
            MyPetApi.getLogger().warning("Old MyPets can not be loaded! Please use a previous version to upgrade first.");
        }
        return petCount;
    }
    
    public UUID getPetUUID(final TagCompound petTag) {
        return UUID.fromString(petTag.getAs("UUID", TagString.class).getStringData());
    }
    
    @Override
    public List<MyPetPlayer> getAllMyPetPlayers() {
        final List<MyPetPlayer> playerList = new ArrayList<MyPetPlayer>();
        for (final TagCompound playerTag : this.playerTags.values()) {
            final MyPetPlayer player = createMyPetPlayer(playerTag);
            if (player != null) {
                playerList.add(player);
            }
        }
        return playerList;
    }
    
    @Override
    public void isMyPetPlayer(final Player player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            for (final TagCompound playerTag : this.playerTags.values()) {
                if (playerTag.containsKeyAs("UUID", TagCompound.class)) {
                    final TagCompound uuidTag = playerTag.getAs("UUID", TagCompound.class);
                    if (uuidTag.getCompoundData().containsKey("Mojang-UUID") && UUID.fromString(uuidTag.getAs("Mojang-UUID", TagString.class).getStringData()).equals(player.getUniqueId())) {
                        callback.run(true);
                        return;
                    }
                    if (uuidTag.getCompoundData().containsKey("Name") && Util.getOfflinePlayerUUID(uuidTag.getAs("Name", TagString.class).getStringData()).equals(player.getUniqueId())) {
                        callback.run(true);
                        return;
                    }
                    if (playerTag.getCompoundData().containsKey("Name") && Util.getOfflinePlayerUUID(playerTag.getAs("Name", TagString.class).getStringData()).equals(player.getUniqueId())) {
                        callback.run(true);
                        return;
                    }
                    continue;
                }
            }
            callback.run(false);
        }
    }
    
    @Override
    public void getMyPetPlayer(final UUID uuid, final RepositoryCallback<MyPetPlayer> callback) {
        if (this.playerTags.containsKey(uuid) && callback != null) {
            final MyPetPlayer myPetPlayer = createMyPetPlayer(this.playerTags.get(uuid));
            callback.run(myPetPlayer);
        }
    }
    
    @Override
    public void getMyPetPlayer(final Player player, final RepositoryCallback<MyPetPlayer> callback) {
        if (callback != null) {
            for (final TagCompound playerTag : this.playerTags.values()) {
                if (playerTag.containsKeyAs("UUID", TagCompound.class)) {
                    final TagCompound uuidTag = playerTag.getAs("UUID", TagCompound.class);
                    if (uuidTag.getCompoundData().containsKey("Mojang-UUID") && UUID.fromString(uuidTag.getAs("Mojang-UUID", TagString.class).getStringData()).equals(player.getUniqueId())) {
                        final MyPetPlayer myPetPlayer = createMyPetPlayer(playerTag);
                        callback.run(myPetPlayer);
                        return;
                    }
                    if (uuidTag.getCompoundData().containsKey("Name") && uuidTag.getAs("Name", TagString.class).getStringData().equals(player.getName())) {
                        final MyPetPlayer myPetPlayer = createMyPetPlayer(playerTag);
                        callback.run(myPetPlayer);
                        return;
                    }
                    if (playerTag.getCompoundData().containsKey("Name") && playerTag.getAs("Name", TagString.class).getStringData().equals(player.getName())) {
                        final MyPetPlayer myPetPlayer = createMyPetPlayer(playerTag);
                        callback.run(myPetPlayer);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @Override
    public void updateMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    @Override
    public void addMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    @Override
    public void removeMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            callback.run(false);
        }
    }
    
    private int loadPlayers(final TagList playerList) {
        int playerCount = 0;
        for (int i = 0; i < playerList.getReadOnlyList().size(); ++i) {
            final TagCompound playerTag = playerList.getTagAs(i, (Class<? extends TagCompound>)TagCompound.class);
            final UUID internalUUID = this.getInternalUUID(playerTag);
            if (internalUUID != null) {
                this.playerTags.put(internalUUID, playerTag);
                ++playerCount;
            }
        }
        return playerCount;
    }
    
    private UUID getInternalUUID(final TagCompound playerTag) {
        if (playerTag.containsKeyAs("UUID", TagCompound.class)) {
            final TagCompound uuidTag = playerTag.getAs("UUID", TagCompound.class);
            if (uuidTag.getCompoundData().containsKey("Internal-UUID")) {
                return UUID.fromString(uuidTag.getAs("Internal-UUID", TagString.class).getStringData());
            }
        }
        return null;
    }
    
    public static MyPetPlayer createMyPetPlayer(final TagCompound playerTag) {
        MyPetPlayerImpl petPlayer = null;
        UUID mojangUUID = null;
        UUID internalUUID = null;
        String playerName = null;
        if (playerTag.containsKeyAs("UUID", TagCompound.class)) {
            final TagCompound uuidTag = playerTag.getAs("UUID", TagCompound.class);
            if (uuidTag.getCompoundData().containsKey("Internal-UUID")) {
                internalUUID = UUID.fromString(uuidTag.getAs("Internal-UUID", TagString.class).getStringData());
            }
            if (uuidTag.getCompoundData().containsKey("Mojang-UUID")) {
                mojangUUID = UUID.fromString(uuidTag.getAs("Mojang-UUID", TagString.class).getStringData());
            }
            if (uuidTag.containsKeyAs("Name", TagString.class)) {
                playerName = uuidTag.getAs("Name", TagString.class).getStringData();
            }
        }
        if (playerTag.containsKeyAs("Name", TagString.class)) {
            playerName = playerTag.getAs("Name", TagString.class).getStringData();
        }
        if (internalUUID == null) {
            return null;
        }
        if (mojangUUID != null) {
            petPlayer = new MyPetPlayerImpl(internalUUID, mojangUUID);
            petPlayer.setLastKnownName(playerName);
        }
        else if (playerName != null) {
            petPlayer = new MyPetPlayerImpl(internalUUID, playerName);
            petPlayer.setLastKnownName(playerName);
        }
        if (petPlayer != null) {
            petPlayer.load(playerTag);
        }
        return petPlayer;
    }
}
