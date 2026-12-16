// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import org.bukkit.block.Block;
import java.util.UUID;
import org.bukkit.entity.Player;
import java.util.Date;
import com.earth2me.essentials.config.entities.CommandCooldown;
import java.util.regex.Pattern;
import java.util.Map;
import java.util.Set;
import net.essentialsx.api.v2.services.mail.MailMessage;
import java.util.ArrayList;
import net.essentialsx.api.v2.services.mail.MailSender;
import java.util.List;
import org.bukkit.Location;
import com.earth2me.essentials.libs.kyori.adventure.text.Component;
import com.earth2me.essentials.libs.kyori.adventure.text.ComponentLike;
import net.ess3.api.events.AfkStatusChangeEvent;
import com.earth2me.essentials.api.IAsyncTeleport;
import org.bukkit.Material;
import net.ess3.api.MaxMoneyException;
import java.math.BigDecimal;
import com.earth2me.essentials.commands.IEssentialsCommand;

@Deprecated
public interface IUser
{
    boolean isAuthorized(final String node);
    
    boolean isAuthorized(final IEssentialsCommand cmd);
    
    boolean isAuthorized(final IEssentialsCommand cmd, final String permissionPrefix);
    
    boolean isPermissionSet(final String node);
    
    void healCooldown() throws Exception;
    
    void giveMoney(final BigDecimal value) throws MaxMoneyException;
    
    void giveMoney(final BigDecimal value, final CommandSource initiator) throws MaxMoneyException;
    
    void payUser(final User reciever, final BigDecimal value) throws Exception;
    
    void takeMoney(final BigDecimal value);
    
    void takeMoney(final BigDecimal value, final CommandSource initiator);
    
    boolean canAfford(final BigDecimal value);
    
    Boolean canSpawnItem(final Material material);
    
    void setLastLocation();
    
    void setLogoutLocation();
    
    void requestTeleport(final User player, final boolean here);
    
    @Deprecated
    default boolean hasOutstandingTeleportRequest() {
        return this.getNextTpaRequest(false, false, false) != null;
    }
    
    IAsyncTeleport getAsyncTeleport();
    
    BigDecimal getMoney();
    
    void setMoney(final BigDecimal value) throws MaxMoneyException;
    
    void setAfk(final boolean set, final AfkStatusChangeEvent.Cause cause);
    
    boolean isHidden();
    
    boolean isLeavingHidden();
    
    void setLeavingHidden(final boolean leavingHidden);
    
    void setHidden(final boolean vanish);
    
    boolean isGodModeEnabled();
    
    String getGroup();
    
    boolean inGroup(final String group);
    
    boolean canBuild();
    
    @Deprecated
    long getTeleportRequestTime();
    
    void enableInvulnerabilityAfterTeleport();
    
    void resetInvulnerabilityAfterTeleport();
    
    boolean hasInvulnerabilityAfterTeleport();
    
    boolean isVanished();
    
    void setVanished(final boolean vanish);
    
    boolean isIgnoreExempt();
    
    void sendMessage(final String message);
    
    void sendComponent(final ComponentLike component);
    
    Component tlComponent(final String tlKey, final Object... args);
    
    String playerTl(final String tlKey, final Object... args);
    
    void sendTl(final String tlKey, final Object... args);
    
    Location getHome(final String name) throws Exception;
    
    Location getHome(final Location loc) throws Exception;
    
    List<String> getHomes();
    
    void setHome(final String name, final Location loc);
    
    void delHome(final String name) throws Exception;
    
    void renameHome(final String name, final String newName) throws Exception;
    
    boolean hasHome();
    
    Location getLastLocation();
    
    Location getLogoutLocation();
    
    long getLastTeleportTimestamp();
    
    void setLastTeleportTimestamp(final long time);
    
    String getJail();
    
    void setJail(final String jail);
    
    String getFormattedJailTime();
    
    @Deprecated
    List<String> getMails();
    
    @Deprecated
    void addMail(final String mail);
    
    void sendMail(final MailSender sender, final String message);
    
    void sendMail(final MailSender sender, final String message, final long expireAt);
    
    ArrayList<MailMessage> getMailMessages();
    
    void setMailList(final ArrayList<MailMessage> messages);
    
    int getMailAmount();
    
    boolean isAfk();
    
    @Deprecated
    void setAfk(final boolean set);
    
    boolean isIgnoreMsg();
    
    void setIgnoreMsg(final boolean ignoreMsg);
    
    @Deprecated
    void setConfigProperty(final String node, final Object object);
    
    Set<String> getConfigKeys();
    
    Map<String, Object> getConfigMap();
    
    Map<String, Object> getConfigMap(final String node);
    
    @Deprecated
    Map<Pattern, Long> getCommandCooldowns();
    
    List<CommandCooldown> getCooldownsList();
    
    Date getCommandCooldownExpiry(final String label);
    
    void addCommandCooldown(final Pattern pattern, final Date expiresAt, final boolean save);
    
    boolean clearCommandCooldown(final Pattern pattern);
    
    Player getBase();
    
    CommandSource getSource();
    
    String getName();
    
    UUID getUUID();
    
    String getDisplayName();
    
    String getFormattedNickname();
    
    String getAfkMessage();
    
    void setAfkMessage(final String message);
    
    long getAfkSince();
    
    boolean isAcceptingPay();
    
    void setAcceptingPay(final boolean acceptingPay);
    
    boolean isPromptingPayConfirm();
    
    void setPromptingPayConfirm(final boolean prompt);
    
    boolean isPromptingClearConfirm();
    
    void setPromptingClearConfirm(final boolean prompt);
    
    boolean isLastMessageReplyRecipient();
    
    void setLastMessageReplyRecipient(final boolean enabled);
    
    Map<User, BigDecimal> getConfirmingPayments();
    
    Block getTargetBlock(final int maxDistance);
    
    void setToggleShout(final boolean toggleShout);
    
    boolean isToggleShout();
    
    TpaRequest getNextTpaRequest(final boolean inform, final boolean ignoreExpirations, final boolean excludeHere);
    
    boolean hasPendingTpaRequests(final boolean inform, final boolean excludeHere);
    
    List<String> getPastUsernames();
    
    void addPastUsername(final String username);
    
    boolean isFreeze();
    
    void setFreeze(final boolean freeze);
    
    public static class TpaRequest
    {
        private final String name;
        private final UUID requesterUuid;
        private boolean here;
        private Location location;
        private long time;
        
        public TpaRequest(final String name, final UUID requesterUuid) {
            this.name = name;
            this.requesterUuid = requesterUuid;
        }
        
        public String getName() {
            return this.name;
        }
        
        public UUID getRequesterUuid() {
            return this.requesterUuid;
        }
        
        public boolean isHere() {
            return this.here;
        }
        
        public void setHere(final boolean here) {
            this.here = here;
        }
        
        public Location getLocation() {
            return this.location;
        }
        
        public void setLocation(final Location location) {
            this.location = location;
        }
        
        public long getTime() {
            return this.time;
        }
        
        public void setTime(final long time) {
            this.time = time;
        }
    }
}
