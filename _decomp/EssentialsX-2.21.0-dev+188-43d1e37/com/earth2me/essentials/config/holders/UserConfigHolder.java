// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.holders;

import com.earth2me.essentials.config.annotations.DeleteIfIncomplete;
import com.earth2me.essentials.config.entities.CommandCooldown;
import org.bukkit.Location;
import java.util.HashSet;
import java.util.HashMap;
import java.util.UUID;
import net.essentialsx.api.v2.services.mail.MailMessage;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import java.util.Set;
import com.earth2me.essentials.config.annotations.DeleteOnEmpty;
import com.earth2me.essentials.config.entities.LazyLocation;
import java.util.Map;
import java.math.BigDecimal;
import com.earth2me.essentials.libs.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class UserConfigHolder
{
    private BigDecimal money;
    @DeleteOnEmpty
    private Map<String, LazyLocation> homes;
    private String nickname;
    @DeleteOnEmpty
    private Set<Material> unlimited;
    @DeleteOnEmpty
    private Map<String, List<String>> powertools;
    private LazyLocation lastlocation;
    private LazyLocation logoutlocation;
    private String jail;
    @DeleteOnEmpty
    private ArrayList<MailMessage> mail;
    private boolean teleportenabled;
    private boolean teleportauto;
    @DeleteOnEmpty
    private List<UUID> ignore;
    private boolean godmode;
    private boolean muted;
    private String muteReason;
    private boolean jailed;
    private String ipAddress;
    private boolean afk;
    @DeleteOnEmpty
    private String geolocation;
    private boolean socialspy;
    private boolean npc;
    private String lastAccountName;
    private String npcName;
    private boolean powertoolsenabled;
    private boolean acceptingPay;
    private Boolean confirmPay;
    private Boolean confirmClear;
    private Boolean lastMessageReplyRecipient;
    private boolean baltopExempt;
    private Boolean shouting;
    @DeleteOnEmpty
    private List<String> pastUsernames;
    private Timestamps timestamps;
    
    public UserConfigHolder() {
        this.teleportenabled = true;
        this.teleportauto = false;
        this.godmode = false;
        this.muted = false;
        this.jailed = false;
        this.ipAddress = "";
        this.afk = false;
        this.socialspy = false;
        this.npc = false;
        this.powertoolsenabled = true;
        this.acceptingPay = true;
        this.baltopExempt = false;
        this.timestamps = new Timestamps();
    }
    
    public BigDecimal money() {
        return this.money;
    }
    
    public void money(final BigDecimal value) {
        this.money = value;
    }
    
    public Map<String, LazyLocation> homes() {
        if (this.homes == null) {
            this.homes = new HashMap<String, LazyLocation>();
        }
        return this.homes;
    }
    
    public void homes(final Map<String, LazyLocation> value) {
        this.homes = value;
    }
    
    public String nickname() {
        return this.nickname;
    }
    
    public void nickname(final String value) {
        this.nickname = value;
    }
    
    public Set<Material> unlimited() {
        if (this.unlimited == null) {
            this.unlimited = new HashSet<Material>();
        }
        return this.unlimited;
    }
    
    public Map<String, List<String>> powertools() {
        if (this.powertools == null) {
            this.powertools = new HashMap<String, List<String>>();
        }
        return this.powertools;
    }
    
    public LazyLocation lastLocation() {
        return this.lastlocation;
    }
    
    public void lastLocation(final Location value) {
        if (value == null || value.getWorld() == null) {
            return;
        }
        this.lastlocation = LazyLocation.fromLocation(value);
    }
    
    public LazyLocation logoutLocation() {
        return this.logoutlocation;
    }
    
    public void logoutLocation(final Location value) {
        if (value == null || value.getWorld() == null) {
            return;
        }
        this.logoutlocation = LazyLocation.fromLocation(value);
    }
    
    public String jail() {
        return this.jail;
    }
    
    public void jail(final String value) {
        this.jail = value;
    }
    
    public ArrayList<MailMessage> mail() {
        if (this.mail == null) {
            this.mail = new ArrayList<MailMessage>();
        }
        return this.mail;
    }
    
    public void mail(final ArrayList<MailMessage> value) {
        this.mail = value;
    }
    
    public boolean teleportEnabled() {
        return this.teleportenabled;
    }
    
    public void teleportEnabled(final boolean value) {
        this.teleportenabled = value;
    }
    
    public boolean teleportAuto() {
        return this.teleportauto;
    }
    
    public void teleportAuto(final boolean value) {
        this.teleportauto = value;
    }
    
    public List<UUID> ignore() {
        if (this.ignore == null) {
            this.ignore = new ArrayList<UUID>();
        }
        return this.ignore;
    }
    
    public void ignore(final List<UUID> value) {
        this.ignore = value;
    }
    
    public boolean godMode() {
        return this.godmode;
    }
    
    public void godMode(final boolean value) {
        this.godmode = value;
    }
    
    public boolean muted() {
        return this.muted;
    }
    
    public void muted(final boolean value) {
        this.muted = value;
    }
    
    public String muteReason() {
        return this.muteReason;
    }
    
    public void muteReason(final String value) {
        this.muteReason = value;
    }
    
    public boolean jailed() {
        return this.jailed;
    }
    
    public void jailed(final boolean value) {
        this.jailed = value;
    }
    
    public String ipAddress() {
        return this.ipAddress;
    }
    
    public void ipAddress(final String value) {
        this.ipAddress = value;
    }
    
    public boolean afk() {
        return this.afk;
    }
    
    public void afk(final boolean value) {
        this.afk = value;
    }
    
    public String geolocation() {
        return this.geolocation;
    }
    
    public void geolocation(final String value) {
        this.geolocation = value;
    }
    
    public boolean socialSpy() {
        return this.socialspy;
    }
    
    public void socialSpy(final boolean value) {
        this.socialspy = value;
    }
    
    public boolean npc() {
        return this.npc;
    }
    
    public void npc(final boolean value) {
        this.npc = value;
    }
    
    public String lastAccountName() {
        return this.lastAccountName;
    }
    
    public void lastAccountName(final String value) {
        this.lastAccountName = value;
    }
    
    public String npcName() {
        return this.npcName;
    }
    
    public void npcName(final String value) {
        this.npcName = value;
    }
    
    public boolean powerToolsEnabled() {
        return this.powertoolsenabled;
    }
    
    public void powerToolsEnabled(final boolean value) {
        this.powertoolsenabled = value;
    }
    
    public boolean acceptingPay() {
        return this.acceptingPay;
    }
    
    public void acceptingPay(final boolean value) {
        this.acceptingPay = value;
    }
    
    public Boolean confirmPay() {
        return this.confirmPay;
    }
    
    public void confirmPay(final Boolean value) {
        this.confirmPay = value;
    }
    
    public Boolean confirmClear() {
        return this.confirmClear;
    }
    
    public void confirmClear(final Boolean value) {
        this.confirmClear = value;
    }
    
    public Boolean lastMessageReplyRecipient() {
        return this.lastMessageReplyRecipient;
    }
    
    public void lastMessageReplyRecipient(final Boolean value) {
        this.lastMessageReplyRecipient = value;
    }
    
    public boolean baltopExempt() {
        return this.baltopExempt;
    }
    
    public void baltopExempt(final boolean value) {
        this.baltopExempt = value;
    }
    
    public Boolean shouting() {
        return this.shouting;
    }
    
    public void shouting(final Boolean value) {
        this.shouting = value;
    }
    
    public List<String> pastUsernames() {
        if (this.pastUsernames == null) {
            this.pastUsernames = new ArrayList<String>();
        }
        return this.pastUsernames;
    }
    
    public void pastUsernames(final List<String> value) {
        this.pastUsernames = value;
    }
    
    public Timestamps timestamps() {
        return this.timestamps;
    }
    
    @ConfigSerializable
    public static class Timestamps
    {
        private long lastteleport;
        private long lastheal;
        private long mute;
        private long jail;
        private long onlinejail;
        private long logout;
        private long login;
        @DeleteOnEmpty
        private Map<String, Long> kits;
        @DeleteOnEmpty
        @DeleteIfIncomplete
        private List<CommandCooldown> commandCooldowns;
        
        public Timestamps() {
            this.lastteleport = 0L;
            this.lastheal = 0L;
            this.mute = 0L;
            this.jail = 0L;
            this.onlinejail = 0L;
            this.logout = 0L;
            this.login = 0L;
        }
        
        public long lastTeleport() {
            return this.lastteleport;
        }
        
        public void lastTeleport(final long value) {
            this.lastteleport = value;
        }
        
        public long lastHeal() {
            return this.lastheal;
        }
        
        public void lastHeal(final long value) {
            this.lastheal = value;
        }
        
        public long mute() {
            return this.mute;
        }
        
        public void mute(final long value) {
            this.mute = value;
        }
        
        public long jail() {
            return this.jail;
        }
        
        public void jail(final long value) {
            this.jail = value;
        }
        
        public long onlineJail() {
            return this.onlinejail;
        }
        
        public void onlineJail(final long value) {
            this.onlinejail = value;
        }
        
        public long logout() {
            return this.logout;
        }
        
        public void logout(final long value) {
            this.logout = value;
        }
        
        public long login() {
            return this.login;
        }
        
        public void login(final long value) {
            this.login = value;
        }
        
        public Map<String, Long> kits() {
            if (this.kits == null) {
                this.kits = new HashMap<String, Long>();
            }
            return this.kits;
        }
        
        public void kits(final Map<String, Long> value) {
            this.kits = value;
        }
        
        public List<CommandCooldown> commandCooldowns() {
            if (this.commandCooldowns == null) {
                this.commandCooldowns = new ArrayList<CommandCooldown>();
            }
            return this.commandCooldowns;
        }
        
        public void commandCooldowns(final List<CommandCooldown> value) {
            this.commandCooldowns = value;
        }
    }
}
