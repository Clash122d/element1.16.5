// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.warps.repository.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.time.Instant;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Cache;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity
@Table(name = "warp_data")
@Cache(usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0011
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u0002\u0010\u000bJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0086\u0002J\u0006\u0010\u001e\u001a\u00020\u001fR*\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\r\u0010\u000e"\u0004\b\u000f\u0010\u0010R*\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00078\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012"\u0004\b\u0013\u0010\u0014R*\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0015\u0010\u000e"\u0004\b\u0016\u0010\u0010R*\u0010	\u001a\u0004\u0018\u00010
                                                   2\b\u0010\f\u001a\u0004\u0018\u00010
                                                   8\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018"\u0004\b\u0019\u0010\u001a¨\u0006 """ }, d2 = { "Lru/elementcraft/warps/repository/entity/WarpData;", "", "<init>", "()V", "name", "", "ownerPlayerUuid", "Ljava/util/UUID;", "location", "creationDate", "Ljava/time/Instant;", "(Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;Ljava/time/Instant;)V", "value", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getOwnerPlayerUuid", "()Ljava/util/UUID;", "setOwnerPlayerUuid", "(Ljava/util/UUID;)V", "getLocation", "setLocation", "getCreationDate", "()Ljava/time/Instant;", "setCreationDate", "(Ljava/time/Instant;)V", "equals", "", "other", "hashCode", "", "element-warps" })
public class WarpData
{
    @Id
    @Column(name = "name", nullable = false, length = 64)
    @Nullable
    private String name;
    @Column(name = "owner_player_uuid", nullable = false)
    @Nullable
    private UUID ownerPlayerUuid;
    @Column(name = "location", nullable = false)
    @Nullable
    private String location;
    @Column(name = "creation_date")
    @Nullable
    private Instant creationDate;
    
    public WarpData() {
    }
    
    @Nullable
    public String getName() {
        return this.name;
    }
    
    protected void setName(@Nullable final String <set-?>) {
        this.name = <set-?>;
    }
    
    @Nullable
    public UUID getOwnerPlayerUuid() {
        return this.ownerPlayerUuid;
    }
    
    protected void setOwnerPlayerUuid(@Nullable final UUID <set-?>) {
        this.ownerPlayerUuid = <set-?>;
    }
    
    @Nullable
    public String getLocation() {
        return this.location;
    }
    
    protected void setLocation(@Nullable final String <set-?>) {
        this.location = <set-?>;
    }
    
    @Nullable
    public Instant getCreationDate() {
        return this.creationDate;
    }
    
    protected void setCreationDate(@Nullable final Instant <set-?>) {
        this.creationDate = <set-?>;
    }
    
    public WarpData(@NotNull final String name, @NotNull final UUID ownerPlayerUuid, @NotNull final String location, @NotNull final Instant creationDate) {
        Intrinsics.checkNotNullParameter((Object)name, "name");
        Intrinsics.checkNotNullParameter((Object)ownerPlayerUuid, "ownerPlayerUuid");
        Intrinsics.checkNotNullParameter((Object)location, "location");
        Intrinsics.checkNotNullParameter((Object)creationDate, "creationDate");
        this();
        this.setName(name);
        this.setOwnerPlayerUuid(ownerPlayerUuid);
        this.setLocation(location);
        this.setCreationDate(creationDate);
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
        final WarpData warpData = (WarpData)other;
        return this.getName() != null && Intrinsics.areEqual((Object)this.getName(), (Object)((WarpData)other).getName());
    }
    
    @Override
    public final int hashCode() {
        return (this instanceof HibernateProxy) ? ((HibernateProxy)this).getHibernateLazyInitializer().getPersistentClass().hashCode() : this.getClass().hashCode();
    }
}
