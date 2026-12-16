// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.repository.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import kotlin.jvm.internal.Intrinsics;
import java.time.Duration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.configuration.Configuration;
import java.time.Instant;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.EnumType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Enumerated;
import ru.elementcraft.grant.ElementWrapper;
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
import kotlin.Deprecated;

@Deprecated(message = "Outdated")
@Entity
@Table(name = "given_element", indexes = { @Index(name = "idx_givenelement_from", columnList = "from_playerUuid"), @Index(name = "idx_givenelement_to", columnList = "to_playerUuid") })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010	
                                                   \u0002\b\u0017
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010	\u001a\u0004\u0018\u00010
                                                   ¢\u0006\u0004\b\u0002\u0010\u000bJ\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020/H\u0016J\u0013\u00100\u001a\u00020%2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0086\u0002J\u0006\u00102\u001a\u000203R,\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r8\u0016@TX\u0097\u000e¢\u0006\u0010
                                                   \u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010"\u0004\b\u0011\u0010\u0012R*\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015"\u0004\b\u0016\u0010\u0017R*\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0015"\u0004\b\u0019\u0010\u0017R*\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b8\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001c"\u0004\b\u001d\u0010\u001eR*\u0010\u001f\u001a\u0004\u0018\u00010
                                                   2\b\u0010\f\u001a\u0004\u0018\u00010
                                                   8\u0016@TX\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b \u0010!"\u0004\b"\u0010#R\u001e\u0010$\u001a\u00020%8\u0016@\u0016X\u0097\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b&\u0010'"\u0004\b(\u0010)¨\u00064""" }, d2 = { "Lru/elementcraft/grant/repository/entity/GivenElement;", "", "<init>", "()V", "from", "Ljava/util/UUID;", "to", "elementWrapper", "Lru/elementcraft/grant/ElementWrapper;", "date", "Ljava/time/Instant;", "(Ljava/util/UUID;Ljava/util/UUID;Lru/elementcraft/grant/ElementWrapper;Ljava/time/Instant;)V", "value", "", "id", "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFrom", "()Ljava/util/UUID;", "setFrom", "(Ljava/util/UUID;)V", "getTo", "setTo", "element", "getElement", "()Lru/elementcraft/grant/ElementWrapper;", "setElement", "(Lru/elementcraft/grant/ElementWrapper;)V", "creationDate", "getCreationDate", "()Ljava/time/Instant;", "setCreationDate", "(Ljava/time/Instant;)V", "expired", "", "getExpired", "()Z", "setExpired", "(Z)V", "remainingTime", "Ljava/time/Duration;", "configuration", "Lru/elementcraft/grant/configuration/Configuration;", "toString", "", "equals", "other", "hashCode", "", "element-grant" })
public class GivenElement
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false)
    @Nullable
    private Long id;
    @Basic(optional = false)
    @Column(name = "from_playerUuid", nullable = false)
    @Nullable
    private UUID from;
    @Basic(optional = false)
    @Column(name = "to_playerUuid", nullable = false)
    @Nullable
    private UUID to;
    @Basic(optional = false)
    @Enumerated(EnumType.STRING)
    @Column(name = "element", nullable = false, length = 32)
    @Nullable
    private ElementWrapper element;
    @Basic(optional = false)
    @Column(name = "creation_date", nullable = false)
    @Nullable
    private Instant creationDate;
    @Basic(optional = false)
    @Column(name = "expired", nullable = false)
    private boolean expired;
    
    public GivenElement() {
    }
    
    @Nullable
    public Long getId() {
        return this.id;
    }
    
    protected void setId(@Nullable final Long <set-?>) {
        this.id = <set-?>;
    }
    
    @Nullable
    public UUID getFrom() {
        return this.from;
    }
    
    protected void setFrom(@Nullable final UUID <set-?>) {
        this.from = <set-?>;
    }
    
    @Nullable
    public UUID getTo() {
        return this.to;
    }
    
    protected void setTo(@Nullable final UUID <set-?>) {
        this.to = <set-?>;
    }
    
    @Nullable
    public ElementWrapper getElement() {
        return this.element;
    }
    
    protected void setElement(@Nullable final ElementWrapper <set-?>) {
        this.element = <set-?>;
    }
    
    @Nullable
    public Instant getCreationDate() {
        return this.creationDate;
    }
    
    protected void setCreationDate(@Nullable final Instant <set-?>) {
        this.creationDate = <set-?>;
    }
    
    public boolean getExpired() {
        return this.expired;
    }
    
    public void setExpired(final boolean <set-?>) {
        this.expired = <set-?>;
    }
    
    public GivenElement(@Nullable final UUID from, @Nullable final UUID to, @Nullable final ElementWrapper elementWrapper, @Nullable final Instant date) {
        this();
        this.setFrom(from);
        this.setTo(to);
        this.setElement(elementWrapper);
        this.setCreationDate(date);
    }
    
    @NotNull
    public final Duration remainingTime(@NotNull final Configuration configuration) {
        Intrinsics.checkNotNullParameter((Object)configuration, "configuration");
        final Duration elementGivePeriod = configuration.getElementGivePeriod();
        final long epochMilli = Instant.now().toEpochMilli();
        final Instant creationDate = this.getCreationDate();
        Intrinsics.checkNotNull((Object)creationDate);
        final Duration minusMillis = elementGivePeriod.minusMillis(epochMilli - creationDate.toEpochMilli());
        Intrinsics.checkNotNullExpressionValue((Object)minusMillis, "minusMillis(...)");
        return minusMillis;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "GivenElement(id=" + this.getId() + ", from=" + this.getFrom() + ", to=" + this.getTo() + ", element=" + this.getElement() + ", creationDate=" + this.getCreationDate();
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
        final GivenElement givenElement = (GivenElement)other;
        return this.getId() != null && Intrinsics.areEqual((Object)this.getId(), (Object)((GivenElement)other).getId());
    }
    
    @Override
    public final int hashCode() {
        return (this instanceof HibernateProxy) ? ((HibernateProxy)this).getHibernateLazyInitializer().getPersistentClass().hashCode() : this.getClass().hashCode();
    }
}
