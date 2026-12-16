// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.type;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0010 
                                                   \u0002\b\u0016
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010	\u001a\b\u0012\u0004\u0012\u00020\u00030
                                                   \u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030
                                                   H\u00c6\u0003J	\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003JU\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010	\u001a\b\u0012\u0004\u0012\u00020\u00030
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010#\u001a\u00020\u0005H\u00d6\u0001J	\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010	\u001a\b\u0012\u0004\u0012\u00020\u00030
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "", "address", "", "port", "", "database", "user", "password", "parameters", "", "simultaneousConnectionsCount", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "getAddress", "()Ljava/lang/String;", "getPort", "()I", "getDatabase", "getUser", "getPassword", "getParameters", "()Ljava/util/List;", "getSimultaneousConnectionsCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "universal" })
public final class MariaDBConfiguration
{
    @NotNull
    private final String address;
    private final int port;
    @NotNull
    private final String database;
    @NotNull
    private final String user;
    @NotNull
    private final String password;
    @NotNull
    private final List<String> parameters;
    private final int simultaneousConnectionsCount;
    
    public MariaDBConfiguration(@NotNull final String address, final int port, @NotNull final String database, @NotNull final String user, @NotNull final String password, @NotNull final List<String> parameters, final int simultaneousConnectionsCount) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.address = address;
        this.port = port;
        this.database = database;
        this.user = user;
        this.password = password;
        this.parameters = parameters;
        this.simultaneousConnectionsCount = simultaneousConnectionsCount;
    }
    
    @NotNull
    public final String getAddress() {
        return this.address;
    }
    
    public final int getPort() {
        return this.port;
    }
    
    @NotNull
    public final String getDatabase() {
        return this.database;
    }
    
    @NotNull
    public final String getUser() {
        return this.user;
    }
    
    @NotNull
    public final String getPassword() {
        return this.password;
    }
    
    @NotNull
    public final List<String> getParameters() {
        return this.parameters;
    }
    
    public final int getSimultaneousConnectionsCount() {
        return this.simultaneousConnectionsCount;
    }
    
    @NotNull
    public final String component1() {
        return this.address;
    }
    
    public final int component2() {
        return this.port;
    }
    
    @NotNull
    public final String component3() {
        return this.database;
    }
    
    @NotNull
    public final String component4() {
        return this.user;
    }
    
    @NotNull
    public final String component5() {
        return this.password;
    }
    
    @NotNull
    public final List<String> component6() {
        return this.parameters;
    }
    
    public final int component7() {
        return this.simultaneousConnectionsCount;
    }
    
    @NotNull
    public final MariaDBConfiguration copy(@NotNull final String address, final int port, @NotNull final String database, @NotNull final String user, @NotNull final String password, @NotNull final List<String> parameters, final int simultaneousConnectionsCount) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new MariaDBConfiguration(address, port, database, user, password, parameters, simultaneousConnectionsCount);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MariaDBConfiguration(address=" + this.address + ", port=" + this.port + ", database=" + this.database + ", user=" + this.user + ", password=" + this.password + ", parameters=" + this.parameters + ", simultaneousConnectionsCount=" + this.simultaneousConnectionsCount;
    }
    
    @Override
    public int hashCode() {
        int result = this.address.hashCode();
        result = result * 31 + Integer.hashCode(this.port);
        result = result * 31 + this.database.hashCode();
        result = result * 31 + this.user.hashCode();
        result = result * 31 + this.password.hashCode();
        result = result * 31 + this.parameters.hashCode();
        result = result * 31 + Integer.hashCode(this.simultaneousConnectionsCount);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MariaDBConfiguration)) {
            return false;
        }
        final MariaDBConfiguration mariaDBConfiguration = (MariaDBConfiguration)other;
        return Intrinsics.areEqual(this.address, mariaDBConfiguration.address) && this.port == mariaDBConfiguration.port && Intrinsics.areEqual(this.database, mariaDBConfiguration.database) && Intrinsics.areEqual(this.user, mariaDBConfiguration.user) && Intrinsics.areEqual(this.password, mariaDBConfiguration.password) && Intrinsics.areEqual(this.parameters, mariaDBConfiguration.parameters) && this.simultaneousConnectionsCount == mariaDBConfiguration.simultaneousConnectionsCount;
    }
    
    public MariaDBConfiguration() {
        this(null, 0, null, null, null, null, 0, 127, null);
    }
}
