// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CascadeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cascade;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToMany;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.clans.model.Faction;
import ru.elementcraft.commons.paper.hibernate.ComponentAttributeConverter;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Convert;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Lob;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import java.time.Instant;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Cacheable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity
@Table(name = "clan_data", indexes = { @Index(name = "idx_clandata_faction_experience", columnList = "faction, experience"), @Index(name = "idx_clandata_experience", columnList = "experience") })
@Cacheable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000T
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0012
                                                   \u0002\u0010#
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010	
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0006
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0016\b\u0017\u0018\u00002\u00020\u0001B	\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b\u0002\u0010
                                                   J\u0013\u0010O\u001a\u00020<2\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u0086\u0002J\u0006\u0010Q\u001a\u00020\fR,\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0016@TX\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f"\u0004\b\u0010\u0010\u0011R&\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00138\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016"\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001a"\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001e"\u0004\b\u001f\u0010 R \u0010\b\u001a\u0004\u0018\u00010	8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b!\u0010""\u0004\b#\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&8\u0016X\u0097\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b,\u0010-"\u0004\b.\u0010/R\u001e\u00100\u001a\u0002018\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b2\u00103"\u0004\b4\u00105R\u001e\u00106\u001a\u00020\f8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b7\u00108"\u0004\b9\u0010:R\u001e\u0010;\u001a\u00020<8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b=\u0010>"\u0004\b?\u0010@R \u0010A\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\bB\u0010\u001a"\u0004\bC\u0010\u001cR \u0010D\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\bE\u0010\u001a"\u0004\bF\u0010\u001cR \u0010G\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\bH\u0010\u001a"\u0004\bI\u0010\u001cR"\u0010J\u001a\u0004\u0018\u00010<8\u0016@\u0016X\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010N\u001a\u0004\bJ\u0010K"\u0004\bL\u0010M¨\u0006R""" }, d2 = { "Lru/elementcraft/clans/model/entity/ClanData;", "", "<init>", "()V", "name", "", "displayName", "Lnet/kyori/adventure/text/Component;", "faction", "Lru/elementcraft/clans/model/Faction;", "(Ljava/lang/String;Lnet/kyori/adventure/text/Component;Lru/elementcraft/clans/model/Faction;)V", "value", "", "id", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "Ljava/time/Instant;", "creationDate", "getCreationDate", "()Ljava/time/Instant;", "setCreationDate", "(Ljava/time/Instant;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getDisplayName", "()Lnet/kyori/adventure/text/Component;", "setDisplayName", "(Lnet/kyori/adventure/text/Component;)V", "getFaction", "()Lru/elementcraft/clans/model/Faction;", "setFaction", "(Lru/elementcraft/clans/model/Faction;)V", "players", "", "Lru/elementcraft/clans/model/entity/PlayerData;", "getPlayers", "()Ljava/util/Set;", "balance", "", "getBalance", "()J", "setBalance", "(J)V", "experience", "", "getExperience", "()D", "setExperience", "(D)V", "experienceBoostCount", "getExperienceBoostCount", "()I", "setExperienceBoostCount", "(I)V", "friendlyFireEnabled", "", "getFriendlyFireEnabled", "()Z", "setFriendlyFireEnabled", "(Z)V", "homeLocation", "getHomeLocation", "setHomeLocation", "broadcastMessage", "getBroadcastMessage", "setBroadcastMessage", "chestContentsJson", "getChestContentsJson", "setChestContentsJson", "isFactionLeaderPrefixEnabled", "()Ljava/lang/Boolean;", "setFactionLeaderPrefixEnabled", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "equals", "other", "hashCode", "element-clans" })
public class ClanData
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", unique = true, nullable = false)
    @Nullable
    private Integer id;
    @Column(name = "creation_date", nullable = false)
    @NotNull
    private Instant creationDate;
    @Column(name = "name", unique = true, nullable = false, length = 16)
    @Nullable
    private String name;
    @Lob
    @Convert(converter = ComponentAttributeConverter.class)
    @Column(name = "display_name", nullable = false)
    @Nullable
    private Component displayName;
    @Enumerated
    @Column(name = "faction", nullable = false)
    @Nullable
    private Faction faction;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "clan")
    @Cascade({ CascadeType.ALL })
    @NotNull
    private final Set<PlayerData> players;
    @Column(name = "balance", nullable = false)
    private long balance;
    @Column(name = "experience", nullable = false)
    private double experience;
    @Column(name = "experience_boost_count", nullable = false)
    private int experienceBoostCount;
    @Column(name = "friendly_fire_enabled", nullable = false)
    private boolean friendlyFireEnabled;
    @Column(name = "home_location")
    @Nullable
    private String homeLocation;
    @Lob
    @Column(name = "broadcast_message")
    @Nullable
    private String broadcastMessage;
    @Lob
    @Column(name = "chests_contents_json")
    @Nullable
    private String chestContentsJson;
    @Column(name = "faction_leader_prefix_enabled")
    @Nullable
    private Boolean isFactionLeaderPrefixEnabled;
    
    @Nullable
    public Integer getId() {
        return this.id;
    }
    
    protected void setId(@Nullable final Integer <set-?>) {
        this.id = <set-?>;
    }
    
    @NotNull
    public Instant getCreationDate() {
        return this.creationDate;
    }
    
    protected void setCreationDate(@NotNull final Instant <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.creationDate = <set-?>;
    }
    
    @Nullable
    public String getName() {
        return this.name;
    }
    
    public void setName(@Nullable final String <set-?>) {
        this.name = <set-?>;
    }
    
    @Nullable
    public Component getDisplayName() {
        return this.displayName;
    }
    
    public void setDisplayName(@Nullable final Component <set-?>) {
        this.displayName = <set-?>;
    }
    
    @Nullable
    public Faction getFaction() {
        return this.faction;
    }
    
    public void setFaction(@Nullable final Faction <set-?>) {
        this.faction = <set-?>;
    }
    
    @NotNull
    public Set<PlayerData> getPlayers() {
        return this.players;
    }
    
    public long getBalance() {
        return this.balance;
    }
    
    public void setBalance(final long <set-?>) {
        this.balance = <set-?>;
    }
    
    public double getExperience() {
        return this.experience;
    }
    
    public void setExperience(final double <set-?>) {
        this.experience = <set-?>;
    }
    
    public int getExperienceBoostCount() {
        return this.experienceBoostCount;
    }
    
    public void setExperienceBoostCount(final int <set-?>) {
        this.experienceBoostCount = <set-?>;
    }
    
    public boolean getFriendlyFireEnabled() {
        return this.friendlyFireEnabled;
    }
    
    public void setFriendlyFireEnabled(final boolean <set-?>) {
        this.friendlyFireEnabled = <set-?>;
    }
    
    @Nullable
    public String getHomeLocation() {
        return this.homeLocation;
    }
    
    public void setHomeLocation(@Nullable final String <set-?>) {
        this.homeLocation = <set-?>;
    }
    
    @Nullable
    public String getBroadcastMessage() {
        return this.broadcastMessage;
    }
    
    public void setBroadcastMessage(@Nullable final String <set-?>) {
        this.broadcastMessage = <set-?>;
    }
    
    @Nullable
    public String getChestContentsJson() {
        return this.chestContentsJson;
    }
    
    public void setChestContentsJson(@Nullable final String <set-?>) {
        this.chestContentsJson = <set-?>;
    }
    
    @Nullable
    public Boolean isFactionLeaderPrefixEnabled() {
        return this.isFactionLeaderPrefixEnabled;
    }
    
    public void setFactionLeaderPrefixEnabled(@Nullable final Boolean <set-?>) {
        this.isFactionLeaderPrefixEnabled = <set-?>;
    }
    
    public ClanData() {
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        this.creationDate = now;
        this.players = new LinkedHashSet<PlayerData>();
        this.isFactionLeaderPrefixEnabled = true;
    }
    
    public ClanData(@NotNull final String name, @NotNull final Component displayName, @NotNull final Faction faction) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        final Instant now = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
        this.creationDate = now;
        this.players = new LinkedHashSet<PlayerData>();
        this.isFactionLeaderPrefixEnabled = true;
        this.setName(name);
        this.setDisplayName(displayName);
        this.setFaction(faction);
    }
    
    @Override
    public final boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        final Class oEffectiveClass = (other instanceof HibernateProxy) ? ((HibernateProxy)other).getHibernateLazyInitializer().getPersistentClass() : other.getClass();
        final Class thisEffectiveClass = (this instanceof HibernateProxy) ? ((HibernateProxy)this).getHibernateLazyInitializer().getPersistentClass() : this.getClass();
        if (!Intrinsics.areEqual((Object)thisEffectiveClass, (Object)oEffectiveClass)) {
            return false;
        }
        final ClanData clanData = (ClanData)other;
        return this.getId() != null && Intrinsics.areEqual((Object)this.getId(), (Object)((ClanData)other).getId());
    }
    
    @Override
    public final int hashCode() {
        return (this instanceof HibernateProxy) ? ((HibernateProxy)this).getHibernateLazyInitializer().getPersistentClass().hashCode() : this.getClass().hashCode();
    }
}
