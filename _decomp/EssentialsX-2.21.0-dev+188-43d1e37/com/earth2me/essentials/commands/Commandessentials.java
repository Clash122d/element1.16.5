// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.google.common.collect.ImmutableMap;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Arrays;
import com.earth2me.essentials.utils.RegistryUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.generator.WorldInfo;
import com.google.common.collect.Lists;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import org.bukkit.plugin.PluginManager;
import com.earth2me.essentials.libs.kyori.adventure.text.format.TextColor;
import com.earth2me.essentials.libs.kyori.adventure.text.format.NamedTextColor;
import java.util.Set;
import java.util.logging.Level;
import com.earth2me.essentials.EssentialsUpgrade;
import java.io.File;
import java.util.HashSet;
import com.earth2me.essentials.userstorage.ModernUserMap;
import org.bukkit.Location;
import net.ess3.api.TranslatableException;
import java.util.UUID;
import com.earth2me.essentials.utils.FloatUtil;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.IEssentials;
import java.util.function.Supplier;
import java.util.Objects;
import com.earth2me.essentials.User;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.PluginDescriptionFile;
import com.earth2me.essentials.economy.EconomyLayer;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.utils.CommandMapUtil;
import java.nio.file.Paths;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import org.bukkit.command.Command;
import java.util.HashMap;
import net.ess3.provider.KnownCommandsProvider;
import com.earth2me.essentials.utils.PasteUtil;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonNull;
import java.util.Comparator;
import java.util.Locale;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.plugin.Plugin;
import java.util.ArrayList;
import com.google.gson.JsonArray;
import com.earth2me.essentials.economy.EconomyLayers;
import com.earth2me.essentials.utils.DateUtil;
import java.lang.management.ManagementFactory;
import com.earth2me.essentials.utils.VersionUtil;
import net.ess3.provider.OnlineModeProvider;
import org.bukkit.Bukkit;
import com.google.gson.JsonElement;
import java.time.Instant;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.entity.Player;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import java.util.List;
import org.bukkit.Sound;

public class Commandessentials extends EssentialsCommand
{
    private static final Sound NOTE_HARP;
    private static final Sound MOO_SOUND;
    private static final String HOMES_USAGE = "/<command> homes (fix | delete [world])";
    private static final String NYAN_TUNE = "1D#,1E,2F#,,2A#,1E,1D#,1E,2F#,2B,2D#,2E,2D#,2A#,2B,,2F#,,1D#,1E,2F#,2B,2C#,2A#,2B,2C#,2E,2D#,2E,2C#,,2F#,,2G#,,1D,1D#,,1C#,1D,1C#,1B,,1B,,1C#,,1D,,1D,1C#,1B,1C#,1D#,2F#,2G#,1D#,2F#,1C#,1D#,1B,1C#,1B,1D#,,2F#,,2G#,1D#,2F#,1C#,1D#,1B,1D,1D#,1D,1C#,1B,1C#,1D,,1B,1C#,1D#,2F#,1C#,1D,1C#,1B,1C#,,1B,,1C#,,2F#,,2G#,,1D,1D#,,1C#,1D,1C#,1B,,1B,,1C#,,1D,,1D,1C#,1B,1C#,1D#,2F#,2G#,1D#,2F#,1C#,1D#,1B,1C#,1B,1D#,,2F#,,2G#,1D#,2F#,1C#,1D#,1B,1D,1D#,1D,1C#,1B,1C#,1D,,1B,1C#,1D#,2F#,1C#,1D,1C#,1B,1C#,,1B,,1B,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1B,,";
    private static final String[] CONSOLE_MOO;
    private static final String[] PLAYER_MOO;
    private static final List<String> versionPlugins;
    private static final List<String> officialPlugins;
    private static final List<String> warnPlugins;
    private transient TuneRunnable currentTune;
    
    public Commandessentials() {
        super("essentials");
        this.currentTune = null;
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length == 0) {
            this.showUsage(sender);
        }
        final String s = args[0];
        switch (s) {
            case "debug":
            case "verbose": {
                this.runDebug(server, sender, commandLabel, args);
                break;
            }
            case "ver":
            case "version": {
                this.runVersion(server, sender, commandLabel, args);
                break;
            }
            case "cmd":
            case "commands": {
                this.runCommands(server, sender, commandLabel, args);
                break;
            }
            case "dump": {
                this.runDump(server, sender, commandLabel, args);
                break;
            }
            case "reload": {
                this.runReload(server, sender, commandLabel, args);
                break;
            }
            case "reset": {
                this.runReset(server, sender, commandLabel, args);
                break;
            }
            case "cleanup": {
                this.runCleanup(server, sender, commandLabel, args);
                break;
            }
            case "homes": {
                this.runHomes(server, sender, commandLabel, args);
                break;
            }
            case "usermap": {
                this.runUserMap(sender, args);
                break;
            }
            case "itemtest": {
                this.runItemTest(server, sender, commandLabel, args);
                break;
            }
            case "nya":
            case "nyan": {
                this.runNya(server, sender, commandLabel, args);
                break;
            }
            case "moo": {
                this.runMoo(server, sender, commandLabel, args);
                break;
            }
            default: {
                this.showUsage(sender);
                break;
            }
        }
    }
    
    public void runItemTest(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (!sender.isAuthorized("essentials.itemtest") || args.length < 2 || !sender.isPlayer()) {
            return;
        }
        final Player player = sender.getPlayer();
        assert player != null;
        final String s = args[1];
        switch (s) {
            case "slot": {
                if (args.length < 3) {
                    return;
                }
                player.getInventory().setItem(Integer.parseInt(args[2]), new ItemStack(Material.DIRT));
                break;
            }
            case "overfill": {
                sender.sendMessage(Inventories.addItem(player, 42, false, new ItemStack(Material.DIAMOND_SWORD, 1), new ItemStack(Material.DIRT, 32), new ItemStack(Material.DIRT, 32)).toString());
                break;
            }
            case "overfill2": {
                if (args.length < 4) {
                    return;
                }
                final boolean armor = Boolean.parseBoolean(args[2]);
                final boolean add = Boolean.parseBoolean(args[3]);
                final ItemStack[] items = { new ItemStack(Material.DIAMOND_SWORD, 1), new ItemStack(Material.DIRT, 32), new ItemStack(Material.DIRT, 32), new ItemStack(Material.DIAMOND_HELMET, 4), new ItemStack(Material.CHAINMAIL_LEGGINGS, 1) };
                if (Inventories.hasSpace(player, 0, armor, items)) {
                    if (add) {
                        sender.sendMessage(Inventories.addItem(player, 0, armor, items).toString());
                    }
                    sender.sendMessage("SO MUCH SPACE!");
                    break;
                }
                sender.sendMessage("No space!");
                break;
            }
            case "remove": {
                if (args.length < 3) {
                    return;
                }
                Inventories.removeItemExact(player, new ItemStack(Material.PUMPKIN, 1), Boolean.parseBoolean(args[2]));
                break;
            }
        }
    }
    
    private void showUsage(final CommandSource sender) throws Exception {
        throw new NotEnoughArgumentsException();
    }
    
    private void runCommands(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (this.ess.getAlternativeCommandsHandler().disabledCommands().size() == 0) {
            sender.sendTl("blockListEmpty", new Object[0]);
            return;
        }
        sender.sendTl("blockList", new Object[0]);
        for (final Map.Entry<String, String> entry : this.ess.getAlternativeCommandsHandler().disabledCommands().entrySet()) {
            sender.sendMessage(entry.getKey() + " => " + entry.getValue());
        }
    }
    
    private void runDump(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        sender.sendTl("dumpCreating", new Object[0]);
        final JsonObject dump = new JsonObject();
        final JsonObject meta = new JsonObject();
        meta.addProperty("timestamp", (Number)Instant.now().toEpochMilli());
        meta.addProperty("sender", (sender.getPlayer() != null) ? sender.getPlayer().getName() : null);
        meta.addProperty("senderUuid", (sender.getPlayer() != null) ? sender.getPlayer().getUniqueId().toString() : null);
        dump.add("meta", (JsonElement)meta);
        final JsonObject serverData = new JsonObject();
        serverData.addProperty("bukkit-version", Bukkit.getBukkitVersion());
        serverData.addProperty("server-version", Bukkit.getVersion());
        serverData.addProperty("server-brand", Bukkit.getName());
        serverData.addProperty("online-mode", this.ess.provider(OnlineModeProvider.class).getOnlineModeString());
        final JsonObject supportStatus = new JsonObject();
        final VersionUtil.SupportStatus status = VersionUtil.getServerSupportStatus();
        supportStatus.addProperty("status", status.name());
        supportStatus.addProperty("supported", Boolean.valueOf(status.isSupported()));
        supportStatus.addProperty("trigger", VersionUtil.getSupportStatusClass());
        serverData.add("support-status", (JsonElement)supportStatus);
        dump.add("server-data", (JsonElement)serverData);
        final JsonObject environment = new JsonObject();
        environment.addProperty("java-version", System.getProperty("java.version"));
        environment.addProperty("operating-system", System.getProperty("os.name"));
        environment.addProperty("uptime", DateUtil.formatDateDiff(ManagementFactory.getRuntimeMXBean().getStartTime()));
        environment.addProperty("allocated-memory", Runtime.getRuntime().totalMemory() / 1024L / 1024L + "MB");
        dump.add("environment", (JsonElement)environment);
        final JsonObject essData = new JsonObject();
        essData.addProperty("version", this.ess.getDescription().getVersion());
        final JsonObject updateData = new JsonObject();
        updateData.addProperty("id", this.ess.getUpdateChecker().getVersionIdentifier());
        updateData.addProperty("branch", this.ess.getUpdateChecker().getVersionBranch());
        updateData.addProperty("dev", Boolean.valueOf(this.ess.getUpdateChecker().isDevBuild()));
        essData.add("update-data", (JsonElement)updateData);
        final JsonObject econLayer = new JsonObject();
        econLayer.addProperty("enabled", Boolean.valueOf(!this.ess.getSettings().isEcoDisabled()));
        econLayer.addProperty("selected-layer", Boolean.valueOf(EconomyLayers.isLayerSelected()));
        final EconomyLayer layer = EconomyLayers.getSelectedLayer();
        econLayer.addProperty("name", (layer == null) ? "null" : layer.getName());
        econLayer.addProperty("layer-version", (layer == null) ? "null" : layer.getPluginVersion());
        econLayer.addProperty("backend-name", (layer == null) ? "null" : layer.getBackendName());
        essData.add("economy-layer", (JsonElement)econLayer);
        final JsonArray addons = new JsonArray();
        final JsonArray plugins = new JsonArray();
        final ArrayList<Plugin> alphabetical = new ArrayList<Plugin>();
        Collections.addAll(alphabetical, Bukkit.getPluginManager().getPlugins());
        alphabetical.sort(Comparator.comparing(o -> o.getName().toUpperCase(Locale.ENGLISH)));
        for (final Plugin plugin : alphabetical) {
            final JsonObject pluginData = new JsonObject();
            final PluginDescriptionFile info = plugin.getDescription();
            final String name = info.getName();
            pluginData.addProperty("name", name);
            pluginData.addProperty("version", info.getVersion());
            pluginData.addProperty("description", info.getDescription());
            pluginData.addProperty("main", info.getMain());
            pluginData.addProperty("enabled", Boolean.valueOf(plugin.isEnabled()));
            pluginData.addProperty("official", Boolean.valueOf(plugin == this.ess || Commandessentials.officialPlugins.contains(name)));
            pluginData.addProperty("unsupported", Boolean.valueOf(Commandessentials.warnPlugins.contains(name)));
            final JsonArray authors = new JsonArray();
            for (final String author : info.getAuthors()) {
                authors.add((JsonElement)((author == null) ? JsonNull.INSTANCE : new JsonPrimitive(author)));
            }
            pluginData.add("authors", (JsonElement)authors);
            if (name.startsWith("Essentials") && !name.equals("Essentials")) {
                addons.add((JsonElement)pluginData);
            }
            plugins.add((JsonElement)pluginData);
        }
        essData.add("addons", (JsonElement)addons);
        dump.add("ess-data", (JsonElement)essData);
        dump.add("plugins", (JsonElement)plugins);
        final List<PasteUtil.PasteFile> files = new ArrayList<PasteUtil.PasteFile>();
        files.add(new PasteUtil.PasteFile("dump.json", dump.toString()));
        final Plugin essDiscord = Bukkit.getPluginManager().getPlugin("EssentialsDiscord");
        final Plugin essDiscordLink = Bukkit.getPluginManager().getPlugin("EssentialsDiscordLink");
        final Plugin essSpawn = Bukkit.getPluginManager().getPlugin("EssentialsSpawn");
        final Map<String, Command> knownCommandsCopy = new HashMap<String, Command>(this.ess.provider(KnownCommandsProvider.class).getKnownCommands());
        final Map<String, String> disabledCommandsCopy = new HashMap<String, String>(this.ess.getAlternativeCommandsHandler().disabledCommands());
        this.ess.runTaskAsynchronously(() -> {
            boolean config = false;
            boolean discord = false;
            boolean kits = false;
            boolean log = false;
            boolean worth = false;
            boolean tpr = false;
            boolean spawns = false;
            boolean commands = false;
            final int length = args.length;
            int i = 0;
            while (i < length) {
                final String arg = args[i];
                if (arg.equals("*") || arg.equalsIgnoreCase("all")) {
                    config = true;
                    discord = true;
                    kits = true;
                    log = true;
                    worth = true;
                    tpr = true;
                    spawns = true;
                    commands = true;
                    break;
                }
                else {
                    if (arg.equalsIgnoreCase("config")) {
                        config = true;
                    }
                    else if (arg.equalsIgnoreCase("discord")) {
                        discord = true;
                    }
                    else if (arg.equalsIgnoreCase("kits")) {
                        kits = true;
                    }
                    else if (arg.equalsIgnoreCase("log")) {
                        log = true;
                    }
                    else if (arg.equalsIgnoreCase("worth")) {
                        worth = true;
                    }
                    else if (arg.equalsIgnoreCase("tpr")) {
                        tpr = true;
                    }
                    else if (arg.equalsIgnoreCase("spawns")) {
                        spawns = true;
                    }
                    else if (arg.equalsIgnoreCase("commands")) {
                        commands = true;
                    }
                    ++i;
                }
            }
            if (config) {
                try {
                    new PasteUtil.PasteFile("config.yml", new String(Files.readAllBytes(this.ess.getSettings().getConfigFile().toPath()), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile;
                    files.add(pasteFile);
                }
                catch (final IOException e) {
                    sender.sendTl("dumpErrorUpload", "config.yml", e.getMessage());
                }
            }
            if (discord && essDiscord != null) {
                try {
                    new PasteUtil.PasteFile("discord-config.yml", new String(Files.readAllBytes(essDiscord.getDataFolder().toPath().resolve("config.yml")), StandardCharsets.UTF_8).replaceAll("[A-Za-z\\d]{24}\\.[\\w-]{6}\\.[\\w-]{27}", "<censored token>"));
                    final PasteUtil.PasteFile pasteFile2;
                    files.add(pasteFile2);
                }
                catch (final IOException e2) {
                    sender.sendTl("dumpErrorUpload", "discord-config.yml", e2.getMessage());
                }
                if (essDiscordLink != null) {
                    try {
                        new PasteUtil.PasteFile("discord-link-config.yml", new String(Files.readAllBytes(essDiscordLink.getDataFolder().toPath().resolve("config.yml")), StandardCharsets.UTF_8));
                        final PasteUtil.PasteFile pasteFile3;
                        files.add(pasteFile3);
                    }
                    catch (final IOException e3) {
                        sender.sendTl("dumpErrorUpload", "discord-link-config.yml", e3.getMessage());
                    }
                }
            }
            if (kits) {
                try {
                    new PasteUtil.PasteFile("kits.yml", new String(Files.readAllBytes(this.ess.getKits().getFile().toPath()), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile4;
                    files.add(pasteFile4);
                }
                catch (final IOException e4) {
                    sender.sendTl("dumpErrorUpload", "kits.yml", e4.getMessage());
                }
            }
            if (log) {
                try {
                    new(com.earth2me.essentials.utils.PasteUtil.PasteFile.class)();
                    new String(Files.readAllBytes(Paths.get("logs", "latest.log")), StandardCharsets.UTF_8);
                    final String s;
                    final String name2;
                    new PasteUtil.PasteFile(name2, s.replaceAll("(?m)^\\[\\d\\d:\\d\\d:\\d\\d] \\[.+/(?:DEBUG|TRACE)]: .+\\s(?:[A-Za-z.]+:.+\\s(?:\\t.+\\s)*)?\\s*(?:\"[A-Za-z]+\" : .+[\\s}\\]]+)*", "").replaceAll("(?:[0-9]{1,3}\\.){3}[0-9]{1,3}", "<censored ip address>"));
                    final PasteUtil.PasteFile pasteFile5;
                    files.add(pasteFile5);
                }
                catch (final IOException e5) {
                    sender.sendTl("dumpErrorUpload", "latest.log", e5.getMessage());
                }
            }
            if (worth) {
                try {
                    new PasteUtil.PasteFile("worth.yml", new String(Files.readAllBytes(this.ess.getWorth().getFile().toPath()), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile6;
                    files.add(pasteFile6);
                }
                catch (final IOException e6) {
                    sender.sendTl("dumpErrorUpload", "worth.yml", e6.getMessage());
                }
            }
            if (tpr) {
                try {
                    new PasteUtil.PasteFile("tpr.yml", new String(Files.readAllBytes(this.ess.getRandomTeleport().getFile().toPath()), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile7;
                    files.add(pasteFile7);
                }
                catch (final IOException e7) {
                    sender.sendTl("dumpErrorUpload", "tpr.yml", e7.getMessage());
                }
            }
            if (spawns && essSpawn != null) {
                try {
                    new PasteUtil.PasteFile("spawn.yml", new String(Files.readAllBytes(this.ess.getDataFolder().toPath().resolve("spawn.yml")), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile8;
                    files.add(pasteFile8);
                }
                catch (final IOException e8) {
                    sender.sendTl("dumpErrorUpload", "spawn.yml", e8.getMessage());
                }
            }
            if (commands) {
                try {
                    new PasteUtil.PasteFile("commands.yml", new String(Files.readAllBytes(Paths.get("commands.yml", new String[0])), StandardCharsets.UTF_8));
                    final PasteUtil.PasteFile pasteFile9;
                    files.add(pasteFile9);
                    files.add(new PasteUtil.PasteFile("commandmap.json", CommandMapUtil.toJsonPretty(this.ess, knownCommandsCopy)));
                    files.add(new PasteUtil.PasteFile("commandoverride.json", disabledCommandsCopy.toString()));
                }
                catch (final IOException e9) {
                    sender.sendTl("dumpErrorUpload", "commands.yml", e9.getMessage());
                }
            }
            final CompletableFuture<PasteUtil.PasteResult> future = PasteUtil.createPaste(files);
            future.thenAccept(result -> {
                if (result != null) {
                    final String dumpUrl = "https://essentialsx.net/dump.html?bytebin=" + result.getPasteId();
                    sender.sendTl("dumpUrl", dumpUrl);
                    if (sender.isPlayer()) {
                        this.ess.getLogger().info(AdventureUtil.miniToLegacy(I18n.tlLiteral("dumpConsoleUrl", dumpUrl)));
                    }
                }
                files.clear();
                return;
            });
            future.exceptionally(throwable -> {
                sender.sendTl("dumpError", throwable.getMessage());
                return null;
            });
        });
    }
    
    private void runReset(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            throw new Exception("/<command> reset <player>");
        }
        final User user = this.getPlayer(server, args, 1, true, true);
        user.reset();
        sender.sendMessage("Reset Essentials userdata for player: " + user.getDisplayName());
    }
    
    private void runDebug(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.ess.getSettings().setDebug(!this.ess.getSettings().isDebug());
        sender.sendMessage("Essentials " + this.ess.getDescription().getVersion() + " debug mode " + (this.ess.getSettings().isDebug() ? "enabled" : "disabled"));
    }
    
    private void runReload(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        this.ess.reload();
        sender.sendTl("essentialsReload", this.ess.getDescription().getVersion());
    }
    
    private void runNya(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (this.currentTune != null) {
            this.currentTune.cancel();
        }
        final String tuneStr = "1D#,1E,2F#,,2A#,1E,1D#,1E,2F#,2B,2D#,2E,2D#,2A#,2B,,2F#,,1D#,1E,2F#,2B,2C#,2A#,2B,2C#,2E,2D#,2E,2C#,,2F#,,2G#,,1D,1D#,,1C#,1D,1C#,1B,,1B,,1C#,,1D,,1D,1C#,1B,1C#,1D#,2F#,2G#,1D#,2F#,1C#,1D#,1B,1C#,1B,1D#,,2F#,,2G#,1D#,2F#,1C#,1D#,1B,1D,1D#,1D,1C#,1B,1C#,1D,,1B,1C#,1D#,2F#,1C#,1D,1C#,1B,1C#,,1B,,1C#,,2F#,,2G#,,1D,1D#,,1C#,1D,1C#,1B,,1B,,1C#,,1D,,1D,1C#,1B,1C#,1D#,2F#,2G#,1D#,2F#,1C#,1D#,1B,1C#,1B,1D#,,2F#,,2G#,1D#,2F#,1C#,1D#,1B,1D,1D#,1D,1C#,1B,1C#,1D,,1B,1C#,1D#,2F#,1C#,1D,1C#,1B,1C#,,1B,,1B,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1A#,,1B,,1F#,1G#,1B,,1F#,1G#,1B,1C#,1D#,1B,1E,1D#,1E,2F#,1B,,1B,,1F#,1G#,1B,1F#,1E,1D#,1C#,1B,,,,1F#,1B,,1F#,1G#,1B,,1F#,1G#,1B,1B,1C#,1D#,1B,1F#,1G#,1F#,1B,,1B,1A#,1B,1F#,1G#,1B,1E,1D#,1E,2F#,1B,,1B,,";
        final Sound note_HARP = Commandessentials.NOTE_HARP;
        final IEssentials ess = this.ess;
        Objects.requireNonNull(ess);
        (this.currentTune = new TuneRunnable(tuneStr, note_HARP, (Supplier<Collection<Player>>)ess::getOnlinePlayers)).runTaskTimer((Plugin)this.ess, 20L, 2L);
    }
    
    private void runMoo(final Server server, final CommandSource sender, final String command, final String[] args) {
        if (args.length == 2 && args[1].equals("moo")) {
            for (final String s : Commandessentials.CONSOLE_MOO) {
                this.ess.getLogger().info(s);
            }
            for (final Player player : this.ess.getOnlinePlayers()) {
                player.sendMessage(Commandessentials.PLAYER_MOO);
                player.playSound(player.getLocation(), Commandessentials.MOO_SOUND, 1.0f, 1.0f);
            }
        }
        else if (sender.isPlayer()) {
            sender.getSender().sendMessage(Commandessentials.PLAYER_MOO);
            final Player player2 = sender.getPlayer();
            player2.playSound(player2.getLocation(), Commandessentials.MOO_SOUND, 1.0f, 1.0f);
        }
        else {
            sender.getSender().sendMessage(Commandessentials.CONSOLE_MOO);
        }
    }
    
    private void runCleanup(final Server server, final CommandSource sender, final String command, final String[] args) throws Exception {
        if (args.length < 2 || !NumberUtil.isInt(args[1])) {
            sender.sendMessage("This sub-command will delete users who haven't logged in in the last <days> days.");
            sender.sendMessage("Optional parameters define the minimum amount required to prevent deletion.");
            sender.sendMessage("Unless you define larger default values, this command will ignore people who have more than 0 money/homes.");
            throw new Exception("/<command> cleanup <days> [money] [homes]");
        }
        sender.sendTl("cleaning", new Object[0]);
        final long daysArg = Long.parseLong(args[1]);
        final double moneyArg = (args.length >= 3) ? FloatUtil.parseDouble(args[2].replaceAll("[^0-9.]", "")) : 0.0;
        final int homesArg = (args.length >= 4 && NumberUtil.isInt(args[3])) ? Integer.parseInt(args[3]) : 0;
        this.ess.runTaskAsynchronously(() -> {
            final long currTime = System.currentTimeMillis();
            this.ess.getUsers().getAllUserUUIDs().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final UUID u = iterator.next();
                final User user = this.ess.getUsers().loadUncachedUser(u);
                if (user == null) {
                    continue;
                }
                else {
                    long lastLog = user.getLastLogout();
                    if (lastLog == 0L) {
                        lastLog = user.getLastLogin();
                    }
                    if (lastLog == 0L) {
                        user.setLastLogin(currTime);
                    }
                    if (user.isNPC()) {
                        continue;
                    }
                    else {
                        final long timeDiff = currTime - lastLog;
                        final long milliDays = daysArg * 24L * 60L * 60L * 1000L;
                        final int homeCount = user.getHomes().size();
                        final double moneyCount = user.getMoney().doubleValue();
                        if (lastLog != 0L && timeDiff >= milliDays && homeCount <= homesArg) {
                            if (moneyCount > moneyArg) {
                                continue;
                            }
                            else {
                                if (this.ess.getSettings().isDebug()) {
                                    this.ess.getLogger().info("Deleting user: " + user.getName() + " Money: " + moneyCount + " Homes: " + homeCount + " Last seen: " + DateUtil.formatDateDiff(lastLog));
                                }
                                user.reset();
                            }
                        }
                        else {
                            continue;
                        }
                    }
                }
            }
            sender.sendTl("cleaned", new Object[0]);
        });
    }
    
    private void runHomes(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length < 2) {
            sender.sendMessage("This sub-command provides a utility to mass-delete homes based on user options:");
            sender.sendMessage("Use \"fix\" to delete all homes inside non-existent or unloaded worlds.");
            sender.sendMessage("Use \"delete\" to delete all existing homes.");
            sender.sendMessage("Use \"delete <worldname>\" to delete all homes inside a specific world.");
            throw new Exception("/<command> homes (fix | delete [world])");
        }
        final String s = args[1];
        switch (s) {
            case "fix": {
                sender.sendTl("fixingHomes", new Object[0]);
                this.ess.runTaskAsynchronously(() -> {
                    this.ess.getUsers().getAllUserUUIDs().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final UUID u = iterator.next();
                        final User user = this.ess.getUsers().loadUncachedUser(u);
                        if (user == null) {
                            continue;
                        }
                        else {
                            user.getHomes().iterator();
                            final Iterator iterator2;
                            while (iterator2.hasNext()) {
                                final String homeName = iterator2.next();
                                try {
                                    if (user.getHome(homeName) == null) {
                                        user.delHome(homeName);
                                    }
                                    else {
                                        continue;
                                    }
                                }
                                catch (final Exception e) {
                                    this.ess.getLogger().info("Unable to delete home " + homeName + " for " + user.getName());
                                }
                            }
                        }
                    }
                    sender.sendTl("fixedHomes", new Object[0]);
                    return;
                });
                break;
            }
            case "delete": {
                final boolean filterByWorld = args.length >= 3;
                if (filterByWorld && server.getWorld(args[2]) == null) {
                    throw new TranslatableException("invalidWorld", new Object[0]);
                }
                if (filterByWorld) {
                    sender.sendTl("deletingHomesWorld", args[2]);
                }
                else {
                    sender.sendTl("deletingHomes", new Object[0]);
                }
                this.ess.runTaskAsynchronously(() -> {
                    this.ess.getUsers().getAllUserUUIDs().iterator();
                    final Iterator iterator3;
                    while (iterator3.hasNext()) {
                        final UUID u2 = iterator3.next();
                        final User user2 = this.ess.getUsers().loadUncachedUser(u2);
                        if (user2 == null) {
                            continue;
                        }
                        else {
                            user2.getHomes().iterator();
                            final Iterator iterator4;
                            while (iterator4.hasNext()) {
                                final String homeName2 = iterator4.next();
                                try {
                                    final Location home = user2.getHome(homeName2);
                                    if (!filterByWorld || (home != null && home.getWorld() != null && home.getWorld().getName().equals(args[2]))) {
                                        user2.delHome(homeName2);
                                    }
                                    else {
                                        continue;
                                    }
                                }
                                catch (final Exception e2) {
                                    this.ess.getLogger().info("Unable to delete home " + homeName2 + " for " + user2.getName());
                                }
                            }
                        }
                    }
                    if (filterByWorld) {
                        sender.sendTl("deletedHomesWorld", args[2]);
                    }
                    else {
                        sender.sendTl("deletedHomes", new Object[0]);
                    }
                    return;
                });
                break;
            }
            default: {
                throw new Exception("/<command> homes (fix | delete [world])");
            }
        }
    }
    
    private void runUserMap(final CommandSource sender, final String[] args) {
        if (!sender.isAuthorized("essentials.usermap")) {
            return;
        }
        final ModernUserMap userMap = (ModernUserMap)this.ess.getUsers();
        sender.sendTl("usermapSize", userMap.getCachedCount(), userMap.getUserCount(), this.ess.getSettings().getMaxUserCacheCount());
        if (args.length > 1) {
            if (args[1].equals("full")) {
                for (final Map.Entry<String, UUID> entry : userMap.getNameCache().entrySet()) {
                    sender.sendTl("usermapEntry", entry.getKey(), entry.getValue().toString());
                }
            }
            else if (args[1].equals("purge")) {
                final boolean seppuku = args.length > 2 && args[2].equals("iknowwhatimdoing");
                sender.sendTl("usermapPurge", String.valueOf(seppuku));
                final Set<UUID> uuids = new HashSet<UUID>(this.ess.getUsers().getAllUserUUIDs());
                this.ess.runTaskAsynchronously(() -> {
                    final File userdataFolder = new File(this.ess.getDataFolder(), "userdata");
                    new File(this.ess.getDataFolder(), "userdata-npc-backup-boogaloo-" + System.currentTimeMillis());
                    final File file2;
                    final File backupFolder = file2;
                    if (!userdataFolder.isDirectory()) {
                        this.ess.getLogger().warning("Missing userdata folder, aborting usermap purge.");
                    }
                    else if (seppuku && !backupFolder.mkdir()) {
                        this.ess.getLogger().warning("Unable to create backup folder, aborting usermap purge.");
                    }
                    else {
                        int total = 0;
                        final File[] files = userdataFolder.listFiles(EssentialsUpgrade.YML_FILTER);
                        if (files != null) {
                            final File[] array;
                            int i = 0;
                            for (int length = array.length; i < length; ++i) {
                                final File file = array[i];
                                try {
                                    final String fileName = file.getName();
                                    final UUID uuid2 = UUID.fromString(fileName.substring(0, fileName.length() - 4));
                                    if (!uuids.contains(uuid2)) {
                                        ++total;
                                        this.ess.getLogger().warning("Found orphaned userdata file: " + file.getName());
                                        if (seppuku) {
                                            try {
                                                com.google.common.io.Files.move(file, new File(backupFolder, file.getName()));
                                            }
                                            catch (final IOException e) {
                                                this.ess.getLogger().log(Level.WARNING, "Unable to move orphaned userdata file: " + file.getName(), e);
                                            }
                                        }
                                    }
                                }
                                catch (final IllegalArgumentException ex) {}
                            }
                        }
                        this.ess.getLogger().info("Found " + total + " orphaned userdata files.");
                    }
                });
            }
            else if (args[1].equalsIgnoreCase("cache")) {
                sender.sendTl("usermapKnown", this.ess.getUsers().getAllUserUUIDs().size(), this.ess.getUsers().getNameCache().size());
            }
            else {
                try {
                    final UUID uuid = UUID.fromString(args[1]);
                    for (final Map.Entry<String, UUID> entry2 : userMap.getNameCache().entrySet()) {
                        if (entry2.getValue().equals(uuid)) {
                            sender.sendTl("usermapEntry", entry2.getKey(), args[1]);
                        }
                    }
                }
                catch (final IllegalArgumentException ignored) {
                    final String sanitizedName = userMap.getSanitizedName(args[1]);
                    sender.sendTl("usermapEntry", sanitizedName, userMap.getNameCache().get(sanitizedName).toString());
                }
            }
        }
    }
    
    private void runVersion(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (sender.isPlayer() && !this.ess.getUser(sender.getPlayer()).isAuthorized("essentials.version")) {
            return;
        }
        boolean isMismatched = false;
        boolean isVaultInstalled = false;
        boolean isUnsupported = false;
        final VersionUtil.SupportStatus supportStatus = VersionUtil.getServerSupportStatus();
        final PluginManager pm = server.getPluginManager();
        final String essVer = pm.getPlugin("Essentials").getDescription().getVersion();
        String serverMessageKey;
        if (supportStatus.isSupported()) {
            serverMessageKey = "versionOutputFine";
        }
        else if (supportStatus == VersionUtil.SupportStatus.UNSTABLE) {
            serverMessageKey = "versionOutputUnsupported";
        }
        else {
            serverMessageKey = "versionOutputWarn";
        }
        sender.sendTl(serverMessageKey, "Server", server.getBukkitVersion() + " " + server.getVersion());
        sender.sendTl(serverMessageKey, "Brand", server.getName());
        sender.sendTl("versionOutputFine", "EssentialsX", essVer);
        for (final Plugin plugin : pm.getPlugins()) {
            final PluginDescriptionFile desc = plugin.getDescription();
            String name = desc.getName();
            final String version = desc.getVersion();
            if (name.startsWith("Essentials") && !name.equalsIgnoreCase("Essentials")) {
                if (Commandessentials.officialPlugins.contains(name)) {
                    name = name.replace("Essentials", "EssentialsX");
                    if (!version.equalsIgnoreCase(essVer)) {
                        isMismatched = true;
                        sender.sendTl("versionOutputWarn", name, version);
                    }
                    else {
                        sender.sendTl("versionOutputFine", name, version);
                    }
                }
                else {
                    sender.sendTl("versionOutputUnsupported", name, version);
                    isUnsupported = true;
                }
            }
            if (Commandessentials.versionPlugins.contains(name)) {
                if (Commandessentials.warnPlugins.contains(name)) {
                    sender.sendTl("versionOutputUnsupported", name, version);
                    isUnsupported = true;
                }
                else {
                    sender.sendTl("versionOutputFine", name, version);
                }
            }
            if (name.equals("Vault")) {
                isVaultInstalled = true;
            }
        }
        String layer;
        if (this.ess.getSettings().isEcoDisabled()) {
            layer = "Disabled";
        }
        else if (EconomyLayers.isLayerSelected()) {
            final EconomyLayer economyLayer = EconomyLayers.getSelectedLayer();
            layer = economyLayer.getName() + " (" + economyLayer.getBackendName() + ")";
        }
        else {
            layer = "None";
        }
        sender.sendTl("versionOutputEconLayer", layer);
        if (isMismatched) {
            sender.sendTl("versionMismatchAll", new Object[0]);
        }
        if (!isVaultInstalled) {
            sender.sendTl("versionOutputVaultMissing", new Object[0]);
        }
        if (isUnsupported) {
            sender.sendTl("versionOutputUnsupportedPlugins", new Object[0]);
        }
        switch (supportStatus) {
            case NMS_CLEANROOM: {
                sender.sendComponent(sender.tlComponent("serverUnsupportedCleanroom", new Object[0]).color((TextColor)NamedTextColor.DARK_RED));
                break;
            }
            case DANGEROUS_FORK: {
                sender.sendComponent(sender.tlComponent("serverUnsupportedDangerous", new Object[0]).color((TextColor)NamedTextColor.DARK_RED));
                break;
            }
            case STUPID_PLUGIN: {
                sender.sendComponent(sender.tlComponent("serverUnsupportedDumbPlugins", new Object[0]).color((TextColor)NamedTextColor.DARK_RED));
                break;
            }
            case UNSTABLE: {
                sender.sendComponent(sender.tlComponent("serverUnsupportedMods", new Object[0]).color((TextColor)NamedTextColor.DARK_RED));
                break;
            }
            case OUTDATED: {
                sender.sendComponent(sender.tlComponent("serverUnsupported", new Object[0]).color((TextColor)NamedTextColor.RED));
                break;
            }
            case LIMITED: {
                sender.sendComponent(sender.tlComponent("serverUnsupportedLimitedApi", new Object[0]).color((TextColor)NamedTextColor.RED));
                break;
            }
        }
        if (VersionUtil.getSupportStatusClass() != null) {
            sender.sendComponent(sender.tlComponent("serverUnsupportedClass", new Object[0]).color((TextColor)NamedTextColor.RED));
        }
        sender.sendTl("versionFetching", new Object[0]);
        this.ess.runTaskAsynchronously(() -> {
            this.ess.getUpdateChecker().getVersionMessages(true, true, sender);
            final Component[] array;
            int j = 0;
            for (int length2 = array.length; j < length2; ++j) {
                final Component component = array[j];
                sender.sendComponent(component);
            }
        });
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList();
            options.add("reload");
            options.add("version");
            options.add("dump");
            options.add("commands");
            options.add("debug");
            options.add("reset");
            options.add("cleanup");
            options.add("homes");
            return options;
        }
        final String s = args[0];
        switch (s) {
            case "moo": {
                if (args.length == 2) {
                    return Lists.newArrayList((Object[])new String[] { "moo" });
                }
                break;
            }
            case "reset": {
                if (args.length == 2) {
                    return this.getPlayers(server, sender);
                }
                break;
            }
            case "cleanup": {
                if (args.length == 2) {
                    return Commandessentials.COMMON_DURATIONS;
                }
                if (args.length == 3 || args.length == 4) {
                    return Lists.newArrayList((Object[])new String[] { "-1", "0" });
                }
                break;
            }
            case "homes": {
                if (args.length == 2) {
                    return Lists.newArrayList((Object[])new String[] { "fix", "delete" });
                }
                if (args.length == 3 && args[1].equalsIgnoreCase("delete")) {
                    return (List)server.getWorlds().stream().map(WorldInfo::getName).collect(Collectors.toList());
                }
                break;
            }
            case "dump": {
                final List<String> list = Lists.newArrayList((Object[])new String[] { "config", "kits", "log", "discord", "worth", "tpr", "spawns", "commands", "all" });
                for (final String arg : args) {
                    if (arg.equals("*") || arg.equalsIgnoreCase("all")) {
                        list.clear();
                        return list;
                    }
                    list.remove(arg.toLowerCase(Locale.ENGLISH));
                }
                return list;
            }
        }
        return Collections.emptyList();
    }
    
    static {
        NOTE_HARP = RegistryUtil.valueOf(Sound.class, "BLOCK_NOTE_BLOCK_HARP", "BLOCK_NOTE_HARP", "NOTE_PIANO");
        MOO_SOUND = RegistryUtil.valueOf(Sound.class, "COW_IDLE", "ENTITY_COW_MILK");
        CONSOLE_MOO = new String[] { "         (__)", "         (oo)", "   /------\\/", "  / |    ||", " *  /\\---/\\", "    ~~   ~~", "....\"Have you mooed today?\"..." };
        PLAYER_MOO = new String[] { "            (__)", "            (oo)", "   /------\\/", "  /  |      | |", " *  /\\---/\\", "    ~~    ~~", "....\"Have you mooed today?\"..." };
        versionPlugins = Arrays.asList("Vault", "Reserve", "PlaceholderAPI", "CMI", "Towny", "ChestShop", "Citizens", "LuckPerms", "UltraPermissions", "PermissionsEx", "GroupManager", "bPermissions", "DiscordSRV", "AntiPopup", "NoChatReports", "NoEncryption");
        officialPlugins = Arrays.asList("EssentialsAntiBuild", "EssentialsChat", "EssentialsDiscord", "EssentialsDiscordLink", "EssentialsGeoIP", "EssentialsProtect", "EssentialsSpawn", "EssentialsXMPP");
        warnPlugins = Arrays.asList("PermissionsEx", "GroupManager", "bPermissions", "NoChatReports", "NoEncryption");
    }
    
    private static class TuneRunnable extends BukkitRunnable
    {
        private static final Map<String, Float> noteMap;
        private final String[] tune;
        private final Sound sound;
        private final Supplier<Collection<Player>> players;
        private int i;
        
        TuneRunnable(final String tuneStr, final Sound sound, final Supplier<Collection<Player>> players) {
            this.i = 0;
            this.tune = tuneStr.split(",");
            this.sound = sound;
            this.players = players;
        }
        
        public void run() {
            final String note = this.tune[this.i];
            ++this.i;
            if (this.i >= this.tune.length) {
                this.cancel();
            }
            if (note == null || note.isEmpty()) {
                return;
            }
            for (final Player onlinePlayer : this.players.get()) {
                onlinePlayer.playSound(onlinePlayer.getLocation(), this.sound, 1.0f, (float)TuneRunnable.noteMap.get(note));
            }
        }
        
        static {
            noteMap = (Map)ImmutableMap.builder().put((Object)"1F#", (Object)0.5f).put((Object)"1G", (Object)0.53f).put((Object)"1G#", (Object)0.56f).put((Object)"1A", (Object)0.6f).put((Object)"1A#", (Object)0.63f).put((Object)"1B", (Object)0.67f).put((Object)"1C", (Object)0.7f).put((Object)"1C#", (Object)0.76f).put((Object)"1D", (Object)0.8f).put((Object)"1D#", (Object)0.84f).put((Object)"1E", (Object)0.9f).put((Object)"1F", (Object)0.94f).put((Object)"2F#", (Object)1.0f).put((Object)"2G", (Object)1.06f).put((Object)"2G#", (Object)1.12f).put((Object)"2A", (Object)1.18f).put((Object)"2A#", (Object)1.26f).put((Object)"2B", (Object)1.34f).put((Object)"2C", (Object)1.42f).put((Object)"2C#", (Object)1.5f).put((Object)"2D", (Object)1.6f).put((Object)"2D#", (Object)1.68f).put((Object)"2E", (Object)1.78f).put((Object)"2F", (Object)1.88f).build();
        }
    }
}
