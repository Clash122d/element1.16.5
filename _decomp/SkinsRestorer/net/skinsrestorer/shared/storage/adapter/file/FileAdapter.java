// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.adapter.file;

import net.skinsrestorer.shared.storage.adapter.file.model.cache.MojangCacheFile;
import net.skinsrestorer.shared.storage.model.cache.MojangCacheData;
import java.util.function.Consumer;
import java.util.ArrayList;
import java.nio.ByteBuffer;
import java.util.stream.Stream;
import java.util.Objects;
import java.nio.file.FileVisitOption;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.List;
import net.skinsrestorer.shared.config.GUIConfig;
import java.util.function.Function;
import net.skinsrestorer.api.property.SkinType;
import java.util.LinkedHashMap;
import java.util.Map;
import net.skinsrestorer.shared.storage.adapter.file.model.skin.CustomSkinFile;
import net.skinsrestorer.shared.storage.adapter.file.model.skin.URLIndexFile;
import net.skinsrestorer.shared.storage.model.skin.URLIndexData;
import net.skinsrestorer.shared.storage.adapter.file.model.skin.URLSkinFile;
import net.skinsrestorer.shared.storage.model.skin.URLSkinData;
import net.skinsrestorer.api.property.SkinVariant;
import java.nio.file.attribute.UserDefinedFileAttributeView;
import net.skinsrestorer.shared.storage.adapter.file.model.skin.PlayerSkinFile;
import net.skinsrestorer.shared.storage.model.skin.PlayerSkinData;
import net.skinsrestorer.shared.storage.adapter.file.model.player.PlayerFile;
import net.skinsrestorer.shared.storage.model.player.PlayerData;
import java.util.Optional;
import java.util.UUID;
import net.skinsrestorer.shared.storage.adapter.file.model.skin.LegacySkinFile;
import net.skinsrestorer.shared.storage.model.skin.LegacySkinData;
import net.skinsrestorer.shared.storage.model.skin.CustomSkinData;
import net.skinsrestorer.api.property.SkinProperty;
import java.util.Iterator;
import java.nio.file.DirectoryStream;
import java.nio.file.OpenOption;
import net.skinsrestorer.shared.storage.adapter.file.model.player.LegacyPlayerFile;
import net.skinsrestorer.shared.storage.model.player.LegacyPlayerData;
import java.nio.file.LinkOption;
import net.skinsrestorer.shared.utils.SRHelpers;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import net.skinsrestorer.shadow.javax.inject.Inject;
import java.io.IOException;
import net.skinsrestorer.shadow.google.gson.GsonBuilder;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.google.gson.Gson;
import net.skinsrestorer.shadow.configme.SettingsManager;
import java.nio.file.Path;
import java.util.regex.Pattern;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;

public class FileAdapter implements StorageAdapter
{
    static final String LAST_KNOW_NAME_ATTRIBUTE = "sr_last_known_name";
    static final Pattern UUID_REGEX;
    final Path skinsFolder;
    final Path playersFolder;
    final Path cacheFolder;
    final Path legacyFolder;
    final SettingsManager settings;
    final Gson gson;
    final SRLogger logger;
    
    @Inject
    public FileAdapter(final SRPlugin plugin, final SettingsManager settings, final SRLogger logger) {
        this.gson = new GsonBuilder().disableHtmlEscaping().create();
        final Path dataFolder = plugin.getDataFolder();
        this.skinsFolder = dataFolder.resolve("skins");
        this.playersFolder = dataFolder.resolve("players");
        this.cacheFolder = dataFolder.resolve("cache");
        this.legacyFolder = dataFolder.resolve("legacy");
        this.settings = settings;
        this.logger = logger;
        try {
            this.migrate(dataFolder);
        }
        catch (final IOException e) {
            throw new IllegalStateException(e);
        }
        this.init();
    }
    
    static String hashSHA256(final String input) {
        try {
            final MessageDigest digest = MessageDigest.getInstance("SHA-256");
            final byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hash);
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
    static String bytesToHex(final byte[] hash) {
        final StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (final byte b : hash) {
            final String hex = Integer.toHexString(0xFF & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
    
    @Override
    public void init() {
        try {
            Files.createDirectories(this.skinsFolder, (FileAttribute<?>[])new FileAttribute[0]);
            Files.createDirectories(this.playersFolder, (FileAttribute<?>[])new FileAttribute[0]);
            Files.createDirectories(this.cacheFolder, (FileAttribute<?>[])new FileAttribute[0]);
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    void migrate(final Path dataFolder) throws IOException {
        SRHelpers.renameFile(dataFolder, "Skins", "skins");
        SRHelpers.renameFile(dataFolder, "Players", "players");
        this.migrateSkins();
        this.migratePlayers();
    }
    
    void migratePlayers() {
        if (!Files.exists(this.playersFolder, new LinkOption[0])) {
            return;
        }
        final Path legacyPlayersFolder = this.legacyFolder.resolve("players");
        boolean generatedFolder = false;
        try (final DirectoryStream<Path> stream = Files.newDirectoryStream(this.playersFolder, "*.player")) {
            for (final Path path : stream) {
                final String fileName = path.getFileName().toString();
                final String playerName = fileName.substring(0, fileName.length() - ".player".length());
                if (FileAdapter.UUID_REGEX.matcher(playerName).matches()) {
                    if (stream != null) {
                        stream.close();
                    }
                    return;
                }
                if (!generatedFolder) {
                    generatedFolder = true;
                    Files.createDirectories(legacyPlayersFolder, (FileAttribute<?>[])new FileAttribute[0]);
                    this.logger.info("Migrating legacy player files to new format...");
                }
                try {
                    final Path legacyPlayerFile = this.resolveLegacyPlayerFile(playerName);
                    if (Files.exists(legacyPlayerFile, new LinkOption[0])) {
                        continue;
                    }
                    final String skinName = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
                    final LegacyPlayerData legacyPlayerData = LegacyPlayerData.of(playerName, skinName);
                    Files.write(legacyPlayerFile, this.gson.toJson(LegacyPlayerFile.fromLegacyPlayerData(legacyPlayerData)).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
                    Files.deleteIfExists(path);
                }
                catch (final Exception e) {
                    this.logger.warning("Failed to migrate legacy player file: " + path.getFileName(), e);
                }
            }
        }
        catch (final IOException e2) {
            this.logger.warning("Failed to migrate legacy player files", e2);
        }
        if (generatedFolder) {
            this.logger.info("Player files migration complete!");
        }
    }
    
    void migrateSkins() {
        if (!Files.exists(this.skinsFolder, new LinkOption[0])) {
            return;
        }
        final Path legacySkinsFolder = this.legacyFolder.resolve("skins");
        boolean generatedFolder = false;
        try (final DirectoryStream<Path> stream = Files.newDirectoryStream(this.skinsFolder, "*.skin")) {
            for (final Path path : stream) {
                if (!generatedFolder) {
                    generatedFolder = true;
                    Files.createDirectories(legacySkinsFolder, (FileAttribute<?>[])new FileAttribute[0]);
                    this.logger.info("Migrating legacy skin files to new format...");
                }
                try {
                    final String fileName = path.getFileName().toString();
                    final String skinName = fileName.substring(0, fileName.length() - ".skin".length());
                    final Path legacySkinFile = this.resolveLegacySkinFile(skinName);
                    if (Files.exists(legacySkinFile, new LinkOption[0])) {
                        continue;
                    }
                    final String[] lines = new String(Files.readAllBytes(path), StandardCharsets.UTF_8).split("\n");
                    final String skinValue = lines[0].trim();
                    final String skinSignature = lines[1].trim();
                    final SkinProperty skinProperty = SkinProperty.of(skinValue, skinSignature);
                    if (lines.length == 2 || this.isLegacyCustomSkinTimestamp(Long.parseLong(lines[2].trim()))) {
                        this.setCustomSkinData(skinName, CustomSkinData.of(skinName, skinProperty));
                    }
                    else {
                        final LegacySkinData legacySkinData = LegacySkinData.of(skinName, skinProperty);
                        Files.write(legacySkinFile, this.gson.toJson(LegacySkinFile.fromLegacySkinData(legacySkinData)).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
                    }
                    Files.deleteIfExists(path);
                }
                catch (final Exception e) {
                    this.logger.warning("Failed to migrate legacy skin file: " + path.getFileName(), e);
                }
            }
        }
        catch (final IOException e2) {
            this.logger.warning("Failed to migrate legacy skin files", e2);
        }
        if (generatedFolder) {
            this.logger.info("Skin files migration complete!");
        }
    }
    
    @Override
    public Optional<PlayerData> getPlayerData(final UUID uuid) throws StorageException {
        final Path playerFile = this.resolvePlayerFile(uuid);
        if (!Files.exists(playerFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(playerFile), StandardCharsets.UTF_8);
            final PlayerFile file = this.gson.fromJson(json, PlayerFile.class);
            return Optional.of(file.toPlayerData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void setPlayerData(final UUID uuid, final PlayerData data) {
        final Path playerFile = this.resolvePlayerFile(uuid);
        try {
            final PlayerFile file = PlayerFile.fromPlayerData(data);
            Files.write(playerFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save player data for " + uuid, e);
        }
    }
    
    @Override
    public Optional<PlayerSkinData> getPlayerSkinData(final UUID uuid) throws StorageException {
        final Path skinFile = this.resolvePlayerSkinFile(uuid);
        if (!Files.exists(skinFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(skinFile), StandardCharsets.UTF_8);
            final PlayerSkinFile file = this.gson.fromJson(json, PlayerSkinFile.class);
            return Optional.of(file.toPlayerSkinData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removePlayerSkinData(final UUID uuid) {
        final Path skinFile = this.resolvePlayerSkinFile(uuid);
        try {
            Files.deleteIfExists(skinFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove player skin data for " + uuid, e);
        }
    }
    
    @Override
    public void setPlayerSkinData(final UUID uuid, final PlayerSkinData skinData) {
        final Path skinFile = this.resolvePlayerSkinFile(uuid);
        try {
            final PlayerSkinFile file = PlayerSkinFile.fromPlayerSkinData(skinData);
            Files.write(skinFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            final UserDefinedFileAttributeView view = Files.getFileAttributeView(skinFile, UserDefinedFileAttributeView.class, new LinkOption[0]);
            view.write("sr_last_known_name", StandardCharsets.UTF_8.encode(skinData.getLastKnownName()));
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save player skin data for " + uuid, e);
        }
    }
    
    @Override
    public Optional<URLSkinData> getURLSkinData(final String url, final SkinVariant skinVariant) throws StorageException {
        final Path skinFile = this.resolveURLSkinFile(url, skinVariant);
        if (!Files.exists(skinFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(skinFile), StandardCharsets.UTF_8);
            final URLSkinFile file = this.gson.fromJson(json, URLSkinFile.class);
            return Optional.of(file.toURLSkinData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removeURLSkinData(final String url, final SkinVariant skinVariant) {
        final Path skinFile = this.resolveURLSkinFile(url, skinVariant);
        try {
            Files.deleteIfExists(skinFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove URL skin data for " + (Object)url, e);
        }
    }
    
    @Override
    public void setURLSkinData(final String url, final URLSkinData skinData) {
        final Path skinFile = this.resolveURLSkinFile(url, skinData.getSkinVariant());
        try {
            final URLSkinFile file = URLSkinFile.fromURLSkinData(skinData);
            Files.write(skinFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save URL skin data for " + (Object)url, e);
        }
    }
    
    @Override
    public Optional<URLIndexData> getURLSkinIndex(final String url) throws StorageException {
        final Path skinFile = this.resolveURLSkinIndexFile(url);
        if (!Files.exists(skinFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(skinFile), StandardCharsets.UTF_8);
            final URLIndexFile file = this.gson.fromJson(json, URLIndexFile.class);
            return Optional.of(file.toURLIndexData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removeURLSkinIndex(final String url) {
        final Path skinFile = this.resolveURLSkinIndexFile(url);
        try {
            Files.deleteIfExists(skinFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove URL skin index for " + (Object)url, e);
        }
    }
    
    @Override
    public void setURLSkinIndex(final String url, final URLIndexData skinData) {
        final Path skinFile = this.resolveURLSkinIndexFile(url);
        try {
            final URLIndexFile file = URLIndexFile.fromURLIndexData(skinData);
            Files.write(skinFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save URL skin index for " + (Object)url, e);
        }
    }
    
    @Override
    public Optional<CustomSkinData> getCustomSkinData(String skinName) throws StorageException {
        skinName = CustomSkinData.sanitizeCustomSkinName(skinName);
        final Path skinFile = this.resolveCustomSkinFile(skinName);
        if (!Files.exists(skinFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(skinFile), StandardCharsets.UTF_8);
            final CustomSkinFile file = this.gson.fromJson(json, CustomSkinFile.class);
            return Optional.of(file.toCustomSkinData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removeCustomSkinData(String skinName) {
        skinName = CustomSkinData.sanitizeCustomSkinName(skinName);
        final Path skinFile = this.resolveCustomSkinFile(skinName);
        try {
            Files.deleteIfExists(skinFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove custom skin data for " + (Object)skinName, e);
        }
    }
    
    @Override
    public void setCustomSkinData(String skinName, final CustomSkinData skinData) {
        skinName = CustomSkinData.sanitizeCustomSkinName(skinName);
        final Path skinFile = this.resolveCustomSkinFile(skinName);
        try {
            final CustomSkinFile file = CustomSkinFile.fromCustomSkinData(skinData);
            Files.write(skinFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save custom skin data for " + (Object)skinName, e);
        }
    }
    
    @Override
    public Optional<LegacySkinData> getLegacySkinData(String skinName) throws StorageException {
        skinName = this.sanitizeLegacySkinName(skinName);
        final Path skinFile = this.resolveLegacySkinFile(skinName);
        if (!Files.exists(skinFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(skinFile), StandardCharsets.UTF_8);
            final LegacySkinFile file = this.gson.fromJson(json, LegacySkinFile.class);
            return Optional.of(file.toLegacySkinData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removeLegacySkinData(String skinName) {
        skinName = this.sanitizeLegacySkinName(skinName);
        final Path skinFile = this.resolveLegacySkinFile(skinName);
        try {
            Files.deleteIfExists(skinFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove legacy skin data for " + (Object)skinName, e);
        }
    }
    
    @Override
    public Optional<LegacyPlayerData> getLegacyPlayerData(String playerName) throws StorageException {
        playerName = this.sanitizeLegacyPlayerName(playerName);
        final Path legacyFile = this.resolveLegacyPlayerFile(playerName);
        if (!Files.exists(legacyFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(legacyFile), StandardCharsets.UTF_8);
            final LegacyPlayerFile file = this.gson.fromJson(json, LegacyPlayerFile.class);
            return Optional.of(file.toLegacyPlayerData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void removeLegacyPlayerData(String playerName) {
        playerName = this.sanitizeLegacyPlayerName(playerName);
        final Path legacyFile = this.resolveLegacyPlayerFile(playerName);
        try {
            Files.deleteIfExists(legacyFile);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to remove legacy player data for " + (Object)playerName, e);
        }
    }
    
    @Override
    public Map<String, String> getStoredGUISkins(final int offset) {
        final Map<String, String> list = new LinkedHashMap<String, String>();
        final Map<String, GUIFileData> files = this.getGUIFilesSorted(offset);
        for (final Map.Entry<String, GUIFileData> entry : files.entrySet()) {
            final GUIFileData data = entry.getValue();
            final String fileName = data.fileName();
            try {
                final SkinType skinType = data.skinType();
                Optional<SkinProperty> skinProperty;
                if (skinType == SkinType.PLAYER) {
                    skinProperty = this.getPlayerSkinData(UUID.fromString(fileName)).map((Function<? super PlayerSkinData, ? extends SkinProperty>)PlayerSkinData::getProperty);
                }
                else {
                    if (skinType != SkinType.CUSTOM) {
                        throw new IllegalStateException("Unknown skin type: " + skinType);
                    }
                    skinProperty = this.getCustomSkinData(fileName).map((Function<? super CustomSkinData, ? extends SkinProperty>)CustomSkinData::getProperty);
                }
                skinProperty.ifPresent(property -> list.put(entry.getKey(), property.getValue()));
            }
            catch (final StorageException e) {
                this.logger.warning("Failed to load skin data for " + (Object)fileName, e);
            }
        }
        return list;
    }
    
    Map<String, GUIFileData> getGUIFilesSorted(final int offset) {
        final boolean customEnabled = this.settings.getProperty(GUIConfig.CUSTOM_GUI_ENABLED);
        final boolean customOnly = this.settings.getProperty(GUIConfig.CUSTOM_GUI_ONLY);
        final List<String> customSkins = Collections.unmodifiableList((List<? extends String>)this.settings.getProperty(GUIConfig.CUSTOM_GUI_SKINS).stream().map(s -> s.toLowerCase(Locale.ROOT)).distinct().collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()));
        final Map<String, GUIFileData> files = new TreeMap<String, GUIFileData>(String.CASE_INSENSITIVE_ORDER);
        try (final Stream<Path> stream = Files.walk(this.skinsFolder, 1, new FileVisitOption[0])) {
            int skinIndex = 0;
            final Stream<Path> obj = stream;
            Objects.requireNonNull(obj);
            for (final Path path : obj::iterator) {
                if (Files.isDirectory(path, new LinkOption[0])) {
                    continue;
                }
                final String fileName = path.getFileName().toString();
                final int lastDotIndex = fileName.lastIndexOf(".");
                if (lastDotIndex == -1) {
                    continue;
                }
                final String extension = fileName.substring(lastDotIndex + 1);
                final String name = fileName.substring(0, lastDotIndex);
                final boolean isPlayerSkin = extension.equals("playerskin");
                final boolean isCustomSkin = extension.equals("customskin");
                if (!isPlayerSkin && !isCustomSkin) {
                    continue;
                }
                if (isPlayerSkin && customEnabled && customOnly) {
                    continue;
                }
                if (isCustomSkin && !customEnabled) {
                    continue;
                }
                if (customEnabled && customOnly && !customSkins.contains(name.toLowerCase(Locale.ROOT))) {
                    continue;
                }
                if (skinIndex < offset) {
                    ++skinIndex;
                }
                else {
                    final GUIFileData data = new GUIFileData(name, path, isPlayerSkin ? SkinType.PLAYER : SkinType.CUSTOM);
                    if (isPlayerSkin) {
                        this.getLastKnownName(path).ifPresent(lastKnownName -> files.put(lastKnownName, data));
                    }
                    else {
                        files.put(name, data);
                    }
                    if (skinIndex++ >= offset + 36) {
                        break;
                    }
                    continue;
                }
            }
        }
        catch (final IOException e) {
            this.logger.warning("Failed to load GUI files", e);
        }
        return files;
    }
    
    Optional<String> getLastKnownName(final Path path) {
        try {
            final UserDefinedFileAttributeView view = Files.getFileAttributeView(path, UserDefinedFileAttributeView.class, new LinkOption[0]);
            if (!view.list().contains("sr_last_known_name")) {
                return Optional.empty();
            }
            final ByteBuffer buffer = ByteBuffer.allocate(view.size("sr_last_known_name"));
            view.read("sr_last_known_name", buffer);
            final ByteBuffer byteBuffer = (ByteBuffer)buffer.flip();
            return Optional.of(StandardCharsets.UTF_8.decode(buffer).toString());
        }
        catch (final IOException e) {
            this.logger.warning("Failed to load last known name for " + path.getFileName(), e);
            return Optional.empty();
        }
    }
    
    @Override
    public void purgeStoredOldSkins(final long targetPurgeTimestamp) throws StorageException {
        final List<Path> files = new ArrayList<Path>();
        try (final DirectoryStream<Path> stream = Files.newDirectoryStream(this.skinsFolder, "*.playerskin")) {
            final DirectoryStream<Path> directoryStream = stream;
            final List<Path> obj = files;
            Objects.requireNonNull((ArrayList)obj);
            directoryStream.forEach(obj::add);
        }
        catch (final IOException e) {
            throw new StorageException(e);
        }
        for (final Path file : files) {
            try {
                final String json = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
                final PlayerSkinFile skinFile = this.gson.fromJson(json, PlayerSkinFile.class);
                if (skinFile.getTimestamp() == 0L || skinFile.getTimestamp() >= targetPurgeTimestamp) {
                    continue;
                }
                Files.deleteIfExists(file);
            }
            catch (final Exception e2) {
                throw new StorageException(e2);
            }
        }
    }
    
    @Override
    public Optional<MojangCacheData> getCachedUUID(final String playerName) throws StorageException {
        final Path cacheFile = this.resolveCacheFile(playerName);
        if (!Files.exists(cacheFile, new LinkOption[0])) {
            return Optional.empty();
        }
        try {
            final String json = new String(Files.readAllBytes(cacheFile), StandardCharsets.UTF_8);
            final MojangCacheFile file = this.gson.fromJson(json, MojangCacheFile.class);
            return Optional.of(file.toCacheData());
        }
        catch (final Exception e) {
            throw new StorageException(e);
        }
    }
    
    @Override
    public void setCachedUUID(final String playerName, final MojangCacheData mojangCacheData) {
        final Path cacheFile = this.resolveCacheFile(playerName);
        try {
            final MojangCacheFile file = MojangCacheFile.fromMojangCacheData(mojangCacheData);
            Files.write(cacheFile, this.gson.toJson(file).toString().getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
        }
        catch (final IOException e) {
            this.logger.warning("Failed to save cached UUID for " + (Object)playerName, e);
        }
    }
    
    Path resolveCustomSkinFile(final String skinName) {
        return this.skinsFolder.resolve((Object)skinName + ".customskin");
    }
    
    Path resolveLegacySkinFile(final String skinName) {
        return this.legacyFolder.resolve("skins").resolve((Object)skinName + ".legacyskin");
    }
    
    Path resolveURLSkinFile(final String url, final SkinVariant skinVariant) {
        return this.skinsFolder.resolve((Object)hashSHA256(url) + "_" + (Object)skinVariant.name() + ".urlskin");
    }
    
    Path resolveURLSkinIndexFile(final String url) {
        return this.skinsFolder.resolve((Object)hashSHA256(url) + ".urlindex");
    }
    
    Path resolvePlayerSkinFile(final UUID uuid) {
        return this.skinsFolder.resolve(uuid + ".playerskin");
    }
    
    Path resolvePlayerFile(final UUID uuid) {
        return this.playersFolder.resolve(uuid + ".player");
    }
    
    Path resolveLegacyPlayerFile(final String name) {
        return this.legacyFolder.resolve("players").resolve((Object)name + ".legacyplayer");
    }
    
    Path resolveCacheFile(final String name) {
        return this.cacheFolder.resolve((Object)name + ".mojangcache");
    }
    
    String sanitizeLegacyPlayerName(final String playerName) {
        return playerName.toLowerCase();
    }
    
    String sanitizeLegacySkinName(final String skinName) {
        return skinName.toLowerCase();
    }
    
    static {
        UUID_REGEX = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");
    }
    
    private static final class GUIFileData
    {
        final String fileName;
        final Path path;
        final SkinType skinType;
        
        GUIFileData(final String fileName, final Path path, final SkinType skinType) {
            this.fileName = fileName;
            this.path = path;
            this.skinType = skinType;
        }
        
        public String fileName() {
            return this.fileName;
        }
        
        public Path path() {
            return this.path;
        }
        
        public SkinType skinType() {
            return this.skinType;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof GUIFileData)) {
                return false;
            }
            final GUIFileData guiFileData = (GUIFileData)o;
            return Objects.equals(this.fileName, guiFileData.fileName) && Objects.equals(this.path, guiFileData.path) && Objects.equals(this.skinType, guiFileData.skinType);
        }
        
        @Override
        public int hashCode() {
            return ((0 * 31 + Objects.hashCode(this.fileName)) * 31 + Objects.hashCode(this.path)) * 31 + Objects.hashCode(this.skinType);
        }
        
        @Override
        public String toString() {
            return String.format("%s[fileName=%s, path=%s, skinType=%s]", this.getClass().getSimpleName(), Objects.toString(this.fileName), Objects.toString(this.path), Objects.toString(this.skinType));
        }
    }
}
