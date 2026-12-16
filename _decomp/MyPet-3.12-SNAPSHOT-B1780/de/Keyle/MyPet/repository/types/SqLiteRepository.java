// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.repository.types;

import java.util.HashSet;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.util.gson.JsonParseException;
import de.Keyle.MyPet.util.player.MyPetPlayerImpl;
import java.util.Map;
import de.Keyle.MyPet.api.skill.skilltree.Skilltree;
import de.Keyle.MyPet.api.util.service.types.RepositoryMyPetConverterService;
import de.Keyle.MyPet.entity.InactiveMyPet;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonObject;
import java.io.IOException;
import de.Keyle.MyPet.util.nbt.TagStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import de.Keyle.MyPet.api.entity.MyPet;
import de.Keyle.MyPet.api.entity.MyPetType;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import de.Keyle.MyPet.api.repository.RepositoryCallback;
import java.sql.Statement;
import de.Keyle.MyPet.api.MyPetVersion;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import de.Keyle.MyPet.api.repository.RepositoryInitException;
import java.sql.DriverManager;
import java.io.File;
import de.Keyle.MyPet.MyPetApi;
import java.sql.SQLException;
import java.sql.Connection;
import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.entity.StoredMyPet;
import java.util.UUID;
import java.util.HashMap;
import de.Keyle.MyPet.util.gson.Gson;
import de.Keyle.MyPet.api.repository.Repository;

public class SqLiteRepository implements Repository
{
    protected Gson gson;
    private HashMap<UUID, StoredMyPet> petsToBeSaved;
    private HashMap<UUID, MyPetPlayer> playersToBeSaved;
    private Connection connection;
    private int version;
    
    public SqLiteRepository() {
        this.gson = new Gson();
        this.petsToBeSaved = new HashMap<UUID, StoredMyPet>();
        this.playersToBeSaved = new HashMap<UUID, MyPetPlayer>();
        this.version = 1;
    }
    
    @Override
    public void disable() {
        this.saveData();
        try {
            this.connection.close();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void save() {
        this.saveData();
    }
    
    @Override
    public void init() throws RepositoryInitException {
        try {
            final File dbFile = new File(MyPetApi.getPlugin().getDataFolder().getPath() + File.separator + "pets.db");
            Class.forName("org.sqlite.JDBC");
            this.connection = DriverManager.getConnection("jdbc:sqlite:" + dbFile.getAbsolutePath());
            PreparedStatement statement = this.connection.prepareStatement("SELECT name FROM sqlite_master WHERE type='table' AND name='info';");
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                resultSet.close();
                statement = this.connection.prepareStatement("SELECT * FROM info;");
                resultSet = statement.executeQuery();
                this.updateStructure(resultSet);
                this.updateInfo();
            }
            else {
                this.initStructure();
            }
            resultSet.close();
        }
        catch (final Exception e) {
            e.printStackTrace();
            throw new RepositoryInitException(e);
        }
    }
    
    private void updateStructure(final ResultSet resultSet) {
        try {
            final int oldVersion = resultSet.getInt("version");
            if (oldVersion < this.version) {
                MyPetApi.getLogger().info("[SQLite] Updating database from v" + oldVersion + " to v" + this.version + ".");
                switch (oldVersion) {
                }
            }
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void initStructure() {
        try {
            final Statement create = this.connection.createStatement();
            create.executeUpdate("CREATE TABLE pets (uuid VARCHAR(36) NOT NULL PRIMARY KEY, owner_uuid VARCHAR(36) NOT NULL , exp DOUBLE, health DOUBLE, respawn_time INTEGER, name VARCHAR(1024), type VARCHAR(20), last_used BIGINT, hunger INTEGER, world_group VARCHAR(255), wants_to_spawn BOOLEAN, skilltree VARCHAR(255), skills BLOB, info BLOB, last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            this.createTimestampTrigger("pets", "last_update", "uuid");
            create.executeUpdate("CREATE TABLE players (internal_uuid VARCHAR(36) NOT NULL PRIMARY KEY, mojang_uuid VARCHAR(36) UNIQUE, name VARCHAR(16) UNIQUE, auto_respawn BOOLEAN, auto_respawn_min INTEGER , capture_mode BOOLEAN, health_bar INTEGER, pet_idle_volume FLOAT, extended_info BLOB, multi_world VARCHAR(2000), last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            this.createTimestampTrigger("players", "last_update", "internal_uuid");
            create.executeUpdate("CREATE TABLE info (version INTEGER UNIQUE, mypet_version VARCHAR(20), mypet_build VARCHAR(20), last_update TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            this.createTimestampTrigger("info", "last_update", "version");
            final PreparedStatement insert = this.connection.prepareStatement("INSERT INTO info (version, mypet_version, mypet_build) VALUES (?,?,?);");
            insert.setInt(1, this.version);
            insert.setString(2, MyPetVersion.getVersion());
            insert.setString(3, MyPetVersion.getBuild());
            insert.executeUpdate();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void createTimestampTrigger(final String table, final String column, final String id) {
        try {
            final Statement create = this.connection.createStatement();
            create.execute("CREATE TRIGGER [update_time_trigger_" + table + "] AFTER UPDATE ON " + table + " FOR EACH ROW WHEN NEW." + column + " < OLD." + column + " BEGIN   UPDATE " + table + "    SET " + column + "=CURRENT_TIMESTAMP     WHERE NEW." + id + "=OLD." + id + ";END;");
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void cleanup(final long timestamp, final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("DELETE FROM pets WHERE last_used<?;");
                    statement.setLong(1, timestamp);
                    final int result = statement.executeUpdate();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result);
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), 0);
                    }
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public void countMyPets(final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT COUNT(uuid) FROM pets;");
                    final ResultSet resultSet = statement.executeQuery();
                    resultSet.next();
                    callback.setValue(resultSet.getInt(1));
                    callback.runTask((Plugin)MyPetApi.getPlugin());
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    @Override
    public void countMyPets(final MyPetType type, final RepositoryCallback<Integer> callback) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT COUNT(uuid) FROM pets WHERE type=?;");
                    statement.setString(1, type.name());
                    final ResultSet resultSet = statement.executeQuery();
                    resultSet.next();
                    callback.setValue(resultSet.getInt(1));
                    callback.runTask((Plugin)MyPetApi.getPlugin());
                }
                catch (final SQLException e) {
                    e.printStackTrace();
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
        try {
            final PreparedStatement update = this.connection.prepareStatement("UPDATE info SET version=?, mypet_version=?, mypet_build=?;");
            update.setInt(1, this.version);
            update.setString(2, MyPetVersion.getVersion());
            update.setString(3, MyPetVersion.getBuild());
            update.executeUpdate();
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void savePets() {
        for (final MyPet myPet : MyPetApi.getMyPetManager().getAllActiveMyPets()) {
            this.savePet(myPet);
        }
        for (final StoredMyPet myPet2 : this.petsToBeSaved.values()) {
            this.savePet(myPet2);
        }
    }
    
    @Override
    public boolean savePet(final StoredMyPet myPet) {
        try {
            final PreparedStatement statement = this.connection.prepareStatement("UPDATE pets SET owner_uuid=?, exp=?, health=?, respawn_time=?, name=?, type=?, last_used=?, hunger=?, world_group=?, wants_to_spawn=?, skilltree=?, skills=?, info=? WHERE uuid=?;");
            statement.setString(1, myPet.getOwner().getInternalUUID().toString());
            statement.setDouble(2, myPet.getExp());
            statement.setDouble(3, myPet.getHealth());
            statement.setInt(4, myPet.getRespawnTime());
            statement.setBytes(5, myPet.getPetName().getBytes(StandardCharsets.UTF_8));
            statement.setString(6, myPet.getPetType().name());
            statement.setLong(7, myPet.getLastUsed());
            statement.setDouble(8, myPet.getSaturation());
            statement.setString(9, myPet.getWorldGroup());
            statement.setBoolean(10, myPet.wantsToRespawn());
            statement.setString(11, (myPet.getSkilltree() != null) ? myPet.getSkilltree().getName() : null);
            statement.setBytes(12, TagStream.writeTag(myPet.getSkillInfo(), true));
            statement.setBytes(13, TagStream.writeTag(myPet.getInfo(), true));
            statement.setString(14, myPet.getUUID().toString());
            statement.executeUpdate();
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    private void savePlayers() {
        for (final MyPetPlayer player : MyPetApi.getPlayerManager().getMyPetPlayers()) {
            this.savePlayer(player);
        }
        for (final MyPetPlayer player2 : this.playersToBeSaved.values()) {
            this.savePlayer(player2);
        }
    }
    
    private void savePlayer(final MyPetPlayer player) {
        try {
            final PreparedStatement statement = this.connection.prepareStatement("UPDATE players SET mojang_uuid=?, name=?, auto_respawn=?, auto_respawn_min=?, capture_mode=?, health_bar=?, pet_idle_volume=?, extended_info=?, multi_world=? WHERE internal_uuid=?;");
            statement.setString(1, (player.getMojangUUID() != null) ? player.getMojangUUID().toString() : null);
            statement.setString(2, player.getName());
            statement.setBoolean(3, player.hasAutoRespawnEnabled());
            statement.setInt(4, player.getAutoRespawnMin());
            statement.setBoolean(5, player.isCaptureHelperActive());
            statement.setBoolean(6, player.isHealthBarActive());
            statement.setFloat(7, player.getPetLivingSoundVolume());
            statement.setBytes(8, TagStream.writeTag(player.getExtendedInfo(), true));
            final JsonObject multiWorldObject = new JsonObject();
            for (final String worldGroupName : player.getMyPetsForWorldGroups().keySet()) {
                multiWorldObject.addProperty(worldGroupName, ((UUID)player.getMyPetsForWorldGroups().get((Object)worldGroupName)).toString());
            }
            statement.setString(9, this.gson.toJson(multiWorldObject));
            statement.setString(10, player.getInternalUUID().toString());
            statement.executeUpdate();
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
        }
    }
    
    private List<StoredMyPet> resultSetToMyPet(final MyPetPlayer owner, final ResultSet resultSet, boolean next) {
        final List<StoredMyPet> pets = new ArrayList<StoredMyPet>();
        try {
            while (!next || resultSet.next()) {
                next = true;
                final InactiveMyPet pet = new InactiveMyPet(owner);
                pet.setUUID(UUID.fromString(resultSet.getString("uuid")));
                pet.setWorldGroup(resultSet.getString("world_group"));
                pet.setExp(resultSet.getDouble("exp"));
                pet.setHealth(resultSet.getDouble("health"));
                pet.setRespawnTime(resultSet.getInt("respawn_time"));
                pet.setPetName(new String(resultSet.getBytes("name"), StandardCharsets.UTF_8));
                pet.setPetType(MyPetType.valueOf(resultSet.getString("type")));
                pet.setLastUsed(resultSet.getLong("last_used"));
                pet.setSaturation(resultSet.getDouble("hunger"));
                pet.wantsToRespawn = resultSet.getBoolean("wants_to_spawn");
                final String skillTreeName = resultSet.getString("skilltree");
                if (skillTreeName != null) {
                    final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skillTreeName);
                    if (skilltree != null) {
                        pet.setSkilltree(skilltree);
                    }
                }
                pet.setSkills(TagStream.readTag(resultSet.getBytes("skills"), true));
                pet.setInfo(TagStream.readTag(resultSet.getBytes("info"), true));
                final List<RepositoryMyPetConverterService> converters = MyPetApi.getServiceManager().getServices((Class<? extends RepositoryMyPetConverterService>)RepositoryMyPetConverterService.class);
                for (final RepositoryMyPetConverterService converter : converters) {
                    converter.convert(pet);
                }
                pets.add(pet);
            }
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
        }
        return pets;
    }
    
    @Override
    public List<StoredMyPet> getAllMyPets() {
        try {
            final List<MyPetPlayer> playerList = this.getAllMyPetPlayers();
            final Map<UUID, MyPetPlayer> owners = new HashMap<UUID, MyPetPlayer>();
            for (final MyPetPlayer player : playerList) {
                owners.put(player.getInternalUUID(), player);
            }
            final Statement statement = this.connection.createStatement();
            final ResultSet resultSet = statement.executeQuery("SELECT * FROM pets;");
            final List<StoredMyPet> pets = new ArrayList<StoredMyPet>();
            while (resultSet.next()) {
                if (!owners.containsKey(UUID.fromString(resultSet.getString("owner_uuid")))) {
                    continue;
                }
                final MyPetPlayer owner = owners.get(UUID.fromString(resultSet.getString("owner_uuid")));
                final InactiveMyPet pet = new InactiveMyPet(owner);
                pet.setUUID(UUID.fromString(resultSet.getString("uuid")));
                pet.setWorldGroup(resultSet.getString("world_group"));
                pet.setExp(resultSet.getDouble("exp"));
                pet.setHealth(resultSet.getDouble("health"));
                pet.setRespawnTime(resultSet.getInt("respawn_time"));
                pet.setPetName(resultSet.getString("name"));
                pet.setPetType(MyPetType.valueOf(resultSet.getString("type")));
                pet.setLastUsed(resultSet.getLong("last_used"));
                pet.setSaturation(resultSet.getInt("hunger"));
                pet.wantsToRespawn = resultSet.getBoolean("wants_to_spawn");
                final String skillTreeName = resultSet.getString("skilltree");
                if (skillTreeName != null) {
                    final Skilltree skilltree = MyPetApi.getSkilltreeManager().getSkilltree(skillTreeName);
                    if (skilltree != null) {
                        pet.setSkilltree(skilltree);
                    }
                }
                pet.setSkills(TagStream.readTag(resultSet.getBytes("skills"), true));
                pet.setInfo(TagStream.readTag(resultSet.getBytes("info"), true));
                pets.add(pet);
            }
            return pets;
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
            return new ArrayList<StoredMyPet>();
        }
    }
    
    @Override
    public void hasMyPets(final MyPetPlayer myPetPlayer, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT COUNT(uuid) FROM pets WHERE owner_uuid=?;");
                        statement.setString(1, myPetPlayer.getInternalUUID().toString());
                        final ResultSet resultSet = statement.executeQuery();
                        resultSet.next();
                        callback.runTask((Plugin)MyPetApi.getPlugin(), resultSet.getInt(1) > 0);
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
                    }
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPets(final MyPetPlayer owner, final RepositoryCallback<List<StoredMyPet>> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT * FROM pets WHERE owner_uuid=?;");
                        statement.setString(1, owner.getInternalUUID().toString());
                        final ResultSet resultSet = statement.executeQuery();
                        final List<StoredMyPet> pets = SqLiteRepository.this.resultSetToMyPet(owner, resultSet, true);
                        callback.runTask((Plugin)MyPetApi.getPlugin(), pets);
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
                    }
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPet(final UUID uuid, final RepositoryCallback<StoredMyPet> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    if (SqLiteRepository.this.petsToBeSaved.containsKey(uuid)) {
                        return;
                    }
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT * FROM pets WHERE uuid=?;");
                        statement.setString(1, uuid.toString());
                        final ResultSet resultSet = statement.executeQuery();
                        if (resultSet.next()) {
                            final MyPetPlayer owner = MyPetApi.getPlayerManager().getMyPetPlayer(UUID.fromString(resultSet.getString("owner_uuid")));
                            if (owner != null) {
                                final List<StoredMyPet> pets = SqLiteRepository.this.resultSetToMyPet(owner, resultSet, false);
                                if (pets.size() > 0) {
                                    callback.runTask((Plugin)MyPetApi.getPlugin(), pets.get(0));
                                }
                            }
                        }
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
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
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("DELETE FROM pets WHERE uuid=?;");
                    statement.setString(1, uuid.toString());
                    final int result = statement.executeUpdate();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result > 0);
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), false);
                    }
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
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("INSERT INTO pets (uuid, owner_uuid, exp, health, respawn_time, name, type, last_used, hunger, world_group, wants_to_spawn, skilltree, skills, info) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
                    statement.setString(1, storedMyPet.getUUID().toString());
                    statement.setString(2, storedMyPet.getOwner().getInternalUUID().toString());
                    statement.setDouble(3, storedMyPet.getExp());
                    statement.setDouble(4, storedMyPet.getHealth());
                    statement.setInt(5, storedMyPet.getRespawnTime());
                    statement.setString(6, storedMyPet.getPetName());
                    statement.setString(7, storedMyPet.getPetType().name());
                    statement.setLong(8, storedMyPet.getLastUsed());
                    statement.setDouble(9, storedMyPet.getSaturation());
                    statement.setString(10, storedMyPet.getWorldGroup());
                    statement.setBoolean(11, storedMyPet.wantsToRespawn());
                    statement.setString(12, (storedMyPet.getSkilltree() != null) ? storedMyPet.getSkilltree().getName() : null);
                    try {
                        statement.setBytes(13, TagStream.writeTag(storedMyPet.getSkillInfo(), true));
                        statement.setBytes(14, TagStream.writeTag(storedMyPet.getInfo(), true));
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    final boolean result = statement.executeUpdate() > 0;
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result);
                    }
                }
                catch (final SQLException e2) {
                    e2.printStackTrace();
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public boolean addMyPets(final List<StoredMyPet> pets) {
        try {
            final PreparedStatement statement = this.connection.prepareStatement("INSERT INTO pets (uuid, owner_uuid, exp, health, respawn_time, name, type, last_used, hunger, world_group, wants_to_spawn, skilltree, skills, info) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
            int i = 0;
            for (final StoredMyPet storedMyPet : pets) {
                statement.setString(1, storedMyPet.getUUID().toString());
                statement.setString(2, storedMyPet.getOwner().getInternalUUID().toString());
                statement.setDouble(3, storedMyPet.getExp());
                statement.setDouble(4, storedMyPet.getHealth());
                statement.setInt(5, storedMyPet.getRespawnTime());
                statement.setString(6, storedMyPet.getPetName());
                statement.setString(7, storedMyPet.getPetType().name());
                statement.setLong(8, storedMyPet.getLastUsed());
                statement.setDouble(9, storedMyPet.getSaturation());
                statement.setString(10, storedMyPet.getWorldGroup());
                statement.setBoolean(11, storedMyPet.wantsToRespawn());
                statement.setString(12, (storedMyPet.getSkilltree() != null) ? storedMyPet.getSkilltree().getName() : null);
                try {
                    statement.setBytes(13, TagStream.writeTag(storedMyPet.getSkillInfo(), true));
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                try {
                    statement.setBytes(14, TagStream.writeTag(storedMyPet.getInfo(), true));
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
                statement.addBatch();
                if (++i % 500 == 0 && i != pets.size()) {
                    statement.executeBatch();
                }
            }
            statement.executeBatch();
            return true;
        }
        catch (final SQLException e2) {
            e2.printStackTrace();
            return false;
        }
    }
    
    @Override
    public void updateMyPet(final StoredMyPet storedMyPet, final RepositoryCallback<Boolean> callback) {
        this.petsToBeSaved.put(storedMyPet.getUUID(), storedMyPet);
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("UPDATE pets SET owner_uuid=?, exp=?, health=?, respawn_time=?, name=?, type=?, last_used=?, hunger=?, world_group=?, wants_to_spawn=?, skilltree=?, skills=?, info=? WHERE uuid=?;");
                    statement.setString(1, storedMyPet.getOwner().getInternalUUID().toString());
                    statement.setDouble(2, storedMyPet.getExp());
                    statement.setDouble(3, storedMyPet.getHealth());
                    statement.setInt(4, storedMyPet.getRespawnTime());
                    statement.setBytes(5, storedMyPet.getPetName().getBytes(StandardCharsets.UTF_8));
                    statement.setString(6, storedMyPet.getPetType().name());
                    statement.setLong(7, storedMyPet.getLastUsed());
                    statement.setDouble(8, storedMyPet.getSaturation());
                    statement.setString(9, storedMyPet.getWorldGroup());
                    statement.setBoolean(10, storedMyPet.wantsToRespawn());
                    statement.setString(11, (storedMyPet.getSkilltree() != null) ? storedMyPet.getSkilltree().getName() : null);
                    statement.setBytes(12, TagStream.writeTag(storedMyPet.getSkillInfo(), true));
                    statement.setBytes(13, TagStream.writeTag(storedMyPet.getInfo(), true));
                    statement.setString(14, storedMyPet.getUUID().toString());
                    final int result = statement.executeUpdate();
                    if (result > 0) {
                        SqLiteRepository.this.petsToBeSaved.remove(storedMyPet.getUUID());
                    }
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result > 0);
                    }
                }
                catch (final SQLException | IOException e) {
                    e.printStackTrace();
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    private MyPetPlayer resultSetToMyPetPlayer(final ResultSet resultSet) {
        try {
            if (resultSet.next()) {
                final UUID internalUUID = UUID.fromString(resultSet.getString("internal_uuid"));
                final String playerName = resultSet.getString("name");
                final UUID mojangUUID = (resultSet.getString("mojang_uuid") != null) ? UUID.fromString(resultSet.getString("mojang_uuid")) : null;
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
                petPlayer.setAutoRespawnEnabled(resultSet.getBoolean("auto_respawn"));
                petPlayer.setAutoRespawnMin(resultSet.getInt("auto_respawn_min"));
                petPlayer.setCaptureHelperActive(resultSet.getBoolean("capture_mode"));
                petPlayer.setHealthBarActive(resultSet.getBoolean("health_bar"));
                petPlayer.setPetLivingSoundVolume(resultSet.getFloat("pet_idle_volume"));
                petPlayer.setExtendedInfo(TagStream.readTag(resultSet.getBytes("extended_info"), true));
                try {
                    final JsonObject jsonObject = this.gson.fromJson(resultSet.getString("multi_world"), JsonObject.class);
                    for (final String uuid : jsonObject.keySet()) {
                        final String petUUID = jsonObject.get(uuid).getAsString();
                        petPlayer.setMyPetForWorldGroup(uuid, UUID.fromString(petUUID));
                    }
                }
                catch (final JsonParseException e) {
                    e.printStackTrace();
                }
                return petPlayer;
            }
        }
        catch (final SQLException | IOException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<MyPetPlayer> getAllMyPetPlayers() {
        try {
            final Statement statement = this.connection.createStatement();
            final ResultSet resultSet = statement.executeQuery("SELECT * FROM players;");
            final List<MyPetPlayer> players = new ArrayList<MyPetPlayer>();
            while (true) {
                final MyPetPlayer player = this.resultSetToMyPetPlayer(resultSet);
                if (player == null) {
                    break;
                }
                players.add(player);
            }
            return players;
        }
        catch (final SQLException e) {
            e.printStackTrace();
            return new ArrayList<MyPetPlayer>();
        }
    }
    
    @Override
    public void isMyPetPlayer(final Player player, final RepositoryCallback<Boolean> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT COUNT(internal_uuid) FROM players WHERE mojang_uuid=? OR name=?;");
                        statement.setString(1, player.getUniqueId().toString());
                        statement.setString(2, player.getName());
                        final ResultSet resultSet = statement.executeQuery();
                        resultSet.next();
                        callback.runTask((Plugin)MyPetApi.getPlugin(), resultSet.getInt(1) > 0);
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
                    }
                }
            }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
        }
    }
    
    @Override
    public void getMyPetPlayer(final UUID uuid, final RepositoryCallback<MyPetPlayer> callback) {
        if (callback != null) {
            new BukkitRunnable() {
                public void run() {
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT * FROM players WHERE internal_uuid=?;");
                        statement.setString(1, uuid.toString());
                        final ResultSet resultSet = statement.executeQuery();
                        final MyPetPlayer player = SqLiteRepository.this.resultSetToMyPetPlayer(resultSet);
                        if (player != null) {
                            callback.runTask((Plugin)MyPetApi.getPlugin(), player);
                        }
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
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
                    try {
                        final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("SELECT * FROM players WHERE mojang_uuid=? OR name=?;");
                        statement.setString(1, player.getUniqueId().toString());
                        statement.setString(2, player.getName());
                        final ResultSet resultSet = statement.executeQuery();
                        final MyPetPlayer player = SqLiteRepository.this.resultSetToMyPetPlayer(resultSet);
                        if (player != null) {
                            callback.runTask((Plugin)MyPetApi.getPlugin(), player);
                        }
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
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
                final boolean result = SqLiteRepository.this.updatePlayer(player);
                if (result) {
                    SqLiteRepository.this.playersToBeSaved.remove(player);
                }
                if (callback != null) {
                    callback.runTask((Plugin)MyPetApi.getPlugin(), result);
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public boolean updatePlayer(final MyPetPlayer player) {
        try {
            final PreparedStatement statement = this.connection.prepareStatement("UPDATE players SET mojang_uuid=?, name=?, auto_respawn=?, auto_respawn_min=?, capture_mode=?, health_bar=?, pet_idle_volume=?, extended_info=?, multi_world=? WHERE internal_uuid=?;");
            statement.setString(1, (player.getMojangUUID() != null) ? player.getMojangUUID().toString() : null);
            statement.setString(2, player.getName());
            statement.setBoolean(3, player.hasAutoRespawnEnabled());
            statement.setInt(4, player.getAutoRespawnMin());
            statement.setBoolean(5, player.isCaptureHelperActive());
            statement.setBoolean(6, player.isHealthBarActive());
            statement.setFloat(7, player.getPetLivingSoundVolume());
            statement.setBytes(8, TagStream.writeTag(player.getExtendedInfo(), true));
            final JsonObject multiWorldObject = new JsonObject();
            for (final String worldGroupName : player.getMyPetsForWorldGroups().keySet()) {
                multiWorldObject.addProperty(worldGroupName, ((UUID)player.getMyPetsForWorldGroups().get((Object)worldGroupName)).toString());
            }
            statement.setString(9, this.gson.toJson(multiWorldObject));
            statement.setString(10, player.getInternalUUID().toString());
            final int result = statement.executeUpdate();
            return result > 0;
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public void addMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("INSERT INTO players (internal_uuid, mojang_uuid, name, auto_respawn, auto_respawn_min, capture_mode, health_bar, pet_idle_volume, extended_info, multi_world) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
                    statement.setString(1, player.getInternalUUID().toString());
                    statement.setString(2, (player.getMojangUUID() != null) ? player.getMojangUUID().toString() : null);
                    statement.setString(3, player.getName());
                    statement.setBoolean(4, player.hasAutoRespawnEnabled());
                    statement.setInt(5, player.getAutoRespawnMin());
                    statement.setBoolean(6, player.isCaptureHelperActive());
                    statement.setBoolean(7, player.isHealthBarActive());
                    statement.setFloat(8, player.getPetLivingSoundVolume());
                    try {
                        statement.setBytes(9, TagStream.writeTag(player.getExtendedInfo(), true));
                    }
                    catch (final IOException e) {
                        e.printStackTrace();
                    }
                    final JsonObject multiWorldObject = new JsonObject();
                    for (final String worldGroupName : player.getMyPetsForWorldGroups().keySet()) {
                        multiWorldObject.addProperty(worldGroupName, ((UUID)player.getMyPetsForWorldGroups().get((Object)worldGroupName)).toString());
                    }
                    statement.setString(10, SqLiteRepository.this.gson.toJson(multiWorldObject));
                    final boolean result = statement.executeUpdate() > 0;
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result);
                    }
                }
                catch (final SQLException e2) {
                    e2.printStackTrace();
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
    
    public boolean addMyPetPlayers(final List<MyPetPlayer> players) {
        try {
            final PreparedStatement statement = this.connection.prepareStatement("INSERT INTO players (internal_uuid, mojang_uuid, name, auto_respawn, auto_respawn_min, capture_mode, health_bar, pet_idle_volume, extended_info, multi_world) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);");
            int i = 0;
            final HashSet<String> playerNames = new HashSet<String>();
            for (final MyPetPlayer player : players) {
                final String playerName = player.getName();
                if (playerNames.contains(playerName)) {
                    MyPetApi.getLogger().info("Found duplicate Player: " + player.toString());
                }
                else {
                    playerNames.add(playerName);
                    statement.setString(1, player.getInternalUUID().toString());
                    statement.setString(2, (player.getMojangUUID() != null) ? player.getMojangUUID().toString() : null);
                    statement.setString(3, playerName);
                    statement.setBoolean(4, player.hasAutoRespawnEnabled());
                    statement.setInt(5, player.getAutoRespawnMin());
                    statement.setBoolean(6, player.isCaptureHelperActive());
                    statement.setBoolean(7, player.isHealthBarActive());
                    statement.setFloat(8, player.getPetLivingSoundVolume());
                    statement.setBytes(9, TagStream.writeTag(player.getExtendedInfo(), true));
                    final JsonObject multiWorldObject = new JsonObject();
                    for (final String worldGroupName : player.getMyPetsForWorldGroups().keySet()) {
                        multiWorldObject.addProperty(worldGroupName, ((UUID)player.getMyPetsForWorldGroups().get((Object)worldGroupName)).toString());
                    }
                    statement.setString(10, this.gson.toJson(multiWorldObject));
                    statement.addBatch();
                    if (++i % 500 != 0 || i == players.size()) {
                        continue;
                    }
                    statement.executeBatch();
                }
            }
            statement.executeBatch();
            return true;
        }
        catch (final SQLException | IOException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public void removeMyPetPlayer(final MyPetPlayer player, final RepositoryCallback<Boolean> callback) {
        new BukkitRunnable() {
            public void run() {
                try {
                    final PreparedStatement statement = SqLiteRepository.this.connection.prepareStatement("DELETE FROM players WHERE internal_uuid=?;");
                    statement.setString(1, player.getInternalUUID().toString());
                    final int result = statement.executeUpdate();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), result > 0);
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                    if (callback != null) {
                        callback.runTask((Plugin)MyPetApi.getPlugin(), false);
                    }
                }
            }
        }.runTaskAsynchronously((Plugin)MyPetApi.getPlugin());
    }
}
