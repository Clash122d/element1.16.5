// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.universal;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.SetsKt;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\b\u0010
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b	\u0010
                                                   J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J	\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/stafftime/universal/Configuration;", "", "timezone", "", "mariadb", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "ignoredServers", "", "permissionToRecord", "<init>", "(Ljava/lang/String;Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;Ljava/util/Set;Ljava/lang/String;)V", "getTimezone", "()Ljava/lang/String;", "getMariadb", "()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "getIgnoredServers", "()Ljava/util/Set;", "getPermissionToRecord", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "universal" })
public final class Configuration
{
    @NotNull
    private final String timezone;
    @NotNull
    private final MariaDBConfiguration mariadb;
    @NotNull
    private final Set<String> ignoredServers;
    @NotNull
    private final String permissionToRecord;
    
    public Configuration(@NotNull final String timezone, @NotNull final MariaDBConfiguration mariadb, @NotNull final Set<String> ignoredServers, @NotNull final String permissionToRecord) {
        Intrinsics.checkNotNullParameter((Object)timezone, "timezone");
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)ignoredServers, "ignoredServers");
        Intrinsics.checkNotNullParameter((Object)permissionToRecord, "permissionToRecord");
        this.timezone = timezone;
        this.mariadb = mariadb;
        this.ignoredServers = ignoredServers;
        this.permissionToRecord = permissionToRecord;
    }
    
    @NotNull
    public final String getTimezone() {
        return this.timezone;
    }
    
    @NotNull
    public final MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @NotNull
    public final Set<String> getIgnoredServers() {
        return this.ignoredServers;
    }
    
    @NotNull
    public final String getPermissionToRecord() {
        return this.permissionToRecord;
    }
    
    @NotNull
    public final String component1() {
        return this.timezone;
    }
    
    @NotNull
    public final MariaDBConfiguration component2() {
        return this.mariadb;
    }
    
    @NotNull
    public final Set<String> component3() {
        return this.ignoredServers;
    }
    
    @NotNull
    public final String component4() {
        return this.permissionToRecord;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final String timezone, @NotNull final MariaDBConfiguration mariadb, @NotNull final Set<String> ignoredServers, @NotNull final String permissionToRecord) {
        Intrinsics.checkNotNullParameter((Object)timezone, "timezone");
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)ignoredServers, "ignoredServers");
        Intrinsics.checkNotNullParameter((Object)permissionToRecord, "permissionToRecord");
        return new Configuration(timezone, mariadb, ignoredServers, permissionToRecord);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(timezone=" + this.timezone + ", mariadb=" + this.mariadb + ", ignoredServers=" + this.ignoredServers + ", permissionToRecord=" + this.permissionToRecord;
    }
    
    @Override
    public int hashCode() {
        int result = this.timezone.hashCode();
        result = result * 31 + this.mariadb.hashCode();
        result = result * 31 + this.ignoredServers.hashCode();
        result = result * 31 + this.permissionToRecord.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.timezone, (Object)configuration.timezone) && Intrinsics.areEqual((Object)this.mariadb, (Object)configuration.mariadb) && Intrinsics.areEqual((Object)this.ignoredServers, (Object)configuration.ignoredServers) && Intrinsics.areEqual((Object)this.permissionToRecord, (Object)configuration.permissionToRecord);
    }
    
    public Configuration() {
        this(null, null, null, null, 15, null);
    }
}
