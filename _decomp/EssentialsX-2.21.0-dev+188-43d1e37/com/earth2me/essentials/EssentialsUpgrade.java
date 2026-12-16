// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import nu.studer.java.util.OrderedProperties;
import com.earth2me.essentials.userstorage.ModernUUIDCache;
import java.util.HashMap;
import java.util.Date;
import org.bukkit.Bukkit;
import org.bukkit.BanList;
import com.earth2me.essentials.craftbukkit.BanLookup;
import java.security.MessageDigest;
import java.security.DigestInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import java.util.Locale;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import com.earth2me.essentials.utils.AdventureUtil;
import java.io.PrintWriter;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import java.util.Map;
import com.earth2me.essentials.config.ConfigurateUtil;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.io.IOException;
import com.google.common.io.Files;
import java.math.BigDecimal;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Collections;
import net.essentialsx.api.v2.services.mail.MailMessage;
import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.Location;
import com.earth2me.essentials.config.entities.LazyLocation;
import org.bukkit.World;
import org.bukkit.OfflinePlayer;
import com.earth2me.essentials.config.EssentialsUserConfiguration;
import com.google.common.base.Charsets;
import com.earth2me.essentials.utils.StringUtil;
import java.util.UUID;
import java.io.File;
import com.earth2me.essentials.config.EssentialsConfiguration;
import net.ess3.api.IEssentials;
import java.util.regex.Pattern;
import java.io.FileFilter;

public class EssentialsUpgrade
{
    public static final FileFilter YML_FILTER;
    private static final String PATTERN_CONFIG_UUID_REGEX = "(?mi)^uuid:\\s*([0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})\\s*$";
    private static final Pattern PATTERN_CONFIG_UUID;
    private static final String PATTERN_CONFIG_NAME_REGEX = "(?mi)^lastAccountName:\\s*[\"']?(\\w+)[\"']?\\s*$";
    private static final Pattern PATTERN_CONFIG_NAME;
    private final transient IEssentials ess;
    private final transient EssentialsConfiguration doneFile;
    
    EssentialsUpgrade(final IEssentials essentials) {
        this.ess = essentials;
        if (!this.ess.getDataFolder().exists()) {
            this.ess.getDataFolder().mkdirs();
        }
        (this.doneFile = new EssentialsConfiguration(new File(this.ess.getDataFolder(), "upgrades-done.yml"))).load();
    }
    
    public static void uuidFileConvert(final IEssentials ess, final Boolean ignoreUFCache) {
        ess.getLogger().info("Starting Essentials UUID userdata conversion");
        final File userdir = new File(ess.getDataFolder(), "userdata");
        if (!userdir.exists()) {
            return;
        }
        int countFiles = 0;
        int countFails = 0;
        int countEssCache = 0;
        int countBukkit = 0;
        ess.getLogger().info("Found " + userdir.list().length + " files to convert...");
        for (final String string : userdir.list()) {
            if (string.endsWith(".yml")) {
                if (string.length() >= 5) {
                    final int showProgress = countFiles % 250;
                    if (showProgress == 0) {
                        ess.getLogger().info("Converted " + countFiles + "/" + userdir.list().length);
                    }
                    ++countFiles;
                    final String name = string.substring(0, string.length() - 4);
                    UUID uuid = null;
                    try {
                        UUID.fromString(name);
                    }
                    catch (final IllegalArgumentException ex) {
                        final File file = new File(userdir, string);
                        final EssentialsConfiguration conf = new EssentialsConfiguration(file);
                        conf.load();
                        conf.setProperty("lastAccountName", name);
                        conf.save();
                        final String uuidConf = ignoreUFCache ? "force-uuid" : "uuid";
                        final String uuidString = conf.getString(uuidConf, null);
                        int i = 0;
                        while (i < 4) {
                            try {
                                uuid = UUID.fromString(uuidString);
                                ++countEssCache;
                            }
                            catch (final Exception ex2) {
                                if (conf.getBoolean("npc", false)) {
                                    uuid = UUID.nameUUIDFromBytes(("NPC:" + (ess.getSettings().isSafeUsermap() ? StringUtil.safeString(name) : name)).getBytes(Charsets.UTF_8));
                                }
                                else {
                                    final OfflinePlayer player = ess.getServer().getOfflinePlayer(name);
                                    uuid = player.getUniqueId();
                                    if (uuid == null) {
                                        ++i;
                                        continue;
                                    }
                                    ++countBukkit;
                                }
                            }
                            break;
                        }
                        if (uuid != null) {
                            conf.blockingSave();
                            final EssentialsUserConfiguration config = new EssentialsUserConfiguration(name, uuid, new File(userdir, uuid + ".yml"));
                            config.convertLegacyFile();
                            ess.getUsers().loadUncachedUser(uuid);
                        }
                        else {
                            ++countFails;
                        }
                    }
                }
            }
        }
        ess.getLogger().info("Converted " + countFiles + "/" + countFiles + ".  Conversion complete.");
        ess.getLogger().info("Converted via cache: " + countEssCache + " :: Converted via lookup: " + countBukkit + " :: Failed to convert: " + countFails);
        ess.getLogger().info("To rerun the conversion type /essentials uuidconvert");
    }
    
    public void updateRandomTeleport() {
        if (this.doneFile.getBoolean("updateRandomTeleport", false)) {
            return;
        }
        final EssentialsConfiguration config = this.ess.getRandomTeleport().getConfig();
        if (config.getRootNode() != null) {
            final LazyLocation center = config.getLocation("center");
            final Location centerLoc = (center != null) ? center.location() : null;
            if (center != null && centerLoc != null) {
                final double minRange = config.getDouble("min-range", Double.MIN_VALUE);
                final double maxRange = config.getDouble("max-range", Double.MIN_VALUE);
                for (final World world : this.ess.getServer().getWorlds()) {
                    final String propPrefix = "locations." + world.getName() + ".";
                    config.setProperty(propPrefix + "center", centerLoc);
                    if (minRange != Double.MIN_VALUE) {
                        config.setProperty(propPrefix + "min-range", minRange);
                    }
                    if (maxRange != Double.MIN_VALUE) {
                        config.setProperty(propPrefix + "max-range", maxRange);
                    }
                }
            }
            config.removeProperty("center");
            config.blockingSave();
        }
        this.doneFile.setProperty("updateRandomTeleport", true);
        this.doneFile.save();
        this.ess.getLogger().info("Done converting random teleport config.");
    }
    
    public void convertMailList() {
        if (this.doneFile.getBoolean("updateUsersMailList", false)) {
            return;
        }
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] userFiles = listFiles = userdataFolder.listFiles();
        for (final File file : listFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        config.load();
                        if (config.hasProperty("mail") && config.isList("mail")) {
                            final ArrayList<MailMessage> messages = new ArrayList<MailMessage>();
                            for (final String mailStr : Collections.synchronizedList((List<String>)config.getList("mail", (Class<T>)String.class))) {
                                if (mailStr == null) {
                                    continue;
                                }
                                messages.add(new MailMessage(false, true, null, null, 0L, 0L, mailStr));
                            }
                            config.removeProperty("mail");
                            config.setExplicitList("mail", messages, new TypeToken<List<MailMessage>>() {}.getType());
                            config.blockingSave();
                        }
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        throw ex;
                    }
                }
            }
        }
        this.doneFile.setProperty("updateUsersMailList", true);
        this.doneFile.save();
        this.ess.getLogger().info("Done converting mail list.");
    }
    
    public void convertStupidCamelCaseUserdataKeys() {
        if (this.doneFile.getBoolean("updateUsersStupidLegacyPathNames", false)) {
            return;
        }
        this.ess.getLogger().info("Attempting to migrate legacy userdata keys to Configurate");
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] userFiles = listFiles = userdataFolder.listFiles();
        for (final File file : listFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        config.load();
                        if (config.hasProperty("muteReason")) {
                            final String reason = config.getString("muteReason", null);
                            config.removeProperty("muteReason");
                            config.setProperty("mute-reason", reason);
                        }
                        if (config.hasProperty("ipAddress")) {
                            final String ip = config.getString("ipAddress", null);
                            config.removeProperty("ipAddress");
                            config.setProperty("ip-address", ip);
                        }
                        if (config.hasProperty("lastAccountName")) {
                            final String name = config.getString("lastAccountName", null);
                            config.removeProperty("lastAccountName");
                            config.setProperty("last-account-name", name);
                        }
                        if (config.hasProperty("acceptingPay")) {
                            final boolean isPay = config.getBoolean("acceptingPay", true);
                            config.removeProperty("acceptingPay");
                            config.setProperty("accepting-pay", isPay);
                        }
                        config.blockingSave();
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        throw ex;
                    }
                }
            }
        }
        this.doneFile.setProperty("updateUsersStupidLegacyPathNames", true);
        this.doneFile.save();
        this.ess.getLogger().info("Done converting legacy userdata keys to Configurate.");
    }
    
    public void purgeBrokenNpcAccounts() {
        if (this.doneFile.getBoolean("updatePurgeBrokenNpcAccounts", false)) {
            return;
        }
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] userFiles = userdataFolder.listFiles();
        if (userFiles.length == 0) {
            return;
        }
        final File backupFolder = new File(this.ess.getDataFolder(), "userdata-npc-backup");
        if (backupFolder.exists()) {
            this.ess.getLogger().info("NPC backup folder already exists; skipping NPC purge.");
            this.ess.getLogger().info("To finish purging broken NPC accounts, rename the \"plugins/Essentials/userdata-npc-backup\" folder and restart your server.");
            return;
        }
        if (!backupFolder.mkdir()) {
            this.ess.getLogger().info("Skipping NPC purge due to error creating backup folder.");
            return;
        }
        this.ess.getLogger().info("#===========================================================================#");
        this.ess.getLogger().info(" EssentialsX will now purge any NPC accounts which were incorrectly created.");
        this.ess.getLogger().info(" Only NPC accounts with the default starting balance will be deleted. If");
        this.ess.getLogger().info(" they turn out to be valid NPC accounts, they will be re-created as needed.");
        this.ess.getLogger().info(" Any files deleted here will be backed up to the ");
        this.ess.getLogger().info(" \"plugins/Essentials/userdata-npc-backup\" folder. If you notice any files");
        this.ess.getLogger().info(" have been purged incorrectly, you should restore it from the backup and");
        this.ess.getLogger().info(" report it to us on GitHub:");
        this.ess.getLogger().info(" https://github.com/EssentialsX/Essentials/issues/new/choose");
        this.ess.getLogger().info("");
        this.ess.getLogger().info(" NOTE: This is a one-time process and will take several minutes if you have");
        this.ess.getLogger().info(" a lot of userdata files! If you interrupt this process, EssentialsX will");
        this.ess.getLogger().info(" skip the process until you rename or remove the backup folder.");
        this.ess.getLogger().info("#===========================================================================#");
        final int totalUserFiles = userFiles.length;
        this.ess.getLogger().info("Found ~" + totalUserFiles + " files under \"plugins/Essentials/userdata\"...");
        final AtomicInteger movedAccounts = new AtomicInteger(0);
        final AtomicInteger totalAccounts = new AtomicInteger(0);
        final long feedbackInterval = Math.min(15L, 1L + Math.round(2.1 * Math.log10(userFiles.length)));
        final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        final ScheduledFuture<?> feedbackTask = executor.scheduleWithFixedDelay(() -> this.ess.getLogger().info("Scanned " + totalAccounts.get() + "/" + totalUserFiles + " accounts; moved " + movedAccounts.get() + " accounts"), 5L, feedbackInterval, TimeUnit.SECONDS);
        for (final File file : userFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        totalAccounts.incrementAndGet();
                        config.load();
                        if (config.getKeys().size() <= 4) {
                            if (config.getBoolean("npc", false)) {
                                final BigDecimal money = config.getBigDecimal("money", null);
                                if (money != null && money.compareTo(this.ess.getSettings().getStartingBalance()) == 0) {
                                    if (config.getKeys().size() != 4 || config.hasProperty("last-account-name") || !config.hasProperty("mail")) {
                                        try {
                                            Files.move(file, new File(backupFolder, file.getName()));
                                            movedAccounts.incrementAndGet();
                                        }
                                        catch (final IOException e) {
                                            this.ess.getLogger().log(Level.SEVERE, "Error while moving NPC file", e);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        feedbackTask.cancel(false);
                        executor.shutdown();
                        throw ex;
                    }
                }
            }
        }
        feedbackTask.cancel(false);
        executor.shutdown();
        this.doneFile.setProperty("updatePurgeBrokenNpcAccounts", true);
        this.doneFile.save();
        this.ess.getLogger().info("#===========================================================================#");
        this.ess.getLogger().info(" EssentialsX has finished purging NPC accounts.");
        this.ess.getLogger().info("");
        this.ess.getLogger().info(" Deleted accounts: " + movedAccounts);
        this.ess.getLogger().info(" Total accounts processed: " + totalAccounts);
        this.ess.getLogger().info("");
        this.ess.getLogger().info(" Purged accounts have been backed up to");
        this.ess.getLogger().info(" \"plugins/Essentials/userdata-npc-backup\", and can be restored from there");
        this.ess.getLogger().info(" if needed. Please report any files which have been incorrectly deleted");
        this.ess.getLogger().info(" to us on GitHub:");
        this.ess.getLogger().info(" https://github.com/EssentialsX/Essentials/issues/new/choose");
        this.ess.getLogger().info("#===========================================================================#");
    }
    
    public void convertIgnoreList() {
        final Pattern pattern = Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");
        if (this.doneFile.getBoolean("updateUsersIgnoreListUUID", false)) {
            return;
        }
        this.ess.getLogger().info("Attempting to migrate ignore list to UUIDs");
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] userFiles = listFiles = userdataFolder.listFiles();
        for (final File file : listFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        config.load();
                        if (config.hasProperty("ignore")) {
                            final List<String> migratedIgnores = new ArrayList<String>();
                            for (final String name : Collections.synchronizedList((List<String>)config.getList("ignore", (Class<T>)String.class))) {
                                if (name == null) {
                                    continue;
                                }
                                if (pattern.matcher(name.trim()).matches()) {
                                    this.ess.getLogger().info("Detected already migrated ignore list!");
                                    return;
                                }
                                final User user = this.ess.getOfflineUser(name);
                                if (user == null || user.getBase() == null) {
                                    continue;
                                }
                                migratedIgnores.add(user.getBase().getUniqueId().toString());
                            }
                            config.removeProperty("ignore");
                            config.setProperty("ignore", migratedIgnores);
                            config.blockingSave();
                        }
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        throw ex;
                    }
                }
            }
        }
        this.doneFile.setProperty("updateUsersIgnoreListUUID", true);
        this.doneFile.save();
        this.ess.getLogger().info("Done converting ignore list.");
    }
    
    public void convertKits() {
        final Kits kits = this.ess.getKits();
        final EssentialsConfiguration config = kits.getRootConfig();
        if (this.doneFile.getBoolean("kitsyml", false)) {
            return;
        }
        this.ess.getLogger().info("Attempting to convert old kits in config.yml to new kits.yml");
        final CommentedConfigurationNode section = this.ess.getSettings().getKitSection();
        if (section == null) {
            this.ess.getLogger().info("No kits found to migrate.");
            return;
        }
        final Map<String, Object> legacyKits = ConfigurateUtil.getRawMap(section);
        for (final Map.Entry<String, Object> entry : legacyKits.entrySet()) {
            this.ess.getLogger().info("Converting " + entry.getKey());
            config.setRaw("kits." + entry.getKey(), entry.getValue());
        }
        config.save();
        this.doneFile.setProperty("kitsyml", true);
        this.doneFile.save();
        this.ess.getLogger().info("Done converting kits.");
    }
    
    private void moveMotdRulesToFile(final String name) {
        if (this.doneFile.getBoolean("move" + name + "ToFile", false)) {
            return;
        }
        try {
            final File file = new File(this.ess.getDataFolder(), name + ".txt");
            if (file.exists()) {
                return;
            }
            final File configFile = new File(this.ess.getDataFolder(), "config.yml");
            if (!configFile.exists()) {
                return;
            }
            final EssentialsConfiguration conf = new EssentialsConfiguration(configFile);
            conf.load();
            final List<String> lines = conf.getList(name, String.class);
            if (lines != null && !lines.isEmpty()) {
                if (!file.createNewFile()) {
                    throw new IOException("Failed to create file " + file);
                }
                final PrintWriter writer = new PrintWriter(file);
                for (final String line : lines) {
                    writer.println(line);
                }
                writer.close();
            }
            this.doneFile.setProperty("move" + name + "ToFile", true);
            this.doneFile.save();
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, AdventureUtil.miniToLegacy(I18n.tlLiteral("upgradingFilesError", new Object[0])), e);
        }
    }
    
    private void removeLinesFromConfig(final File file, final String regex, final String info) throws Exception {
        boolean needUpdate = false;
        final BufferedReader bReader = new BufferedReader(new FileReader(file));
        final File tempFile = File.createTempFile("essentialsupgrade", ".tmp.yml", this.ess.getDataFolder());
        final BufferedWriter bWriter = new BufferedWriter(new FileWriter(tempFile));
        while (true) {
            final String line = bReader.readLine();
            if (line == null) {
                break;
            }
            if (line.matches(regex)) {
                if (!needUpdate && info != null) {
                    bWriter.write(info, 0, info.length());
                    bWriter.newLine();
                }
                needUpdate = true;
            }
            else {
                if (line.endsWith("\r\n")) {
                    bWriter.write(line, 0, line.length() - 2);
                }
                else if (line.endsWith("\r") || line.endsWith("\n")) {
                    bWriter.write(line, 0, line.length() - 1);
                }
                else {
                    bWriter.write(line, 0, line.length());
                }
                bWriter.newLine();
            }
        }
        bReader.close();
        bWriter.close();
        if (needUpdate) {
            if (!file.renameTo(new File(file.getParentFile(), file.getName().concat("." + System.currentTimeMillis() + ".upgradebackup")))) {
                throw new Exception(I18n.tlLiteral("configFileMoveError", new Object[0]));
            }
            if (!tempFile.renameTo(file)) {
                throw new Exception(I18n.tlLiteral("configFileRenameError", new Object[0]));
            }
        }
        else {
            tempFile.delete();
        }
    }
    
    private void updateUsersPowerToolsFormat() {
        if (this.doneFile.getBoolean("updateUsersPowerToolsFormat", false)) {
            return;
        }
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] userFiles = listFiles = userdataFolder.listFiles();
        for (final File file : listFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        config.load();
                        if (config.hasProperty("powertools")) {
                            final Map<String, Object> powertools = ConfigurateUtil.getRawMap(config.getSection("powertools"));
                            if (!powertools.isEmpty()) {
                                for (final Map.Entry<String, Object> entry : powertools.entrySet()) {
                                    if (entry.getValue() instanceof String) {
                                        final List<String> temp = new ArrayList<String>();
                                        temp.add(entry.getValue());
                                        powertools.put(entry.getKey(), temp);
                                    }
                                }
                                config.setRaw("powertools", powertools);
                                config.blockingSave();
                            }
                        }
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        throw ex;
                    }
                }
            }
        }
        this.doneFile.setProperty("updateUsersPowerToolsFormat", true);
        this.doneFile.save();
    }
    
    private void updateUsersHomesFormat() {
        if (this.doneFile.getBoolean("updateUsersHomesFormat", false)) {
            return;
        }
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.exists() || !userdataFolder.isDirectory()) {
            return;
        }
        final File[] listFiles;
        final File[] userFiles = listFiles = userdataFolder.listFiles();
        for (final File file : listFiles) {
            if (file.isFile()) {
                if (file.getName().endsWith(".yml")) {
                    final EssentialsConfiguration config = new EssentialsConfiguration(file);
                    try {
                        config.load();
                        if (config.hasProperty("home") && config.hasProperty("home.default")) {
                            final String defworld = config.getString("home.default", null);
                            final Location defloc = this.getFakeLocation(config.getRootNode(), "home.worlds." + defworld);
                            if (defloc != null) {
                                config.setProperty("homes.home", defloc);
                            }
                            final Set<String> worlds = ConfigurateUtil.getKeys(config.getSection("home.worlds"));
                            if (!worlds.isEmpty()) {
                                for (final String world : worlds) {
                                    if (defworld.equalsIgnoreCase(world)) {
                                        continue;
                                    }
                                    final Location loc = this.getFakeLocation(config.getRootNode(), "home.worlds." + world);
                                    if (loc == null) {
                                        continue;
                                    }
                                    final String worldName = loc.getWorld().getName().toLowerCase(Locale.ENGLISH);
                                    config.setProperty("homes." + worldName, loc);
                                }
                                config.removeProperty("home");
                                config.blockingSave();
                            }
                        }
                    }
                    catch (final RuntimeException ex) {
                        this.ess.getLogger().log(Level.INFO, "File: " + file);
                        throw ex;
                    }
                }
            }
        }
        this.doneFile.setProperty("updateUsersHomesFormat", true);
        this.doneFile.save();
    }
    
    private void sanitizeAllUserFilenames() {
        if (this.doneFile.getBoolean("sanitizeAllUserFilenames", false)) {
            return;
        }
        final File usersFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!usersFolder.exists()) {
            return;
        }
        final File[] listFiles;
        final File[] listOfFiles = listFiles = usersFolder.listFiles();
        for (final File listOfFile : listFiles) {
            final String filename = listOfFile.getName();
            if (listOfFile.isFile()) {
                if (filename.endsWith(".yml")) {
                    final String sanitizedFilename = StringUtil.sanitizeFileName(filename.substring(0, filename.length() - 4)) + ".yml";
                    if (!sanitizedFilename.equals(filename)) {
                        final File tmpFile = new File(listOfFile.getParentFile(), sanitizedFilename + ".tmp");
                        final File newFile = new File(listOfFile.getParentFile(), sanitizedFilename);
                        if (!listOfFile.renameTo(tmpFile)) {
                            this.ess.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("userdataMoveError", filename, sanitizedFilename)));
                        }
                        else if (newFile.exists()) {
                            this.ess.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("duplicatedUserdata", filename, sanitizedFilename)));
                        }
                        else if (!tmpFile.renameTo(newFile)) {
                            this.ess.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("userdataMoveBackError", sanitizedFilename, sanitizedFilename)));
                        }
                    }
                }
            }
        }
        this.doneFile.setProperty("sanitizeAllUserFilenames", true);
        this.doneFile.save();
    }
    
    private World getFakeWorld(final String name) {
        final File bukkitDirectory = this.ess.getDataFolder().getParentFile().getParentFile();
        final File worldDirectory = new File(bukkitDirectory, name);
        if (worldDirectory.exists() && worldDirectory.isDirectory()) {
            return (World)new FakeWorld(worldDirectory.getName(), World.Environment.NORMAL);
        }
        return null;
    }
    
    public Location getFakeLocation(final CommentedConfigurationNode config, final String path) {
        final String worldName = config.getString(((path != null) ? (path + ".") : "") + "world");
        if (worldName == null || worldName.isEmpty()) {
            return null;
        }
        final World world = this.getFakeWorld(worldName);
        if (world == null) {
            return null;
        }
        return new Location(world, config.node(new Object[] { "x" }).getDouble(0.0), config.node(new Object[] { "y" }).getDouble(0.0), config.node(new Object[] { "z" }).getDouble(0.0), config.node(new Object[] { "yaw" }).getFloat(0.0f), config.node(new Object[] { "pitch" }).getFloat(0.0f));
    }
    
    private void deleteOldItemsCsv() {
        if (this.doneFile.getBoolean("deleteOldItemsCsv", false)) {
            return;
        }
        final File file = new File(this.ess.getDataFolder(), "items.csv");
        if (file.exists()) {
            try {
                final Set<BigInteger> oldconfigs = new HashSet<BigInteger>();
                oldconfigs.add(new BigInteger("66ec40b09ac167079f558d1099e39f10", 16));
                oldconfigs.add(new BigInteger("34284de1ead43b0bee2aae85e75c041d", 16));
                oldconfigs.add(new BigInteger("c33bc9b8ee003861611bbc2f48eb6f4f", 16));
                oldconfigs.add(new BigInteger("6ff17925430735129fc2a02f830c1daa", 16));
                final MessageDigest digest = ManagedFile.getDigest();
                final BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
                final byte[] buffer = new byte[1024];
                try (final DigestInputStream dis = new DigestInputStream(bis, digest)) {
                    while (dis.read(buffer) != -1) {}
                }
                final BigInteger hash = new BigInteger(1, digest.digest());
                if (oldconfigs.contains(hash) && !file.delete()) {
                    throw new IOException("Could not delete file " + file);
                }
                this.doneFile.setProperty("deleteOldItemsCsv", true);
                this.doneFile.save();
            }
            catch (final IOException ex) {
                this.ess.getLogger().log(Level.SEVERE, ex.getMessage(), ex);
            }
        }
    }
    
    private void updateSpawnsToNewSpawnsConfig() {
        if (this.doneFile.getBoolean("updateSpawnsToNewSpawnsConfig", false)) {
            return;
        }
        final File configFile = new File(this.ess.getDataFolder(), "spawn.yml");
        if (configFile.exists()) {
            final EssentialsConfiguration config = new EssentialsConfiguration(configFile);
            try {
                config.load();
                if (!config.hasProperty("spawns")) {
                    for (final Map.Entry<String, CommentedConfigurationNode> entry : config.getMap().entrySet()) {
                        final Location loc = this.getFakeLocation(entry.getValue(), entry.getKey());
                        config.setProperty(entry.getKey(), loc);
                    }
                    if (!configFile.renameTo(new File(this.ess.getDataFolder(), "spawn.yml.old"))) {
                        throw new Exception(I18n.tlLiteral("fileRenameError", "spawn.yml"));
                    }
                    config.blockingSave();
                }
            }
            catch (final Exception ex) {
                this.ess.getLogger().log(Level.SEVERE, ex.getMessage(), ex);
            }
        }
        this.doneFile.setProperty("updateSpawnsToNewSpawnsConfig", true);
        this.doneFile.save();
    }
    
    private void updateJailsToNewJailsConfig() {
        if (this.doneFile.getBoolean("updateJailsToNewJailsConfig", false)) {
            return;
        }
        final File configFile = new File(this.ess.getDataFolder(), "jail.yml");
        if (configFile.exists()) {
            final EssentialsConfiguration config = new EssentialsConfiguration(configFile);
            try {
                config.load();
                if (!config.hasProperty("jails")) {
                    for (final Map.Entry<String, CommentedConfigurationNode> entry : config.getMap().entrySet()) {
                        final Location loc = this.getFakeLocation(entry.getValue(), entry.getKey());
                        config.setProperty(entry.getKey(), loc);
                    }
                    if (!configFile.renameTo(new File(this.ess.getDataFolder(), "jail.yml.old"))) {
                        throw new Exception(I18n.tlLiteral("fileRenameError", "jail.yml"));
                    }
                    config.blockingSave();
                }
            }
            catch (final Exception ex) {
                this.ess.getLogger().log(Level.SEVERE, ex.getMessage(), ex);
            }
        }
        this.doneFile.setProperty("updateJailsToNewJailsConfig", true);
        this.doneFile.save();
    }
    
    private void warnMetrics() {
        if (this.doneFile.getBoolean("warnMetrics", false)) {
            return;
        }
        this.doneFile.setProperty("warnMetrics", true);
        this.doneFile.save();
    }
    
    private void uuidFileChange() {
        if (this.doneFile.getBoolean("uuidFileChange", false)) {
            return;
        }
        final Boolean ignoreUFCache = this.doneFile.getBoolean("ignore-userfiles-cache", false);
        final File userdir = new File(this.ess.getDataFolder(), "userdata");
        if (!userdir.exists()) {
            return;
        }
        int countFiles = 0;
        int countReqFiles = 0;
        for (final String string : userdir.list()) {
            if (string.endsWith(".yml")) {
                if (string.length() >= 5) {
                    ++countFiles;
                    final String name = string.substring(0, string.length() - 4);
                    UUID uuid = null;
                    try {
                        uuid = UUID.fromString(name);
                    }
                    catch (final IllegalArgumentException ex) {
                        ++countReqFiles;
                    }
                    if (countFiles > 100) {
                        break;
                    }
                }
            }
        }
        if (countReqFiles < 1) {
            return;
        }
        this.ess.getLogger().info("#### Starting Essentials UUID userdata conversion in a few seconds. ####");
        this.ess.getLogger().info("We recommend you take a backup of your server before upgrading from the old username system.");
        try {
            Thread.sleep(15000L);
        }
        catch (final InterruptedException ex2) {}
        uuidFileConvert(this.ess, ignoreUFCache);
        this.doneFile.setProperty("uuidFileChange", true);
        this.doneFile.save();
    }
    
    public void banFormatChange() {
        if (this.doneFile.getBoolean("banFormatChange", false)) {
            return;
        }
        this.ess.getLogger().info("Starting Essentials ban format conversion");
        final File userdir = new File(this.ess.getDataFolder(), "userdata");
        if (!userdir.exists()) {
            return;
        }
        int countFiles = 0;
        this.ess.getLogger().info("Found " + userdir.list().length + " files to convert...");
        for (final String string : userdir.list()) {
            if (string.endsWith(".yml")) {
                if (string.length() >= 5) {
                    final int showProgress = countFiles % 250;
                    if (showProgress == 0) {
                        this.ess.getLogger().info("Converted " + countFiles + "/" + userdir.list().length);
                    }
                    ++countFiles;
                    final File pFile = new File(userdir, string);
                    final EssentialsConfiguration conf = new EssentialsConfiguration(pFile);
                    conf.load();
                    String banReason;
                    if (conf.hasProperty("ban.reason")) {
                        banReason = conf.getString("ban.reason", null);
                    }
                    else {
                        banReason = null;
                    }
                    final String playerName = conf.getString("lastAccountName", null);
                    if (playerName != null && playerName.length() > 1 && banReason != null && banReason.length() > 1) {
                        long banTimeout;
                        try {
                            if (conf.hasProperty("ban.timeout")) {
                                banTimeout = Long.parseLong(conf.getString("ban.timeout", null));
                            }
                            else {
                                banTimeout = 0L;
                            }
                        }
                        catch (final NumberFormatException n) {
                            banTimeout = 0L;
                        }
                        if (BanLookup.isBanned(this.ess, playerName)) {
                            this.updateBan(playerName, banReason, banTimeout);
                        }
                    }
                    conf.removeProperty("ban");
                    conf.save();
                }
            }
        }
        this.doneFile.setProperty("banFormatChange", true);
        this.doneFile.save();
        this.ess.getLogger().info("Ban format update complete.");
    }
    
    private void updateBan(final String playerName, final String banReason, final Long banTimeout) {
        Bukkit.getBanList(BanList.Type.NAME).addBan(playerName, banReason, (banTimeout == 0L) ? null : new Date(banTimeout), "Console");
    }
    
    public void generateUidCache() {
        if (this.doneFile.getBoolean("newUidCacheBuilt", false)) {
            return;
        }
        final File usermapFile = new File(this.ess.getDataFolder(), "usermap.bin");
        final File uidsFile = new File(this.ess.getDataFolder(), "uuids.bin");
        final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
        if (!userdataFolder.isDirectory() || usermapFile.exists() || uidsFile.exists()) {
            this.ess.getLogger().warning("Missing userdata folder, aborting");
            this.doneFile.setProperty("newUidCacheBuilt", true);
            this.doneFile.save();
            return;
        }
        try {
            if (!usermapFile.createNewFile() || !uidsFile.createNewFile()) {
                this.ess.getLogger().warning("Couldn't create usermap.bin or uuids.bin, aborting");
                return;
            }
            final Map<UUID, Long> uuids = new HashMap<UUID, Long>();
            final Map<String, UUID> nameToUuidMap = new HashMap<String, UUID>();
            final File[] files = userdataFolder.listFiles(EssentialsUpgrade.YML_FILTER);
            if (files != null) {
                for (final File file : files) {
                    Label_0557: {
                        try {
                            final String fileName = file.getName();
                            final UUID uuid = UUID.fromString(fileName.substring(0, fileName.length() - 4));
                            final EssentialsConfiguration config = new EssentialsConfiguration(file);
                            config.load();
                            String name = config.getString("last-account-name", null);
                            name = (this.ess.getSettings().isSafeUsermap() ? StringUtil.safeString(name) : name);
                            final long time = config.getLong("timestamps.logout", 0L);
                            if (name != null) {
                                if (nameToUuidMap.containsKey(name)) {
                                    final UUID oldUuid = nameToUuidMap.get(name);
                                    if (oldUuid.version() >= uuid.version() && (oldUuid.version() != uuid.version() || uuids.get(oldUuid) >= time)) {
                                        this.ess.getLogger().warning("Found UUID for " + name + ": " + uuid + " (old: " + oldUuid + "). Skipping.");
                                        break Label_0557;
                                    }
                                    this.ess.getLogger().warning("New UUID found for " + name + ": " + uuid + " (old: " + oldUuid + "). Replacing.");
                                    uuids.remove(oldUuid);
                                }
                                uuids.put(uuid, time);
                                nameToUuidMap.put(name, uuid);
                            }
                        }
                        catch (final IllegalArgumentException | IndexOutOfBoundsException ex) {}
                    }
                }
            }
            if (!nameToUuidMap.isEmpty()) {
                ModernUUIDCache.writeNameUuidMap(usermapFile, nameToUuidMap);
            }
            if (!uuids.isEmpty()) {
                ModernUUIDCache.writeUuidCache(uidsFile, uuids.keySet());
            }
            this.doneFile.setProperty("newUidCacheBuilt", true);
            this.doneFile.save();
        }
        catch (final IOException e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while generating initial uuids/names cache", e);
        }
    }
    
    public void upgradeLang() {
        if (this.doneFile.getBoolean("updateLegacyToAdventure", false)) {
            return;
        }
        this.ess.getLogger().log(Level.WARNING, "Beginning Adventure locale file conversion.");
        try {
            final File dataFolder = this.ess.getDataFolder();
            if (!dataFolder.exists() || !dataFolder.isDirectory()) {
                return;
            }
            final File backDir = new File(dataFolder, "msg-backups-" + System.currentTimeMillis());
            if (backDir.exists() || !backDir.mkdir()) {
                this.ess.getLogger().log(Level.SEVERE, "Unable to make msg-backups dir?!");
                return;
            }
            final File messagesDir = new File(dataFolder, "messages");
            messagesDir.mkdir();
            final File[] files = dataFolder.listFiles();
            boolean isThereAtLeastOneBackup = false;
            if (files != null) {
                for (final File file : files) {
                    if (file.getName().endsWith(".properties")) {
                        final File newFile = new File(messagesDir, file.getName());
                        final File backup = new File(backDir, file.getName());
                        Files.move(file, backup);
                        isThereAtLeastOneBackup = true;
                        final OrderedProperties properties = new OrderedProperties();
                        properties.load(Files.newReader(backup, Charsets.UTF_8));
                        for (final String key : properties.stringPropertyNames()) {
                            final String value = properties.getProperty(key);
                            properties.setProperty(key, AdventureUtil.legacyToMini(AdventureUtil.miniMessage().escapeTags(value), true));
                        }
                        properties.store(Files.newWriter(newFile, Charsets.UTF_8), null);
                    }
                }
            }
            if (!isThereAtLeastOneBackup) {
                backDir.delete();
            }
            this.doneFile.setProperty("updateLegacyToAdventure", true);
            this.doneFile.save();
        }
        catch (final Throwable e) {
            this.ess.getLogger().log(Level.SEVERE, "Error while upgrading custom locales", e);
        }
    }
    
    public void beforeSettings() {
        if (!this.ess.getDataFolder().exists()) {
            this.ess.getDataFolder().mkdirs();
        }
        this.moveMotdRulesToFile("motd");
        this.moveMotdRulesToFile("rules");
    }
    
    public void preModules() {
        this.generateUidCache();
    }
    
    public void afterSettings() {
        this.sanitizeAllUserFilenames();
        this.updateUsersPowerToolsFormat();
        this.updateUsersHomesFormat();
        this.deleteOldItemsCsv();
        this.updateSpawnsToNewSpawnsConfig();
        this.updateJailsToNewJailsConfig();
        this.uuidFileChange();
        this.banFormatChange();
        this.warnMetrics();
        this.convertIgnoreList();
        this.convertStupidCamelCaseUserdataKeys();
        this.convertMailList();
        this.purgeBrokenNpcAccounts();
        this.updateRandomTeleport();
    }
    
    static {
        YML_FILTER = (pathname -> pathname.isFile() && pathname.getName().endsWith(".yml"));
        PATTERN_CONFIG_UUID = Pattern.compile("(?mi)^uuid:\\s*([0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12})\\s*$");
        PATTERN_CONFIG_NAME = Pattern.compile("(?mi)^lastAccountName:\\s*[\"']?(\\w+)[\"']?\\s*$");
    }
}
