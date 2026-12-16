// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import com.earth2me.essentials.libs.kyori.adventure.text.serializer.ComponentSerializer;
import com.earth2me.essentials.utils.EnumUtil;
import com.earth2me.essentials.api.IAsyncTeleport;
import java.util.Set;
import org.bukkit.block.Block;
import net.essentialsx.api.v2.services.mail.MailSender;
import com.earth2me.essentials.craftbukkit.Inventories;
import org.bukkit.inventory.ItemStack;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import net.ess3.provider.PlayerLocaleProvider;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.text.ComponentLike;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import net.ess3.api.events.MuteStatusChangeEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import java.util.concurrent.CompletableFuture;
import net.ess3.api.events.JailStatusChangeEvent;
import net.ess3.api.events.AfkStatusChangeEvent;
import com.earth2me.essentials.economy.EconomyLayer;
import org.bukkit.OfflinePlayer;
import com.earth2me.essentials.economy.EconomyLayers;
import com.earth2me.essentials.utils.FormatUtil;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Material;
import org.bukkit.event.Event;
import net.essentialsx.api.v2.events.TransactionEvent;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.events.UserBalanceUpdateEvent;
import net.ess3.api.MaxMoneyException;
import java.util.Calendar;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.utils.DateUtil;
import java.util.GregorianCalendar;
import com.earth2me.essentials.utils.TriState;
import java.util.logging.Level;
import com.earth2me.essentials.commands.IEssentialsCommand;
import com.earth2me.essentials.messaging.SimpleMessageRecipient;
import com.google.common.collect.Lists;
import java.util.WeakHashMap;
import net.ess3.api.IEssentials;
import org.bukkit.entity.Player;
import java.util.Locale;
import java.util.List;
import org.bukkit.Location;
import java.util.LinkedHashMap;
import java.math.BigDecimal;
import java.util.Map;
import org.bukkit.Statistic;
import net.ess3.api.IUser;
import com.earth2me.essentials.messaging.IMessageRecipient;

public class User extends UserData implements Comparable<User>, IMessageRecipient, IUser
{
    private static final Statistic PLAY_ONE_TICK;
    private final IMessageRecipient messageRecipient;
    private final transient AsyncTeleport teleport;
    private final Map<User, BigDecimal> confirmingPayments;
    private String confirmingClearCommand;
    private String lastHomeConfirmation;
    private final transient LinkedHashMap<String, TpaRequest> teleportRequestQueue;
    private transient boolean vanished;
    private boolean hidden;
    private boolean leavingHidden;
    private boolean rightClickJump;
    private boolean invSee;
    private boolean recipeSee;
    private boolean enderSee;
    private boolean ignoreMsg;
    private Boolean toggleShout;
    private boolean freeze;
    private String afkMessage;
    private long afkSince;
    private transient Location afkPosition;
    private transient long lastOnlineActivity;
    private transient long lastThrottledAction;
    private transient long lastActivity;
    private transient long teleportInvulnerabilityTimestamp;
    private long lastNotifiedAboutMailsMs;
    private long lastHomeConfirmationTimestamp;
    private final transient List<String> signCopy;
    private transient long lastVanishTime;
    private transient int flightTick;
    private String lastLocaleString;
    private Locale playerLocale;
    
    public User(final Player base, final IEssentials ess) {
        super(base, ess);
        this.confirmingPayments = new WeakHashMap<User, BigDecimal>();
        this.teleportRequestQueue = new LinkedHashMap<String, TpaRequest>();
        this.hidden = false;
        this.leavingHidden = false;
        this.rightClickJump = false;
        this.invSee = false;
        this.recipeSee = false;
        this.enderSee = false;
        this.ignoreMsg = false;
        this.freeze = false;
        this.afkPosition = null;
        this.lastActivity = System.currentTimeMillis();
        this.teleportInvulnerabilityTimestamp = 0L;
        this.signCopy = Lists.newArrayList((Object[])new String[] { "", "", "", "" });
        this.lastVanishTime = System.currentTimeMillis();
        this.flightTick = -1;
        this.teleport = new AsyncTeleport(this, ess);
        if (this.isAfk()) {
            this.afkPosition = this.getLocation();
        }
        if (this.getBase().isOnline()) {
            this.lastOnlineActivity = System.currentTimeMillis();
        }
        this.messageRecipient = new SimpleMessageRecipient(ess, this);
    }
    
    public void update(final Player base) {
        this.setBase(base);
    }
    
    public IEssentials getEssentials() {
        return this.ess;
    }
    
    @Override
    public boolean isAuthorized(final IEssentialsCommand cmd) {
        return this.isAuthorized(cmd, "essentials.");
    }
    
    @Override
    public boolean isAuthorized(final IEssentialsCommand cmd, final String permissionPrefix) {
        return this.isAuthorized(permissionPrefix + (cmd.getName().equals("r") ? "msg" : cmd.getName()));
    }
    
    @Override
    public boolean isAuthorized(final String node) {
        final boolean result = this.isAuthorizedCheck(node);
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "checking if " + this.base.getName() + " has " + node + " - " + result);
        }
        return result;
    }
    
    @Override
    public boolean isPermissionSet(final String node) {
        final boolean result = this.isPermSetCheck(node);
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "checking if " + this.base.getName() + " has " + node + " (set-explicit) - " + result);
        }
        return result;
    }
    
    public TriState isAuthorizedExact(final String node) {
        return this.isAuthorizedExactCheck(node);
    }
    
    private boolean isAuthorizedCheck(final String node) {
        if (this.base instanceof OfflinePlayerStub) {
            return false;
        }
        try {
            return this.ess.getPermissionsHandler().hasPermission(this.base, node);
        }
        catch (final Exception ex) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage(), ex);
            }
            else {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage());
            }
            return false;
        }
    }
    
    private boolean isPermSetCheck(final String node) {
        if (this.base instanceof OfflinePlayerStub) {
            return false;
        }
        try {
            return this.ess.getPermissionsHandler().isPermissionSet(this.base, node);
        }
        catch (final Exception ex) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage(), ex);
            }
            else {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage());
            }
            return false;
        }
    }
    
    private TriState isAuthorizedExactCheck(final String node) {
        if (this.base instanceof OfflinePlayerStub) {
            return TriState.UNSET;
        }
        try {
            return this.ess.getPermissionsHandler().isPermissionSetExact(this.base, node);
        }
        catch (final Exception ex) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage(), ex);
            }
            else {
                this.ess.getLogger().log(Level.SEVERE, "Permission System Error: " + this.ess.getPermissionsHandler().getName() + " returned: " + ex.getMessage());
            }
            return TriState.UNSET;
        }
    }
    
    @Override
    public void healCooldown() throws Exception {
        final Calendar now = new GregorianCalendar();
        if (this.getLastHealTimestamp() > 0L) {
            final double cooldown = this.ess.getSettings().getHealCooldown();
            final Calendar cooldownTime = new GregorianCalendar();
            cooldownTime.setTimeInMillis(this.getLastHealTimestamp());
            cooldownTime.add(13, (int)cooldown);
            cooldownTime.add(14, (int)(cooldown * 1000.0 % 1000.0));
            if (cooldownTime.after(now) && !this.isAuthorized("essentials.heal.cooldown.bypass")) {
                throw new TranslatableException("timeBeforeHeal", new Object[] { DateUtil.formatDateDiff(cooldownTime.getTimeInMillis()) });
            }
        }
        this.setLastHealTimestamp(now.getTimeInMillis());
    }
    
    @Override
    public void giveMoney(final BigDecimal value) throws MaxMoneyException {
        this.giveMoney(value, null);
    }
    
    @Override
    public void giveMoney(final BigDecimal value, final CommandSource initiator) throws MaxMoneyException {
        this.giveMoney(value, initiator, UserBalanceUpdateEvent.Cause.UNKNOWN);
    }
    
    public void giveMoney(final BigDecimal value, final CommandSource initiator, final UserBalanceUpdateEvent.Cause cause) throws MaxMoneyException {
        if (value.signum() == 0) {
            return;
        }
        this.setMoney(this.getMoney().add(value), cause);
        this.sendTl("addedToAccount", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)));
        if (initiator != null) {
            initiator.sendTl("addedToOthersAccount", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)), this.getDisplayName(), AdventureUtil.parsed(NumberUtil.displayCurrency(this.getMoney(), this.ess)));
        }
    }
    
    @Override
    public void payUser(final User reciever, final BigDecimal value) throws Exception {
        this.payUser(reciever, value, UserBalanceUpdateEvent.Cause.UNKNOWN);
    }
    
    public void payUser(final User reciever, final BigDecimal value, final UserBalanceUpdateEvent.Cause cause) throws Exception {
        if (value.compareTo(BigDecimal.ZERO) < 1) {
            throw new Exception(I18n.tlLocale(this.playerLocale, "payMustBePositive", new Object[0]));
        }
        if (this.canAfford(value)) {
            this.setMoney(this.getMoney().subtract(value), cause);
            reciever.setMoney(reciever.getMoney().add(value), cause);
            this.sendTl("moneySentTo", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)), reciever.getDisplayName());
            reciever.sendTl("moneyRecievedFrom", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)), this.getDisplayName());
            final TransactionEvent transactionEvent = new TransactionEvent(this.getSource(), reciever, value);
            this.ess.getServer().getPluginManager().callEvent((Event)transactionEvent);
            return;
        }
        throw new ChargeException("notEnoughMoney", new Object[] { AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)) });
    }
    
    @Override
    public void takeMoney(final BigDecimal value) {
        this.takeMoney(value, null);
    }
    
    @Override
    public void takeMoney(final BigDecimal value, final CommandSource initiator) {
        this.takeMoney(value, initiator, UserBalanceUpdateEvent.Cause.UNKNOWN);
    }
    
    public void takeMoney(final BigDecimal value, final CommandSource initiator, final UserBalanceUpdateEvent.Cause cause) {
        if (value.signum() == 0) {
            return;
        }
        try {
            this.setMoney(this.getMoney().subtract(value), cause);
        }
        catch (final MaxMoneyException ex) {
            this.ess.getLogger().log(Level.WARNING, "Invalid call to takeMoney, total balance can't be more than the max-money limit.", ex);
        }
        this.sendTl("takenFromAccount", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)));
        if (initiator != null) {
            initiator.sendTl("takenFromOthersAccount", AdventureUtil.parsed(NumberUtil.displayCurrency(value, this.ess)), this.getDisplayName(), AdventureUtil.parsed(NumberUtil.displayCurrency(this.getMoney(), this.ess)));
        }
    }
    
    @Override
    public boolean canAfford(final BigDecimal cost) {
        return this.canAfford(cost, true);
    }
    
    public boolean canAfford(final BigDecimal cost, final boolean permcheck) {
        if (cost.signum() <= 0) {
            return true;
        }
        final BigDecimal remainingBalance = this.getMoney().subtract(cost);
        if (!permcheck || this.isAuthorized("essentials.eco.loan")) {
            return remainingBalance.compareTo(this.ess.getSettings().getMinMoney()) >= 0;
        }
        return remainingBalance.signum() >= 0;
    }
    
    public void dispose() {
        this.ess.runTaskAsynchronously(this::_dispose);
    }
    
    private void _dispose() {
        if (!this.base.isOnline()) {
            this.base = (Player)new OfflinePlayerStub(this.getConfigUUID(), this.ess.getServer());
        }
        this.cleanup();
    }
    
    @Override
    public Boolean canSpawnItem(final Material material) {
        if (!this.ess.getSettings().permissionBasedItemSpawn()) {
            return this.isAuthorized("essentials.itemspawn.exempt") || !this.ess.getSettings().itemSpawnBlacklist().contains(material);
        }
        final String name = material.toString().toLowerCase(Locale.ENGLISH).replace("_", "");
        if (this.isAuthorized("essentials.itemspawn.item-all") || this.isAuthorized("essentials.itemspawn.item-" + name)) {
            return true;
        }
        if (VersionUtil.PRE_FLATTENING) {
            final int id = material.getId();
            return this.isAuthorized("essentials.itemspawn.item-" + id);
        }
        return false;
    }
    
    @Override
    public void setLastLocation() {
        this.setLastLocation(this.getLocation());
    }
    
    @Override
    public void setLogoutLocation() {
        this.setLogoutLocation(this.getLocation());
    }
    
    @Override
    public void requestTeleport(final User player, final boolean here) {
        final TpaRequest request = this.teleportRequestQueue.getOrDefault(player.getName(), new TpaRequest(player.getName(), player.getUUID()));
        request.setTime(System.currentTimeMillis());
        request.setHere(here);
        request.setLocation(here ? player.getLocation() : this.getLocation());
        this.teleportRequestQueue.remove(request.getName());
        if (this.teleportRequestQueue.size() >= this.ess.getSettings().getTpaMaxRequests()) {
            final List<String> keys = new ArrayList<String>(this.teleportRequestQueue.keySet());
            this.teleportRequestQueue.remove(keys.get(keys.size() - 1));
        }
        this.teleportRequestQueue.put(request.getName(), request);
    }
    
    public Collection<String> getPendingTpaKeys() {
        return this.teleportRequestQueue.keySet();
    }
    
    @Override
    public boolean hasPendingTpaRequests(final boolean inform, final boolean excludeHere) {
        return this.getNextTpaRequest(inform, false, excludeHere) != null;
    }
    
    public boolean hasOutstandingTpaRequest(final String playerUsername, final boolean here) {
        final TpaRequest request = this.getOutstandingTpaRequest(playerUsername, false);
        return request != null && request.isHere() == here;
    }
    
    public TpaRequest getOutstandingTpaRequest(final String playerUsername, final boolean inform) {
        if (!this.teleportRequestQueue.containsKey(playerUsername)) {
            return null;
        }
        final long timeout = this.ess.getSettings().getTpaAcceptCancellation();
        final TpaRequest request = this.teleportRequestQueue.get(playerUsername);
        if (timeout < 1L || System.currentTimeMillis() - request.getTime() <= timeout * 1000L) {
            return request;
        }
        this.teleportRequestQueue.remove(playerUsername);
        if (inform) {
            this.sendTl("requestTimedOutFrom", this.ess.getUser(request.getRequesterUuid()).getDisplayName());
        }
        return null;
    }
    
    public TpaRequest removeTpaRequest(final String playerUsername) {
        return this.teleportRequestQueue.remove(playerUsername);
    }
    
    @Override
    public TpaRequest getNextTpaRequest(final boolean inform, final boolean ignoreExpirations, final boolean excludeHere) {
        if (this.teleportRequestQueue.isEmpty()) {
            return null;
        }
        final long timeout = this.ess.getSettings().getTpaAcceptCancellation();
        final List<String> keys = new ArrayList<String>(this.teleportRequestQueue.keySet());
        Collections.reverse(keys);
        TpaRequest nextRequest = null;
        for (final String key : keys) {
            final TpaRequest request = this.teleportRequestQueue.get(key);
            if (timeout < 1L || System.currentTimeMillis() - request.getTime() <= TimeUnit.SECONDS.toMillis(timeout)) {
                if (excludeHere && request.isHere()) {
                    continue;
                }
                if (ignoreExpirations) {
                    return request;
                }
                if (nextRequest != null) {
                    continue;
                }
                nextRequest = request;
            }
            else {
                if (inform) {
                    this.sendTl("requestTimedOutFrom", this.ess.getUser(request.getRequesterUuid()).getDisplayName());
                }
                this.teleportRequestQueue.remove(key);
            }
        }
        return nextRequest;
    }
    
    public String getNick() {
        return this.getNick(true, true);
    }
    
    public String getNick(final boolean longNick) {
        return this.getNick(true, true);
    }
    
    public String getNick(final boolean longNick, final boolean withPrefix, final boolean withSuffix) {
        return this.getNick(withPrefix, withSuffix);
    }
    
    public String getNick(final boolean withPrefix, final boolean withSuffix) {
        final StringBuilder prefix = new StringBuilder();
        String suffix = "";
        final String nick = this.getNickname();
        String nickname;
        if (this.ess.getSettings().isCommandDisabled("nick") || nick == null || nick.isEmpty() || nick.equals(this.getName())) {
            nickname = this.getName();
        }
        else if (nick.equalsIgnoreCase(this.getName())) {
            nickname = nick;
        }
        else {
            if (this.isAuthorized("essentials.nick.hideprefix")) {
                nickname = nick;
            }
            else {
                nickname = FormatUtil.replaceFormat(this.ess.getSettings().getNicknamePrefix()) + nick;
            }
            suffix = "§r";
        }
        if (this.getBase().isOp()) {
            try {
                final String opPrefix = this.ess.getSettings().getOperatorColor();
                if (opPrefix != null && !opPrefix.isEmpty()) {
                    prefix.insert(0, opPrefix);
                    suffix = "§r";
                }
            }
            catch (final Exception e) {
                if (this.ess.getSettings().isDebug()) {
                    e.printStackTrace();
                }
            }
        }
        if (this.ess.getSettings().addPrefixSuffix()) {
            if (withPrefix || !this.ess.getSettings().disablePrefix()) {
                final String ptext = FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getPrefix(this.base));
                prefix.insert(0, ptext);
                suffix = "§r";
            }
            if (withSuffix || !this.ess.getSettings().disableSuffix()) {
                final String stext = FormatUtil.replaceFormat(this.ess.getPermissionsHandler().getSuffix(this.base));
                suffix = stext + "§r";
                suffix = suffix.replace("§f§r", "§r").replace("§r§r", "§r");
            }
        }
        final String strPrefix = prefix.toString();
        String output = strPrefix + nickname + suffix;
        if (output.charAt(output.length() - 1) == '§') {
            output = output.substring(0, output.length() - 1);
        }
        return output;
    }
    
    public void setDisplayNick() {
        if (this.base.isOnline() && this.ess.getSettings().changeDisplayName()) {
            this.getBase().setDisplayName(this.getNick(true));
            if (this.isAfk()) {
                this.updateAfkListName();
            }
            else if (this.ess.getSettings().changePlayerListName()) {
                final String name = this.getNick(this.ess.getSettings().isAddingPrefixInPlayerlist(), this.ess.getSettings().isAddingSuffixInPlayerlist());
                try {
                    this.getBase().setPlayerListName(name);
                }
                catch (final IllegalArgumentException e) {
                    if (this.ess.getSettings().isDebug()) {
                        this.ess.getLogger().log(Level.INFO, "Playerlist for " + name + " was not updated. Name clashed with another online player.");
                    }
                }
            }
        }
    }
    
    @Override
    public String getDisplayName() {
        return (super.getBase().getDisplayName() == null || (this.ess.getSettings().hideDisplayNameInVanish() && this.isHidden())) ? super.getBase().getName() : super.getBase().getDisplayName();
    }
    
    @Override
    public String getFormattedNickname() {
        final String rawNickname = this.getNickname();
        if (rawNickname == null) {
            return null;
        }
        return FormatUtil.replaceFormat(this.ess.getSettings().getNicknamePrefix() + rawNickname);
    }
    
    @Override
    public AsyncTeleport getAsyncTeleport() {
        return this.teleport;
    }
    
    public long getLastOnlineActivity() {
        return this.lastOnlineActivity;
    }
    
    public void setLastOnlineActivity(final long timestamp) {
        this.lastOnlineActivity = timestamp;
    }
    
    @Override
    public BigDecimal getMoney() {
        final long start = System.nanoTime();
        final BigDecimal value = this._getMoney();
        final long elapsed = System.nanoTime() - start;
        if (elapsed > this.ess.getSettings().getEconomyLagWarning()) {
            this.ess.getLogger().log(Level.INFO, "Lag Notice - Slow Economy Response - Request took over {0}ms!", elapsed / 1000000.0);
        }
        return value;
    }
    
    @Override
    public void setMoney(final BigDecimal value) throws MaxMoneyException {
        this.setMoney(value, UserBalanceUpdateEvent.Cause.UNKNOWN);
    }
    
    private BigDecimal _getMoney() {
        if (this.ess.getSettings().isEcoDisabled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("Internal economy functions disabled, aborting balance check.");
            }
            return BigDecimal.ZERO;
        }
        final EconomyLayer layer = EconomyLayers.getSelectedLayer();
        if (layer != null && (layer.hasAccount((OfflinePlayer)this.getBase()) || layer.createPlayerAccount((OfflinePlayer)this.getBase()))) {
            return layer.getBalance((OfflinePlayer)this.getBase());
        }
        return super.getMoney();
    }
    
    public void setMoney(final BigDecimal value, final UserBalanceUpdateEvent.Cause cause) throws MaxMoneyException {
        if (this.ess.getSettings().isEcoDisabled()) {
            if (this.ess.getSettings().isDebug()) {
                this.ess.getLogger().info("Internal economy functions disabled, aborting balance change.");
            }
            return;
        }
        final BigDecimal oldBalance = this._getMoney();
        final UserBalanceUpdateEvent updateEvent = new UserBalanceUpdateEvent(this.getBase(), oldBalance, value, cause);
        this.ess.getServer().getPluginManager().callEvent((Event)updateEvent);
        final BigDecimal newBalance = updateEvent.getNewBalance();
        final EconomyLayer layer = EconomyLayers.getSelectedLayer();
        if (layer != null && (layer.hasAccount((OfflinePlayer)this.getBase()) || layer.createPlayerAccount((OfflinePlayer)this.getBase()))) {
            layer.set((OfflinePlayer)this.getBase(), newBalance);
        }
        super.setMoney(newBalance, true);
        Trade.log("Update", "Set", "API", this.getName(), new Trade(newBalance, this.ess), null, null, null, newBalance, this.ess);
    }
    
    public void updateMoneyCache(final BigDecimal value) {
        if (this.ess.getSettings().isEcoDisabled() || !EconomyLayers.isLayerSelected() || super.getMoney().equals(value)) {
            return;
        }
        try {
            super.setMoney(value, false);
        }
        catch (final MaxMoneyException ex) {}
    }
    
    @Override
    public void setAfk(final boolean set) {
        this.setAfk(set, AfkStatusChangeEvent.Cause.UNKNOWN);
    }
    
    @Override
    public void setAfk(final boolean set, final AfkStatusChangeEvent.Cause cause) {
        final AfkStatusChangeEvent afkEvent = new AfkStatusChangeEvent(this, set, cause);
        this.ess.getServer().getPluginManager().callEvent((Event)afkEvent);
        if (afkEvent.isCancelled()) {
            return;
        }
        this.getBase().setSleepingIgnored(this.isAuthorized("essentials.sleepingignored") || (set && this.ess.getSettings().sleepIgnoresAfkPlayers()));
        if (set && !this.isAfk()) {
            this.afkPosition = this.getLocation();
            this.afkSince = System.currentTimeMillis();
        }
        else if (!set && this.isAfk()) {
            this.afkPosition = null;
            this.afkMessage = null;
            this.afkSince = 0L;
        }
        this._setAfk(set);
        this.updateAfkListName();
    }
    
    private void updateAfkListName() {
        if (this.ess.getSettings().isAfkListName()) {
            if (this.isAfk()) {
                final String afkName = this.ess.getSettings().getAfkListName().replace("{PLAYER}", this.getDisplayName()).replace("{USERNAME}", this.getName());
                this.getBase().setPlayerListName(afkName);
            }
            else {
                this.getBase().setPlayerListName((String)null);
                this.setDisplayNick();
            }
        }
    }
    
    @Deprecated
    public boolean toggleAfk() {
        return this.toggleAfk(AfkStatusChangeEvent.Cause.UNKNOWN);
    }
    
    public boolean toggleAfk(final AfkStatusChangeEvent.Cause cause) {
        this.setAfk(!this.isAfk(), cause);
        return this.isAfk();
    }
    
    @Override
    public boolean isHiddenFrom(final Player player) {
        return this.getBase() instanceof OfflinePlayerStub || player instanceof OfflinePlayerStub || !player.canSee(this.getBase());
    }
    
    @Override
    public boolean isHidden() {
        return this.hidden;
    }
    
    @Override
    public boolean isLeavingHidden() {
        return this.leavingHidden;
    }
    
    @Override
    public void setLeavingHidden(final boolean leavingHidden) {
        this.leavingHidden = leavingHidden;
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        this.hidden = hidden;
        if (hidden) {
            this.setLastLogout(this.getLastOnlineActivity());
        }
    }
    
    public boolean isHidden(final Player player) {
        return this.hidden || this.isHiddenFrom(player);
    }
    
    @Override
    public String getFormattedJailTime() {
        return DateUtil.formatDateDiff((this.getOnlineJailedTime() > 0L) ? this.getOnlineJailExpireTime() : this.getJailTimeout());
    }
    
    private long getOnlineJailExpireTime() {
        return (this.getOnlineJailedTime() - this.getBase().getStatistic(User.PLAY_ONE_TICK)) * 50L + System.currentTimeMillis();
    }
    
    public boolean checkJailTimeout(final long currentTime) {
        if (this.getJailTimeout() > 0L) {
            if (this.getOnlineJailedTime() > 0L && this.getOnlineJailedTime() > this.getBase().getStatistic(User.PLAY_ONE_TICK)) {
                return false;
            }
            if (this.getJailTimeout() < currentTime && this.isJailed()) {
                final JailStatusChangeEvent event = new JailStatusChangeEvent(this, null, false);
                this.ess.getServer().getPluginManager().callEvent((Event)event);
                if (!event.isCancelled()) {
                    this.setJailTimeout(0L);
                    this.setOnlineJailedTime(0L);
                    this.setJailed(false);
                    this.sendTl("haveBeenReleased", new Object[0]);
                    this.setJail(null);
                    if (this.ess.getSettings().getTeleportWhenFreePolicy() == ISettings.TeleportWhenFreePolicy.BACK) {
                        final CompletableFuture<Boolean> future = new CompletableFuture<Boolean>();
                        this.getAsyncTeleport().back(future);
                        future.exceptionally(e -> {
                            this.getAsyncTeleport().respawn(null, PlayerTeleportEvent.TeleportCause.PLUGIN, new CompletableFuture<Boolean>());
                            return false;
                        });
                    }
                    else if (this.ess.getSettings().getTeleportWhenFreePolicy() == ISettings.TeleportWhenFreePolicy.SPAWN) {
                        this.getAsyncTeleport().respawn(null, PlayerTeleportEvent.TeleportCause.PLUGIN, new CompletableFuture<Boolean>());
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean checkMuteTimeout(final long currentTime) {
        if (this.getMuteTimeout() > 0L && this.getMuteTimeout() < currentTime && this.isMuted()) {
            final MuteStatusChangeEvent event = new MuteStatusChangeEvent(this, null, false, this.getMuteTimeout(), this.getMuteReason());
            this.ess.getServer().getPluginManager().callEvent((Event)event);
            if (!event.isCancelled()) {
                this.setMuteTimeout(0L);
                this.sendTl("canTalkAgain", new Object[0]);
                this.setMuted(false);
                this.setMuteReason(null);
                return true;
            }
        }
        return false;
    }
    
    @Deprecated
    public void updateActivity(final boolean broadcast) {
        this.updateActivity(broadcast, AfkStatusChangeEvent.Cause.UNKNOWN);
    }
    
    public void updateActivity(final boolean broadcast, final AfkStatusChangeEvent.Cause cause) {
        if (this.isAfk()) {
            this.setAfk(false, cause);
            if (broadcast && !this.isHidden() && !this.isAfk()) {
                this.setDisplayNick();
                if (this.ess.getSettings().broadcastAfkMessage()) {
                    this.ess.broadcastTl(this, u -> u == this, "userIsNotAway", this.getDisplayName());
                }
                this.sendTl("userIsNotAwaySelf", this.getDisplayName());
            }
        }
        this.lastActivity = System.currentTimeMillis();
    }
    
    public void updateActivityOnMove(final boolean broadcast) {
        if (this.ess.getSettings().cancelAfkOnMove()) {
            this.updateActivity(broadcast, AfkStatusChangeEvent.Cause.MOVE);
        }
    }
    
    public void updateActivityOnInteract(final boolean broadcast) {
        if (this.ess.getSettings().cancelAfkOnInteract()) {
            this.updateActivity(broadcast, AfkStatusChangeEvent.Cause.INTERACT);
        }
    }
    
    public void updateActivityOnChat(final boolean broadcast) {
        if (this.ess.getSettings().cancelAfkOnChat()) {
            this.ess.scheduleSyncDelayedTask(() -> this.updateActivity(broadcast, AfkStatusChangeEvent.Cause.CHAT));
        }
    }
    
    public void checkActivity() {
        if (System.currentTimeMillis() - this.lastActivity <= 10000L) {
            return;
        }
        final long autoafkkick = this.ess.getSettings().getAutoAfkKick();
        if (autoafkkick > 0L && this.lastActivity > 0L && this.lastActivity + autoafkkick * 1000L < System.currentTimeMillis() && !this.isAuthorized("essentials.kick.exempt") && !this.isAuthorized("essentials.afk.kickexempt")) {
            this.lastActivity = 0L;
            final double kickTime = autoafkkick / 60.0;
            this.getBase().kickPlayer(AdventureUtil.miniToLegacy(this.playerTl("autoAfkKickReason", kickTime)));
            for (final User user : this.ess.getOnlineUsers()) {
                if (user.isAuthorized("essentials.kick.notify")) {
                    user.sendTl("playerKicked", Console.DISPLAY_NAME, this.getName(), user.playerTl("autoAfkKickReason", kickTime));
                }
            }
        }
        final long autoafk = this.ess.getSettings().getAutoAfk();
        if (!this.isAfk() && autoafk > 0L && this.lastActivity + autoafk * 1000L < System.currentTimeMillis() && this.isAuthorized("essentials.afk.auto")) {
            this.setAfk(true, AfkStatusChangeEvent.Cause.ACTIVITY);
            if (this.isAfk() && !this.isHidden()) {
                this.setDisplayNick();
                if (this.ess.getSettings().broadcastAfkMessage()) {
                    this.ess.broadcastTl(this, u -> u == this, "userIsAway", this.getDisplayName());
                }
                this.sendTl("userIsAwaySelf", this.getDisplayName());
            }
        }
    }
    
    public Location getAfkPosition() {
        return this.afkPosition;
    }
    
    @Override
    public boolean isGodModeEnabled() {
        return (super.isGodModeEnabled() && !this.ess.getSettings().getNoGodWorlds().contains(this.getLocation().getWorld().getName())) || (this.isAfk() && this.ess.getSettings().getFreezeAfkPlayers());
    }
    
    public boolean isGodModeEnabledRaw() {
        return super.isGodModeEnabled();
    }
    
    @Override
    public String getGroup() {
        final String result = this.ess.getPermissionsHandler().getGroup((OfflinePlayer)this.base);
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "looking up groupname of " + this.base.getName() + " - " + result);
        }
        return result;
    }
    
    @Override
    public boolean inGroup(final String group) {
        final boolean result = this.ess.getPermissionsHandler().inGroup(this.base, group);
        if (this.ess.getSettings().isDebug()) {
            this.ess.getLogger().log(Level.INFO, "checking if " + this.base.getName() + " is in group " + group + " - " + result);
        }
        return result;
    }
    
    @Override
    public boolean canBuild() {
        return this.getBase().isOp() || this.ess.getPermissionsHandler().canBuild(this.base, this.getGroup());
    }
    
    @Deprecated
    @Override
    public long getTeleportRequestTime() {
        final TpaRequest request = this.getNextTpaRequest(false, false, false);
        return (request == null) ? 0L : request.getTime();
    }
    
    public boolean isInvSee() {
        return this.invSee;
    }
    
    public void setInvSee(final boolean set) {
        this.invSee = set;
    }
    
    public boolean isEnderSee() {
        return this.enderSee;
    }
    
    public void setEnderSee(final boolean set) {
        this.enderSee = set;
    }
    
    @Override
    public void enableInvulnerabilityAfterTeleport() {
        final long time = this.ess.getSettings().getTeleportInvulnerability();
        if (time > 0L) {
            this.teleportInvulnerabilityTimestamp = System.currentTimeMillis() + time;
        }
    }
    
    @Override
    public void resetInvulnerabilityAfterTeleport() {
        if (this.teleportInvulnerabilityTimestamp != 0L && this.teleportInvulnerabilityTimestamp < System.currentTimeMillis()) {
            this.teleportInvulnerabilityTimestamp = 0L;
        }
    }
    
    @Override
    public boolean hasInvulnerabilityAfterTeleport() {
        return this.teleportInvulnerabilityTimestamp != 0L && this.teleportInvulnerabilityTimestamp >= System.currentTimeMillis();
    }
    
    public boolean canInteractVanished() {
        return this.isAuthorized("essentials.vanish.interact");
    }
    
    @Override
    public boolean isIgnoreMsg() {
        return this.ignoreMsg;
    }
    
    @Override
    public void setIgnoreMsg(final boolean ignoreMsg) {
        this.ignoreMsg = ignoreMsg;
    }
    
    @Override
    public boolean isVanished() {
        return this.vanished;
    }
    
    @Override
    public void setVanished(final boolean set) {
        this.vanished = set;
        if (set) {
            for (final User user : this.ess.getOnlineUsers()) {
                if (!user.isAuthorized("essentials.vanish.see")) {
                    user.getBase().hidePlayer(this.getBase());
                }
            }
            this.setHidden(true);
            this.lastVanishTime = System.currentTimeMillis();
            this.ess.getVanishedPlayersNew().add(this.getName());
            this.getBase().setMetadata("vanished", (MetadataValue)new FixedMetadataValue((Plugin)this.ess, (Object)true));
            if (this.isAuthorized("essentials.vanish.effect")) {
                this.getBase().addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, false));
            }
            if (this.ess.getSettings().sleepIgnoresVanishedPlayers()) {
                this.getBase().setSleepingIgnored(true);
            }
        }
        else {
            for (final Player p : this.ess.getOnlinePlayers()) {
                p.showPlayer(this.getBase());
            }
            this.setHidden(false);
            this.ess.getVanishedPlayersNew().remove(this.getName());
            this.getBase().setMetadata("vanished", (MetadataValue)new FixedMetadataValue((Plugin)this.ess, (Object)false));
            if (this.isAuthorized("essentials.vanish.effect")) {
                this.getBase().removePotionEffect(PotionEffectType.INVISIBILITY);
            }
            if (this.ess.getSettings().sleepIgnoresVanishedPlayers() && !this.isAuthorized("essentials.sleepingignored")) {
                this.getBase().setSleepingIgnored(false);
            }
        }
    }
    
    public boolean checkSignThrottle() {
        if (this.isSignThrottled()) {
            return true;
        }
        this.updateThrottle();
        return false;
    }
    
    public boolean isSignThrottled() {
        final long minTime = this.lastThrottledAction + 1000 / this.ess.getSettings().getSignUsePerSecond();
        return System.currentTimeMillis() < minTime;
    }
    
    public void updateThrottle() {
        this.lastThrottledAction = System.currentTimeMillis();
    }
    
    public boolean isFlyClickJump() {
        return this.rightClickJump;
    }
    
    public void setRightClickJump(final boolean rightClickJump) {
        this.rightClickJump = rightClickJump;
    }
    
    @Override
    public boolean isIgnoreExempt() {
        return this.isAuthorized("essentials.chat.ignoreexempt");
    }
    
    public boolean isRecipeSee() {
        return this.recipeSee;
    }
    
    public void setRecipeSee(final boolean recipeSee) {
        this.recipeSee = recipeSee;
    }
    
    @Override
    public void sendMessage(final String message) {
        if (!message.isEmpty()) {
            this.base.sendMessage(message);
        }
    }
    
    @Override
    public void sendComponent(final ComponentLike component) {
        this.ess.getBukkitAudience().player(this.base).sendMessage(component);
    }
    
    @Override
    public Component tlComponent(final String tlKey, final Object... args) {
        final String translation = this.playerTl(tlKey, args);
        return ((ComponentSerializer<I, Component, String>)AdventureUtil.miniMessage()).deserialize(translation);
    }
    
    @Override
    public void sendTl(final String tlKey, final Object... args) {
        final String translation = this.playerTl(tlKey, args);
        if (translation.trim().isEmpty()) {
            return;
        }
        this.sendComponent(((ComponentSerializer<I, ComponentLike, String>)AdventureUtil.miniMessage()).deserialize(translation));
    }
    
    @Override
    public String playerTl(final String tlKey, final Object... args) {
        if (this.ess.getSettings().isPerPlayerLocale()) {
            final PlayerLocaleProvider provider = this.ess.provider(PlayerLocaleProvider.class);
            return I18n.tlLocale(this.getPlayerLocale(provider.getLocale(this.base)), tlKey, args);
        }
        return I18n.tlLiteral(tlKey, args);
    }
    
    @Override
    public String tlSender(final String tlKey, final Object... args) {
        return this.playerTl(tlKey, args);
    }
    
    public Locale getPlayerLocale(final String locale) {
        if (locale.equals(this.lastLocaleString)) {
            return this.playerLocale;
        }
        this.lastLocaleString = locale;
        return this.playerLocale = I18n.getLocale(locale);
    }
    
    @Override
    public int compareTo(final User other) {
        return FormatUtil.stripFormat(this.getDisplayName()).compareToIgnoreCase(FormatUtil.stripFormat(other.getDisplayName()));
    }
    
    @Override
    public boolean equals(final Object object) {
        return object instanceof User && this.getName().equalsIgnoreCase(((User)object).getName());
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
    
    @Override
    public CommandSource getSource() {
        return new CommandSource(this.ess, (CommandSender)this.getBase());
    }
    
    @Override
    public String getName() {
        return this.getBase().getName();
    }
    
    @Override
    public UUID getUUID() {
        return this.getBase().getUniqueId();
    }
    
    @Override
    public boolean isReachable() {
        return this.getBase().isOnline();
    }
    
    @Override
    public MessageResponse sendMessage(final IMessageRecipient recipient, final String message) {
        return this.messageRecipient.sendMessage(recipient, message);
    }
    
    @Override
    public MessageResponse onReceiveMessage(final IMessageRecipient sender, final String message) {
        return this.messageRecipient.onReceiveMessage(sender, message);
    }
    
    @Override
    public IMessageRecipient getReplyRecipient() {
        return this.messageRecipient.getReplyRecipient();
    }
    
    @Override
    public void setReplyRecipient(final IMessageRecipient recipient) {
        this.messageRecipient.setReplyRecipient(recipient);
    }
    
    @Override
    public String getAfkMessage() {
        return this.afkMessage;
    }
    
    @Override
    public void setAfkMessage(final String message) {
        if (this.isAfk()) {
            this.afkMessage = message;
        }
    }
    
    @Override
    public long getAfkSince() {
        return this.afkSince;
    }
    
    @Override
    public Map<User, BigDecimal> getConfirmingPayments() {
        return this.confirmingPayments;
    }
    
    public String getConfirmingClearCommand() {
        return this.confirmingClearCommand;
    }
    
    public void setConfirmingClearCommand(final String command) {
        this.confirmingClearCommand = command;
    }
    
    public ItemStack getItemInHand() {
        return Inventories.getItemInHand(this.getBase());
    }
    
    @Override
    public void sendMail(final MailSender sender, final String message) {
        this.sendMail(sender, message, 0L);
    }
    
    @Override
    public void sendMail(final MailSender sender, final String message, final long expireAt) {
        this.ess.getMail().sendMail(this, sender, message, expireAt);
    }
    
    @Deprecated
    @Override
    public void addMail(final String mail) {
        this.ess.getMail().sendLegacyMail(this, mail);
    }
    
    public void notifyOfMail() {
        final int unread = this.getUnreadMailAmount();
        if (unread != 0) {
            final int notifyPlayerOfMailCooldown = this.ess.getSettings().getNotifyPlayerOfMailCooldown() * 1000;
            if (System.currentTimeMillis() - this.lastNotifiedAboutMailsMs >= notifyPlayerOfMailCooldown) {
                this.sendTl("youHaveNewMail", unread);
                this.lastNotifiedAboutMailsMs = System.currentTimeMillis();
            }
        }
    }
    
    public String getLastHomeConfirmation() {
        return this.lastHomeConfirmation;
    }
    
    public void setLastHomeConfirmation(final String lastHomeConfirmation) {
        this.lastHomeConfirmation = lastHomeConfirmation;
    }
    
    public long getLastHomeConfirmationTimestamp() {
        return this.lastHomeConfirmationTimestamp;
    }
    
    public void setLastHomeConfirmationTimestamp() {
        this.lastHomeConfirmationTimestamp = System.currentTimeMillis();
    }
    
    public List<String> getSignCopy() {
        return this.signCopy;
    }
    
    @Override
    public boolean isFreeze() {
        return this.freeze;
    }
    
    @Override
    public void setFreeze(final boolean freeze) {
        this.freeze = freeze;
    }
    
    public boolean isBaltopExempt() {
        if (this.getBase().isOnline()) {
            final boolean exempt = this.isAuthorized("essentials.balancetop.exclude");
            this.setBaltopExemptCache(exempt);
            return exempt;
        }
        return this.isBaltopExcludeCache();
    }
    
    public long getLastVanishTime() {
        return this.lastVanishTime;
    }
    
    @Override
    public Block getTargetBlock(final int maxDistance) {
        final Block block;
        if (VersionUtil.getServerBukkitVersion().isLowerThan(VersionUtil.v1_13_2_R01) || (block = this.base.getTargetBlockExact(maxDistance)) == null) {
            return this.base.getTargetBlock((Set)null, maxDistance);
        }
        return block;
    }
    
    @Override
    public void setToggleShout(final boolean toggleShout) {
        this.toggleShout = toggleShout;
        if (this.ess.getSettings().isPersistShout()) {
            this.setShouting(toggleShout);
        }
    }
    
    @Override
    public boolean isToggleShout() {
        if (this.ess.getSettings().isPersistShout()) {
            final Boolean value = this.isShouting();
            this.toggleShout = value;
            return value;
        }
        return (this.toggleShout == null) ? (this.toggleShout = this.ess.getSettings().isShoutDefault()) : this.toggleShout;
    }
    
    public int getFlightTick() {
        return this.flightTick;
    }
    
    public void setFlightTick(final int flightTick) {
        this.flightTick = flightTick;
    }
    
    static {
        PLAY_ONE_TICK = EnumUtil.getStatistic("PLAY_ONE_MINUTE", "PLAY_ONE_TICK");
    }
}
