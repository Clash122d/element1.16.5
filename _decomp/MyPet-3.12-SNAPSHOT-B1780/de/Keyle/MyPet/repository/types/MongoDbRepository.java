// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository.types;

import com.mongodb.BasicDBList;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.util.player.MyPetPlayerImpl;
import com.mongodb.client.FindIterable;
import java.util.Map;
import java.util.ArrayList;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import java.io.IOException;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import java.util.zip.ZipException;
import de.Keyle.MyPet.util.nbt.TagStream;
import org.bson.types.Binary;
import de.Keyle.MyPet.entity.InactiveMyPet;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPet;
import java.util.Date;
import de.Keyle.MyPet.api.MyPetVersion;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.util.List;
import com.google.common.collect.Lists;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.MongoClientOptions;
import com.mongodb.client.MongoCursor;
import de.Keyle.MyPet.MyPetApi;
import org.bson.conversions.Bson;
import com.mongodb.BasicDBObject;
import de.Keyle.MyPet.api.repository.RepositoryInitException;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import de.Keyle.MyPet.api.Configuration;
import com.mongodb.client.MongoDatabase;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.UUID;
import java.util.HashMap;
import com.mongodb.MongoClient;
import de.Keyle.MyPet.api.repository.Repository;

public class MongoDbRepository implements Repository
{
    private MongoClient mongo;
    private HashMap<UUID, StoredMyPet> petsToBeSaved;
    private HashMap<UUID, MyPetPlayer> playersToBeSaved;
    private MongoDatabase db;
    private int version;
    
    public MongoDbRepository() {
        this.petsToBeSaved = new HashMap<UUID, StoredMyPet>();
        this.playersToBeSaved = new HashMap<UUID, MyPetPlayer>();
        this.version = 4;
    }
    
    @Override
    public void disable() {
        this.saveData();
        if (this.mongo != null) {
            this.mongo.close();
        }
    }
    
    @Override
    public void save() {
        this.saveData();
    }
    
    @Override
    public void init() throws RepositoryInitException {
        this.connect();
        if (!this.collectionExists(Configuration.Repository.MongoDB.PREFIX + "info")) {
            this.initStructure();
        }
        else {
            final MongoCollection infoCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "info");
            final Document info = (Document)infoCollection.find().first();
            this.updateStructure(info.getInteger((Object)"version"));
        }
        this.updateInfo();
    }
    
    private void initStructure() {
        this.db.createCollection(Configuration.Repository.MongoDB.PREFIX + "info");
        this.db.createCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        this.db.createCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        final MongoCollection petCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        petCollection.createIndex((Bson)new BasicDBObject("uuid", (Object)1));
        petCollection.createIndex((Bson)new BasicDBObject("owner_uuid", (Object)1));
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        playerCollection.createIndex((Bson)new BasicDBObject("internal_uuid", (Object)1));
        playerCollection.createIndex((Bson)new BasicDBObject("offline_uuid", (Object)1));
        playerCollection.createIndex((Bson)new BasicDBObject("mojang_uuid", (Object)1));
        final Document info = new Document();
        this.updateInfoDocument(info);
        final MongoCollection infoCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "info");
        infoCollection.insertOne((Object)info);
    }
    
    private void updateStructure(final int oldVersion) {
        if (oldVersion < this.version) {
            MyPetApi.getLogger().info("Updating database from version " + oldVersion + " to version " + this.version + ".");
            switch (oldVersion) {
                case 1: {
                    this.updateToV2();
                }
                case 2: {
                    this.updateToV3();
                }
                case 3: {
                    this.updateToV4();
                    break;
                }
            }
        }
    }
    
    private void updateToV2() {
        final MongoCollection petCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        petCollection.createIndex((Bson)new BasicDBObject("uuid", (Object)1));
        petCollection.createIndex((Bson)new BasicDBObject("owner_uuid", (Object)1));
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        playerCollection.createIndex((Bson)new BasicDBObject("internal_uuid", (Object)1));
        playerCollection.createIndex((Bson)new BasicDBObject("offline_uuid", (Object)1));
        playerCollection.createIndex((Bson)new BasicDBObject("mojang_uuid", (Object)1));
    }
    
    private void updateToV3() {
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        playerCollection.dropIndex((Bson)new BasicDBObject("offline_uuid", (Object)1));
        playerCollection.createIndex((Bson)new BasicDBObject("name", (Object)1));
    }
    
    private void updateToV4() {
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        final Document filter = new Document();
        final Document data = new Document("$set", (Object)new Document("last_update", (Object)System.currentTimeMillis()));
        playerCollection.updateMany((Bson)filter, (Bson)data);
    }
    
    public boolean collectionExists(final String collectionName) {
        for (final String name : this.db.listCollectionNames()) {
            if (name.equalsIgnoreCase(collectionName)) {
                return true;
            }
        }
        return false;
    }
    
    private void connect() throws RepositoryInitException {
        try {
            final MongoClientOptions.Builder o = MongoClientOptions.builder().connectTimeout(3000);
            if (Configuration.Repository.MongoDB.USER.equals("")) {
                this.mongo = new MongoClient(new ServerAddress(Configuration.Repository.MongoDB.HOST, Configuration.Repository.MongoDB.PORT), o.build());
            }
            else {
                final MongoCredential credentials = MongoCredential.createCredential(Configuration.Repository.MongoDB.USER, Configuration.Repository.MongoDB.DATABASE, Configuration.Repository.MongoDB.PASSWORD.toCharArray());
                this.mongo = new MongoClient(new ServerAddress(Configuration.Repository.MongoDB.HOST, Configuration.Repository.MongoDB.PORT), (List)Lists.newArrayList((Object[])new MongoCredential[] { credentials }), o.build());
            }
            this.mongo.getAddress();
            this.db = this.mongo.getDatabase(Configuration.Repository.MongoDB.DATABASE);
        }
        catch (final Exception e) {
            throw new RepositoryInitException(e);
        }
    }
    
    @Override
    public void cleanup(final long timestamp, final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                final long result = petCollection.deleteMany((Bson)new Document("last_used", (Object)new Document("$lt", (Object)timestamp))).getDeletedCount();
                if (callback != null) {
                    callback.runTask((int)result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public void countMyPets(final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                if (callback != null) {
                    final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                    final long result = petCollection.count();
                    callback.runTask((int)result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public void countMyPets(final MyPetType type, final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                if (callback != null) {
                    final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                    final long result = petCollection.count((Bson)new Document("type", (Object)type.name()));
                    callback.runTask((int)result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public void saveData() {
        this.updateInfo();
        this.savePets();
        this.savePlayers();
    }
    
    private void updateInfo() {
        final MongoCollection infoCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "info");
        final Document info = (Document)infoCollection.find().first();
        this.updateInfoDocument(info);
        this.updateInfoDocument(info);
        infoCollection.replaceOne((Bson)new Document("_id", (Object)info.getObjectId((Object)"_id")), (Object)info);
    }
    
    private void updateInfoDocument(final Document info) {
        info.append("version", (Object)this.version);
        info.append("mypet_version", (Object)MyPetVersion.getVersion());
        info.append("mypet_build", (Object)MyPetVersion.getBuild());
        info.append("last_update", (Object)new Date());
    }
    
    private void savePets() {
        for (final StoredMyPet storedMyPet : MyPetApi.getMyPetManager().getAllActiveMyPets()) {
            this.savePet(storedMyPet);
        }
        for (final StoredMyPet myPet : this.petsToBeSaved.values()) {
            this.savePet(myPet);
        }
    }
    
    private void savePlayers() {
        for (final MyPetPlayer player : MyPetApi.getPlayerManager().getMyPetPlayers()) {
            this.updatePlayer(player);
        }
        for (final MyPetPlayer player2 : this.playersToBeSaved.values()) {
            this.updatePlayer(player2);
        }
    }
    
    private StoredMyPet documentToMyPet(final MyPetPlayer owner, final Document document) {
        try {
            final InactiveMyPet pet = new InactiveMyPet(owner);
            pet.setUUID(UUID.fromString(document.getString((Object)"uuid")));
            pet.setWorldGroup(document.getString((Object)"world_group"));
            pet.setExp(document.getDouble((Object)"exp"));
            pet.setHealth(document.getDouble((Object)"health"));
            pet.setRespawnTime(document.getInteger((Object)"respawn_time"));
            pet.setPetName(document.getString((Object)"name"));
            pet.setPetType(MyPetType.valueOf(document.getString((Object)"type")));
            pet.setLastUsed(document.getLong((Object)"last_used"));
            pet.setSaturation(((Number)document.get((Object)"hunger")).doubleValue());
            pet.wantsToRespawn = document.getBoolean((Object)"wants_to_spawn");
            final String skillTreeName = document.getString((Object)"skilltree");
            if (skillTreeName != null) {
                final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skillTreeName);
                if (skilltree != null) {
                    pet.setSkilltree(skilltree);
                }
            }
            try {
                pet.setSkills(TagStream.readTag(((Binary)document.get((Object)"skills")).getData(), true));
            }
            catch (final ZipException exception) {
                MyPetApi.getMyPetLogger().warning("Pet skills of player \"" + pet.getOwner().getName() + "\" (" + pet.getPetName() + ") could not be loaded!");
            }
            try {
                pet.setInfo(TagStream.readTag(((Binary)document.get((Object)"info")).getData(), true));
            }
            catch (final ZipException exception) {
                MyPetApi.getMyPetLogger().warning("Pet info of player \"" + pet.getOwner().getName() + "\" (" + pet.getPetName() + ") could not be loaded!");
            }
            final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
            for (final RepositoryMyPetConverterService converter : converters) {
                converter.convert(pet);
            }
            return pet;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<StoredMyPet> getAllMyPets() {
        final List<MyPetPlayer> playerList = this.getAllMyPetPlayers();
        final Map<UUID, MyPetPlayer> owners = new HashMap<UUID, MyPetPlayer>();
        for (final MyPetPlayer player : playerList) {
            owners.put(player.getInternalUUID(), player);
        }
        final MongoCollection petCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        final List<StoredMyPet> myPetList = new ArrayList<StoredMyPet>();
        petCollection.find().forEach(document -> {
            final UUID ownerUUID = UUID.fromString(document.getString((Object)"owner_uuid"));
            if (owners.containsKey(ownerUUID)) {
                final StoredMyPet storedMyPet = this.documentToMyPet(owners.get(ownerUUID), document);
                if (storedMyPet != null) {
                    myPetList.add(storedMyPet);
                }
            }
        });
        return myPetList;
    }
    
    @Override
    public void hasMyPets(final MyPetPlayer myPetPlayer, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                    final long result = petCollection.count((Bson)new Document("owner_uuid", (Object)myPetPlayer.getInternalUUID().toString()));
                    callback.runTask(result > 0L);
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPets(final MyPetPlayer owner, final RepositoryCallback<List<StoredMyPet>> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    final List<StoredMyPet> pets = new ArrayList<StoredMyPet>();
                    final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                    final FindIterable petDocuments = petCollection.find((Bson)new Document("owner_uuid", (Object)owner.getInternalUUID().toString()));
                    petDocuments.forEach(document -> {
                        final StoredMyPet storedMyPet = MongoDbRepository.this.documentToMyPet(owner, document);
                        if (storedMyPet != null) {
                            pets.add(storedMyPet);
                        }
                    });
                    callback.runTask(pets);
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPet(final UUID uuid, final RepositoryCallback<StoredMyPet> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    if (MongoDbRepository.this.petsToBeSaved.containsKey(uuid)) {
                        return;
                    }
                    final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                    final Document petDocument = (Document)petCollection.find((Bson)new Document("uuid", (Object)uuid.toString())).first();
                    if (petDocument != null) {
                        final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(UUID.fromString(petDocument.getString((Object)"owner_uuid")));
                        final StoredMyPet pet = MongoDbRepository.this.documentToMyPet(owner, petDocument);
                        if (pet != null) {
                            callback.runTask(pet);
                        }
                    }
                    this.cancel();
                }
            }.runTaskTimerAsynchronously((Plugin)MyPetApi.getPlugin(), 0L, 5L);
        }
    }
    
    @Override
    public void removeMyPet(final UUID uuid, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                final MongoCollection petCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
                final boolean result = petCollection.deleteOne((Bson)new Document("uuid", (Object)uuid.toString())).getDeletedCount() > 0L;
                if (callback != null) {
                    callback.runTask(result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public void removeMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        this.removeMyPet(storedMyPet.getUUID(), callback);
    }
    
    @Override
    public void addMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                MongoDbRepository.this.addMyPet(storedMyPet);
                if (callback != null) {
                    callback.runTask(true);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public void addMyPet(final StoredMyPet storedMyPet) {
        final MongoCollection petCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        final Document petDocument = new Document();
        petDocument.append("uuid", (Object)storedMyPet.getUUID().toString());
        petDocument.append("owner_uuid", (Object)storedMyPet.getOwner().getInternalUUID().toString());
        petDocument.append("exp", (Object)storedMyPet.getExp());
        petDocument.append("health", (Object)storedMyPet.getHealth());
        petDocument.append("respawn_time", (Object)storedMyPet.getRespawnTime());
        petDocument.append("name", (Object)storedMyPet.getPetName());
        petDocument.append("type", (Object)storedMyPet.getPetType().name());
        petDocument.append("last_used", (Object)storedMyPet.getLastUsed());
        petDocument.append("hunger", (Object)storedMyPet.getSaturation());
        petDocument.append("world_group", (Object)storedMyPet.getWorldGroup());
        petDocument.append("wants_to_spawn", (Object)storedMyPet.wantsToRespawn());
        petDocument.append("skilltree", (Object)((storedMyPet.getSkilltree() != null) ? storedMyPet.getSkilltree().getName() : null));
        try {
            petDocument.append("skills", (Object)TagStream.writeTag(storedMyPet.getSkillInfo(), true));
            petDocument.append("info", (Object)TagStream.writeTag(storedMyPet.getInfo(), true));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        petCollection.insertOne((Object)petDocument);
    }
    
    @Override
    public void updateMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        this.petsToBeSaved.put(storedMyPet.getUUID(), storedMyPet);
        new BukkitRunnable() {
            public void run() {
                final boolean result = MongoDbRepository.this.savePet(storedMyPet);
                if (result) {
                    MongoDbRepository.this.petsToBeSaved.remove(storedMyPet.getUUID());
                }
                if (callback != null) {
                    callback.runTask(result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public boolean savePet(final StoredMyPet storedMyPet) {
        final MongoCollection petCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "pets");
        final Document filter = new Document("uuid", (Object)storedMyPet.getUUID().toString());
        final Document petDocument = (Document)petCollection.find((Bson)filter).first();
        if (petDocument == null) {
            return false;
        }
        petDocument.append("uuid", (Object)storedMyPet.getUUID().toString());
        petDocument.append("owner_uuid", (Object)storedMyPet.getOwner().getInternalUUID().toString());
        petDocument.append("exp", (Object)storedMyPet.getExp());
        petDocument.append("health", (Object)storedMyPet.getHealth());
        petDocument.append("respawn_time", (Object)storedMyPet.getRespawnTime());
        petDocument.append("name", (Object)storedMyPet.getPetName());
        petDocument.append("type", (Object)storedMyPet.getPetType().name());
        petDocument.append("last_used", (Object)storedMyPet.getLastUsed());
        petDocument.append("hunger", (Object)storedMyPet.getSaturation());
        petDocument.append("world_group", (Object)storedMyPet.getWorldGroup());
        petDocument.append("wants_to_spawn", (Object)storedMyPet.wantsToRespawn());
        petDocument.append("skilltree", (Object)((storedMyPet.getSkilltree() != null) ? storedMyPet.getSkilltree().getName() : null));
        try {
            petDocument.append("skills", (Object)TagStream.writeTag(storedMyPet.getSkillInfo(), true));
            petDocument.append("info", (Object)TagStream.writeTag(storedMyPet.getInfo(), true));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        petCollection.replaceOne((Bson)filter, (Object)petDocument);
        return true;
    }
    
    private MyPetPlayer documentToPlayer(Document document) {
        try {
            final UUID internalUUID = UUID.fromString(document.getString((Object)"internal_uuid"));
            final String playerName = document.getString((Object)"name");
            final UUID mojangUUID = (document.get((Object)"mojang_uuid") != null) ? UUID.fromString("" + document.get((Object)"mojang_uuid")) : null;
            MyPetPlayerImpl petPlayer;
            if (mojangUUID != null) {
                petPlayer = new MyPetPlayerImpl(internalUUID, mojangUUID);
                petPlayer.setLastKnownName(playerName);
            }
            else {
                if (playerName == null) {
                    MyPetApi.getLogger().warning("Player with no UUID or name found!");
                    return null;
                }
                petPlayer = new MyPetPlayerImpl(internalUUID, playerName);
            }
            try {
                petPlayer.setExtendedInfo(TagStream.readTag(((Binary)document.get((Object)"extended_info")).getData(), true));
            }
            catch (final ZipException exception) {
                MyPetApi.getMyPetLogger().warning("Extended info of player \"" + playerName + "\" (" + mojangUUID + ") could not be loaded!");
            }
            final Document jsonObject = (Document)document.get((Object)"multi_world");
            for (final Object o : jsonObject.keySet()) {
                final String petUUID = jsonObject.get((Object)o.toString()).toString();
                petPlayer.setMyPetForWorldGroup(o.toString(), UUID.fromString(petUUID));
            }
            if (document.containsKey((Object)"settings")) {
                document = (Document)document.get((Object)"settings");
            }
            petPlayer.setAutoRespawnEnabled(document.getBoolean((Object)"auto_respawn"));
            petPlayer.setAutoRespawnMin(document.getInteger((Object)"auto_respawn_min"));
            petPlayer.setCaptureHelperActive(document.getBoolean((Object)"capture_mode"));
            petPlayer.setHealthBarActive(document.getBoolean((Object)"health_bar"));
            petPlayer.setPetLivingSoundVolume(document.getDouble((Object)"pet_idle_volume").floatValue());
            return petPlayer;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<MyPetPlayer> getAllMyPetPlayers() {
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        final List<MyPetPlayer> playerList = new ArrayList<MyPetPlayer>();
        playerCollection.find().forEach(document -> {
            final MyPetPlayer player = this.documentToPlayer(document);
            if (player != null) {
                playerList.add(player);
            }
        });
        return playerList;
    }
    
    @Override
    public void isMyPetPlayer(final Player player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    final BasicDBList or = new BasicDBList();
                    or.add((Object)new BasicDBObject("mojang_uuid", (Object)player.getUniqueId().toString()));
                    or.add((Object)new BasicDBObject("name", (Object)player.getName()));
                    final MongoCollection playerCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
                    final long result = playerCollection.count((Bson)new BasicDBObject("$or", (Object)or));
                    callback.runTask(result > 0L);
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPetPlayer(final UUID uuid, final RepositoryCallback<MyPetPlayer> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    final MongoCollection playerCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
                    final Document playerDocument = (Document)playerCollection.find((Bson)new Document("internal_uuid", (Object)uuid.toString())).first();
                    if (playerDocument != null) {
                        final MyPetPlayer player = MongoDbRepository.this.documentToPlayer(playerDocument);
                        if (player != null) {
                            callback.runTask(player);
                        }
                    }
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPetPlayer(final Player player, final RepositoryCallback<MyPetPlayer> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    final BasicDBList or = new BasicDBList();
                    or.add((Object)new BasicDBObject("mojang_uuid", (Object)player.getUniqueId().toString()));
                    or.add((Object)new BasicDBObject("name", (Object)player.getName()));
                    final MongoCollection playerCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
                    final Document playerDocument = (Document)playerCollection.find((Bson)new BasicDBObject("$or", (Object)or)).first();
                    if (playerDocument != null) {
                        final MyPetPlayer player = MongoDbRepository.this.documentToPlayer(playerDocument);
                        if (player != null) {
                            callback.runTask(player);
                        }
                    }
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void updateMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        this.playersToBeSaved.put(player.getPlayerUUID(), player);
        new BukkitRunnable() {
            public void run() {
                final boolean result = MongoDbRepository.this.updatePlayer(player);
                if (result) {
                    MongoDbRepository.this.playersToBeSaved.remove(player);
                }
                if (callback != null) {
                    callback.runTask((Plugin)MyPetApi.getPlugin(), result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public boolean updatePlayer(final MyPetPlayer player) {
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        final Document filter = new Document("internal_uuid", (Object)player.getInternalUUID().toString());
        final Document playerDocument = (Document)playerCollection.find((Bson)filter).first();
        if (playerDocument != null) {
            this.setPlayerData(player, playerDocument);
            return playerCollection.replaceOne((Bson)filter, (Object)playerDocument).getModifiedCount() > 0L;
        }
        return false;
    }
    
    private void setPlayerData(final MyPetPlayer player, final Document playerDocument) {
        playerDocument.append("internal_uuid", (Object)player.getInternalUUID().toString());
        playerDocument.append("mojang_uuid", (Object)((player.getMojangUUID() != null) ? player.getMojangUUID().toString() : null));
        playerDocument.append("name", (Object)player.getName());
        playerDocument.append("last_update", (Object)System.currentTimeMillis());
        final Document settingsDocument = new Document();
        settingsDocument.append("auto_respawn", (Object)player.hasAutoRespawnEnabled());
        settingsDocument.append("auto_respawn_min", (Object)player.getAutoRespawnMin());
        settingsDocument.append("capture_mode", (Object)player.isCaptureHelperActive());
        settingsDocument.append("health_bar", (Object)player.isHealthBarActive());
        settingsDocument.append("pet_idle_volume", (Object)player.getPetLivingSoundVolume());
        playerDocument.append("settings", (Object)settingsDocument);
        try {
            playerDocument.append("extended_info", (Object)TagStream.writeTag(player.getExtendedInfo(), true));
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        final Document multiWorldDocument = new Document();
        for (final String worldGroupName : player.getMyPetsForWorldGroups().keySet()) {
            multiWorldDocument.append(worldGroupName, (Object)((UUID)player.getMyPetsForWorldGroups().get((Object)worldGroupName)).toString());
        }
        playerDocument.append("multi_world", (Object)multiWorldDocument);
    }
    
    @Override
    public void addMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                MongoDbRepository.this.addMyPetPlayer(player);
                if (callback != null) {
                    callback.runTask((Plugin)MyPetApi.getPlugin(), true);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public boolean addMyPetPlayer(final MyPetPlayer player) {
        final Document playerDocument = new Document();
        this.setPlayerData(player, playerDocument);
        final MongoCollection playerCollection = this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
        playerCollection.insertOne((Object)playerDocument);
        return true;
    }
    
    @Override
    public void removeMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                final MongoCollection playerCollection = MongoDbRepository.this.db.getCollection(Configuration.Repository.MongoDB.PREFIX + "players");
                final boolean result = playerCollection.deleteOne((Bson)new Document("internal_uuid", (Object)player.getInternalUUID().toString())).getDeletedCount() > 0L;
                if (callback != null) {
                    callback.runTask(result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
}
