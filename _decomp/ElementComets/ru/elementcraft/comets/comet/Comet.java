// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.comet;

import kotlin.enums.EnumEntriesKt;
import kotlin.enums.EnumEntries;
import kotlin.Unit;
import kotlin.ranges.RangesKt;
import java.util.concurrent.locks.Lock;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import ru.elementcraft.comets.regeneration.RegenerationData;
import org.bukkit.Location;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.configuration.CometConfiguration;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b	
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001%B'\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u0015J\u0006\u0010!\u001a\u00020"J\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R"\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002
                                                   \u0000¨\u0006&""" }, d2 = { "Lru/elementcraft/comets/comet/Comet;", "", "config", "Lru/elementcraft/comets/configuration/CometConfiguration;", "craterCenter", "Lorg/bukkit/Location;", "regenerationData", "Lru/elementcraft/comets/regeneration/RegenerationData;", "<init>", "(Lru/elementcraft/comets/configuration/CometConfiguration;Lorg/bukkit/Location;Lru/elementcraft/comets/regeneration/RegenerationData;)V", "getConfig", "()Lru/elementcraft/comets/configuration/CometConfiguration;", "getCraterCenter", "()Lorg/bukkit/Location;", "getRegenerationData", "()Lru/elementcraft/comets/regeneration/RegenerationData;", "element", "Lru/elementcraft/comets/comet/Comet$Element;", "getElement", "()Lru/elementcraft/comets/comet/Comet$Element;", "value", "Lorg/bukkit/entity/Player;", "lastDamager", "getLastDamager", "()Lorg/bukkit/entity/Player;", "healthLock", "Ljava/util/concurrent/locks/ReentrantLock;", "health", "", "damage", "", "amount", "damager", "healthPercent", "", "distance", "anotherLocation", "Element", "element-comets" })
public final class Comet
{
    @NotNull
    private final CometConfiguration config;
    @NotNull
    private final Location craterCenter;
    @NotNull
    private final RegenerationData regenerationData;
    @NotNull
    private final Element element;
    @Nullable
    private Player lastDamager;
    @NotNull
    private final ReentrantLock healthLock;
    private double health;
    
    @Inject
    public Comet(@Assisted @NotNull final CometConfiguration config, @Assisted @NotNull final Location craterCenter, @Assisted @NotNull final RegenerationData regenerationData) {
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)craterCenter, "craterCenter");
        Intrinsics.checkNotNullParameter((Object)regenerationData, "regenerationData");
        this.config = config;
        this.craterCenter = craterCenter;
        this.regenerationData = regenerationData;
        this.element = this.config.getElement();
        this.healthLock = new ReentrantLock();
        this.health = this.config.getHealth();
    }
    
    @NotNull
    public final CometConfiguration getConfig() {
        return this.config;
    }
    
    @NotNull
    public final Location getCraterCenter() {
        return this.craterCenter;
    }
    
    @NotNull
    public final RegenerationData getRegenerationData() {
        return this.regenerationData;
    }
    
    @NotNull
    public final Element getElement() {
        return this.element;
    }
    
    @Nullable
    public final Player getLastDamager() {
        return this.lastDamager;
    }
    
    public final void damage(final double amount, @Nullable final Player damager) {
        if (amount <= 0.0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Lock lock = this.healthLock;
        lock.lock();
        try {
            final int n = 0;
            this.health = RangesKt.coerceAtLeast(this.health - amount, 0.0);
            this.lastDamager = damager;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    public final int healthPercent() {
        final Lock lock = this.healthLock;
        lock.lock();
        try {
            final int n = 0;
            return (int)(this.health / this.config.getHealth() * 100);
        }
        finally {
            lock.unlock();
        }
    }
    
    public final double distance(@NotNull final Location anotherLocation) {
        Intrinsics.checkNotNullParameter((Object)anotherLocation, "anotherLocation");
        return Intrinsics.areEqual((Object)this.craterCenter.getWorld(), (Object)anotherLocation.getWorld()) ? this.craterCenter.distance(anotherLocation) : Double.MAX_VALUE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\f
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0010
                                                       \u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/comets/comet/Comet$Element;", "", "<init>", "(Ljava/lang/String;I)V", "FIRE", "WATER", "AIR", "EARTH", "element-comets" })
    public enum Element
    {
        FIRE, 
        WATER, 
        AIR, 
        EARTH;
        
        private static final /* synthetic */ Element[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;
        
        @NotNull
        public static EnumEntries<Element> getEntries() {
            return (EnumEntries<Element>)Element.$ENTRIES;
        }
        
        static {
            $VALUES = $values();
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])Element.$VALUES);
        }
    }
}
