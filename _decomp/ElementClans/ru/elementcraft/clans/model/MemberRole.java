// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model;

import kotlin.enums.EnumEntriesKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import kotlin.collections.ArraysKt;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.LazyKt;
import kotlin.enums.EnumEntries;
import kotlin.Lazy;
import kotlin.Unit;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000L
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0010
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0011
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u001f
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u000b
                                                   \u0002\u0010\u001e
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BS\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020\u00000\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u001a\b\u0002\u0010	\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020\b0\u000b\u0012\u0004\u0012\u00020\f0
                                                   ¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bJ\u000e\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u000e\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0004
                                                   \u0002\u0010\u0011R \u0010	\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00020\b0\u000b\u0012\u0004\u0012\u00020\f0
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00188BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006$""" }, d2 = { "Lru/elementcraft/clans/model/MemberRole;", "", "weight", "", "parents", "Lkotlin/Function0;", "", "permissions", "Lru/elementcraft/clans/model/MemberPermission;", "modifier", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/lang/String;IILkotlin/jvm/functions/Function0;[Lru/elementcraft/clans/model/MemberPermission;Lkotlin/jvm/functions/Function1;)V", "getWeight", "()I", "[Lru/elementcraft/clans/model/MemberPermission;", "LEADER", "DEPUTY", "MODERATOR", "WARRIOR", "PLAYER", "effectivePermissions", "", "getEffectivePermissions", "()Ljava/util/Collection;", "effectivePermissions$delegate", "Lkotlin/Lazy;", "hasPermission", "", "permission", "translate", "Lnet/kyori/adventure/text/ComponentLike;", "messagesConfiguration", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        MemberRole.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MemberRole.kt
                        ru/elementcraft/clans/model/MemberRole
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 3 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,79:1
                        1#2:80
                        13402#3,2:81
                        *S KotlinDebug
                        *F
                        + 1 MemberRole.kt
                        ru/elementcraft/clans/model/MemberRole
                        *L
                        62#1:81,2
                        *E
                        """ })
public enum MemberRole
{
    private final int weight;
    @NotNull
    private final Function0<MemberRole[]> parents;
    @NotNull
    private final MemberPermission[] permissions;
    @NotNull
    private final Function1<Collection<MemberPermission>, Unit> modifier;
    @NotNull
    private final Lazy effectivePermissions$delegate;
    
    LEADER(Integer.MAX_VALUE, MemberRole::_init_$lambda$2, new MemberPermission[] { MemberPermission.DISBAND_CLAN, MemberPermission.TRANSFER_OWNERSHIP, MemberPermission.TOGGLE_PREFIX }, (Function1)null, 8, (DefaultConstructorMarker)null), 
    DEPUTY(3, MemberRole::_init_$lambda$3, new MemberPermission[] { MemberPermission.ASSIGN_DEPUTY, MemberPermission.ASSIGN_MODERATOR, MemberPermission.ASSIGN_WARRIOR, MemberPermission.ASSIGN_PLAYER, MemberPermission.BANK_WITHDRAW, MemberPermission.HOME_SET, MemberPermission.TOGGLE_FRIENDLY_FIRE, MemberPermission.BROADCAST, MemberPermission.RENAME_CLAN, MemberPermission.RECALL }, (Function1)null, 8, (DefaultConstructorMarker)null), 
    MODERATOR(2, MemberRole::_init_$lambda$4, new MemberPermission[] { MemberPermission.INVITE, MemberPermission.KICK, MemberPermission.CHEST_WRITE, MemberPermission.MUTE, MemberPermission.MEMBER_MANAGEMENT }, (Function1)null, 8, (DefaultConstructorMarker)null), 
    WARRIOR(1, MemberRole::_init_$lambda$5, new MemberPermission[] { MemberPermission.WAR_CONTROL, MemberPermission.RATING }, (Function1)null, 8, (DefaultConstructorMarker)null), 
    PLAYER(0, (Function0)null, new MemberPermission[] { MemberPermission.CHAT_WRITE, MemberPermission.CHAT_READ, MemberPermission.CHEST_READ, MemberPermission.BANK_DEPOSIT, MemberPermission.HOME_USE }, (Function1)null, 10, (DefaultConstructorMarker)null);
    
    private static final /* synthetic */ MemberRole[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;
    
    private MemberRole(final int weight, final Function0<MemberRole[]> parents, final MemberPermission[] permissions, final Function1<? super Collection<MemberPermission>, Unit> modifier) {
        this.weight = weight;
        this.parents = parents;
        this.permissions = permissions;
        this.modifier = (Function1<Collection<MemberPermission>, Unit>)modifier;
        this.effectivePermissions$delegate = LazyKt.lazy(MemberRole::effectivePermissions_delegate$lambda$8);
    }
    
    public final int getWeight() {
        return this.weight;
    }
    
    private final Collection<MemberPermission> getEffectivePermissions() {
        return (Collection)this.effectivePermissions$delegate.getValue();
    }
    
    public final boolean hasPermission(@NotNull final MemberPermission permission) {
        Intrinsics.checkNotNullParameter((Object)permission, "permission");
        return this.getEffectivePermissions().contains(permission);
    }
    
    @NotNull
    public final ComponentLike translate(@NotNull final MessagesConfiguration messagesConfiguration) {
        Intrinsics.checkNotNullParameter((Object)messagesConfiguration, "messagesConfiguration");
        final ComponentWrapper componentWrapper = messagesConfiguration.getRoles().get(this);
        return (ComponentLike)((componentWrapper != null) ? componentWrapper : ((ComponentLike)ExtensionsKt.parseMiniMessage$default(this.name(), new TagResolver[0], (MiniMessage)null, 2, (Object)null)));
    }
    
    @NotNull
    public static EnumEntries<MemberRole> getEntries() {
        return (EnumEntries<MemberRole>)MemberRole.$ENTRIES;
    }
    
    private static final MemberRole[] _init_$lambda$0() {
        return new MemberRole[0];
    }
    
    private static final Unit _init_$lambda$1(final Collection it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return Unit.INSTANCE;
    }
    
    private static final MemberRole[] _init_$lambda$2() {
        return new MemberRole[] { MemberRole.DEPUTY };
    }
    
    private static final MemberRole[] _init_$lambda$3() {
        return new MemberRole[] { MemberRole.MODERATOR };
    }
    
    private static final MemberRole[] _init_$lambda$4() {
        return new MemberRole[] { MemberRole.WARRIOR };
    }
    
    private static final MemberRole[] _init_$lambda$5() {
        return new MemberRole[] { MemberRole.PLAYER };
    }
    
    private static final ObjectSet effectivePermissions_delegate$lambda$8(final MemberRole this$0) {
        final MemberRole[] effectiveParents = (MemberRole[])this$0.parents.invoke();
        if (ArraysKt.contains((Object[])effectiveParents, (Object)this$0)) {
            final int n = 0;
            throw new IllegalArgumentException(("Cycle! " + this$0.name()).toString());
        }
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        final ObjectSet result = create;
        final Object[] $this$forEach$iv = effectiveParents;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final MemberRole it;
            final Object element$iv = it = (MemberRole)$this$forEach$iv[i];
            final int n2 = 0;
            result.addAll((Collection)it.getEffectivePermissions());
        }
        CollectionsKt.addAll((Collection)result, (Object[])this$0.permissions);
        this$0.modifier.invoke((Object)result);
        return result;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])MemberRole.$VALUES);
    }
}
