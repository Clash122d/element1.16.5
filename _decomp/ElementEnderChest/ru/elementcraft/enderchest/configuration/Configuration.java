// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.configuration.configurate.type.MariaDBConfiguration;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010$
                                                   \u0002\u0010\b
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0016
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020	\u0012\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J	\u0010 \u001a\u00020\u0007H\u00c6\u0003J	\u0010!\u001a\u00020	H\u00c6\u0003J\u0015\u0010"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u00c6\u0003J	\u0010#\u001a\u00020\u000fH\u00c6\u0003JQ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	2\u0014\b\u0002\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010(\u001a\u00020\fH\u00d6\u0001J	\u0010)\u001a\u00020*H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010
                                                   \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+""" }, d2 = { "Lru/elementcraft/enderchest/configuration/Configuration;", "", "mariadb", "Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "messages", "Lru/elementcraft/enderchest/configuration/Messages;", "yes", "Lru/elementcraft/enderchest/configuration/Yes;", "no", "Lru/elementcraft/enderchest/configuration/No;", "slots", "", "", "Lru/elementcraft/enderchest/configuration/Slot;", "lockedSlot", "Lru/elementcraft/enderchest/configuration/LockedSlot;", "<init>", "(Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;Lru/elementcraft/enderchest/configuration/Messages;Lru/elementcraft/enderchest/configuration/Yes;Lru/elementcraft/enderchest/configuration/No;Ljava/util/Map;Lru/elementcraft/enderchest/configuration/LockedSlot;)V", "getMariadb", "()Lru/elementcraft/commons/universal/configuration/configurate/type/MariaDBConfiguration;", "getMessages", "()Lru/elementcraft/enderchest/configuration/Messages;", "getYes", "()Lru/elementcraft/enderchest/configuration/Yes;", "getNo", "()Lru/elementcraft/enderchest/configuration/No;", "getSlots", "()Ljava/util/Map;", "getLockedSlot", "()Lru/elementcraft/enderchest/configuration/LockedSlot;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "element-ender-chest" })
@SourceDebugExtension({ """
                        SMAP
                        Configuration.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/enderchest/configuration/Configuration
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 ArraysJVM.kt
                        kotlin/collections/ArraysKt__ArraysJVMKt
                        *L
                        1#1,106:1
                        1557#2:107
                        1628#2,3:108
                        1557#2:115
                        1628#2,3:116
                        1557#2:123
                        1628#2,3:124
                        37#3:111
                        36#3,3:112
                        37#3:119
                        36#3,3:120
                        37#3:127
                        36#3,3:128
                        *S KotlinDebug
                        *F
                        + 1 Configuration.kt
                        ru/elementcraft/enderchest/configuration/Configuration
                        *L
                        15#1:107
                        15#1:108,3
                        27#1:115
                        27#1:116,3
                        40#1:123
                        40#1:124,3
                        26#1:111
                        26#1:112,3
                        39#1:119
                        39#1:120,3
                        50#1:127
                        50#1:128,3
                        *E
                        """ })
public final class Configuration
{
    @NotNull
    private final MariaDBConfiguration mariadb;
    @NotNull
    private final Messages messages;
    @NotNull
    private final Yes yes;
    @NotNull
    private final No no;
    @NotNull
    private final Map<Integer, Slot> slots;
    @NotNull
    private final LockedSlot lockedSlot;
    
    public Configuration(@NotNull final MariaDBConfiguration mariadb, @NotNull final Messages messages, @NotNull final Yes yes, @NotNull final No no, @NotNull final Map<Integer, Slot> slots, @NotNull final LockedSlot lockedSlot) {
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)yes, "yes");
        Intrinsics.checkNotNullParameter((Object)no, "no");
        Intrinsics.checkNotNullParameter((Object)slots, "slots");
        Intrinsics.checkNotNullParameter((Object)lockedSlot, "lockedSlot");
        this.mariadb = mariadb;
        this.messages = messages;
        this.yes = yes;
        this.no = no;
        this.slots = slots;
        this.lockedSlot = lockedSlot;
    }
    
    @NotNull
    public final MariaDBConfiguration getMariadb() {
        return this.mariadb;
    }
    
    @NotNull
    public final Messages getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final Yes getYes() {
        return this.yes;
    }
    
    @NotNull
    public final No getNo() {
        return this.no;
    }
    
    @NotNull
    public final Map<Integer, Slot> getSlots() {
        return this.slots;
    }
    
    @NotNull
    public final LockedSlot getLockedSlot() {
        return this.lockedSlot;
    }
    
    @NotNull
    public final MariaDBConfiguration component1() {
        return this.mariadb;
    }
    
    @NotNull
    public final Messages component2() {
        return this.messages;
    }
    
    @NotNull
    public final Yes component3() {
        return this.yes;
    }
    
    @NotNull
    public final No component4() {
        return this.no;
    }
    
    @NotNull
    public final Map<Integer, Slot> component5() {
        return this.slots;
    }
    
    @NotNull
    public final LockedSlot component6() {
        return this.lockedSlot;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final MariaDBConfiguration mariadb, @NotNull final Messages messages, @NotNull final Yes yes, @NotNull final No no, @NotNull final Map<Integer, Slot> slots, @NotNull final LockedSlot lockedSlot) {
        Intrinsics.checkNotNullParameter((Object)mariadb, "mariadb");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)yes, "yes");
        Intrinsics.checkNotNullParameter((Object)no, "no");
        Intrinsics.checkNotNullParameter((Object)slots, "slots");
        Intrinsics.checkNotNullParameter((Object)lockedSlot, "lockedSlot");
        return new Configuration(mariadb, messages, yes, no, slots, lockedSlot);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(mariadb=" + this.mariadb + ", messages=" + this.messages + ", yes=" + this.yes + ", no=" + this.no + ", slots=" + this.slots + ", lockedSlot=" + this.lockedSlot;
    }
    
    @Override
    public int hashCode() {
        int result = this.mariadb.hashCode();
        result = result * 31 + this.messages.hashCode();
        result = result * 31 + this.yes.hashCode();
        result = result * 31 + this.no.hashCode();
        result = result * 31 + this.slots.hashCode();
        result = result * 31 + this.lockedSlot.hashCode();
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
        return Intrinsics.areEqual((Object)this.mariadb, (Object)configuration.mariadb) && Intrinsics.areEqual((Object)this.messages, (Object)configuration.messages) && Intrinsics.areEqual((Object)this.yes, (Object)configuration.yes) && Intrinsics.areEqual((Object)this.no, (Object)configuration.no) && Intrinsics.areEqual((Object)this.slots, (Object)configuration.slots) && Intrinsics.areEqual((Object)this.lockedSlot, (Object)configuration.lockedSlot);
    }
}
