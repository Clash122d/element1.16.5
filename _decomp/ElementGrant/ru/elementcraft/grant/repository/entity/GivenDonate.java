// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.repository.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import java.util.Set;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Basic;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GeneratedValue;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity
@Table(name = "given_donate", indexes = { @Index(name = "idx_givendonate_issuer_uuid", columnList = "issuer_uuid"), @Index(name = "idx_givendonate_target_uuid", columnList = "target_uuid") })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000@
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0002\b\u0014
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0005
                                                   \u0002\u0010#
                                                   \u0002\b\b
                                                   \u0002\u0010\b
                                                   \u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u0002\u0010\u000bJ\b\u0010-\u001a\u00020
                                                   H\u0016J\u0013\u0010.\u001a\u00020"2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0086\u0002J\u0006\u00100\u001a\u000201R"\u0010\f\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0014"\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0014"\u0004\b\u0018\u0010\u0016R \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001a"\u0004\b\u001b\u0010\u001cR \u0010	\u001a\u0004\u0018\u00010
                                                   8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001e"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020"8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b#\u0010$"\u0004\b%\u0010&R$\u0010'\u001a\b\u0012\u0004\u0012\u00020
                                                   0(8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b)\u0010*"\u0004\b+\u0010,¨\u00062""" }, d2 = { "Lru/elementcraft/grant/repository/entity/GivenDonate;", "", "<init>", "()V", "issuerUuid", "Ljava/util/UUID;", "targetUuid", "expiryDate", "Ljava/time/Instant;", "grantedGroupId", "", "(Ljava/util/UUID;Ljava/util/UUID;Ljava/time/Instant;Ljava/lang/String;)V", "id", "", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getIssuerUuid", "()Ljava/util/UUID;", "setIssuerUuid", "(Ljava/util/UUID;)V", "getTargetUuid", "setTargetUuid", "getExpiryDate", "()Ljava/time/Instant;", "setExpiryDate", "(Ljava/time/Instant;)V", "getGrantedGroupId", "()Ljava/lang/String;", "setGrantedGroupId", "(Ljava/lang/String;)V", "expired", "", "getExpired", "()Z", "setExpired", "(Z)V", "givenElements", "", "getGivenElements", "()Ljava/util/Set;", "setGivenElements", "(Ljava/util/Set;)V", "toString", "equals", "other", "hashCode", "", "element-grant" })
public class GivenDonate
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    @Nullable
    private Long id;
    @Basic(optional = false)
    @Column(name = "issuer_uuid")
    @Nullable
    private UUID issuerUuid;
    @Basic(optional = false)
    @Column(name = "target_uuid")
    @Nullable
    private UUID targetUuid;
    @Basic(optional = false)
    @Column(name = "expiry_date")
    @Nullable
    private Instant expiryDate;
    @Basic(optional = false)
    @Column(name = "granted_group_id")
    @Nullable
    private String grantedGroupId;
    @Basic(optional = false)
    @Column(name = "expired")
    private boolean expired;
    @ElementCollection(fetch = FetchType.EAGER)
    @NotNull
    private Set<String> givenElements;
    
    public GivenDonate() {
        this.givenElements = new LinkedHashSet<String>();
    }
    
    @Nullable
    public Long getId() {
        return this.id;
    }
    
    public void setId(@Nullable final Long <set-?>) {
        this.id = <set-?>;
    }
    
    @Nullable
    public UUID getIssuerUuid() {
        return this.issuerUuid;
    }
    
    public void setIssuerUuid(@Nullable final UUID <set-?>) {
        this.issuerUuid = <set-?>;
    }
    
    @Nullable
    public UUID getTargetUuid() {
        return this.targetUuid;
    }
    
    public void setTargetUuid(@Nullable final UUID <set-?>) {
        this.targetUuid = <set-?>;
    }
    
    @Nullable
    public Instant getExpiryDate() {
        return this.expiryDate;
    }
    
    public void setExpiryDate(@Nullable final Instant <set-?>) {
        this.expiryDate = <set-?>;
    }
    
    @Nullable
    public String getGrantedGroupId() {
        return this.grantedGroupId;
    }
    
    public void setGrantedGroupId(@Nullable final String <set-?>) {
        this.grantedGroupId = <set-?>;
    }
    
    public boolean getExpired() {
        return this.expired;
    }
    
    public void setExpired(final boolean <set-?>) {
        this.expired = <set-?>;
    }
    
    @NotNull
    public Set<String> getGivenElements() {
        return this.givenElements;
    }
    
    public void setGivenElements(@NotNull final Set<String> <set-?>) {
        Intrinsics.checkNotNullParameter((Object)<set-?>, "<set-?>");
        this.givenElements = <set-?>;
    }
    
    public GivenDonate(@NotNull final UUID issuerUuid, @NotNull final UUID targetUuid, @NotNull final Instant expiryDate, @NotNull final String grantedGroupId) {
        Intrinsics.checkNotNullParameter((Object)issuerUuid, "issuerUuid");
        Intrinsics.checkNotNullParameter((Object)targetUuid, "targetUuid");
        Intrinsics.checkNotNullParameter((Object)expiryDate, "expiryDate");
        Intrinsics.checkNotNullParameter((Object)grantedGroupId, "grantedGroupId");
        this();
        this.setIssuerUuid(issuerUuid);
        this.setTargetUuid(targetUuid);
        this.setExpiryDate(expiryDate);
        this.setGrantedGroupId(grantedGroupId);
    }
    
    @NotNull
    @Override
    public String toString() {
        return Reflection.getOrCreateKotlinClass((Class)this.getClass()).getSimpleName() + "(id = " + this.getId() + " , issuerUuid = " + this.getIssuerUuid() + " , targetUuid = " + this.getTargetUuid() + " , expiryDate = " + this.getExpiryDate() + " , grantedGroupId = " + this.getGrantedGroupId() + " , givenElements = " + this.getGivenElements() + " )";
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
        final GivenDonate givenDonate = (GivenDonate)other;
        return this.getId() != null && Intrinsics.areEqual((Object)this.getId(), (Object)((GivenDonate)other).getId());
    }
    
    @Override
    public final int hashCode() {
        return (this instanceof HibernateProxy) ? ((HibernateProxy)this).getHibernateLazyInitializer().getPersistentClass().hashCode() : this.getClass().hashCode();
    }
}
