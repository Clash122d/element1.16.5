// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tag.Tag;
import java.util.function.Predicate;
import java.text.NumberFormat;
import java.util.regex.Pattern;
import java.util.Map;
import org.bukkit.event.EventPriority;
import com.earth2me.essentials.signs.EssentialsSign;
import org.bukkit.Material;
import java.util.List;
import com.earth2me.essentials.libs.configurate.CommentedConfigurationNode;
import java.util.Set;
import java.math.BigDecimal;
import com.earth2me.essentials.commands.IEssentialsCommand;
import net.essentialsx.api.v2.ChatType;
import com.earth2me.essentials.textreader.IText;
import java.io.File;

public interface ISettings extends IConf
{
    File getConfigFile();
    
    boolean areSignsDisabled();
    
    IText getAnnounceNewPlayerFormat();
    
    boolean getAnnounceNewPlayers();
    
    String getNewPlayerKit();
    
    String getBackupCommand();
    
    long getBackupInterval();
    
    boolean isAlwaysRunBackup();
    
    String getChatFormat(final String group);
    
    String getChatFormat(final String group, final ChatType chatType);
    
    String getWorldAlias(final String world);
    
    int getChatRadius();
    
    int getNearRadius();
    
    char getChatShout();
    
    char getChatQuestion();
    
    boolean isShoutDefault();
    
    boolean isPersistShout();
    
    boolean isChatQuestionEnabled();
    
    boolean isUsePaperChatEvent();
    
    BigDecimal getCommandCost(final IEssentialsCommand cmd);
    
    BigDecimal getCommandCost(final String label);
    
    String getCurrencySymbol();
    
    boolean isCurrencySymbolSuffixed();
    
    int getOversizedStackSize();
    
    int getDefaultStackSize();
    
    double getHealCooldown();
    
    Set<String> getSocialSpyCommands();
    
    boolean getSocialSpyListenMutedPlayers();
    
    boolean isSocialSpyMessages();
    
    boolean isSocialSpyDisplayNames();
    
    Set<String> getMuteCommands();
    
    @Deprecated
    CommentedConfigurationNode getKitSection();
    
    boolean isSkippingUsedOneTimeKitsFromKitList();
    
    String getLocale();
    
    boolean isPerPlayerLocale();
    
    String getNewbieSpawn();
    
    String getNicknamePrefix();
    
    String getOperatorColor() throws Exception;
    
    boolean getPerWarpPermission();
    
    boolean getProtectBoolean(final String configName, final boolean def);
    
    int getProtectCreeperMaxHeight();
    
    List<Material> getProtectList(final String configName);
    
    List<String> getProtectListRaw(final String configName);
    
    boolean getProtectPreventSpawn(final String creatureName);
    
    String getProtectString(final String configName);
    
    boolean getRespawnAtHome();
    
    String getRandomSpawnLocation();
    
    String getRandomRespawnLocation();
    
    boolean isRespawnAtAnchor();
    
    Set getMultipleHomes();
    
    int getHomeLimit(final String set);
    
    int getHomeLimit(final User user);
    
    int getSpawnMobLimit();
    
    BigDecimal getStartingBalance();
    
    boolean isTeleportSafetyEnabled();
    
    boolean isForceDisableTeleportSafety();
    
    boolean isAlwaysTeleportSafety();
    
    boolean isTeleportPassengerDismount();
    
    boolean isForcePassengerTeleport();
    
    double getTeleportCooldown();
    
    double getTeleportDelay();
    
    boolean hidePermissionlessHelp();
    
    boolean isCommandDisabled(final IEssentialsCommand cmd);
    
    boolean isCommandDisabled(final String label);
    
    Set<String> getDisabledCommands();
    
    boolean isVerboseCommandUsages();
    
    boolean isCommandOverridden(final String name);
    
    boolean isDebug();
    
    void setDebug(final boolean debug);
    
    boolean isEcoDisabled();
    
    @Deprecated
    boolean isTradeInStacks(final int id);
    
    boolean isTradeInStacks(final Material type);
    
    List<Material> itemSpawnBlacklist();
    
    List<EssentialsSign> enabledSigns();
    
    boolean permissionBasedItemSpawn();
    
    boolean showNonEssCommandsInHelp();
    
    boolean warnOnBuildDisallow();
    
    boolean warnOnSmite();
    
    BigDecimal getMaxMoney();
    
    BigDecimal getMinMoney();
    
    boolean isEcoLogEnabled();
    
    boolean isEcoLogUpdateEnabled();
    
    boolean realNamesOnList();
    
    boolean removeGodOnDisconnect();
    
    boolean changeDisplayName();
    
    boolean changePlayerListName();
    
    boolean changeTabCompleteName();
    
    boolean isPlayerCommand(final String string);
    
    boolean useBukkitPermissions();
    
    boolean addPrefixSuffix();
    
    boolean disablePrefix();
    
    boolean disableSuffix();
    
    long getAutoAfk();
    
    long getAutoAfkKick();
    
    boolean getFreezeAfkPlayers();
    
    boolean cancelAfkOnMove();
    
    boolean cancelAfkOnInteract();
    
    boolean cancelAfkOnChat();
    
    boolean sleepIgnoresAfkPlayers();
    
    boolean sleepIgnoresVanishedPlayers();
    
    boolean isAfkListName();
    
    String getAfkListName();
    
    boolean broadcastAfkMessage();
    
    boolean areDeathMessagesEnabled();
    
    KeepInvPolicy getVanishingItemsPolicy();
    
    KeepInvPolicy getBindingItemsPolicy();
    
    int getJoinQuitMessagePlayerCount();
    
    boolean hasJoinQuitMessagePlayerCount();
    
    Set<String> getNoGodWorlds();
    
    boolean getUpdateBedAtDaytime();
    
    boolean allowUnsafeEnchantments();
    
    boolean getRepairEnchanted();
    
    boolean isWorldTeleportPermissions();
    
    boolean isWorldHomePermissions();
    
    int getMaxTreeCommandRange();
    
    boolean registerBackInListener();
    
    boolean getDisableItemPickupWhileAfk();
    
    EventPriority getRespawnPriority();
    
    EventPriority getSpawnJoinPriority();
    
    long getTpaAcceptCancellation();
    
    int getTpaMaxRequests();
    
    long getTeleportInvulnerability();
    
    boolean isTeleportInvulnerability();
    
    long getLoginAttackDelay();
    
    int getSignUsePerSecond();
    
    double getMaxFlySpeed();
    
    double getMaxWalkSpeed();
    
    int getMailsPerMinute();
    
    long getEconomyLagWarning();
    
    long getPermissionsLagWarning();
    
    void setEssentialsChatActive(final boolean b);
    
    long getMaxMute();
    
    long getMaxTempban();
    
    Map<String, Object> getListGroupConfig();
    
    int getMaxNickLength();
    
    boolean ignoreColorsInMaxLength();
    
    boolean hideDisplayNameInVanish();
    
    int getMaxUserCacheCount();
    
    long getMaxUserCacheValueExpiry();
    
    boolean allowSilentJoinQuit();
    
    boolean isCustomJoinMessage();
    
    String getCustomJoinMessage();
    
    boolean isCustomQuitMessage();
    
    String getCustomQuitMessage();
    
    String getCustomNewUsernameMessage();
    
    boolean isCustomNewUsernameMessage();
    
    boolean isCustomServerFullMessage();
    
    boolean isNotifyNoNewMail();
    
    boolean isDropItemsIfFull();
    
    boolean isLastMessageReplyRecipient();
    
    boolean isReplyToVanished();
    
    BigDecimal getMinimumPayAmount();
    
    boolean isPayExcludesIgnoreList();
    
    long getLastMessageReplyRecipientTimeout();
    
    boolean isMilkBucketEasterEggEnabled();
    
    boolean isSendFlyEnableOnJoin();
    
    boolean isWorldTimePermissions();
    
    boolean isSpawnOnJoin();
    
    List<String> getSpawnOnJoinGroups();
    
    boolean isUserInSpawnOnJoinGroup(final IUser user);
    
    boolean isTeleportToCenterLocation();
    
    boolean isCommandCooldownsEnabled();
    
    boolean isWorldChangeFlyResetEnabled();
    
    boolean isWorldChangePreserveFlying();
    
    boolean isWorldChangeSpeedResetEnabled();
    
    long getCommandCooldownMs(final String label);
    
    Map.Entry<Pattern, Long> getCommandCooldownEntry(final String label);
    
    boolean isCommandCooldownPersistent(final String label);
    
    boolean isNpcsInBalanceRanking();
    
    NumberFormat getCurrencyFormat();
    
    List<EssentialsSign> getUnprotectedSignNames();
    
    boolean isKitAutoEquip();
    
    boolean isPastebinCreateKit();
    
    boolean isUseBetterKits();
    
    boolean isAllowBulkBuySell();
    
    boolean isAllowSellNamedItems();
    
    boolean isAddingPrefixInPlayerlist();
    
    boolean isAddingSuffixInPlayerlist();
    
    int getNotifyPlayerOfMailCooldown();
    
    int getMotdDelay();
    
    boolean isDirectHatAllowed();
    
    List<String> getDefaultEnabledConfirmCommands();
    
    boolean isConfirmCommandEnabledByDefault(final String commandName);
    
    TeleportWhenFreePolicy getTeleportWhenFreePolicy();
    
    boolean isJailOnlineTime();
    
    boolean isCompassTowardsHomePerm();
    
    boolean isAllowWorldInBroadcastworld();
    
    String getItemDbType();
    
    boolean allowOldIdSigns();
    
    boolean isWaterSafe();
    
    boolean isSafeUsermap();
    
    boolean logCommandBlockCommands();
    
    Set<Predicate<String>> getNickBlacklist();
    
    double getMaxProjectileSpeed();
    
    boolean isRemovingEffectsOnHeal();
    
    boolean isSpawnIfNoHome();
    
    boolean isConfirmHomeOverwrite();
    
    boolean infoAfterDeath();
    
    boolean isRespawnAtBed();
    
    boolean isUpdateCheckEnabled();
    
    boolean showZeroBaltop();
    
    BigDecimal getMultiplier(final User user);
    
    int getMaxItemLore();
    
    Tag getPrimaryColor();
    
    Tag getSecondaryColor();
    
    BigDecimal getBaltopMinBalance();
    
    long getBaltopMinPlaytime();
    
    public enum KeepInvPolicy
    {
        KEEP, 
        DELETE, 
        DROP;
    }
    
    public enum TeleportWhenFreePolicy
    {
        SPAWN, 
        BACK, 
        OFF;
    }
}
