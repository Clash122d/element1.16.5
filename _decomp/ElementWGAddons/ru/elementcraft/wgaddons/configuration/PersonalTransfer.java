// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.SetsKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000:
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010 
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010"
                                                   \u0002\b&
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010	\u001a\u00020\u0005\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J	\u0010*\u001a\u00020\u0003H\u00c6\u0003J	\u0010+\u001a\u00020\u0005H\u00c6\u0003J	\u0010,\u001a\u00020\u0005H\u00c6\u0003J	\u0010-\u001a\u00020\u0005H\u00c6\u0003J	\u0010.\u001a\u00020\u0005H\u00c6\u0003J	\u0010/\u001a\u00020\u0005H\u00c6\u0003J	\u00100\u001a\u00020\u0005H\u00c6\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0003J	\u00102\u001a\u00020\u000fH\u00c6\u0003J	\u00103\u001a\u00020\rH\u00c6\u0003J	\u00104\u001a\u00020\rH\u00c6\u0003J	\u00105\u001a\u00020\rH\u00c6\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u00c6\u0003J\u0097\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                   \u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u00c6\u0001J\u0013\u00108\u001a\u00020\u00032\b\u00109\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010:\u001a\u00020;H\u00d6\u0001J	\u0010<\u001a\u00020\rH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010
                                                   \u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b
                                                   \u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b
                                                   \u0000\u001a\u0004\b"\u0010#R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b&\u0010%R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b
                                                   \u0000\u001a\u0004\b'\u0010%R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b
                                                   \u0000\u001a\u0004\b(\u0010)¨\u0006=""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/PersonalTransfer;", "", "enabled", "", "noPermissions", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "playerNotExists", "successfully", "banned", "muted", "onDonateTest", "ignoredGroups", "", "", "mariaDBConfiguration", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "banManagerBanTableName", "banManagerMuteTableName", "banManagerPlayersTableName", "ignoredBanReason", "", "<init>", "(ZLru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "getEnabled", "()Z", "getNoPermissions", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getPlayerNotExists", "getSuccessfully", "getBanned", "getMuted", "getOnDonateTest", "getIgnoredGroups", "()Ljava/util/List;", "getMariaDBConfiguration", "()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "getBanManagerBanTableName", "()Ljava/lang/String;", "getBanManagerMuteTableName", "getBanManagerPlayersTableName", "getIgnoredBanReason", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "element-wg-addons" })
public final class PersonalTransfer
{
    private final boolean enabled;
    @NotNull
    private final ComponentWrapper noPermissions;
    @NotNull
    private final ComponentWrapper playerNotExists;
    @NotNull
    private final ComponentWrapper successfully;
    @NotNull
    private final ComponentWrapper banned;
    @NotNull
    private final ComponentWrapper muted;
    @NotNull
    private final ComponentWrapper onDonateTest;
    @NotNull
    private final List<String> ignoredGroups;
    @NotNull
    private final MariaDBConfiguration mariaDBConfiguration;
    @NotNull
    private final String banManagerBanTableName;
    @NotNull
    private final String banManagerMuteTableName;
    @NotNull
    private final String banManagerPlayersTableName;
    @NotNull
    private final Set<String> ignoredBanReason;
    
    public PersonalTransfer(final boolean enabled, @NotNull final ComponentWrapper noPermissions, @NotNull final ComponentWrapper playerNotExists, @NotNull final ComponentWrapper successfully, @NotNull final ComponentWrapper banned, @NotNull final ComponentWrapper muted, @NotNull final ComponentWrapper onDonateTest, @NotNull final List<String> ignoredGroups, @NotNull final MariaDBConfiguration mariaDBConfiguration, @NotNull final String banManagerBanTableName, @NotNull final String banManagerMuteTableName, @NotNull final String banManagerPlayersTableName, @NotNull final Set<String> ignoredBanReason) {
        Intrinsics.checkNotNullParameter((Object)noPermissions, "noPermissions");
        Intrinsics.checkNotNullParameter((Object)playerNotExists, "playerNotExists");
        Intrinsics.checkNotNullParameter((Object)successfully, "successfully");
        Intrinsics.checkNotNullParameter((Object)banned, "banned");
        Intrinsics.checkNotNullParameter((Object)muted, "muted");
        Intrinsics.checkNotNullParameter((Object)onDonateTest, "onDonateTest");
        Intrinsics.checkNotNullParameter((Object)ignoredGroups, "ignoredGroups");
        Intrinsics.checkNotNullParameter((Object)mariaDBConfiguration, "mariaDBConfiguration");
        Intrinsics.checkNotNullParameter((Object)banManagerBanTableName, "banManagerBanTableName");
        Intrinsics.checkNotNullParameter((Object)banManagerMuteTableName, "banManagerMuteTableName");
        Intrinsics.checkNotNullParameter((Object)banManagerPlayersTableName, "banManagerPlayersTableName");
        Intrinsics.checkNotNullParameter((Object)ignoredBanReason, "ignoredBanReason");
        this.enabled = enabled;
        this.noPermissions = noPermissions;
        this.playerNotExists = playerNotExists;
        this.successfully = successfully;
        this.banned = banned;
        this.muted = muted;
        this.onDonateTest = onDonateTest;
        this.ignoredGroups = ignoredGroups;
        this.mariaDBConfiguration = mariaDBConfiguration;
        this.banManagerBanTableName = banManagerBanTableName;
        this.banManagerMuteTableName = banManagerMuteTableName;
        this.banManagerPlayersTableName = banManagerPlayersTableName;
        this.ignoredBanReason = ignoredBanReason;
    }
    
    public final boolean getEnabled() {
        return this.enabled;
    }
    
    @NotNull
    public final ComponentWrapper getNoPermissions() {
        return this.noPermissions;
    }
    
    @NotNull
    public final ComponentWrapper getPlayerNotExists() {
        return this.playerNotExists;
    }
    
    @NotNull
    public final ComponentWrapper getSuccessfully() {
        return this.successfully;
    }
    
    @NotNull
    public final ComponentWrapper getBanned() {
        return this.banned;
    }
    
    @NotNull
    public final ComponentWrapper getMuted() {
        return this.muted;
    }
    
    @NotNull
    public final ComponentWrapper getOnDonateTest() {
        return this.onDonateTest;
    }
    
    @NotNull
    public final List<String> getIgnoredGroups() {
        return this.ignoredGroups;
    }
    
    @NotNull
    public final MariaDBConfiguration getMariaDBConfiguration() {
        return this.mariaDBConfiguration;
    }
    
    @NotNull
    public final String getBanManagerBanTableName() {
        return this.banManagerBanTableName;
    }
    
    @NotNull
    public final String getBanManagerMuteTableName() {
        return this.banManagerMuteTableName;
    }
    
    @NotNull
    public final String getBanManagerPlayersTableName() {
        return this.banManagerPlayersTableName;
    }
    
    @NotNull
    public final Set<String> getIgnoredBanReason() {
        return this.ignoredBanReason;
    }
    
    public final boolean component1() {
        return this.enabled;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.noPermissions;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.playerNotExists;
    }
    
    @NotNull
    public final ComponentWrapper component4() {
        return this.successfully;
    }
    
    @NotNull
    public final ComponentWrapper component5() {
        return this.banned;
    }
    
    @NotNull
    public final ComponentWrapper component6() {
        return this.muted;
    }
    
    @NotNull
    public final ComponentWrapper component7() {
        return this.onDonateTest;
    }
    
    @NotNull
    public final List<String> component8() {
        return this.ignoredGroups;
    }
    
    @NotNull
    public final MariaDBConfiguration component9() {
        return this.mariaDBConfiguration;
    }
    
    @NotNull
    public final String component10() {
        return this.banManagerBanTableName;
    }
    
    @NotNull
    public final String component11() {
        return this.banManagerMuteTableName;
    }
    
    @NotNull
    public final String component12() {
        return this.banManagerPlayersTableName;
    }
    
    @NotNull
    public final Set<String> component13() {
        return this.ignoredBanReason;
    }
    
    @NotNull
    public final PersonalTransfer copy(final boolean enabled, @NotNull final ComponentWrapper noPermissions, @NotNull final ComponentWrapper playerNotExists, @NotNull final ComponentWrapper successfully, @NotNull final ComponentWrapper banned, @NotNull final ComponentWrapper muted, @NotNull final ComponentWrapper onDonateTest, @NotNull final List<String> ignoredGroups, @NotNull final MariaDBConfiguration mariaDBConfiguration, @NotNull final String banManagerBanTableName, @NotNull final String banManagerMuteTableName, @NotNull final String banManagerPlayersTableName, @NotNull final Set<String> ignoredBanReason) {
        Intrinsics.checkNotNullParameter((Object)noPermissions, "noPermissions");
        Intrinsics.checkNotNullParameter((Object)playerNotExists, "playerNotExists");
        Intrinsics.checkNotNullParameter((Object)successfully, "successfully");
        Intrinsics.checkNotNullParameter((Object)banned, "banned");
        Intrinsics.checkNotNullParameter((Object)muted, "muted");
        Intrinsics.checkNotNullParameter((Object)onDonateTest, "onDonateTest");
        Intrinsics.checkNotNullParameter((Object)ignoredGroups, "ignoredGroups");
        Intrinsics.checkNotNullParameter((Object)mariaDBConfiguration, "mariaDBConfiguration");
        Intrinsics.checkNotNullParameter((Object)banManagerBanTableName, "banManagerBanTableName");
        Intrinsics.checkNotNullParameter((Object)banManagerMuteTableName, "banManagerMuteTableName");
        Intrinsics.checkNotNullParameter((Object)banManagerPlayersTableName, "banManagerPlayersTableName");
        Intrinsics.checkNotNullParameter((Object)ignoredBanReason, "ignoredBanReason");
        return new PersonalTransfer(enabled, noPermissions, playerNotExists, successfully, banned, muted, onDonateTest, ignoredGroups, mariaDBConfiguration, banManagerBanTableName, banManagerMuteTableName, banManagerPlayersTableName, ignoredBanReason);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PersonalTransfer(enabled=" + this.enabled + ", noPermissions=" + this.noPermissions + ", playerNotExists=" + this.playerNotExists + ", successfully=" + this.successfully + ", banned=" + this.banned + ", muted=" + this.muted + ", onDonateTest=" + this.onDonateTest + ", ignoredGroups=" + this.ignoredGroups + ", mariaDBConfiguration=" + this.mariaDBConfiguration + ", banManagerBanTableName=" + this.banManagerBanTableName + ", banManagerMuteTableName=" + this.banManagerMuteTableName + ", banManagerPlayersTableName=" + this.banManagerPlayersTableName + ", ignoredBanReason=" + this.ignoredBanReason;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.enabled);
        result = result * 31 + this.noPermissions.hashCode();
        result = result * 31 + this.playerNotExists.hashCode();
        result = result * 31 + this.successfully.hashCode();
        result = result * 31 + this.banned.hashCode();
        result = result * 31 + this.muted.hashCode();
        result = result * 31 + this.onDonateTest.hashCode();
        result = result * 31 + this.ignoredGroups.hashCode();
        result = result * 31 + this.mariaDBConfiguration.hashCode();
        result = result * 31 + this.banManagerBanTableName.hashCode();
        result = result * 31 + this.banManagerMuteTableName.hashCode();
        result = result * 31 + this.banManagerPlayersTableName.hashCode();
        result = result * 31 + this.ignoredBanReason.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalTransfer)) {
            return false;
        }
        final PersonalTransfer personalTransfer = (PersonalTransfer)other;
        return this.enabled == personalTransfer.enabled && Intrinsics.areEqual((Object)this.noPermissions, (Object)personalTransfer.noPermissions) && Intrinsics.areEqual((Object)this.playerNotExists, (Object)personalTransfer.playerNotExists) && Intrinsics.areEqual((Object)this.successfully, (Object)personalTransfer.successfully) && Intrinsics.areEqual((Object)this.banned, (Object)personalTransfer.banned) && Intrinsics.areEqual((Object)this.muted, (Object)personalTransfer.muted) && Intrinsics.areEqual((Object)this.onDonateTest, (Object)personalTransfer.onDonateTest) && Intrinsics.areEqual((Object)this.ignoredGroups, (Object)personalTransfer.ignoredGroups) && Intrinsics.areEqual((Object)this.mariaDBConfiguration, (Object)personalTransfer.mariaDBConfiguration) && Intrinsics.areEqual((Object)this.banManagerBanTableName, (Object)personalTransfer.banManagerBanTableName) && Intrinsics.areEqual((Object)this.banManagerMuteTableName, (Object)personalTransfer.banManagerMuteTableName) && Intrinsics.areEqual((Object)this.banManagerPlayersTableName, (Object)personalTransfer.banManagerPlayersTableName) && Intrinsics.areEqual((Object)this.ignoredBanReason, (Object)personalTransfer.ignoredBanReason);
    }
}
