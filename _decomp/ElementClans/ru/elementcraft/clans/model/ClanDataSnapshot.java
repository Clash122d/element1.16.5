// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import org.bukkit.OfflinePlayer;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000T
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u000b
                                                   \u0002\b:\b\u0086\b\u0018\u00002\u00020\u0001:\u0001SB\u0097\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u000b\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u000e\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ	\u0010=\u001a\u00020\u0003H\u00c6\u0003J	\u0010>\u001a\u00020\u0005H\u00c6\u0003J	\u0010?\u001a\u00020\u0007H\u00c6\u0003J	\u0010@\u001a\u00020	H\u00c6\u0003J	\u0010A\u001a\u00020\u000bH\u00c6\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003¢\u0006\u0002\u0010*J\u0010\u0010C\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003¢\u0006\u0002\u0010-J	\u0010D\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u00c6\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003¢\u0006\u0002\u0010-J\u000b\u0010G\u001a\u0004\u0018\u00010\u0015H\u00c6\u0003J	\u0010H\u001a\u00020\u0017H\u00c6\u0003J	\u0010I\u001a\u00020\u000bH\u00c6\u0003J	\u0010J\u001a\u00020\u001aH\u00c6\u0003J	\u0010K\u001a\u00020\u000eH\u00c6\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003¢\u0006\u0002\u0010;J¾\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\b\b\u0002\u0010
                                                   \u001a\u00020\u000b2
                                                   \b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2
                                                   \b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112
                                                   \b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2
                                                   \b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u000e2
                                                   \b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u00c6\u0001¢\u0006\u0002\u0010NJ\u0013\u0010O\u001a\u00020\u001a2\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010Q\u001a\u00020\u000eH\u00d6\u0001J	\u0010R\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010"R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b#\u0010$R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b%\u0010&R\u0011\u0010
                                                   \u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010(R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006
                                                   
                                                   \u0002\u0010+\u001a\u0004\b)\u0010*R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006
                                                   
                                                   \u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b1\u00102R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u000e¢\u0006
                                                   
                                                   \u0002\u0010.\u001a\u0004\b3\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b
                                                   \u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b
                                                   \u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0018\u001a\u00020\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b8\u0010(R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u00109R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b:\u00100R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006
                                                   
                                                   \u0002\u0010<\u001a\u0004\b\u001c\u0010;¨\u0006T""" }, d2 = { "Lru/elementcraft/clans/model/ClanDataSnapshot;", "", "name", "", "displayName", "Lnet/kyori/adventure/text/Component;", "faction", "Lru/elementcraft/clans/model/Faction;", "experience", "", "experienceTopPosition", "", "rating", "ratingTopPosition", "", "level", "members", "", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "membersCount", "leaderData", "Lorg/bukkit/OfflinePlayer;", "creationDate", "Ljava/time/Instant;", "balance", "isFriendlyFireEnabled", "", "expBoosts", "isFactionLeaderPrefixEnabled", "<init>", "(Ljava/lang/String;Lnet/kyori/adventure/text/Component;Lru/elementcraft/clans/model/Faction;DJLjava/lang/Long;Ljava/lang/Integer;ILjava/util/Collection;Ljava/lang/Integer;Lorg/bukkit/OfflinePlayer;Ljava/time/Instant;JZILjava/lang/Boolean;)V", "getName", "()Ljava/lang/String;", "getDisplayName", "()Lnet/kyori/adventure/text/Component;", "getFaction", "()Lru/elementcraft/clans/model/Faction;", "getExperience", "()D", "getExperienceTopPosition", "()J", "getRating", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRatingTopPosition", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLevel", "()I", "getMembers", "()Ljava/util/Collection;", "getMembersCount", "getLeaderData", "()Lorg/bukkit/OfflinePlayer;", "getCreationDate", "()Ljava/time/Instant;", "getBalance", "()Z", "getExpBoosts", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;Lnet/kyori/adventure/text/Component;Lru/elementcraft/clans/model/Faction;DJLjava/lang/Long;Ljava/lang/Integer;ILjava/util/Collection;Ljava/lang/Integer;Lorg/bukkit/OfflinePlayer;Ljava/time/Instant;JZILjava/lang/Boolean;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "equals", "other", "hashCode", "toString", "Parameters", "element-clans" })
public final class ClanDataSnapshot
{
    @NotNull
    private final String name;
    @NotNull
    private final Component displayName;
    @NotNull
    private final Faction faction;
    private final double experience;
    private final long experienceTopPosition;
    @Nullable
    private final Long rating;
    @Nullable
    private final Integer ratingTopPosition;
    private final int level;
    @NotNull
    private final Collection<PlayerDataSnapshot> members;
    @Nullable
    private final Integer membersCount;
    @Nullable
    private final OfflinePlayer leaderData;
    @NotNull
    private final Instant creationDate;
    private final long balance;
    private final boolean isFriendlyFireEnabled;
    private final int expBoosts;
    @Nullable
    private final Boolean isFactionLeaderPrefixEnabled;
    
    public ClanDataSnapshot(@NotNull final String name, @NotNull final Component displayName, @NotNull final Faction faction, final double experience, final long experienceTopPosition, @Nullable final Long rating, @Nullable final Integer ratingTopPosition, final int level, @NotNull final Collection<PlayerDataSnapshot> members, @Nullable final Integer membersCount, @Nullable final OfflinePlayer leaderData, @NotNull final Instant creationDate, final long balance, final boolean isFriendlyFireEnabled, final int expBoosts, @Nullable final Boolean isFactionLeaderPrefixEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        Intrinsics.checkNotNullParameter((Object)members, "members");
        Intrinsics.checkNotNullParameter((Object)creationDate, "creationDate");
        this.name = name;
        this.displayName = displayName;
        this.faction = faction;
        this.experience = experience;
        this.experienceTopPosition = experienceTopPosition;
        this.rating = rating;
        this.ratingTopPosition = ratingTopPosition;
        this.level = level;
        this.members = members;
        this.membersCount = membersCount;
        this.leaderData = leaderData;
        this.creationDate = creationDate;
        this.balance = balance;
        this.isFriendlyFireEnabled = isFriendlyFireEnabled;
        this.expBoosts = expBoosts;
        this.isFactionLeaderPrefixEnabled = isFactionLeaderPrefixEnabled;
    }
    
    @NotNull
    public final String getName() {
        return this.name;
    }
    
    @NotNull
    public final Component getDisplayName() {
        return this.displayName;
    }
    
    @NotNull
    public final Faction getFaction() {
        return this.faction;
    }
    
    public final double getExperience() {
        return this.experience;
    }
    
    public final long getExperienceTopPosition() {
        return this.experienceTopPosition;
    }
    
    @Nullable
    public final Long getRating() {
        return this.rating;
    }
    
    @Nullable
    public final Integer getRatingTopPosition() {
        return this.ratingTopPosition;
    }
    
    public final int getLevel() {
        return this.level;
    }
    
    @NotNull
    public final Collection<PlayerDataSnapshot> getMembers() {
        return this.members;
    }
    
    @Nullable
    public final Integer getMembersCount() {
        return this.membersCount;
    }
    
    @Nullable
    public final OfflinePlayer getLeaderData() {
        return this.leaderData;
    }
    
    @NotNull
    public final Instant getCreationDate() {
        return this.creationDate;
    }
    
    public final long getBalance() {
        return this.balance;
    }
    
    public final boolean isFriendlyFireEnabled() {
        return this.isFriendlyFireEnabled;
    }
    
    public final int getExpBoosts() {
        return this.expBoosts;
    }
    
    @Nullable
    public final Boolean isFactionLeaderPrefixEnabled() {
        return this.isFactionLeaderPrefixEnabled;
    }
    
    @NotNull
    public final String component1() {
        return this.name;
    }
    
    @NotNull
    public final Component component2() {
        return this.displayName;
    }
    
    @NotNull
    public final Faction component3() {
        return this.faction;
    }
    
    public final double component4() {
        return this.experience;
    }
    
    public final long component5() {
        return this.experienceTopPosition;
    }
    
    @Nullable
    public final Long component6() {
        return this.rating;
    }
    
    @Nullable
    public final Integer component7() {
        return this.ratingTopPosition;
    }
    
    public final int component8() {
        return this.level;
    }
    
    @NotNull
    public final Collection<PlayerDataSnapshot> component9() {
        return this.members;
    }
    
    @Nullable
    public final Integer component10() {
        return this.membersCount;
    }
    
    @Nullable
    public final OfflinePlayer component11() {
        return this.leaderData;
    }
    
    @NotNull
    public final Instant component12() {
        return this.creationDate;
    }
    
    public final long component13() {
        return this.balance;
    }
    
    public final boolean component14() {
        return this.isFriendlyFireEnabled;
    }
    
    public final int component15() {
        return this.expBoosts;
    }
    
    @Nullable
    public final Boolean component16() {
        return this.isFactionLeaderPrefixEnabled;
    }
    
    @NotNull
    public final ClanDataSnapshot copy(@NotNull final String name, @NotNull final Component displayName, @NotNull final Faction faction, final double experience, final long experienceTopPosition, @Nullable final Long rating, @Nullable final Integer ratingTopPosition, final int level, @NotNull final Collection<PlayerDataSnapshot> members, @Nullable final Integer membersCount, @Nullable final OfflinePlayer leaderData, @NotNull final Instant creationDate, final long balance, final boolean isFriendlyFireEnabled, final int expBoosts, @Nullable final Boolean isFactionLeaderPrefixEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)displayName, "displayName");
        Intrinsics.checkNotNullParameter((Object)faction, "faction");
        Intrinsics.checkNotNullParameter((Object)members, "members");
        Intrinsics.checkNotNullParameter((Object)creationDate, "creationDate");
        return new ClanDataSnapshot(name, displayName, faction, experience, experienceTopPosition, rating, ratingTopPosition, level, members, membersCount, leaderData, creationDate, balance, isFriendlyFireEnabled, expBoosts, isFactionLeaderPrefixEnabled);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClanDataSnapshot(name=" + this.name + ", displayName=" + this.displayName + ", faction=" + this.faction + ", experience=" + this.experience + ", experienceTopPosition=" + this.experienceTopPosition + ", rating=" + this.rating + ", ratingTopPosition=" + this.ratingTopPosition + ", level=" + this.level + ", members=" + this.members + ", membersCount=" + this.membersCount + ", leaderData=" + this.leaderData + ", creationDate=" + this.creationDate + ", balance=" + this.balance + ", isFriendlyFireEnabled=" + this.isFriendlyFireEnabled + ", expBoosts=" + this.expBoosts + ", isFactionLeaderPrefixEnabled=" + this.isFactionLeaderPrefixEnabled;
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + this.displayName.hashCode();
        result = result * 31 + this.faction.hashCode();
        result = result * 31 + Double.hashCode(this.experience);
        result = result * 31 + Long.hashCode(this.experienceTopPosition);
        result = result * 31 + ((this.rating == null) ? 0 : this.rating.hashCode());
        result = result * 31 + ((this.ratingTopPosition == null) ? 0 : this.ratingTopPosition.hashCode());
        result = result * 31 + Integer.hashCode(this.level);
        result = result * 31 + this.members.hashCode();
        result = result * 31 + ((this.membersCount == null) ? 0 : this.membersCount.hashCode());
        result = result * 31 + ((this.leaderData == null) ? 0 : this.leaderData.hashCode());
        result = result * 31 + this.creationDate.hashCode();
        result = result * 31 + Long.hashCode(this.balance);
        result = result * 31 + Boolean.hashCode(this.isFriendlyFireEnabled);
        result = result * 31 + Integer.hashCode(this.expBoosts);
        result = result * 31 + ((this.isFactionLeaderPrefixEnabled == null) ? 0 : this.isFactionLeaderPrefixEnabled.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClanDataSnapshot)) {
            return false;
        }
        final ClanDataSnapshot clanDataSnapshot = (ClanDataSnapshot)other;
        return Intrinsics.areEqual((Object)this.name, (Object)clanDataSnapshot.name) && Intrinsics.areEqual((Object)this.displayName, (Object)clanDataSnapshot.displayName) && this.faction == clanDataSnapshot.faction && Double.compare(this.experience, clanDataSnapshot.experience) == 0 && this.experienceTopPosition == clanDataSnapshot.experienceTopPosition && Intrinsics.areEqual((Object)this.rating, (Object)clanDataSnapshot.rating) && Intrinsics.areEqual((Object)this.ratingTopPosition, (Object)clanDataSnapshot.ratingTopPosition) && this.level == clanDataSnapshot.level && Intrinsics.areEqual((Object)this.members, (Object)clanDataSnapshot.members) && Intrinsics.areEqual((Object)this.membersCount, (Object)clanDataSnapshot.membersCount) && Intrinsics.areEqual((Object)this.leaderData, (Object)clanDataSnapshot.leaderData) && Intrinsics.areEqual((Object)this.creationDate, (Object)clanDataSnapshot.creationDate) && this.balance == clanDataSnapshot.balance && this.isFriendlyFireEnabled == clanDataSnapshot.isFriendlyFireEnabled && this.expBoosts == clanDataSnapshot.expBoosts && Intrinsics.areEqual((Object)this.isFactionLeaderPrefixEnabled, (Object)clanDataSnapshot.isFactionLeaderPrefixEnabled);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;", "", "<init>", "(Ljava/lang/String;I)V", "FETCH_MEMBERS", "FETCH_MEMBERS_COUNT", "FETCH_LEADER_DATA", "FETCH_TOTAL_RATING", "element-clans" })
    public enum Parameters
    {
        FETCH_MEMBERS, 
        FETCH_MEMBERS_COUNT, 
        FETCH_LEADER_DATA, 
        FETCH_TOTAL_RATING;
        
        private static final /* synthetic */ Parameters[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<Parameters> getEntries() {
            return (EnumEntries<Parameters>)Parameters.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Parameters.$VALUES);
        }
    }
}
