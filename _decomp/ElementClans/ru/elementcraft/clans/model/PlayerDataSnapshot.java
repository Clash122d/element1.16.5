// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import java.time.Instant;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000<
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001:\u0001ABu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\b\u0010
                                                   \u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020	\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0016\u0010\u0017J	\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00101\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J	\u00102\u001a\u00020	H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\rH\u00c6\u0003¢\u0006\u0002\u0010#J\u0010\u00105\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003¢\u0006\u0002\u0010&J\u000b\u00106\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J	\u00107\u001a\u00020\u0005H\u00c6\u0003J	\u00108\u001a\u00020\u0005H\u00c6\u0003J	\u00109\u001a\u00020	H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u0094\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032
                                                   \b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052
                                                   \b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020	2
                                                   \b\u0002\u0010
                                                   \u001a\u0004\u0018\u00010\u000b2
                                                   \b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2
                                                   \b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2
                                                   \b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020	2
                                                   \b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020	2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010?\u001a\u00020\u0005H\u00d6\u0001J	\u0010@\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006
                                                   
                                                   \u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010\u001fR\u0013\u0010
                                                   \u001a\u0004\u0018\u00010\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b \u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006
                                                   
                                                   \u0002\u0010$\u001a\u0004\b"\u0010#R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006
                                                   
                                                   \u0002\u0010'\u001a\u0004\b%\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u0014\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b-\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b.\u0010!¨\u0006B""" }, d2 = { "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "", "uuid", "Ljava/util/UUID;", "clanId", "", "role", "Lru/elementcraft/clans/model/MemberRole;", "isMuted", "", "headTexture", "", "totalRating", "", "experienceForCurrentClan", "", "clanJoinDate", "Ljava/time/Instant;", "totalKills", "totalDeaths", "clanEffectsEnabled", "luckPermsPrefix", "<init>", "(Ljava/util/UUID;Ljava/lang/Integer;Lru/elementcraft/clans/model/MemberRole;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Double;Ljava/time/Instant;IIZLjava/lang/String;)V", "getUuid", "()Ljava/util/UUID;", "getClanId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRole", "()Lru/elementcraft/clans/model/MemberRole;", "()Z", "getHeadTexture", "()Ljava/lang/String;", "getTotalRating", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExperienceForCurrentClan", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getClanJoinDate", "()Ljava/time/Instant;", "getTotalKills", "()I", "getTotalDeaths", "getClanEffectsEnabled", "getLuckPermsPrefix", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/util/UUID;Ljava/lang/Integer;Lru/elementcraft/clans/model/MemberRole;ZLjava/lang/String;Ljava/lang/Long;Ljava/lang/Double;Ljava/time/Instant;IIZLjava/lang/String;)Lru/elementcraft/clans/model/PlayerDataSnapshot;", "equals", "other", "hashCode", "toString", "Parameters", "element-clans" })
public final class PlayerDataSnapshot
{
    @NotNull
    private final UUID uuid;
    @Nullable
    private final Integer clanId;
    @Nullable
    private final MemberRole role;
    private final boolean isMuted;
    @Nullable
    private final String headTexture;
    @Nullable
    private final Long totalRating;
    @Nullable
    private final Double experienceForCurrentClan;
    @Nullable
    private final Instant clanJoinDate;
    private final int totalKills;
    private final int totalDeaths;
    private final boolean clanEffectsEnabled;
    @Nullable
    private final String luckPermsPrefix;
    
    public PlayerDataSnapshot(@NotNull final UUID uuid, @Nullable final Integer clanId, @Nullable final MemberRole role, final boolean isMuted, @Nullable final String headTexture, @Nullable final Long totalRating, @Nullable final Double experienceForCurrentClan, @Nullable final Instant clanJoinDate, final int totalKills, final int totalDeaths, final boolean clanEffectsEnabled, @Nullable final String luckPermsPrefix) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        this.uuid = uuid;
        this.clanId = clanId;
        this.role = role;
        this.isMuted = isMuted;
        this.headTexture = headTexture;
        this.totalRating = totalRating;
        this.experienceForCurrentClan = experienceForCurrentClan;
        this.clanJoinDate = clanJoinDate;
        this.totalKills = totalKills;
        this.totalDeaths = totalDeaths;
        this.clanEffectsEnabled = clanEffectsEnabled;
        this.luckPermsPrefix = luckPermsPrefix;
    }
    
    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }
    
    @Nullable
    public final Integer getClanId() {
        return this.clanId;
    }
    
    @Nullable
    public final MemberRole getRole() {
        return this.role;
    }
    
    public final boolean isMuted() {
        return this.isMuted;
    }
    
    @Nullable
    public final String getHeadTexture() {
        return this.headTexture;
    }
    
    @Nullable
    public final Long getTotalRating() {
        return this.totalRating;
    }
    
    @Nullable
    public final Double getExperienceForCurrentClan() {
        return this.experienceForCurrentClan;
    }
    
    @Nullable
    public final Instant getClanJoinDate() {
        return this.clanJoinDate;
    }
    
    public final int getTotalKills() {
        return this.totalKills;
    }
    
    public final int getTotalDeaths() {
        return this.totalDeaths;
    }
    
    public final boolean getClanEffectsEnabled() {
        return this.clanEffectsEnabled;
    }
    
    @Nullable
    public final String getLuckPermsPrefix() {
        return this.luckPermsPrefix;
    }
    
    @NotNull
    public final UUID component1() {
        return this.uuid;
    }
    
    @Nullable
    public final Integer component2() {
        return this.clanId;
    }
    
    @Nullable
    public final MemberRole component3() {
        return this.role;
    }
    
    public final boolean component4() {
        return this.isMuted;
    }
    
    @Nullable
    public final String component5() {
        return this.headTexture;
    }
    
    @Nullable
    public final Long component6() {
        return this.totalRating;
    }
    
    @Nullable
    public final Double component7() {
        return this.experienceForCurrentClan;
    }
    
    @Nullable
    public final Instant component8() {
        return this.clanJoinDate;
    }
    
    public final int component9() {
        return this.totalKills;
    }
    
    public final int component10() {
        return this.totalDeaths;
    }
    
    public final boolean component11() {
        return this.clanEffectsEnabled;
    }
    
    @Nullable
    public final String component12() {
        return this.luckPermsPrefix;
    }
    
    @NotNull
    public final PlayerDataSnapshot copy(@NotNull final UUID uuid, @Nullable final Integer clanId, @Nullable final MemberRole role, final boolean isMuted, @Nullable final String headTexture, @Nullable final Long totalRating, @Nullable final Double experienceForCurrentClan, @Nullable final Instant clanJoinDate, final int totalKills, final int totalDeaths, final boolean clanEffectsEnabled, @Nullable final String luckPermsPrefix) {
        Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
        return new PlayerDataSnapshot(uuid, clanId, role, isMuted, headTexture, totalRating, experienceForCurrentClan, clanJoinDate, totalKills, totalDeaths, clanEffectsEnabled, luckPermsPrefix);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PlayerDataSnapshot(uuid=" + this.uuid + ", clanId=" + this.clanId + ", role=" + this.role + ", isMuted=" + this.isMuted + ", headTexture=" + this.headTexture + ", totalRating=" + this.totalRating + ", experienceForCurrentClan=" + this.experienceForCurrentClan + ", clanJoinDate=" + this.clanJoinDate + ", totalKills=" + this.totalKills + ", totalDeaths=" + this.totalDeaths + ", clanEffectsEnabled=" + this.clanEffectsEnabled + ", luckPermsPrefix=" + this.luckPermsPrefix;
    }
    
    @Override
    public int hashCode() {
        int result = this.uuid.hashCode();
        result = result * 31 + ((this.clanId == null) ? 0 : this.clanId.hashCode());
        result = result * 31 + ((this.role == null) ? 0 : this.role.hashCode());
        result = result * 31 + Boolean.hashCode(this.isMuted);
        result = result * 31 + ((this.headTexture == null) ? 0 : this.headTexture.hashCode());
        result = result * 31 + ((this.totalRating == null) ? 0 : this.totalRating.hashCode());
        result = result * 31 + ((this.experienceForCurrentClan == null) ? 0 : this.experienceForCurrentClan.hashCode());
        result = result * 31 + ((this.clanJoinDate == null) ? 0 : this.clanJoinDate.hashCode());
        result = result * 31 + Integer.hashCode(this.totalKills);
        result = result * 31 + Integer.hashCode(this.totalDeaths);
        result = result * 31 + Boolean.hashCode(this.clanEffectsEnabled);
        result = result * 31 + ((this.luckPermsPrefix == null) ? 0 : this.luckPermsPrefix.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerDataSnapshot)) {
            return false;
        }
        final PlayerDataSnapshot playerDataSnapshot = (PlayerDataSnapshot)other;
        return Intrinsics.areEqual((Object)this.uuid, (Object)playerDataSnapshot.uuid) && Intrinsics.areEqual((Object)this.clanId, (Object)playerDataSnapshot.clanId) && this.role == playerDataSnapshot.role && this.isMuted == playerDataSnapshot.isMuted && Intrinsics.areEqual((Object)this.headTexture, (Object)playerDataSnapshot.headTexture) && Intrinsics.areEqual((Object)this.totalRating, (Object)playerDataSnapshot.totalRating) && Intrinsics.areEqual((Object)this.experienceForCurrentClan, (Object)playerDataSnapshot.experienceForCurrentClan) && Intrinsics.areEqual((Object)this.clanJoinDate, (Object)playerDataSnapshot.clanJoinDate) && this.totalKills == playerDataSnapshot.totalKills && this.totalDeaths == playerDataSnapshot.totalDeaths && this.clanEffectsEnabled == playerDataSnapshot.clanEffectsEnabled && Intrinsics.areEqual((Object)this.luckPermsPrefix, (Object)playerDataSnapshot.luckPermsPrefix);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;", "", "<init>", "(Ljava/lang/String;I)V", "FETCH_TOTAL_RATING", "FETCH_HEAD_TEXTURE", "FETCH_CLAN_ID", "FETCH_LUCK_PERMS_PREFIX", "element-clans" })
    public enum Parameters
    {
        FETCH_TOTAL_RATING, 
        FETCH_HEAD_TEXTURE, 
        FETCH_CLAN_ID, 
        FETCH_LUCK_PERMS_PREFIX;
        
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
