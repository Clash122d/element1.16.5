// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands;

import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.config.StorageConfig;
import net.skinsrestorer.shared.storage.model.skin.PlayerSkinData;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.shared.storage.model.skin.CustomSkinData;
import net.skinsrestorer.shared.storage.HardcodedSkins;
import net.skinsrestorer.shared.storage.model.skin.URLSkinData;
import net.skinsrestorer.shared.storage.model.skin.URLIndexData;
import net.skinsrestorer.shared.utils.ValidationUtil;
import net.skinsrestorer.api.model.MojangProfileTextureMeta;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.api.model.MojangProfileResponse;
import java.util.Locale;
import java.util.Date;
import java.text.SimpleDateFormat;
import net.skinsrestorer.api.PropertyUtils;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.api.property.SkinIdentifier;
import net.skinsrestorer.shared.utils.UUIDUtils;
import net.skinsrestorer.shared.storage.adapter.StorageAdapter;
import java.util.Optional;
import net.skinsrestorer.api.property.InputDataResult;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.UUID;
import java.util.Iterator;
import net.skinsrestorer.builddata.BuildData;
import net.skinsrestorer.shared.plugin.SRServerPlugin;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shared.utils.ComponentHelper;
import net.skinsrestorer.shared.config.DevConfig;
import net.skinsrestorer.shared.commands.library.annotations.Subcommand;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.exception.InitializeException;
import java.io.IOException;
import net.skinsrestorer.shared.commands.library.annotations.RootCommand;
import net.skinsrestorer.shared.utils.ComponentString;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.commands.library.CommandManager;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.api.property.SkinApplier;
import net.skinsrestorer.api.connections.MineSkinAPI;
import net.skinsrestorer.api.SkinsRestorer;
import net.skinsrestorer.shared.connections.DumpService;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.storage.adapter.AdapterReference;
import net.skinsrestorer.shared.storage.SkinStorageImpl;
import net.skinsrestorer.api.storage.CacheStorage;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.shared.connections.ServiceCheckerService;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.commands.library.annotations.CommandConditions;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.commands.library.annotations.CommandPermission;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.commands.library.annotations.Description;
import net.skinsrestorer.shared.commands.library.annotations.CommandNames;

@CommandNames({ "sr", "skinsrestorer" })
@Description(Message.HELP_SR)
@CommandPermission(PermissionRegistry.SR)
@CommandConditions({ "allowed-server" })
public final class SRCommand
{
    final SRPlugin plugin;
    final SRPlatformAdapter<?, ?> adapter;
    final ServiceCheckerService serviceCheckerService;
    final PlayerStorage playerStorage;
    final CacheStorage cacheStorage;
    final SkinStorageImpl skinStorage;
    final AdapterReference adapterReference;
    final SettingsManager settings;
    final SRLogger logger;
    final DumpService dumpService;
    final SkinsRestorer skinsRestorer;
    final MineSkinAPI mineSkinAPI;
    final SkinApplier<Object> skinApplier;
    final Injector injector;
    final SkinsRestorerLocale locale;
    final CommandManager<SRCommandSender> commandManager;
    
    @RootCommand
    void onDefault(final SRCommandSender sender) {
        final List<ComponentString> helpMessage = this.commandManager.getHelpMessage("sr", sender);
        Objects.requireNonNull(sender);
        helpMessage.forEach(sender::sendMessage);
    }
    
    @Subcommand({ "reload" })
    @CommandPermission(PermissionRegistry.SR_RELOAD)
    @Description(Message.HELP_SR_RELOAD)
    void onReload(final SRCommandSender sender) {
        this.plugin.loadConfig();
        try {
            this.plugin.loadLocales();
        }
        catch (final IOException e) {
            this.logger.severe("Failed to load locales", e);
        }
        try {
            this.plugin.loadStorage();
        }
        catch (final InitializeException e2) {
            this.logger.severe("Failed to load storage", e2);
        }
        sender.sendMessage(Message.SUCCESS_ADMIN_RELOAD, new TagResolver[0]);
    }
    
    @Subcommand({ "status" })
    @CommandPermission(PermissionRegistry.SR_STATUS)
    @Description(Message.HELP_SR_STATUS)
    void onStatus(final SRCommandSender sender) {
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_CHECKING, new TagResolver[0]);
        sender.sendMessage(Message.DIVIDER, new TagResolver[0]);
        final ServiceCheckerService.ServiceCheckResponse response = this.serviceCheckerService.checkServices();
        for (final ServiceCheckerService.ServiceCheckResponse.ServiceCheckMessage message : response.getResults()) {
            if (!message.success() || this.settings.getProperty(DevConfig.DEBUG)) {
                sender.sendMessage(ComponentHelper.parseMiniMessageToJsonString(message.message()));
            }
        }
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_UUID_API, Placeholder.parsed("count", String.valueOf(response.getSuccessCount(ServiceCheckerService.ServiceCheckResponse.ServiceCheckType.UUID))), Placeholder.parsed("total", String.valueOf(response.getTotalCount(ServiceCheckerService.ServiceCheckResponse.ServiceCheckType.UUID))));
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_PROFILE_API, Placeholder.parsed("count", String.valueOf(response.getSuccessCount(ServiceCheckerService.ServiceCheckResponse.ServiceCheckType.PROFILE))), Placeholder.parsed("total", String.valueOf(response.getTotalCount(ServiceCheckerService.ServiceCheckResponse.ServiceCheckType.PROFILE))));
        if (response.allFullySuccessful()) {
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_WORKING, new TagResolver[0]);
        }
        else if (response.minOneServiceUnavailable()) {
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_BROKEN, new TagResolver[0]);
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_FIREWALL, new TagResolver[0]);
        }
        else {
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_DEGRADED, new TagResolver[0]);
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_FIREWALL, new TagResolver[0]);
        }
        sender.sendMessage(Message.DIVIDER, new TagResolver[0]);
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_SUMMARY_VERSION, Placeholder.parsed("version", "15.0.13"));
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_SUMMARY_SERVER, Placeholder.parsed("version", this.adapter.getPlatformVersion()));
        final SRServerPlugin serverPlugin = this.injector.getIfAvailable(SRServerPlugin.class);
        if (serverPlugin != null) {
            sender.sendMessage(Message.ADMINCOMMAND_STATUS_SUMMARY_PROXYMODE, Placeholder.parsed("proxy_mode", Boolean.toString(serverPlugin.isProxyMode())));
        }
        sender.sendMessage(Message.ADMINCOMMAND_STATUS_SUMMARY_COMMIT, Placeholder.parsed("hash", BuildData.COMMIT_SHORT));
        sender.sendMessage(Message.DIVIDER, new TagResolver[0]);
    }
    
    @Subcommand({ "drop", "remove" })
    @CommandPermission(PermissionRegistry.SR_DROP)
    @Description(Message.HELP_SR_DROP)
    void onDrop(final SRCommandSender sender, final PlayerOrSkin playerOrSkin, final String target) {
        switch (playerOrSkin) {
            case PLAYER: {
                try {
                    final Optional<UUID> targetId = this.cacheStorage.getUUID(target, false);
                    if (targetId.isPresent() ^ true) {
                        sender.sendMessage(Message.ADMINCOMMAND_DROP_PLAYER_NOT_FOUND, Placeholder.unparsed("player", target));
                        return;
                    }
                    this.playerStorage.removeSkinIdOfPlayer(targetId.get());
                    break;
                }
                catch (final DataRequestException e) {
                    sender.sendMessage(Message.ADMINCOMMAND_DROP_UUID_ERROR, new TagResolver[0]);
                    return;
                }
            }
            case SKIN: {
                final Optional<InputDataResult> optional = this.skinStorage.findSkinData(target);
                if (optional.isPresent() ^ true) {
                    sender.sendMessage(Message.ADMINCOMMAND_DROP_SKIN_NOT_FOUND, Placeholder.unparsed("skin", target));
                    return;
                }
                final InputDataResult result = optional.get();
                this.skinStorage.removeSkinData(result.getIdentifier());
                break;
            }
        }
        sender.sendMessage(Message.SUCCESS_ADMIN_DROP, Placeholder.unparsed("type", playerOrSkin.toString()), Placeholder.unparsed("target", target));
    }
    
    @Subcommand({ "info", "props", "lookup" })
    @CommandPermission(PermissionRegistry.SR_INFO)
    @Description(Message.HELP_SR_INFO)
    void onInfo(final SRCommandSender sender, final PlayerOrSkin playerOrSkin, final String input) {
        try {
            sender.sendMessage(Message.ADMINCOMMAND_INFO_CHECKING, new TagResolver[0]);
            final Consumer<SRCommandSender> message = switch (playerOrSkin) {
                default -> throw new IncompatibleClassChangeError();
                case PLAYER -> this.getPlayerInfoMessage(input);
                case SKIN -> this.getSkinInfoMessage(input);
            };
            sender.sendMessage(Message.DIVIDER, new TagResolver[0]);
            message.accept(sender);
            sender.sendMessage(Message.DIVIDER, new TagResolver[0]);
        }
        catch (final StorageAdapter.StorageException | DataRequestException e) {
            this.logger.severe("Failed to get data", e);
            sender.sendMessage(Message.ERROR_GENERIC, new TagResolver[0]);
        }
    }
    
    Consumer<SRCommandSender> getPlayerInfoMessage(final String input) {
        final Optional<UUID> parsedUniqueId = UUIDUtils.tryParseUniqueId(input);
        if (parsedUniqueId.isPresent() ^ true) {
            return sender -> sender.sendMessage(Message.ADMINCOMMAND_INFO_INVALID_UUID, new TagResolver[0]);
        }
        final Optional<SkinIdentifier> playerSkinData = this.playerStorage.getSkinIdOfPlayer(parsedUniqueId.get());
        return playerSkinData.map(skinData -> sender -> sender.sendMessage(Message.ADMINCOMMAND_INFO_PLAYER, Placeholder.parsed("uuid", parsedUniqueId.get().toString()), Placeholder.parsed("identifier", skinData.getIdentifier()), Placeholder.parsed("variant", String.valueOf(skinData.getSkinVariant())), Placeholder.parsed("type", skinData.getSkinType().toString()))).orElseGet(() -> sender -> sender.sendMessage(Message.ADMINCOMMAND_INFO_NO_SET_SKIN, new TagResolver[0]));
    }
    
    void sendGenericSkinInfoMessage(final SRCommandSender sender, final SkinProperty property) {
        final MojangProfileResponse profile = PropertyUtils.getSkinProfileData(property);
        final String texturesUrl = PropertyUtils.getSkinTextureUrl(property);
        final SkinVariant variant = PropertyUtils.getSkinVariant(property);
        final MojangProfileTextureMeta skinMetadata = profile.getTextures().getSKIN().getMetadata();
        final long timestamp = profile.getTimestamp();
        final String requestTime = new SimpleDateFormat("dd MMMM yyyy HH:mm:ss", sender.getLocale()).format(new Date(timestamp));
        sender.sendMessage(Message.ADMINCOMMAND_INFO_GENERIC, Placeholder.parsed("url", texturesUrl), Placeholder.parsed("variant", variant.name().toLowerCase(Locale.ROOT)), Placeholder.parsed("uuid", UUIDUtils.convertToDashed(profile.getProfileId()).toString()), Placeholder.parsed("name", profile.getProfileName()), Placeholder.parsed("request_time", requestTime));
    }
    
    Consumer<SRCommandSender> getSkinInfoMessage(final String input) throws StorageAdapter.StorageException, DataRequestException {
        if (ValidationUtil.validSkinUrl(input)) {
            final Optional<URLIndexData> urlSkinIndex = this.adapterReference.get().getURLSkinIndex(input);
            if (urlSkinIndex.isPresent() ^ true) {
                return sender -> sender.sendMessage(Message.NO_SKIN_DATA, new TagResolver[0]);
            }
            final Optional<URLSkinData> urlSkinData = this.adapterReference.get().getURLSkinData(input, urlSkinIndex.get().getSkinVariant());
            return urlSkinData.map(skinData -> sender -> {
                sender.sendMessage(Message.ADMINCOMMAND_INFO_URL_SKIN, Placeholder.parsed("url", input), Placeholder.parsed("mine_skin_id", urlSkinData.get().getMineSkinId()));
                this.sendGenericSkinInfoMessage(sender, skinData.getProperty());
            }).orElseGet(() -> sender -> sender.sendMessage(Message.NO_SKIN_DATA, new TagResolver[0]));
        }
        else {
            final Optional<InputDataResult> result = HardcodedSkins.getHardcodedSkin(input);
            if (result.isPresent()) {
                return sender -> {
                    sender.sendMessage(Message.ADMINCOMMAND_INFO_HARDCODED_SKIN, Placeholder.parsed("skin", result.get().getIdentifier().getIdentifier()));
                    this.sendGenericSkinInfoMessage(sender, result.get().getProperty());
                    return;
                };
            }
            final Optional<CustomSkinData> customSkinData = this.adapterReference.get().getCustomSkinData(input);
            if (customSkinData.isPresent()) {
                return sender -> {
                    sender.sendMessage(Message.ADMINCOMMAND_INFO_CUSTOM_SKIN, Placeholder.parsed("skin", input));
                    this.sendGenericSkinInfoMessage(sender, customSkinData.get().getProperty());
                    return;
                };
            }
            final Optional<UUID> uuid = this.cacheStorage.getUUID(input, false);
            if (uuid.isPresent() ^ true) {
                return sender -> sender.sendMessage(Message.NO_SKIN_DATA, new TagResolver[0]);
            }
            final Optional<PlayerSkinData> playerSkinData = this.adapterReference.get().getPlayerSkinData(uuid.get());
            return playerSkinData.map(skinData -> sender -> {
                sender.sendMessage(Message.ADMINCOMMAND_INFO_PLAYER_SKIN, Placeholder.parsed("skin", input), Placeholder.parsed("timestamp", new SimpleDateFormat("dd MMMM yyyy HH:mm:ss", sender.getLocale()).format(new Date(TimeUnit.SECONDS.toMillis(playerSkinData.get().getTimestamp())))), Placeholder.parsed("expires", new SimpleDateFormat("dd MMMM yyyy HH:mm:ss", sender.getLocale()).format(new Date(TimeUnit.SECONDS.toMillis(playerSkinData.get().getTimestamp() + TimeUnit.MINUTES.toSeconds(this.settings.getProperty(StorageConfig.SKIN_EXPIRES_AFTER)))))));
                this.sendGenericSkinInfoMessage(sender, skinData.getProperty());
            }).orElseGet(() -> sender -> sender.sendMessage(Message.NO_SKIN_DATA, new TagResolver[0]));
        }
    }
    
    @Subcommand({ "applyskin" })
    @CommandPermission(PermissionRegistry.SR_APPLY_SKIN)
    @Description(Message.HELP_SR_APPLY_SKIN)
    void onApplySkin(final SRCommandSender sender, final SRPlayer target) {
        try {
            this.skinApplier.applySkin(target.getAs(Object.class));
            sender.sendMessage(Message.SUCCESS_ADMIN_APPLYSKIN, new TagResolver[0]);
        }
        catch (final DataRequestException e) {
            ComponentHelper.sendException(e, sender, this.locale, this.logger);
        }
    }
    
    @Subcommand({ "createcustom" })
    @CommandPermission(PermissionRegistry.SR_CREATE_CUSTOM)
    @Description(Message.HELP_SR_CREATE_CUSTOM)
    void onCreateCustom(final SRCommandSender sender, final String skinName, final String skinUrl, final SkinVariant skinVariant) {
        try {
            if (ValidationUtil.validSkinUrl(skinUrl)) {
                final MineSkinResponse response = this.mineSkinAPI.genSkin(skinUrl, skinVariant);
                this.skinStorage.setCustomSkinData(skinName, response.getProperty());
                sender.sendMessage(Message.SUCCESS_ADMIN_CREATECUSTOM, Placeholder.unparsed("skin", skinName));
            }
            else {
                sender.sendMessage(Message.ERROR_INVALID_URLSKIN, new TagResolver[0]);
            }
        }
        catch (final DataRequestException | MineSkinException e) {
            ComponentHelper.sendException(e, sender, this.locale, this.logger);
        }
    }
    
    @Subcommand({ "setskinall" })
    @CommandPermission(PermissionRegistry.SR_CREATE_CUSTOM)
    @Description(Message.HELP_SR_SET_SKIN_ALL)
    @CommandConditions({ "console-only" })
    void onSetSkinAll(final SRCommandSender sender, final String skinName, final SkinVariant skinVariant) {
        final Optional<InputDataResult> optional = this.skinStorage.findSkinData(skinName);
        if (optional.isPresent() ^ true) {
            sender.sendMessage(Message.ADMINCOMMAND_SETSKINALL_NOT_FOUND, new TagResolver[0]);
            return;
        }
        for (final SRPlayer player : this.adapter.getOnlinePlayers()) {
            this.playerStorage.setSkinIdOfPlayer(player.getUniqueId(), optional.get().getIdentifier());
            this.skinApplier.applySkin(player.getAs(Object.class), optional.get().getProperty());
        }
        sender.sendMessage(Message.ADMINCOMMAND_SETSKINALL_SUCCESS, Placeholder.unparsed("skin", skinName));
    }
    
    @Subcommand({ "applyskinall" })
    @CommandPermission(PermissionRegistry.SR_APPLY_SKIN_ALL)
    @Description(Message.HELP_SR_APPLY_SKIN_ALL)
    @CommandConditions({ "console-only" })
    void onApplySkinAll(final SRCommandSender sender) {
        for (final SRPlayer player : this.adapter.getOnlinePlayers()) {
            try {
                this.skinApplier.applySkin(player.getAs(Object.class));
            }
            catch (final DataRequestException ignored) {
                sender.sendMessage(Message.ADMINCOMMAND_APPLYSKINALL_PLAYER_ERROR, Placeholder.unparsed("player", player.getName()));
            }
        }
        sender.sendMessage(Message.ADMINCOMMAND_APPLYSKINALL_SUCCESS, new TagResolver[0]);
    }
    
    @Subcommand({ "purgeolddata" })
    @CommandPermission(PermissionRegistry.SR_PURGE_OLD_DATA)
    @Description(Message.HELP_SR_PURGE_OLD_DATA)
    @CommandConditions({ "console-only" })
    void onPurgeOldData(final SRCommandSender sender, final int days) {
        if (this.skinStorage.purgeOldSkins(days)) {
            sender.sendMessage(Message.ADMINCOMMAND_PURGEOLDDATA_SUCCESS, new TagResolver[0]);
        }
        else {
            sender.sendMessage(Message.ADMINCOMMAND_PURGEOLDDATA_ERROR, new TagResolver[0]);
        }
    }
    
    @Subcommand({ "dump" })
    @CommandPermission(PermissionRegistry.SR_DUMP)
    @Description(Message.HELP_SR_DUMP)
    void onDump(final SRCommandSender sender) {
        try {
            sender.sendMessage(Message.ADMINCOMMAND_DUMP_UPLOADING, new TagResolver[0]);
            final Optional<String> url = this.dumpService.dump();
            if (url.isPresent()) {
                sender.sendMessage(Message.ADMINCOMMAND_DUMP_SUCCESS, Placeholder.unparsed("url", "https://bytebin.lucko.me/" + (Object)url.get()));
            }
            else {
                sender.sendMessage(Message.ADMINCOMMAND_DUMP_ERROR, new TagResolver[0]);
            }
        }
        catch (final IOException | DataRequestException e) {
            this.logger.severe("Failed to dump data", e);
            sender.sendMessage(Message.ADMINCOMMAND_DUMP_ERROR, new TagResolver[0]);
        }
    }
    
    @Inject
    public SRCommand(final SRPlugin plugin, final SRPlatformAdapter<?, ?> adapter, final ServiceCheckerService serviceCheckerService, final PlayerStorage playerStorage, final CacheStorage cacheStorage, final SkinStorageImpl skinStorage, final AdapterReference adapterReference, final SettingsManager settings, final SRLogger logger, final DumpService dumpService, final SkinsRestorer skinsRestorer, final MineSkinAPI mineSkinAPI, final SkinApplier<Object> skinApplier, final Injector injector, final SkinsRestorerLocale locale, final CommandManager<SRCommandSender> commandManager) {
        this.plugin = plugin;
        this.adapter = adapter;
        this.serviceCheckerService = serviceCheckerService;
        this.playerStorage = playerStorage;
        this.cacheStorage = cacheStorage;
        this.skinStorage = skinStorage;
        this.adapterReference = adapterReference;
        this.settings = settings;
        this.logger = logger;
        this.dumpService = dumpService;
        this.skinsRestorer = skinsRestorer;
        this.mineSkinAPI = mineSkinAPI;
        this.skinApplier = skinApplier;
        this.injector = injector;
        this.locale = locale;
        this.commandManager = commandManager;
    }
    
    public enum PlayerOrSkin
    {
        PLAYER, 
        SKIN;
        
        static {
            $VALUES = new PlayerOrSkin[] { PlayerOrSkin.PLAYER, PlayerOrSkin.SKIN };
        }
    }
}
