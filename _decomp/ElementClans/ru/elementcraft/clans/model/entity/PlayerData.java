// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.entity;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Transient;
import ru.elementcraft.clans.model.MemberPermission;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.JoinColumn;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToOne;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Cacheable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity
@Table(name = "player_data")
@Cacheable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000D
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u001e\b\u0017\u0018\u00002\u00020\u0001B	\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0006R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0007\u0010\b"\u0004\b	\u0010\u0006R \u0010
                                                   \u001a\u0004\u0018\u00010\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\f\u0010\r"\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001f"\u0004\b \u0010!R\u001e\u0010"\u001a\u00020#8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b$\u0010%"\u0004\b&\u0010'R \u0010(\u001a\u0004\u0018\u00010)8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b*\u0010+"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b/\u0010\u0019"\u0004\b0\u0010\u001bR\u001e\u00101\u001a\u00020\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b2\u0010\u0019"\u0004\b3\u0010\u001bR\u001e\u00104\u001a\u00020\u001d8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b5\u0010\u001f"\u0004\b6\u0010!R"\u00107\u001a\u0004\u0018\u00010#8\u0016@\u0016X\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010<\u001a\u0004\b8\u00109"\u0004\b:\u0010;R"\u0010=\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010B\u001a\u0004\b>\u0010?"\u0004\b@\u0010AR"\u0010C\u001a\u0004\u0018\u00010\u00178\u0016@\u0016X\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010B\u001a\u0004\bD\u0010?"\u0004\bE\u0010AR\u0011\u0010F\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\bF\u0010\u001f¨\u0006G""" }, d2 = { "Lru/elementcraft/clans/model/entity/PlayerData;", "", "<init>", "()V", "uuid", "Ljava/util/UUID;", "(Ljava/util/UUID;)V", "getUuid", "()Ljava/util/UUID;", "setUuid", "clan", "Lru/elementcraft/clans/model/entity/ClanData;", "getClan", "()Lru/elementcraft/clans/model/entity/ClanData;", "setClan", "(Lru/elementcraft/clans/model/entity/ClanData;)V", "role", "Lru/elementcraft/clans/model/MemberRole;", "getRole", "()Lru/elementcraft/clans/model/MemberRole;", "setRole", "(Lru/elementcraft/clans/model/MemberRole;)V", "daysJoinedServer", "", "getDaysJoinedServer", "()I", "setDaysJoinedServer", "(I)V", "muted", "", "getMuted", "()Z", "setMuted", "(Z)V", "experienceGainedForCurrentClan", "", "getExperienceGainedForCurrentClan", "()D", "setExperienceGainedForCurrentClan", "(D)V", "clanJoinDate", "Ljava/time/Instant;", "getClanJoinDate", "()Ljava/time/Instant;", "setClanJoinDate", "(Ljava/time/Instant;)V", "totalKills", "getTotalKills", "setTotalKills", "totalDeaths", "getTotalDeaths", "setTotalDeaths", "clanEffectsEnabled", "getClanEffectsEnabled", "setClanEffectsEnabled", "killRating", "getKillRating", "()Ljava/lang/Double;", "setKillRating", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "boostsBought", "getBoostsBought", "()Ljava/lang/Integer;", "setBoostsBought", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "levelsBought", "getLevelsBought", "setLevelsBought", "isWarrior", "element-clans" })
public class PlayerData
{
    @Id
    @Column(name = "id", unique = true, nullable = false)
    @Nullable
    private UUID uuid;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clan_id")
    @Nullable
    private ClanData clan;
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    @Nullable
    private MemberRole role;
    @Column(name = "last_join_date", nullable = false)
    private int daysJoinedServer;
    @Column(name = "muted", nullable = false)
    private boolean muted;
    @Column(name = "experience_gained_for_current_clan", nullable = false)
    private double experienceGainedForCurrentClan;
    @Column(name = "clan_join_date")
    @Nullable
    private Instant clanJoinDate;
    @Column(name = "total_kills", nullable = false)
    private int totalKills;
    @Column(name = "total_deaths", nullable = false)
    private int totalDeaths;
    @Column(name = "clan_effects_enabled", nullable = false)
    private boolean clanEffectsEnabled;
    @Column(name = "kill_rating")
    @Nullable
    private Double killRating;
    @Column(name = "boosts_bought")
    @Nullable
    private Integer boostsBought;
    @Column(name = "levels_bought")
    @Nullable
    private Integer levelsBought;
    
    @Nullable
    public UUID getUuid() {
        return this.uuid;
    }
    
    public void setUuid(@Nullable final UUID <set-?>) {
        this.uuid = <set-?>;
    }
    
    @Nullable
    public ClanData getClan() {
        return this.clan;
    }
    
    public void setClan(@Nullable final ClanData <set-?>) {
        this.clan = <set-?>;
    }
    
    @Nullable
    public MemberRole getRole() {
        return this.role;
    }
    
    public void setRole(@Nullable final MemberRole <set-?>) {
        this.role = <set-?>;
    }
    
    public int getDaysJoinedServer() {
        return this.daysJoinedServer;
    }
    
    public void setDaysJoinedServer(final int <set-?>) {
        this.daysJoinedServer = <set-?>;
    }
    
    public boolean getMuted() {
        return this.muted;
    }
    
    public void setMuted(final boolean <set-?>) {
        this.muted = <set-?>;
    }
    
    public double getExperienceGainedForCurrentClan() {
        return this.experienceGainedForCurrentClan;
    }
    
    public void setExperienceGainedForCurrentClan(final double <set-?>) {
        this.experienceGainedForCurrentClan = <set-?>;
    }
    
    @Nullable
    public Instant getClanJoinDate() {
        return this.clanJoinDate;
    }
    
    public void setClanJoinDate(@Nullable final Instant <set-?>) {
        this.clanJoinDate = <set-?>;
    }
    
    public int getTotalKills() {
        return this.totalKills;
    }
    
    public void setTotalKills(final int <set-?>) {
        this.totalKills = <set-?>;
    }
    
    public int getTotalDeaths() {
        return this.totalDeaths;
    }
    
    public void setTotalDeaths(final int <set-?>) {
        this.totalDeaths = <set-?>;
    }
    
    public boolean getClanEffectsEnabled() {
        return this.clanEffectsEnabled;
    }
    
    public void setClanEffectsEnabled(final boolean <set-?>) {
        this.clanEffectsEnabled = <set-?>;
    }
    
    @Nullable
    public Double getKillRating() {
        return this.killRating;
    }
    
    public void setKillRating(@Nullable final Double <set-?>) {
        this.killRating = <set-?>;
    }
    
    @Nullable
    public Integer getBoostsBought() {
        return this.boostsBought;
    }
    
    public void setBoostsBought(@Nullable final Integer <set-?>) {
        this.boostsBought = <set-?>;
    }
    
    @Nullable
    public Integer getLevelsBought() {
        return this.levelsBought;
    }
    
    public void setLevelsBought(@Nullable final Integer <set-?>) {
        this.levelsBought = <set-?>;
    }
    
    public PlayerData() {
        this.clanEffectsEnabled = true;
        this.killRating = 0.0;
        this.boostsBought = 0;
        this.levelsBought = 0;
    }
    
    public PlayerData(@Nullable final UUID uuid) {
        this.clanEffectsEnabled = true;
        this.killRating = 0.0;
        this.boostsBought = 0;
        this.levelsBought = 0;
        this.setUuid(uuid);
    }
    
    @Transient
    public final boolean isWarrior() {
        final MemberRole role = this.getRole();
        return role != null && role.hasPermission(MemberPermission.WAR_CONTROL);
    }
}
