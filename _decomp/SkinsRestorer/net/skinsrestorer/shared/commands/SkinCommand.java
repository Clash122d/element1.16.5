// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.api.property.InputDataResult;
import net.skinsrestorer.shared.log.SRLogLevel;
import net.skinsrestorer.shared.commands.library.annotations.Private;
import net.skinsrestorer.shared.utils.ValidationUtil;
import java.util.UUID;
import net.skinsrestorer.api.property.SkinType;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.Optional;
import net.skinsrestorer.api.exception.DataRequestException;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.utils.SRConstants;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.commands.library.annotations.Subcommand;
import net.skinsrestorer.shared.commands.library.annotations.RootCommand;
import net.skinsrestorer.shared.utils.ComponentString;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shared.utils.ComponentHelper;
import java.util.List;
import net.skinsrestorer.shared.config.CommandConfig;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.commands.library.CommandManager;
import net.skinsrestorer.api.connections.MineSkinAPI;
import net.skinsrestorer.shared.api.SharedSkinApplier;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.api.storage.PlayerStorage;
import net.skinsrestorer.api.storage.SkinStorage;
import net.skinsrestorer.shared.storage.CooldownStorage;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.commands.library.annotations.CommandConditions;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import net.skinsrestorer.shared.commands.library.annotations.CommandPermission;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.commands.library.annotations.Description;
import net.skinsrestorer.shared.commands.library.annotations.CommandNames;

@CommandNames({ "skin" })
@Description(Message.HELP_SKIN)
@CommandPermission(PermissionRegistry.SKIN)
@CommandConditions({ "allowed-server" })
public final class SkinCommand
{
    private final SRPlatformAdapter<?, ?> adapter;
    private final SRPlugin plugin;
    private final SettingsManager settings;
    private final CooldownStorage cooldownStorage;
    private final SkinStorage skinStorage;
    private final PlayerStorage playerStorage;
    private final SkinsRestorerLocale locale;
    private final SRLogger logger;
    private final SharedSkinApplier<Object> skinApplier;
    private final MineSkinAPI mineSkinAPI;
    private final CommandManager<SRCommandSender> commandManager;
    
    @RootCommand
    private void onDefault(final SRCommandSender sender) {
        if (this.settings.getProperty(CommandConfig.CUSTOM_HELP_ENABLED)) {
            for (final String line : this.settings.getProperty(CommandConfig.CUSTOM_HELP_MESSAGE)) {
                sender.sendMessage(ComponentHelper.parseMiniMessageToJsonString(line));
            }
            return;
        }
        final List<ComponentString> helpMessage = this.commandManager.getHelpMessage("skin", sender);
        Objects.requireNonNull(sender);
        helpMessage.forEach(sender::sendMessage);
    }
    
    @Subcommand({ "help" })
    @Description(Message.HELP_SKIN_HELP)
    @CommandPermission(PermissionRegistry.SKIN_SET)
    private void onSkinHelp(final SRCommandSender sender) {
        this.onDefault(sender);
    }
    
    @RootCommand
    @CommandPermission(PermissionRegistry.SKIN_SET)
    @Description(Message.HELP_SKIN_SET)
    @CommandConditions({ "cooldown" })
    private void onSkinSetShort(final SRPlayer player, final String skinName) {
        this.onSkinSetOther(player, skinName, player, null);
    }
    
    @Subcommand({ "clear" })
    @CommandPermission(PermissionRegistry.SKIN_CLEAR)
    @Description(Message.HELP_SKIN_CLEAR)
    @CommandConditions({ "cooldown" })
    private void onSkinClear(final SRPlayer player) {
        this.onSkinClearOther(player, player);
    }
    
    @Subcommand({ "clear" })
    @CommandPermission(PermissionRegistry.SKIN_CLEAR_OTHER)
    @Description(Message.HELP_SKIN_CLEAR_OTHER)
    @CommandConditions({ "cooldown" })
    private void onSkinClearOther(final SRCommandSender sender, final SRPlayer target) {
        this.playerStorage.removeSkinIdOfPlayer(target.getUniqueId());
        try {
            final Optional<SkinProperty> property = this.playerStorage.getSkinForPlayer(target.getUniqueId(), target.getName());
            this.skinApplier.applySkin(target.getAs(Object.class), property.orElse(SRConstants.EMPTY_SKIN));
            if (this.senderEqual(sender, target)) {
                sender.sendMessage(Message.SUCCESS_SKIN_CLEAR, new TagResolver[0]);
            }
            else {
                sender.sendMessage(Message.SUCCESS_SKIN_CLEAR_OTHER, Placeholder.unparsed("name", target.getName()));
            }
        }
        catch (final DataRequestException e) {
            this.logger.severe("Error while clearing skin", e);
            sender.sendMessage(Message.ERROR_UPDATING_SKIN, new TagResolver[0]);
        }
    }
    
    @Subcommand({ "search" })
    @CommandPermission(PermissionRegistry.SKIN_SEARCH)
    @Description(Message.HELP_SKIN_SEARCH)
    @CommandConditions({ "cooldown" })
    private void onSkinSearch(final SRCommandSender sender, final String searchString) {
        sender.sendMessage(Message.SKIN_SEARCH_MESSAGE, Placeholder.unparsed("search", searchString));
    }
    
    @Subcommand({ "update" })
    @CommandPermission(PermissionRegistry.SKIN_UPDATE)
    @Description(Message.HELP_SKIN_UPDATE)
    @CommandConditions({ "cooldown" })
    private void onSkinUpdate(final SRPlayer player) {
        this.onSkinUpdateOther(player, player);
    }
    
    @Subcommand({ "update" })
    @CommandPermission(PermissionRegistry.SKIN_UPDATE_OTHER)
    @Description(Message.HELP_SKIN_UPDATE_OTHER)
    @CommandConditions({ "cooldown" })
    private void onSkinUpdateOther(final SRCommandSender sender, final SRPlayer target) {
        try {
            final Optional<SkinIdentifier> currentSkin = this.playerStorage.getSkinIdForPlayer(target.getUniqueId(), target.getName());
            if (currentSkin.isPresent() && currentSkin.get().getSkinType() == SkinType.PLAYER && (this.skinStorage.updatePlayerSkinData(UUID.fromString(currentSkin.get().getIdentifier())).isPresent() ^ true)) {
                sender.sendMessage(Message.ERROR_UPDATING_SKIN, new TagResolver[0]);
                return;
            }
            final Optional<SkinProperty> newSkin = (currentSkin.isPresent() ^ true) ? Optional.empty() : this.playerStorage.getSkinForPlayer(target.getUniqueId(), target.getName());
            this.skinApplier.applySkin(target.getAs(Object.class), newSkin.orElse(SRConstants.EMPTY_SKIN));
            if (this.senderEqual(sender, target)) {
                sender.sendMessage(Message.SUCCESS_UPDATING_SKIN, new TagResolver[0]);
            }
            else {
                sender.sendMessage(Message.SUCCESS_UPDATING_SKIN_OTHER, Placeholder.unparsed("name", target.getName()));
            }
            this.setCoolDown(sender, CommandConfig.SKIN_CHANGE_COOLDOWN);
        }
        catch (final DataRequestException e) {
            ComponentHelper.sendException(e, sender, this.locale, this.logger);
            this.setCoolDown(sender, CommandConfig.SKIN_ERROR_COOLDOWN);
        }
    }
    
    @Subcommand({ "set" })
    @CommandPermission(PermissionRegistry.SKIN_SET)
    @Description(Message.HELP_SKIN_SET)
    @CommandConditions({ "cooldown" })
    private void onSkinSet(final SRPlayer player, final String skinName) {
        this.onSkinSetOther(player, skinName, player);
    }
    
    @Subcommand({ "set" })
    @CommandPermission(PermissionRegistry.SKIN_SET_OTHER)
    @Description(Message.HELP_SKIN_SET_OTHER)
    @CommandConditions({ "cooldown" })
    private void onSkinSetOther(final SRCommandSender sender, final String skinName, final SRPlayer target) {
        this.onSkinSetOther(sender, skinName, target, null);
    }
    
    @Subcommand({ "set" })
    @CommandPermission(PermissionRegistry.SKIN_SET_OTHER)
    @Description(Message.HELP_SKIN_SET_OTHER)
    @CommandConditions({ "cooldown" })
    private void onSkinSetOther(final SRCommandSender sender, final String skinName, final SRPlayer target, final SkinVariant skinVariant) {
        if (!this.canSetSkin(sender, skinName)) {
            return;
        }
        if (this.isDisabledSkin(skinName) && !sender.hasPermission(PermissionRegistry.BYPASS_DISABLED)) {
            sender.sendMessage(Message.ERROR_SKIN_DISABLED, new TagResolver[0]);
            return;
        }
        if (!this.setSkin(sender, target, skinName, skinVariant)) {
            this.setCoolDown(sender, CommandConfig.SKIN_ERROR_COOLDOWN);
            return;
        }
        if (this.senderEqual(sender, target)) {
            sender.sendMessage(Message.SUCCESS_SKIN_CHANGE, new TagResolver[0]);
        }
        else {
            sender.sendMessage(Message.SUCCESS_SKIN_CHANGE_OTHER, Placeholder.unparsed("name", target.getName()));
        }
    }
    
    @Subcommand({ "url" })
    @CommandPermission(PermissionRegistry.SKIN_SET_URL)
    @Description(Message.HELP_SKIN_SET_URL)
    @CommandConditions({ "cooldown" })
    private void onSkinSetUrlShort(final SRPlayer player, final String url) {
        if (!ValidationUtil.validSkinUrl(url)) {
            player.sendMessage(Message.ERROR_INVALID_URLSKIN, new TagResolver[0]);
            return;
        }
        this.onSkinSetOther(player, url, player, null);
    }
    
    @Subcommand({ "url" })
    @CommandPermission(PermissionRegistry.SKIN_SET_URL)
    @Description(Message.HELP_SKIN_SET_URL)
    @CommandConditions({ "cooldown" })
    private void onSkinSetUrl(final SRPlayer player, final String url, final SkinVariant skinVariant) {
        if (!ValidationUtil.validSkinUrl(url)) {
            player.sendMessage(Message.ERROR_INVALID_URLSKIN, new TagResolver[0]);
            return;
        }
        this.onSkinSetOther(player, url, player, skinVariant);
    }
    
    @Subcommand({ "menu", "gui" })
    @CommandPermission(PermissionRegistry.SKINS)
    @Private
    private void onGUIShortcut(final SRPlayer player) {
        this.commandManager.executeCommand(player, "skins");
    }
    
    private boolean setSkin(final SRCommandSender sender, final SRPlayer target, final String skinInput, final SkinVariant skinVariant) {
        final Optional<SkinIdentifier> oldSkinId = this.playerStorage.getSkinIdOfPlayer(target.getUniqueId());
        Label_0318: {
            if (ValidationUtil.validSkinUrl(skinInput)) {
                if (!this.allowedSkinUrl(skinInput)) {
                    sender.sendMessage(Message.ERROR_SKINURL_DISALLOWED, new TagResolver[0]);
                    return false;
                }
                try {
                    sender.sendMessage(Message.MS_UPLOADING_SKIN, new TagResolver[0]);
                    final MineSkinResponse response = this.mineSkinAPI.genSkin(skinInput, skinVariant);
                    this.skinStorage.setURLSkinByResponse(skinInput, response);
                    this.playerStorage.setSkinIdOfPlayer(target.getUniqueId(), SkinIdentifier.ofURL(skinInput, response.getGeneratedVariant()));
                    this.skinApplier.applySkin(target.getAs(Object.class), response.getProperty());
                    this.setCoolDown(sender, CommandConfig.SKIN_CHANGE_COOLDOWN);
                    return true;
                }
                catch (final DataRequestException e) {
                    ComponentHelper.sendException(e, sender, this.locale, this.logger);
                    break Label_0318;
                }
                catch (final Exception e2) {
                    this.logger.debug(SRLogLevel.SEVERE, String.format("Could not generate skin url: %s", skinInput), e2);
                    sender.sendMessage(Message.ERROR_INVALID_URLSKIN, new TagResolver[0]);
                    break Label_0318;
                }
            }
            try {
                final Optional<InputDataResult> optional = this.skinStorage.findOrCreateSkinData(skinInput);
                if (optional.isPresent() ^ true) {
                    sender.sendMessage(Message.NOT_PREMIUM, new TagResolver[0]);
                    return false;
                }
                this.playerStorage.setSkinIdOfPlayer(target.getUniqueId(), optional.get().getIdentifier());
                this.skinApplier.applySkin(target.getAs(Object.class), optional.get().getProperty());
                this.setCoolDown(sender, CommandConfig.SKIN_CHANGE_COOLDOWN);
                return true;
            }
            catch (final DataRequestException | MineSkinException e2) {
                ComponentHelper.sendException(e2, sender, this.locale, this.logger);
            }
        }
        this.playerStorage.setSkinIdOfPlayer(target.getUniqueId(), oldSkinId.orElse(null));
        return false;
    }
    
    private void setCoolDown(final SRCommandSender sender, final Property<Integer> time) {
        if (sender instanceof SRPlayer) {
            final SRPlayer player = (SRPlayer)sender;
            final UUID senderUUID = player.getUniqueId();
            this.cooldownStorage.setCooldown(senderUUID, this.settings.getProperty(time), TimeUnit.SECONDS);
        }
    }
    
    private boolean isDisabledSkin(final String skinName) {
        if (this.settings.getProperty(CommandConfig.DISABLED_SKINS_ENABLED)) {
            final Stream<Object> stream = this.settings.getProperty(CommandConfig.DISABLED_SKINS).stream();
            Objects.requireNonNull(skinName);
            if (stream.anyMatch((Predicate<? super Object>)skinName::equalsIgnoreCase)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean allowedSkinUrl(final String url) {
        if (!this.settings.getProperty(CommandConfig.RESTRICT_SKIN_URLS_ENABLED)) {
            return true;
        }
        for (final String possiblyAllowedUrl : this.settings.getProperty(CommandConfig.RESTRICT_SKIN_URLS_LIST)) {
            if (url.startsWith(possiblyAllowedUrl)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean canSetSkin(final SRCommandSender sender, final String skinName) {
        if (this.settings.getProperty(CommandConfig.PER_SKIN_PERMISSIONS) && !sender.hasPermission(PermissionRegistry.forSkin(skinName))) {
            if (sender.hasPermission(PermissionRegistry.OWN_SKIN) && sender instanceof SRPlayer) {
                final SRPlayer player = (SRPlayer)sender;
                if (skinName.equalsIgnoreCase(player.getName())) {
                    return true;
                }
            }
            sender.sendMessage(Message.PLAYER_HAS_NO_PERMISSION_SKIN, new TagResolver[0]);
            return false;
        }
        if (ValidationUtil.validSkinUrl(skinName) && !sender.hasPermission(PermissionRegistry.SKIN_SET_URL)) {
            sender.sendMessage(Message.PLAYER_HAS_NO_PERMISSION_URL, new TagResolver[0]);
            return false;
        }
        return true;
    }
    
    private boolean senderEqual(final SRCommandSender sender, final SRCommandSender other) {
        if (sender instanceof SRPlayer) {
            final SRPlayer player = (SRPlayer)sender;
            if (other instanceof SRPlayer) {
                final SRPlayer otherPlayer = (SRPlayer)other;
                return player.getUniqueId().equals(otherPlayer.getUniqueId());
            }
        }
        return !(sender instanceof SRPlayer) && !(other instanceof SRPlayer);
    }
    
    @Inject
    public SkinCommand(final SRPlatformAdapter<?, ?> adapter, final SRPlugin plugin, final SettingsManager settings, final CooldownStorage cooldownStorage, final SkinStorage skinStorage, final PlayerStorage playerStorage, final SkinsRestorerLocale locale, final SRLogger logger, final SharedSkinApplier<Object> skinApplier, final MineSkinAPI mineSkinAPI, final CommandManager<SRCommandSender> commandManager) {
        this.adapter = adapter;
        this.plugin = plugin;
        this.settings = settings;
        this.cooldownStorage = cooldownStorage;
        this.skinStorage = skinStorage;
        this.playerStorage = playerStorage;
        this.locale = locale;
        this.logger = logger;
        this.skinApplier = skinApplier;
        this.mineSkinAPI = mineSkinAPI;
        this.commandManager = commandManager;
    }
}
