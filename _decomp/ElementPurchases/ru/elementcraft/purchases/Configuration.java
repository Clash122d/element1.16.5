// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.purchases;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0004H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J	\u0010\u0019\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/purchases/Configuration;", "", "items", "", "", "timezone", "mariadb", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "<init>", "(Ljava/util/Set;Ljava/lang/String;Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;)V", "getItems", "()Ljava/util/Set;", "getTimezone", "()Ljava/lang/String;", "getMariadb", "()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "element-purchases" })
public final class Configuration
{
    @NotNull
    private final Set<String> items;
    @NotNull
    private final String timezone;
    @NotNull
    private final MariaDBConfiguration mariadb;
    
    public Configuration(@NotNull final Set<String> items, @NotNull final String timezone, @NotNull final MariaDBConfiguration mariadb) {
        Intrinsics.checkNotNullParameter((Object)items, "items");
        Intrinsics.checkNotNullParameter((Object)timezone, "timezone");
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        this.items = items;
        this.timezone = timezone;
        this.mariadb = mariadb;
    }
    
    @NotNull
    public final Set<String> getItems() {
        return this.items;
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
    public final Set<String> component1() {
        return this.items;
    }
    
    @NotNull
    public final String component2() {
        return this.timezone;
    }
    
    @NotNull
    public final MariaDBConfiguration component3() {
        return this.mariadb;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final Set<String> items, @NotNull final String timezone, @NotNull final MariaDBConfiguration mariadb) {
        Intrinsics.checkNotNullParameter((Object)items, "items");
        Intrinsics.checkNotNullParameter((Object)timezone, "timezone");
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        return new Configuration(items, timezone, mariadb);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(items=" + this.items + ", timezone=" + this.timezone + ", mariadb=" + this.mariadb;
    }
    
    @Override
    public int hashCode() {
        int result = this.items.hashCode();
        result = result * 31 + this.timezone.hashCode();
        result = result * 31 + this.mariadb.hashCode();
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
        return Intrinsics.areEqual((Object)this.items, (Object)configuration.items) && Intrinsics.areEqual((Object)this.timezone, (Object)configuration.timezone) && Intrinsics.areEqual((Object)this.mariadb, (Object)configuration.mariadb);
    }
    
    public Configuration() {
        this(null, null, null, 7, null);
    }
}
