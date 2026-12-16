// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration;

import ru.elementcraft.clans.model.ClanFeature;
import ru.elementcraft.clans.model.MemberPermission;
import org.jetbrains.annotations.Nullable;
import java.time.Duration;
import kotlin.collections.MapsKt;
import kotlin.TuplesKt;
import kotlin.Pair;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.ComponentLike;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.TitleConfiguration;
import ru.elementcraft.clans.configuration.type.ChatInputConfiguration;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.clans.model.Faction;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000i
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0002\b#
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\r
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\b
                                                   \u0003\bº\u0001
                                                   \u0002\u0010\u000b
                                                   \u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\b\u009b\u0002\u009c\u0002\u009d\u0002\u009e\u0002B\u00f3\u0006\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\b\b\u0002\u0010
                                                   \u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u000e\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000e02\u0012\b\b\u0002\u00104\u001a\u00020\u000e\u0012\b\b\u0002\u00105\u001a\u00020\u000e\u0012\b\b\u0002\u00106\u001a\u00020\u000e\u0012\b\b\u0002\u00107\u001a\u00020\u000e\u0012\b\b\u0002\u00108\u001a\u00020\u000e\u0012\b\b\u0002\u00109\u001a\u00020\u000e\u0012\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e02\u0012\b\b\u0002\u0010<\u001a\u00020=\u0012\b\b\u0002\u0010>\u001a\u00020?\u0012\b\b\u0002\u0010@\u001a\u00020\u0003\u0012\b\b\u0002\u0010A\u001a\u00020B\u0012\b\b\u0002\u0010C\u001a\u00020B\u0012\b\b\u0002\u0010D\u001a\u00020\u0003\u0012\b\b\u0002\u0010E\u001a\u00020\u0003\u0012\b\b\u0002\u0010F\u001a\u00020\u000e\u0012\b\b\u0002\u0010G\u001a\u00020H\u0012\b\b\u0002\u0010I\u001a\u00020J\u0012\b\b\u0002\u0010K\u001a\u00020\u0003\u0012\b\b\u0002\u0010L\u001a\u00020\u0003\u0012\b\b\u0002\u0010M\u001a\u00020\u0003\u0012\b\b\u0002\u0010N\u001a\u00020\u0003\u0012\b\b\u0002\u0010O\u001a\u00020\u0003\u0012\b\b\u0002\u0010P\u001a\u00020\u0003\u0012\b\b\u0002\u0010Q\u001a\u00020\u0003\u0012\b\b\u0002\u0010R\u001a\u00020\u0003\u0012\b\b\u0002\u0010S\u001a\u00020\u0003\u0012\b\b\u0002\u0010T\u001a\u00020\u0003\u0012\b\b\u0002\u0010U\u001a\u00020\u0003\u0012\b\b\u0002\u0010V\u001a\u00020\u0003\u0012\b\b\u0002\u0010W\u001a\u00020X\u0012\b\b\u0002\u0010Y\u001a\u00020X\u0012\b\b\u0002\u0010Z\u001a\u00020X\u0012\u0014\b\u0002\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\\u0012\u0004\u0012\u00020\u000e02\u0012\b\b\u0002\u0010]\u001a\u00020\u000e\u0012\b\b\u0002\u0010^\u001a\u00020\u0003\u0012\b\b\u0002\u0010_\u001a\u00020\u0003\u0012\b\b\u0002\u0010`\u001a\u00020\u0003\u0012\b\b\u0002\u0010a\u001a\u00020\u0003¢\u0006\u0004\bb\u0010cJ
                                                   \u0010\u00c1\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c2\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c3\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c4\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c5\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c6\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c7\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c8\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00c9\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00ca\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00cb\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00cc\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00cd\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00ce\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00cf\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d0\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d1\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d2\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d3\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d4\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d5\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d6\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d7\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d8\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00d9\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00da\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00db\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00dc\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00dd\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00de\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00df\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e0\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e1\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e2\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e3\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e4\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e5\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e6\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e7\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00e8\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00e9\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00ea\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00eb\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00ec\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00ed\u0001\u001a\u00020\u0003H\u00c6\u0003J\u0016\u0010\u00ee\u0001\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000e02H\u00c6\u0003J
                                                   \u0010\u00ef\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00f0\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00f1\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00f2\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00f3\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00f4\u0001\u001a\u00020\u000eH\u00c6\u0003J\u0016\u0010\u00f5\u0001\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e02H\u00c6\u0003J
                                                   \u0010\u00f6\u0001\u001a\u00020=H\u00c6\u0003J
                                                   \u0010\u00f7\u0001\u001a\u00020?H\u00c6\u0003J
                                                   \u0010\u00f8\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00f9\u0001\u001a\u00020BH\u00c6\u0003J
                                                   \u0010\u00fa\u0001\u001a\u00020BH\u00c6\u0003J
                                                   \u0010\u00fb\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00fc\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u00fd\u0001\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u00fe\u0001\u001a\u00020HH\u00c6\u0003J
                                                   \u0010\u00ff\u0001\u001a\u00020JH\u00c6\u0003J
                                                   \u0010\u0080\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0081\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0082\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0083\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0084\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0085\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0086\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0087\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0088\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0089\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u008a\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u008b\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u008c\u0002\u001a\u00020XH\u00c6\u0003J
                                                   \u0010\u008d\u0002\u001a\u00020XH\u00c6\u0003J
                                                   \u0010\u008e\u0002\u001a\u00020XH\u00c6\u0003J\u0016\u0010\u008f\u0002\u001a\u000e\u0012\u0004\u0012\u00020\\u0012\u0004\u0012\u00020\u000e02H\u00c6\u0003J
                                                   \u0010\u0090\u0002\u001a\u00020\u000eH\u00c6\u0003J
                                                   \u0010\u0091\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0092\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0093\u0002\u001a\u00020\u0003H\u00c6\u0003J
                                                   \u0010\u0094\u0002\u001a\u00020\u0003H\u00c6\u0003J\u00f6\u0006\u0010\u0095\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\b\b\u0002\u0010
                                                   \u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u000e2\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u00020\u00032\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000e022\b\b\u0002\u00104\u001a\u00020\u000e2\b\b\u0002\u00105\u001a\u00020\u000e2\b\b\u0002\u00106\u001a\u00020\u000e2\b\b\u0002\u00107\u001a\u00020\u000e2\b\b\u0002\u00108\u001a\u00020\u000e2\b\b\u0002\u00109\u001a\u00020\u000e2\u0014\b\u0002\u0010:\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e022\b\b\u0002\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u00020B2\b\b\u0002\u0010D\u001a\u00020\u00032\b\b\u0002\u0010E\u001a\u00020\u00032\b\b\u0002\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020H2\b\b\u0002\u0010I\u001a\u00020J2\b\b\u0002\u0010K\u001a\u00020\u00032\b\b\u0002\u0010L\u001a\u00020\u00032\b\b\u0002\u0010M\u001a\u00020\u00032\b\b\u0002\u0010N\u001a\u00020\u00032\b\b\u0002\u0010O\u001a\u00020\u00032\b\b\u0002\u0010P\u001a\u00020\u00032\b\b\u0002\u0010Q\u001a\u00020\u00032\b\b\u0002\u0010R\u001a\u00020\u00032\b\b\u0002\u0010S\u001a\u00020\u00032\b\b\u0002\u0010T\u001a\u00020\u00032\b\b\u0002\u0010U\u001a\u00020\u00032\b\b\u0002\u0010V\u001a\u00020\u00032\b\b\u0002\u0010W\u001a\u00020X2\b\b\u0002\u0010Y\u001a\u00020X2\b\b\u0002\u0010Z\u001a\u00020X2\u0014\b\u0002\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\\u0012\u0004\u0012\u00020\u000e022\b\b\u0002\u0010]\u001a\u00020\u000e2\b\b\u0002\u0010^\u001a\u00020\u00032\b\b\u0002\u0010_\u001a\u00020\u00032\b\b\u0002\u0010`\u001a\u00020\u00032\b\b\u0002\u0010a\u001a\u00020\u0003H\u00c6\u0001J\u0016\u0010\u0096\u0002\u001a\u00030\u0097\u00022	\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J
                                                   \u0010\u0099\u0002\u001a\u00020\H\u00d6\u0001J
                                                   \u0010\u009a\u0002\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bd\u0010eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bf\u0010eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bg\u0010eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bh\u0010eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bi\u0010eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bj\u0010eR\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bk\u0010eR\u0011\u0010
                                                   \u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bl\u0010eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bm\u0010eR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bn\u0010eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                   \u0000\u001a\u0004\bo\u0010pR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bq\u0010eR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\br\u0010eR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bs\u0010eR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bt\u0010eR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bu\u0010eR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bv\u0010eR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bw\u0010eR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bx\u0010eR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\by\u0010eR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\bz\u0010eR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b{\u0010eR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b|\u0010eR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b}\u0010eR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b~\u0010eR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u007f\u0010eR\u0012\u0010\u001e\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0080\u0001\u0010eR\u0012\u0010\u001f\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0081\u0001\u0010eR\u0012\u0010 \u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0082\u0001\u0010eR\u0012\u0010!\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0083\u0001\u0010eR\u0012\u0010"\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0084\u0001\u0010eR\u0012\u0010#\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0085\u0001\u0010eR\u0012\u0010$\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0086\u0001\u0010eR\u0012\u0010%\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0087\u0001\u0010eR\u0012\u0010&\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0088\u0001\u0010eR\u0012\u0010'\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0089\u0001\u0010eR\u0012\u0010(\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u008a\u0001\u0010eR\u0012\u0010)\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u008b\u0001\u0010eR\u0012\u0010*\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u008c\u0001\u0010eR\u0012\u0010+\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u008d\u0001\u0010pR\u0012\u0010,\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u008e\u0001\u0010eR\u0012\u0010-\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u008f\u0001\u0010eR\u0012\u0010.\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0090\u0001\u0010eR\u0012\u0010/\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0091\u0001\u0010eR\u0012\u00100\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u0092\u0001\u0010eR\u001f\u00101\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000e02¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0012\u00104\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u0095\u0001\u0010pR\u0012\u00105\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u0096\u0001\u0010pR\u0012\u00106\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u0097\u0001\u0010pR\u0012\u00107\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u0098\u0001\u0010pR\u0012\u00108\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u0099\u0001\u0010pR\u0012\u00109\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b\u009a\u0001\u0010pR\u001f\u0010:\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e02¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b\u009b\u0001\u0010\u0094\u0001R\u0013\u0010<\u001a\u00020=¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0013\u0010>\u001a\u00020?¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0012\u0010@\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b \u0001\u0010eR\u0013\u0010A\u001a\u00020B¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0013\u0010C\u001a\u00020B¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b£\u0001\u0010¢\u0001R\u0012\u0010D\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¤\u0001\u0010eR\u0012\u0010E\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¥\u0001\u0010eR\u0012\u0010F\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b¦\u0001\u0010pR\u0013\u0010G\u001a\u00020H¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b§\u0001\u0010¨\u0001R\u0013\u0010I\u001a\u00020J¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b©\u0001\u0010ª\u0001R\u0012\u0010K\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b«\u0001\u0010eR\u0012\u0010L\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¬\u0001\u0010eR\u0012\u0010M\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u00ad\u0001\u0010eR\u0012\u0010N\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b®\u0001\u0010eR\u0012\u0010O\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¯\u0001\u0010eR\u0012\u0010P\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b°\u0001\u0010eR\u0012\u0010Q\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b±\u0001\u0010eR\u0012\u0010R\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b²\u0001\u0010eR\u0012\u0010S\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b³\u0001\u0010eR\u0012\u0010T\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b´\u0001\u0010eR\u0012\u0010U\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\bµ\u0001\u0010eR\u0012\u0010V\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¶\u0001\u0010eR\u0013\u0010W\u001a\u00020X¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b·\u0001\u0010¸\u0001R\u0013\u0010Y\u001a\u00020X¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b¹\u0001\u0010¸\u0001R\u0013\u0010Z\u001a\u00020X¢\u0006
                                                   
                                                   \u0000\u001a\u0006\bº\u0001\u0010¸\u0001R\u001f\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\\u0012\u0004\u0012\u00020\u000e02¢\u0006
                                                   
                                                   \u0000\u001a\u0006\b»\u0001\u0010\u0094\u0001R\u0012\u0010]\u001a\u00020\u000e¢\u0006	
                                                   \u0000\u001a\u0005\b¼\u0001\u0010pR\u0012\u0010^\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b½\u0001\u0010eR\u0012\u0010_\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¾\u0001\u0010eR\u0012\u0010`\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b¿\u0001\u0010eR\u0012\u0010a\u001a\u00020\u0003¢\u0006	
                                                   \u0000\u001a\u0005\b\u00c0\u0001\u0010e¨\u0006\u009f\u0002""" }, d2 = { "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "", "clanCreated", "", "clanRenamed", "inviteSent", "inviteReceive", "inviteAccepted", "inviteRejected", "bankDepositSuccess", "bankWithdrawSuccess", "setHomeSuccess", "homeTeleportSuccess", "clanDisbanded", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "friendlyFireIsNowEnabled", "friendlyFireIsNowDisabled", "newMember", "adminOperationSuccessful", "adminClansCreated", "adminClanChatSpyEnabled", "adminClanChatSpyDisabled", "mutedSender", "mutedTarget", "unmutedSender", "unmutedTarget", "exchangeItemSold", "clanEffectsEnabled", "clanEffectsDisabled", "infoInvite", "infoClanInfo", "infoPlayer", "infoClanChat", "infoBroadcast", "infoTransfer", "roleSetSender", "roleSetTarget", "kickEveryone", "kickTarget", "transferSend", "transferReceive", "leaveEveryone", "clanMemberBrokeComet", "friendlyFireProtection", "leaveSender", "clanMemberBoughtLevel", "clanMemberBoughtExperienceBoost", "recallSend", "recallReceive", "factions", "", "Lru/elementcraft/clans/model/Faction;", "labelEnabled", "labelDisabled", "labelYes", "labelNo", "labelWarTeamReady", "labelWarTeamNotReady", "roles", "Lru/elementcraft/clans/model/MemberRole;", "errors", "Lru/elementcraft/clans/configuration/MessagesConfiguration$Errors;", "clanNameInput", "Lru/elementcraft/clans/configuration/MessagesConfiguration$ClanNameInput;", "numericArgumentValueNotPositive", "depositAmountInput", "Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "withdrawAmountInput", "clanInfo", "playerInfo", "playerInfoNotInClan", "topClansByExperience", "Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;", "topClansByRating", "Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;", "warQueryReminderPlayer", "warQueryReminderWarrior", "warQuerySent", "warQueryRejected", "warBroadcastStarted", "warYourTeamToggledReady", "warYourTeamToggledNotReady", "warYourTeamAlreadyReady", "warYourTeamAlreadyNotReady", "warMatchmakingYouCannotJustInLastSeconds", "warRewardGiven", "warRewardNotGiven", "warWinTitle", "Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;", "warLoseTitle", "warTimeoutTitle", "warTimeoutMessages", "", "warJoinReminder", "warSpectatorStartSender", "warSpectatorStartMembers", "warSpectatorStop", "warSpectatorWarEnded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Map;Lru/elementcraft/clans/configuration/MessagesConfiguration$Errors;Lru/elementcraft/clans/configuration/MessagesConfiguration$ClanNameInput;Ljava/lang/String;Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;Ljava/lang/String;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;Ljava/util/Map;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClanCreated", "()Ljava/lang/String;", "getClanRenamed", "getInviteSent", "getInviteReceive", "getInviteAccepted", "getInviteRejected", "getBankDepositSuccess", "getBankWithdrawSuccess", "getSetHomeSuccess", "getHomeTeleportSuccess", "getClanDisbanded", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getFriendlyFireIsNowEnabled", "getFriendlyFireIsNowDisabled", "getNewMember", "getAdminOperationSuccessful", "getAdminClansCreated", "getAdminClanChatSpyEnabled", "getAdminClanChatSpyDisabled", "getMutedSender", "getMutedTarget", "getUnmutedSender", "getUnmutedTarget", "getExchangeItemSold", "getClanEffectsEnabled", "getClanEffectsDisabled", "getInfoInvite", "getInfoClanInfo", "getInfoPlayer", "getInfoClanChat", "getInfoBroadcast", "getInfoTransfer", "getRoleSetSender", "getRoleSetTarget", "getKickEveryone", "getKickTarget", "getTransferSend", "getTransferReceive", "getLeaveEveryone", "getClanMemberBrokeComet", "getFriendlyFireProtection", "getLeaveSender", "getClanMemberBoughtLevel", "getClanMemberBoughtExperienceBoost", "getRecallSend", "getRecallReceive", "getFactions", "()Ljava/util/Map;", "getLabelEnabled", "getLabelDisabled", "getLabelYes", "getLabelNo", "getLabelWarTeamReady", "getLabelWarTeamNotReady", "getRoles", "getErrors", "()Lru/elementcraft/clans/configuration/MessagesConfiguration$Errors;", "getClanNameInput", "()Lru/elementcraft/clans/configuration/MessagesConfiguration$ClanNameInput;", "getNumericArgumentValueNotPositive", "getDepositAmountInput", "()Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "getWithdrawAmountInput", "getClanInfo", "getPlayerInfo", "getPlayerInfoNotInClan", "getTopClansByExperience", "()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;", "getTopClansByRating", "()Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;", "getWarQueryReminderPlayer", "getWarQueryReminderWarrior", "getWarQuerySent", "getWarQueryRejected", "getWarBroadcastStarted", "getWarYourTeamToggledReady", "getWarYourTeamToggledNotReady", "getWarYourTeamAlreadyReady", "getWarYourTeamAlreadyNotReady", "getWarMatchmakingYouCannotJustInLastSeconds", "getWarRewardGiven", "getWarRewardNotGiven", "getWarWinTitle", "()Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;", "getWarLoseTitle", "getWarTimeoutTitle", "getWarTimeoutMessages", "getWarJoinReminder", "getWarSpectatorStartSender", "getWarSpectatorStartMembers", "getWarSpectatorStop", "getWarSpectatorWarEnded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component70", "component71", "component72", "component73", "component74", "component75", "component76", "component77", "component78", "component79", "component80", "component81", "component82", "component83", "component84", "copy", "equals", "", "other", "hashCode", "toString", "TopClansByExperience", "TopClansByRating", "Errors", "ClanNameInput", "element-clans" })
public final class MessagesConfiguration
{
    @NotNull
    private final String clanCreated;
    @NotNull
    private final String clanRenamed;
    @NotNull
    private final String inviteSent;
    @NotNull
    private final String inviteReceive;
    @NotNull
    private final String inviteAccepted;
    @NotNull
    private final String inviteRejected;
    @NotNull
    private final String bankDepositSuccess;
    @NotNull
    private final String bankWithdrawSuccess;
    @NotNull
    private final String setHomeSuccess;
    @NotNull
    private final String homeTeleportSuccess;
    @NotNull
    private final ComponentWrapper clanDisbanded;
    @NotNull
    private final String friendlyFireIsNowEnabled;
    @NotNull
    private final String friendlyFireIsNowDisabled;
    @NotNull
    private final String newMember;
    @NotNull
    private final String adminOperationSuccessful;
    @NotNull
    private final String adminClansCreated;
    @NotNull
    private final String adminClanChatSpyEnabled;
    @NotNull
    private final String adminClanChatSpyDisabled;
    @NotNull
    private final String mutedSender;
    @NotNull
    private final String mutedTarget;
    @NotNull
    private final String unmutedSender;
    @NotNull
    private final String unmutedTarget;
    @NotNull
    private final String exchangeItemSold;
    @NotNull
    private final String clanEffectsEnabled;
    @NotNull
    private final String clanEffectsDisabled;
    @NotNull
    private final String infoInvite;
    @NotNull
    private final String infoClanInfo;
    @NotNull
    private final String infoPlayer;
    @NotNull
    private final String infoClanChat;
    @NotNull
    private final String infoBroadcast;
    @NotNull
    private final String infoTransfer;
    @NotNull
    private final String roleSetSender;
    @NotNull
    private final String roleSetTarget;
    @NotNull
    private final String kickEveryone;
    @NotNull
    private final String kickTarget;
    @NotNull
    private final String transferSend;
    @NotNull
    private final String transferReceive;
    @NotNull
    private final String leaveEveryone;
    @NotNull
    private final String clanMemberBrokeComet;
    @NotNull
    private final ComponentWrapper friendlyFireProtection;
    @NotNull
    private final String leaveSender;
    @NotNull
    private final String clanMemberBoughtLevel;
    @NotNull
    private final String clanMemberBoughtExperienceBoost;
    @NotNull
    private final String recallSend;
    @NotNull
    private final String recallReceive;
    @NotNull
    private final Map<Faction, ComponentWrapper> factions;
    @NotNull
    private final ComponentWrapper labelEnabled;
    @NotNull
    private final ComponentWrapper labelDisabled;
    @NotNull
    private final ComponentWrapper labelYes;
    @NotNull
    private final ComponentWrapper labelNo;
    @NotNull
    private final ComponentWrapper labelWarTeamReady;
    @NotNull
    private final ComponentWrapper labelWarTeamNotReady;
    @NotNull
    private final Map<MemberRole, ComponentWrapper> roles;
    @NotNull
    private final Errors errors;
    @NotNull
    private final ClanNameInput clanNameInput;
    @NotNull
    private final String numericArgumentValueNotPositive;
    @NotNull
    private final ChatInputConfiguration depositAmountInput;
    @NotNull
    private final ChatInputConfiguration withdrawAmountInput;
    @NotNull
    private final String clanInfo;
    @NotNull
    private final String playerInfo;
    @NotNull
    private final ComponentWrapper playerInfoNotInClan;
    @NotNull
    private final TopClansByExperience topClansByExperience;
    @NotNull
    private final TopClansByRating topClansByRating;
    @NotNull
    private final String warQueryReminderPlayer;
    @NotNull
    private final String warQueryReminderWarrior;
    @NotNull
    private final String warQuerySent;
    @NotNull
    private final String warQueryRejected;
    @NotNull
    private final String warBroadcastStarted;
    @NotNull
    private final String warYourTeamToggledReady;
    @NotNull
    private final String warYourTeamToggledNotReady;
    @NotNull
    private final String warYourTeamAlreadyReady;
    @NotNull
    private final String warYourTeamAlreadyNotReady;
    @NotNull
    private final String warMatchmakingYouCannotJustInLastSeconds;
    @NotNull
    private final String warRewardGiven;
    @NotNull
    private final String warRewardNotGiven;
    @NotNull
    private final TitleConfiguration warWinTitle;
    @NotNull
    private final TitleConfiguration warLoseTitle;
    @NotNull
    private final TitleConfiguration warTimeoutTitle;
    @NotNull
    private final Map<Integer, ComponentWrapper> warTimeoutMessages;
    @NotNull
    private final ComponentWrapper warJoinReminder;
    @NotNull
    private final String warSpectatorStartSender;
    @NotNull
    private final String warSpectatorStartMembers;
    @NotNull
    private final String warSpectatorStop;
    @NotNull
    private final String warSpectatorWarEnded;
    
    public MessagesConfiguration(@NotNull final String clanCreated, @NotNull final String clanRenamed, @NotNull final String inviteSent, @NotNull final String inviteReceive, @NotNull final String inviteAccepted, @NotNull final String inviteRejected, @NotNull final String bankDepositSuccess, @NotNull final String bankWithdrawSuccess, @NotNull final String setHomeSuccess, @NotNull final String homeTeleportSuccess, @NotNull final ComponentWrapper clanDisbanded, @NotNull final String friendlyFireIsNowEnabled, @NotNull final String friendlyFireIsNowDisabled, @NotNull final String newMember, @NotNull final String adminOperationSuccessful, @NotNull final String adminClansCreated, @NotNull final String adminClanChatSpyEnabled, @NotNull final String adminClanChatSpyDisabled, @NotNull final String mutedSender, @NotNull final String mutedTarget, @NotNull final String unmutedSender, @NotNull final String unmutedTarget, @NotNull final String exchangeItemSold, @NotNull final String clanEffectsEnabled, @NotNull final String clanEffectsDisabled, @NotNull final String infoInvite, @NotNull final String infoClanInfo, @NotNull final String infoPlayer, @NotNull final String infoClanChat, @NotNull final String infoBroadcast, @NotNull final String infoTransfer, @NotNull final String roleSetSender, @NotNull final String roleSetTarget, @NotNull final String kickEveryone, @NotNull final String kickTarget, @NotNull final String transferSend, @NotNull final String transferReceive, @NotNull final String leaveEveryone, @NotNull final String clanMemberBrokeComet, @NotNull final ComponentWrapper friendlyFireProtection, @NotNull final String leaveSender, @NotNull final String clanMemberBoughtLevel, @NotNull final String clanMemberBoughtExperienceBoost, @NotNull final String recallSend, @NotNull final String recallReceive, @NotNull final Map<Faction, ComponentWrapper> factions, @NotNull final ComponentWrapper labelEnabled, @NotNull final ComponentWrapper labelDisabled, @NotNull final ComponentWrapper labelYes, @NotNull final ComponentWrapper labelNo, @NotNull final ComponentWrapper labelWarTeamReady, @NotNull final ComponentWrapper labelWarTeamNotReady, @NotNull final Map<MemberRole, ComponentWrapper> roles, @NotNull final Errors errors, @NotNull final ClanNameInput clanNameInput, @NotNull final String numericArgumentValueNotPositive, @NotNull final ChatInputConfiguration depositAmountInput, @NotNull final ChatInputConfiguration withdrawAmountInput, @NotNull final String clanInfo, @NotNull final String playerInfo, @NotNull final ComponentWrapper playerInfoNotInClan, @NotNull final TopClansByExperience topClansByExperience, @NotNull final TopClansByRating topClansByRating, @NotNull final String warQueryReminderPlayer, @NotNull final String warQueryReminderWarrior, @NotNull final String warQuerySent, @NotNull final String warQueryRejected, @NotNull final String warBroadcastStarted, @NotNull final String warYourTeamToggledReady, @NotNull final String warYourTeamToggledNotReady, @NotNull final String warYourTeamAlreadyReady, @NotNull final String warYourTeamAlreadyNotReady, @NotNull final String warMatchmakingYouCannotJustInLastSeconds, @NotNull final String warRewardGiven, @NotNull final String warRewardNotGiven, @NotNull final TitleConfiguration warWinTitle, @NotNull final TitleConfiguration warLoseTitle, @NotNull final TitleConfiguration warTimeoutTitle, @NotNull final Map<Integer, ComponentWrapper> warTimeoutMessages, @NotNull final ComponentWrapper warJoinReminder, @NotNull final String warSpectatorStartSender, @NotNull final String warSpectatorStartMembers, @NotNull final String warSpectatorStop, @NotNull final String warSpectatorWarEnded) {
        Intrinsics.checkNotNullParameter((Object)clanCreated, "clanCreated");
        Intrinsics.checkNotNullParameter((Object)clanRenamed, "clanRenamed");
        Intrinsics.checkNotNullParameter((Object)inviteSent, "inviteSent");
        Intrinsics.checkNotNullParameter((Object)inviteReceive, "inviteReceive");
        Intrinsics.checkNotNullParameter((Object)inviteAccepted, "inviteAccepted");
        Intrinsics.checkNotNullParameter((Object)inviteRejected, "inviteRejected");
        Intrinsics.checkNotNullParameter((Object)bankDepositSuccess, "bankDepositSuccess");
        Intrinsics.checkNotNullParameter((Object)bankWithdrawSuccess, "bankWithdrawSuccess");
        Intrinsics.checkNotNullParameter((Object)setHomeSuccess, "setHomeSuccess");
        Intrinsics.checkNotNullParameter((Object)homeTeleportSuccess, "homeTeleportSuccess");
        Intrinsics.checkNotNullParameter((Object)clanDisbanded, "clanDisbanded");
        Intrinsics.checkNotNullParameter((Object)friendlyFireIsNowEnabled, "friendlyFireIsNowEnabled");
        Intrinsics.checkNotNullParameter((Object)friendlyFireIsNowDisabled, "friendlyFireIsNowDisabled");
        Intrinsics.checkNotNullParameter((Object)newMember, "newMember");
        Intrinsics.checkNotNullParameter((Object)adminOperationSuccessful, "adminOperationSuccessful");
        Intrinsics.checkNotNullParameter((Object)adminClansCreated, "adminClansCreated");
        Intrinsics.checkNotNullParameter((Object)adminClanChatSpyEnabled, "adminClanChatSpyEnabled");
        Intrinsics.checkNotNullParameter((Object)adminClanChatSpyDisabled, "adminClanChatSpyDisabled");
        Intrinsics.checkNotNullParameter((Object)mutedSender, "mutedSender");
        Intrinsics.checkNotNullParameter((Object)mutedTarget, "mutedTarget");
        Intrinsics.checkNotNullParameter((Object)unmutedSender, "unmutedSender");
        Intrinsics.checkNotNullParameter((Object)unmutedTarget, "unmutedTarget");
        Intrinsics.checkNotNullParameter((Object)exchangeItemSold, "exchangeItemSold");
        Intrinsics.checkNotNullParameter((Object)clanEffectsEnabled, "clanEffectsEnabled");
        Intrinsics.checkNotNullParameter((Object)clanEffectsDisabled, "clanEffectsDisabled");
        Intrinsics.checkNotNullParameter((Object)infoInvite, "infoInvite");
        Intrinsics.checkNotNullParameter((Object)infoClanInfo, "infoClanInfo");
        Intrinsics.checkNotNullParameter((Object)infoPlayer, "infoPlayer");
        Intrinsics.checkNotNullParameter((Object)infoClanChat, "infoClanChat");
        Intrinsics.checkNotNullParameter((Object)infoBroadcast, "infoBroadcast");
        Intrinsics.checkNotNullParameter((Object)infoTransfer, "infoTransfer");
        Intrinsics.checkNotNullParameter((Object)roleSetSender, "roleSetSender");
        Intrinsics.checkNotNullParameter((Object)roleSetTarget, "roleSetTarget");
        Intrinsics.checkNotNullParameter((Object)kickEveryone, "kickEveryone");
        Intrinsics.checkNotNullParameter((Object)kickTarget, "kickTarget");
        Intrinsics.checkNotNullParameter((Object)transferSend, "transferSend");
        Intrinsics.checkNotNullParameter((Object)transferReceive, "transferReceive");
        Intrinsics.checkNotNullParameter((Object)leaveEveryone, "leaveEveryone");
        Intrinsics.checkNotNullParameter((Object)clanMemberBrokeComet, "clanMemberBrokeComet");
        Intrinsics.checkNotNullParameter((Object)friendlyFireProtection, "friendlyFireProtection");
        Intrinsics.checkNotNullParameter((Object)leaveSender, "leaveSender");
        Intrinsics.checkNotNullParameter((Object)clanMemberBoughtLevel, "clanMemberBoughtLevel");
        Intrinsics.checkNotNullParameter((Object)clanMemberBoughtExperienceBoost, "clanMemberBoughtExperienceBoost");
        Intrinsics.checkNotNullParameter((Object)recallSend, "recallSend");
        Intrinsics.checkNotNullParameter((Object)recallReceive, "recallReceive");
        Intrinsics.checkNotNullParameter((Object)factions, "factions");
        Intrinsics.checkNotNullParameter((Object)labelEnabled, "labelEnabled");
        Intrinsics.checkNotNullParameter((Object)labelDisabled, "labelDisabled");
        Intrinsics.checkNotNullParameter((Object)labelYes, "labelYes");
        Intrinsics.checkNotNullParameter((Object)labelNo, "labelNo");
        Intrinsics.checkNotNullParameter((Object)labelWarTeamReady, "labelWarTeamReady");
        Intrinsics.checkNotNullParameter((Object)labelWarTeamNotReady, "labelWarTeamNotReady");
        Intrinsics.checkNotNullParameter((Object)roles, "roles");
        Intrinsics.checkNotNullParameter((Object)errors, "errors");
        Intrinsics.checkNotNullParameter((Object)clanNameInput, "clanNameInput");
        Intrinsics.checkNotNullParameter((Object)numericArgumentValueNotPositive, "numericArgumentValueNotPositive");
        Intrinsics.checkNotNullParameter((Object)depositAmountInput, "depositAmountInput");
        Intrinsics.checkNotNullParameter((Object)withdrawAmountInput, "withdrawAmountInput");
        Intrinsics.checkNotNullParameter((Object)clanInfo, "clanInfo");
        Intrinsics.checkNotNullParameter((Object)playerInfo, "playerInfo");
        Intrinsics.checkNotNullParameter((Object)playerInfoNotInClan, "playerInfoNotInClan");
        Intrinsics.checkNotNullParameter((Object)topClansByExperience, "topClansByExperience");
        Intrinsics.checkNotNullParameter((Object)topClansByRating, "topClansByRating");
        Intrinsics.checkNotNullParameter((Object)warQueryReminderPlayer, "warQueryReminderPlayer");
        Intrinsics.checkNotNullParameter((Object)warQueryReminderWarrior, "warQueryReminderWarrior");
        Intrinsics.checkNotNullParameter((Object)warQuerySent, "warQuerySent");
        Intrinsics.checkNotNullParameter((Object)warQueryRejected, "warQueryRejected");
        Intrinsics.checkNotNullParameter((Object)warBroadcastStarted, "warBroadcastStarted");
        Intrinsics.checkNotNullParameter((Object)warYourTeamToggledReady, "warYourTeamToggledReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamToggledNotReady, "warYourTeamToggledNotReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamAlreadyReady, "warYourTeamAlreadyReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamAlreadyNotReady, "warYourTeamAlreadyNotReady");
        Intrinsics.checkNotNullParameter((Object)warMatchmakingYouCannotJustInLastSeconds, "warMatchmakingYouCannotJustInLastSeconds");
        Intrinsics.checkNotNullParameter((Object)warRewardGiven, "warRewardGiven");
        Intrinsics.checkNotNullParameter((Object)warRewardNotGiven, "warRewardNotGiven");
        Intrinsics.checkNotNullParameter((Object)warWinTitle, "warWinTitle");
        Intrinsics.checkNotNullParameter((Object)warLoseTitle, "warLoseTitle");
        Intrinsics.checkNotNullParameter((Object)warTimeoutTitle, "warTimeoutTitle");
        Intrinsics.checkNotNullParameter((Object)warTimeoutMessages, "warTimeoutMessages");
        Intrinsics.checkNotNullParameter((Object)warJoinReminder, "warJoinReminder");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStartSender, "warSpectatorStartSender");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStartMembers, "warSpectatorStartMembers");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStop, "warSpectatorStop");
        Intrinsics.checkNotNullParameter((Object)warSpectatorWarEnded, "warSpectatorWarEnded");
        this.clanCreated = clanCreated;
        this.clanRenamed = clanRenamed;
        this.inviteSent = inviteSent;
        this.inviteReceive = inviteReceive;
        this.inviteAccepted = inviteAccepted;
        this.inviteRejected = inviteRejected;
        this.bankDepositSuccess = bankDepositSuccess;
        this.bankWithdrawSuccess = bankWithdrawSuccess;
        this.setHomeSuccess = setHomeSuccess;
        this.homeTeleportSuccess = homeTeleportSuccess;
        this.clanDisbanded = clanDisbanded;
        this.friendlyFireIsNowEnabled = friendlyFireIsNowEnabled;
        this.friendlyFireIsNowDisabled = friendlyFireIsNowDisabled;
        this.newMember = newMember;
        this.adminOperationSuccessful = adminOperationSuccessful;
        this.adminClansCreated = adminClansCreated;
        this.adminClanChatSpyEnabled = adminClanChatSpyEnabled;
        this.adminClanChatSpyDisabled = adminClanChatSpyDisabled;
        this.mutedSender = mutedSender;
        this.mutedTarget = mutedTarget;
        this.unmutedSender = unmutedSender;
        this.unmutedTarget = unmutedTarget;
        this.exchangeItemSold = exchangeItemSold;
        this.clanEffectsEnabled = clanEffectsEnabled;
        this.clanEffectsDisabled = clanEffectsDisabled;
        this.infoInvite = infoInvite;
        this.infoClanInfo = infoClanInfo;
        this.infoPlayer = infoPlayer;
        this.infoClanChat = infoClanChat;
        this.infoBroadcast = infoBroadcast;
        this.infoTransfer = infoTransfer;
        this.roleSetSender = roleSetSender;
        this.roleSetTarget = roleSetTarget;
        this.kickEveryone = kickEveryone;
        this.kickTarget = kickTarget;
        this.transferSend = transferSend;
        this.transferReceive = transferReceive;
        this.leaveEveryone = leaveEveryone;
        this.clanMemberBrokeComet = clanMemberBrokeComet;
        this.friendlyFireProtection = friendlyFireProtection;
        this.leaveSender = leaveSender;
        this.clanMemberBoughtLevel = clanMemberBoughtLevel;
        this.clanMemberBoughtExperienceBoost = clanMemberBoughtExperienceBoost;
        this.recallSend = recallSend;
        this.recallReceive = recallReceive;
        this.factions = factions;
        this.labelEnabled = labelEnabled;
        this.labelDisabled = labelDisabled;
        this.labelYes = labelYes;
        this.labelNo = labelNo;
        this.labelWarTeamReady = labelWarTeamReady;
        this.labelWarTeamNotReady = labelWarTeamNotReady;
        this.roles = roles;
        this.errors = errors;
        this.clanNameInput = clanNameInput;
        this.numericArgumentValueNotPositive = numericArgumentValueNotPositive;
        this.depositAmountInput = depositAmountInput;
        this.withdrawAmountInput = withdrawAmountInput;
        this.clanInfo = clanInfo;
        this.playerInfo = playerInfo;
        this.playerInfoNotInClan = playerInfoNotInClan;
        this.topClansByExperience = topClansByExperience;
        this.topClansByRating = topClansByRating;
        this.warQueryReminderPlayer = warQueryReminderPlayer;
        this.warQueryReminderWarrior = warQueryReminderWarrior;
        this.warQuerySent = warQuerySent;
        this.warQueryRejected = warQueryRejected;
        this.warBroadcastStarted = warBroadcastStarted;
        this.warYourTeamToggledReady = warYourTeamToggledReady;
        this.warYourTeamToggledNotReady = warYourTeamToggledNotReady;
        this.warYourTeamAlreadyReady = warYourTeamAlreadyReady;
        this.warYourTeamAlreadyNotReady = warYourTeamAlreadyNotReady;
        this.warMatchmakingYouCannotJustInLastSeconds = warMatchmakingYouCannotJustInLastSeconds;
        this.warRewardGiven = warRewardGiven;
        this.warRewardNotGiven = warRewardNotGiven;
        this.warWinTitle = warWinTitle;
        this.warLoseTitle = warLoseTitle;
        this.warTimeoutTitle = warTimeoutTitle;
        this.warTimeoutMessages = warTimeoutMessages;
        this.warJoinReminder = warJoinReminder;
        this.warSpectatorStartSender = warSpectatorStartSender;
        this.warSpectatorStartMembers = warSpectatorStartMembers;
        this.warSpectatorStop = warSpectatorStop;
        this.warSpectatorWarEnded = warSpectatorWarEnded;
    }
    
    @NotNull
    public final String getClanCreated() {
        return this.clanCreated;
    }
    
    @NotNull
    public final String getClanRenamed() {
        return this.clanRenamed;
    }
    
    @NotNull
    public final String getInviteSent() {
        return this.inviteSent;
    }
    
    @NotNull
    public final String getInviteReceive() {
        return this.inviteReceive;
    }
    
    @NotNull
    public final String getInviteAccepted() {
        return this.inviteAccepted;
    }
    
    @NotNull
    public final String getInviteRejected() {
        return this.inviteRejected;
    }
    
    @NotNull
    public final String getBankDepositSuccess() {
        return this.bankDepositSuccess;
    }
    
    @NotNull
    public final String getBankWithdrawSuccess() {
        return this.bankWithdrawSuccess;
    }
    
    @NotNull
    public final String getSetHomeSuccess() {
        return this.setHomeSuccess;
    }
    
    @NotNull
    public final String getHomeTeleportSuccess() {
        return this.homeTeleportSuccess;
    }
    
    @NotNull
    public final ComponentWrapper getClanDisbanded() {
        return this.clanDisbanded;
    }
    
    @NotNull
    public final String getFriendlyFireIsNowEnabled() {
        return this.friendlyFireIsNowEnabled;
    }
    
    @NotNull
    public final String getFriendlyFireIsNowDisabled() {
        return this.friendlyFireIsNowDisabled;
    }
    
    @NotNull
    public final String getNewMember() {
        return this.newMember;
    }
    
    @NotNull
    public final String getAdminOperationSuccessful() {
        return this.adminOperationSuccessful;
    }
    
    @NotNull
    public final String getAdminClansCreated() {
        return this.adminClansCreated;
    }
    
    @NotNull
    public final String getAdminClanChatSpyEnabled() {
        return this.adminClanChatSpyEnabled;
    }
    
    @NotNull
    public final String getAdminClanChatSpyDisabled() {
        return this.adminClanChatSpyDisabled;
    }
    
    @NotNull
    public final String getMutedSender() {
        return this.mutedSender;
    }
    
    @NotNull
    public final String getMutedTarget() {
        return this.mutedTarget;
    }
    
    @NotNull
    public final String getUnmutedSender() {
        return this.unmutedSender;
    }
    
    @NotNull
    public final String getUnmutedTarget() {
        return this.unmutedTarget;
    }
    
    @NotNull
    public final String getExchangeItemSold() {
        return this.exchangeItemSold;
    }
    
    @NotNull
    public final String getClanEffectsEnabled() {
        return this.clanEffectsEnabled;
    }
    
    @NotNull
    public final String getClanEffectsDisabled() {
        return this.clanEffectsDisabled;
    }
    
    @NotNull
    public final String getInfoInvite() {
        return this.infoInvite;
    }
    
    @NotNull
    public final String getInfoClanInfo() {
        return this.infoClanInfo;
    }
    
    @NotNull
    public final String getInfoPlayer() {
        return this.infoPlayer;
    }
    
    @NotNull
    public final String getInfoClanChat() {
        return this.infoClanChat;
    }
    
    @NotNull
    public final String getInfoBroadcast() {
        return this.infoBroadcast;
    }
    
    @NotNull
    public final String getInfoTransfer() {
        return this.infoTransfer;
    }
    
    @NotNull
    public final String getRoleSetSender() {
        return this.roleSetSender;
    }
    
    @NotNull
    public final String getRoleSetTarget() {
        return this.roleSetTarget;
    }
    
    @NotNull
    public final String getKickEveryone() {
        return this.kickEveryone;
    }
    
    @NotNull
    public final String getKickTarget() {
        return this.kickTarget;
    }
    
    @NotNull
    public final String getTransferSend() {
        return this.transferSend;
    }
    
    @NotNull
    public final String getTransferReceive() {
        return this.transferReceive;
    }
    
    @NotNull
    public final String getLeaveEveryone() {
        return this.leaveEveryone;
    }
    
    @NotNull
    public final String getClanMemberBrokeComet() {
        return this.clanMemberBrokeComet;
    }
    
    @NotNull
    public final ComponentWrapper getFriendlyFireProtection() {
        return this.friendlyFireProtection;
    }
    
    @NotNull
    public final String getLeaveSender() {
        return this.leaveSender;
    }
    
    @NotNull
    public final String getClanMemberBoughtLevel() {
        return this.clanMemberBoughtLevel;
    }
    
    @NotNull
    public final String getClanMemberBoughtExperienceBoost() {
        return this.clanMemberBoughtExperienceBoost;
    }
    
    @NotNull
    public final String getRecallSend() {
        return this.recallSend;
    }
    
    @NotNull
    public final String getRecallReceive() {
        return this.recallReceive;
    }
    
    @NotNull
    public final Map<Faction, ComponentWrapper> getFactions() {
        return this.factions;
    }
    
    @NotNull
    public final ComponentWrapper getLabelEnabled() {
        return this.labelEnabled;
    }
    
    @NotNull
    public final ComponentWrapper getLabelDisabled() {
        return this.labelDisabled;
    }
    
    @NotNull
    public final ComponentWrapper getLabelYes() {
        return this.labelYes;
    }
    
    @NotNull
    public final ComponentWrapper getLabelNo() {
        return this.labelNo;
    }
    
    @NotNull
    public final ComponentWrapper getLabelWarTeamReady() {
        return this.labelWarTeamReady;
    }
    
    @NotNull
    public final ComponentWrapper getLabelWarTeamNotReady() {
        return this.labelWarTeamNotReady;
    }
    
    @NotNull
    public final Map<MemberRole, ComponentWrapper> getRoles() {
        return this.roles;
    }
    
    @NotNull
    public final Errors getErrors() {
        return this.errors;
    }
    
    @NotNull
    public final ClanNameInput getClanNameInput() {
        return this.clanNameInput;
    }
    
    @NotNull
    public final String getNumericArgumentValueNotPositive() {
        return this.numericArgumentValueNotPositive;
    }
    
    @NotNull
    public final ChatInputConfiguration getDepositAmountInput() {
        return this.depositAmountInput;
    }
    
    @NotNull
    public final ChatInputConfiguration getWithdrawAmountInput() {
        return this.withdrawAmountInput;
    }
    
    @NotNull
    public final String getClanInfo() {
        return this.clanInfo;
    }
    
    @NotNull
    public final String getPlayerInfo() {
        return this.playerInfo;
    }
    
    @NotNull
    public final ComponentWrapper getPlayerInfoNotInClan() {
        return this.playerInfoNotInClan;
    }
    
    @NotNull
    public final TopClansByExperience getTopClansByExperience() {
        return this.topClansByExperience;
    }
    
    @NotNull
    public final TopClansByRating getTopClansByRating() {
        return this.topClansByRating;
    }
    
    @NotNull
    public final String getWarQueryReminderPlayer() {
        return this.warQueryReminderPlayer;
    }
    
    @NotNull
    public final String getWarQueryReminderWarrior() {
        return this.warQueryReminderWarrior;
    }
    
    @NotNull
    public final String getWarQuerySent() {
        return this.warQuerySent;
    }
    
    @NotNull
    public final String getWarQueryRejected() {
        return this.warQueryRejected;
    }
    
    @NotNull
    public final String getWarBroadcastStarted() {
        return this.warBroadcastStarted;
    }
    
    @NotNull
    public final String getWarYourTeamToggledReady() {
        return this.warYourTeamToggledReady;
    }
    
    @NotNull
    public final String getWarYourTeamToggledNotReady() {
        return this.warYourTeamToggledNotReady;
    }
    
    @NotNull
    public final String getWarYourTeamAlreadyReady() {
        return this.warYourTeamAlreadyReady;
    }
    
    @NotNull
    public final String getWarYourTeamAlreadyNotReady() {
        return this.warYourTeamAlreadyNotReady;
    }
    
    @NotNull
    public final String getWarMatchmakingYouCannotJustInLastSeconds() {
        return this.warMatchmakingYouCannotJustInLastSeconds;
    }
    
    @NotNull
    public final String getWarRewardGiven() {
        return this.warRewardGiven;
    }
    
    @NotNull
    public final String getWarRewardNotGiven() {
        return this.warRewardNotGiven;
    }
    
    @NotNull
    public final TitleConfiguration getWarWinTitle() {
        return this.warWinTitle;
    }
    
    @NotNull
    public final TitleConfiguration getWarLoseTitle() {
        return this.warLoseTitle;
    }
    
    @NotNull
    public final TitleConfiguration getWarTimeoutTitle() {
        return this.warTimeoutTitle;
    }
    
    @NotNull
    public final Map<Integer, ComponentWrapper> getWarTimeoutMessages() {
        return this.warTimeoutMessages;
    }
    
    @NotNull
    public final ComponentWrapper getWarJoinReminder() {
        return this.warJoinReminder;
    }
    
    @NotNull
    public final String getWarSpectatorStartSender() {
        return this.warSpectatorStartSender;
    }
    
    @NotNull
    public final String getWarSpectatorStartMembers() {
        return this.warSpectatorStartMembers;
    }
    
    @NotNull
    public final String getWarSpectatorStop() {
        return this.warSpectatorStop;
    }
    
    @NotNull
    public final String getWarSpectatorWarEnded() {
        return this.warSpectatorWarEnded;
    }
    
    @NotNull
    public final String component1() {
        return this.clanCreated;
    }
    
    @NotNull
    public final String component2() {
        return this.clanRenamed;
    }
    
    @NotNull
    public final String component3() {
        return this.inviteSent;
    }
    
    @NotNull
    public final String component4() {
        return this.inviteReceive;
    }
    
    @NotNull
    public final String component5() {
        return this.inviteAccepted;
    }
    
    @NotNull
    public final String component6() {
        return this.inviteRejected;
    }
    
    @NotNull
    public final String component7() {
        return this.bankDepositSuccess;
    }
    
    @NotNull
    public final String component8() {
        return this.bankWithdrawSuccess;
    }
    
    @NotNull
    public final String component9() {
        return this.setHomeSuccess;
    }
    
    @NotNull
    public final String component10() {
        return this.homeTeleportSuccess;
    }
    
    @NotNull
    public final ComponentWrapper component11() {
        return this.clanDisbanded;
    }
    
    @NotNull
    public final String component12() {
        return this.friendlyFireIsNowEnabled;
    }
    
    @NotNull
    public final String component13() {
        return this.friendlyFireIsNowDisabled;
    }
    
    @NotNull
    public final String component14() {
        return this.newMember;
    }
    
    @NotNull
    public final String component15() {
        return this.adminOperationSuccessful;
    }
    
    @NotNull
    public final String component16() {
        return this.adminClansCreated;
    }
    
    @NotNull
    public final String component17() {
        return this.adminClanChatSpyEnabled;
    }
    
    @NotNull
    public final String component18() {
        return this.adminClanChatSpyDisabled;
    }
    
    @NotNull
    public final String component19() {
        return this.mutedSender;
    }
    
    @NotNull
    public final String component20() {
        return this.mutedTarget;
    }
    
    @NotNull
    public final String component21() {
        return this.unmutedSender;
    }
    
    @NotNull
    public final String component22() {
        return this.unmutedTarget;
    }
    
    @NotNull
    public final String component23() {
        return this.exchangeItemSold;
    }
    
    @NotNull
    public final String component24() {
        return this.clanEffectsEnabled;
    }
    
    @NotNull
    public final String component25() {
        return this.clanEffectsDisabled;
    }
    
    @NotNull
    public final String component26() {
        return this.infoInvite;
    }
    
    @NotNull
    public final String component27() {
        return this.infoClanInfo;
    }
    
    @NotNull
    public final String component28() {
        return this.infoPlayer;
    }
    
    @NotNull
    public final String component29() {
        return this.infoClanChat;
    }
    
    @NotNull
    public final String component30() {
        return this.infoBroadcast;
    }
    
    @NotNull
    public final String component31() {
        return this.infoTransfer;
    }
    
    @NotNull
    public final String component32() {
        return this.roleSetSender;
    }
    
    @NotNull
    public final String component33() {
        return this.roleSetTarget;
    }
    
    @NotNull
    public final String component34() {
        return this.kickEveryone;
    }
    
    @NotNull
    public final String component35() {
        return this.kickTarget;
    }
    
    @NotNull
    public final String component36() {
        return this.transferSend;
    }
    
    @NotNull
    public final String component37() {
        return this.transferReceive;
    }
    
    @NotNull
    public final String component38() {
        return this.leaveEveryone;
    }
    
    @NotNull
    public final String component39() {
        return this.clanMemberBrokeComet;
    }
    
    @NotNull
    public final ComponentWrapper component40() {
        return this.friendlyFireProtection;
    }
    
    @NotNull
    public final String component41() {
        return this.leaveSender;
    }
    
    @NotNull
    public final String component42() {
        return this.clanMemberBoughtLevel;
    }
    
    @NotNull
    public final String component43() {
        return this.clanMemberBoughtExperienceBoost;
    }
    
    @NotNull
    public final String component44() {
        return this.recallSend;
    }
    
    @NotNull
    public final String component45() {
        return this.recallReceive;
    }
    
    @NotNull
    public final Map<Faction, ComponentWrapper> component46() {
        return this.factions;
    }
    
    @NotNull
    public final ComponentWrapper component47() {
        return this.labelEnabled;
    }
    
    @NotNull
    public final ComponentWrapper component48() {
        return this.labelDisabled;
    }
    
    @NotNull
    public final ComponentWrapper component49() {
        return this.labelYes;
    }
    
    @NotNull
    public final ComponentWrapper component50() {
        return this.labelNo;
    }
    
    @NotNull
    public final ComponentWrapper component51() {
        return this.labelWarTeamReady;
    }
    
    @NotNull
    public final ComponentWrapper component52() {
        return this.labelWarTeamNotReady;
    }
    
    @NotNull
    public final Map<MemberRole, ComponentWrapper> component53() {
        return this.roles;
    }
    
    @NotNull
    public final Errors component54() {
        return this.errors;
    }
    
    @NotNull
    public final ClanNameInput component55() {
        return this.clanNameInput;
    }
    
    @NotNull
    public final String component56() {
        return this.numericArgumentValueNotPositive;
    }
    
    @NotNull
    public final ChatInputConfiguration component57() {
        return this.depositAmountInput;
    }
    
    @NotNull
    public final ChatInputConfiguration component58() {
        return this.withdrawAmountInput;
    }
    
    @NotNull
    public final String component59() {
        return this.clanInfo;
    }
    
    @NotNull
    public final String component60() {
        return this.playerInfo;
    }
    
    @NotNull
    public final ComponentWrapper component61() {
        return this.playerInfoNotInClan;
    }
    
    @NotNull
    public final TopClansByExperience component62() {
        return this.topClansByExperience;
    }
    
    @NotNull
    public final TopClansByRating component63() {
        return this.topClansByRating;
    }
    
    @NotNull
    public final String component64() {
        return this.warQueryReminderPlayer;
    }
    
    @NotNull
    public final String component65() {
        return this.warQueryReminderWarrior;
    }
    
    @NotNull
    public final String component66() {
        return this.warQuerySent;
    }
    
    @NotNull
    public final String component67() {
        return this.warQueryRejected;
    }
    
    @NotNull
    public final String component68() {
        return this.warBroadcastStarted;
    }
    
    @NotNull
    public final String component69() {
        return this.warYourTeamToggledReady;
    }
    
    @NotNull
    public final String component70() {
        return this.warYourTeamToggledNotReady;
    }
    
    @NotNull
    public final String component71() {
        return this.warYourTeamAlreadyReady;
    }
    
    @NotNull
    public final String component72() {
        return this.warYourTeamAlreadyNotReady;
    }
    
    @NotNull
    public final String component73() {
        return this.warMatchmakingYouCannotJustInLastSeconds;
    }
    
    @NotNull
    public final String component74() {
        return this.warRewardGiven;
    }
    
    @NotNull
    public final String component75() {
        return this.warRewardNotGiven;
    }
    
    @NotNull
    public final TitleConfiguration component76() {
        return this.warWinTitle;
    }
    
    @NotNull
    public final TitleConfiguration component77() {
        return this.warLoseTitle;
    }
    
    @NotNull
    public final TitleConfiguration component78() {
        return this.warTimeoutTitle;
    }
    
    @NotNull
    public final Map<Integer, ComponentWrapper> component79() {
        return this.warTimeoutMessages;
    }
    
    @NotNull
    public final ComponentWrapper component80() {
        return this.warJoinReminder;
    }
    
    @NotNull
    public final String component81() {
        return this.warSpectatorStartSender;
    }
    
    @NotNull
    public final String component82() {
        return this.warSpectatorStartMembers;
    }
    
    @NotNull
    public final String component83() {
        return this.warSpectatorStop;
    }
    
    @NotNull
    public final String component84() {
        return this.warSpectatorWarEnded;
    }
    
    @NotNull
    public final MessagesConfiguration copy(@NotNull final String clanCreated, @NotNull final String clanRenamed, @NotNull final String inviteSent, @NotNull final String inviteReceive, @NotNull final String inviteAccepted, @NotNull final String inviteRejected, @NotNull final String bankDepositSuccess, @NotNull final String bankWithdrawSuccess, @NotNull final String setHomeSuccess, @NotNull final String homeTeleportSuccess, @NotNull final ComponentWrapper clanDisbanded, @NotNull final String friendlyFireIsNowEnabled, @NotNull final String friendlyFireIsNowDisabled, @NotNull final String newMember, @NotNull final String adminOperationSuccessful, @NotNull final String adminClansCreated, @NotNull final String adminClanChatSpyEnabled, @NotNull final String adminClanChatSpyDisabled, @NotNull final String mutedSender, @NotNull final String mutedTarget, @NotNull final String unmutedSender, @NotNull final String unmutedTarget, @NotNull final String exchangeItemSold, @NotNull final String clanEffectsEnabled, @NotNull final String clanEffectsDisabled, @NotNull final String infoInvite, @NotNull final String infoClanInfo, @NotNull final String infoPlayer, @NotNull final String infoClanChat, @NotNull final String infoBroadcast, @NotNull final String infoTransfer, @NotNull final String roleSetSender, @NotNull final String roleSetTarget, @NotNull final String kickEveryone, @NotNull final String kickTarget, @NotNull final String transferSend, @NotNull final String transferReceive, @NotNull final String leaveEveryone, @NotNull final String clanMemberBrokeComet, @NotNull final ComponentWrapper friendlyFireProtection, @NotNull final String leaveSender, @NotNull final String clanMemberBoughtLevel, @NotNull final String clanMemberBoughtExperienceBoost, @NotNull final String recallSend, @NotNull final String recallReceive, @NotNull final Map<Faction, ComponentWrapper> factions, @NotNull final ComponentWrapper labelEnabled, @NotNull final ComponentWrapper labelDisabled, @NotNull final ComponentWrapper labelYes, @NotNull final ComponentWrapper labelNo, @NotNull final ComponentWrapper labelWarTeamReady, @NotNull final ComponentWrapper labelWarTeamNotReady, @NotNull final Map<MemberRole, ComponentWrapper> roles, @NotNull final Errors errors, @NotNull final ClanNameInput clanNameInput, @NotNull final String numericArgumentValueNotPositive, @NotNull final ChatInputConfiguration depositAmountInput, @NotNull final ChatInputConfiguration withdrawAmountInput, @NotNull final String clanInfo, @NotNull final String playerInfo, @NotNull final ComponentWrapper playerInfoNotInClan, @NotNull final TopClansByExperience topClansByExperience, @NotNull final TopClansByRating topClansByRating, @NotNull final String warQueryReminderPlayer, @NotNull final String warQueryReminderWarrior, @NotNull final String warQuerySent, @NotNull final String warQueryRejected, @NotNull final String warBroadcastStarted, @NotNull final String warYourTeamToggledReady, @NotNull final String warYourTeamToggledNotReady, @NotNull final String warYourTeamAlreadyReady, @NotNull final String warYourTeamAlreadyNotReady, @NotNull final String warMatchmakingYouCannotJustInLastSeconds, @NotNull final String warRewardGiven, @NotNull final String warRewardNotGiven, @NotNull final TitleConfiguration warWinTitle, @NotNull final TitleConfiguration warLoseTitle, @NotNull final TitleConfiguration warTimeoutTitle, @NotNull final Map<Integer, ComponentWrapper> warTimeoutMessages, @NotNull final ComponentWrapper warJoinReminder, @NotNull final String warSpectatorStartSender, @NotNull final String warSpectatorStartMembers, @NotNull final String warSpectatorStop, @NotNull final String warSpectatorWarEnded) {
        Intrinsics.checkNotNullParameter((Object)clanCreated, "clanCreated");
        Intrinsics.checkNotNullParameter((Object)clanRenamed, "clanRenamed");
        Intrinsics.checkNotNullParameter((Object)inviteSent, "inviteSent");
        Intrinsics.checkNotNullParameter((Object)inviteReceive, "inviteReceive");
        Intrinsics.checkNotNullParameter((Object)inviteAccepted, "inviteAccepted");
        Intrinsics.checkNotNullParameter((Object)inviteRejected, "inviteRejected");
        Intrinsics.checkNotNullParameter((Object)bankDepositSuccess, "bankDepositSuccess");
        Intrinsics.checkNotNullParameter((Object)bankWithdrawSuccess, "bankWithdrawSuccess");
        Intrinsics.checkNotNullParameter((Object)setHomeSuccess, "setHomeSuccess");
        Intrinsics.checkNotNullParameter((Object)homeTeleportSuccess, "homeTeleportSuccess");
        Intrinsics.checkNotNullParameter((Object)clanDisbanded, "clanDisbanded");
        Intrinsics.checkNotNullParameter((Object)friendlyFireIsNowEnabled, "friendlyFireIsNowEnabled");
        Intrinsics.checkNotNullParameter((Object)friendlyFireIsNowDisabled, "friendlyFireIsNowDisabled");
        Intrinsics.checkNotNullParameter((Object)newMember, "newMember");
        Intrinsics.checkNotNullParameter((Object)adminOperationSuccessful, "adminOperationSuccessful");
        Intrinsics.checkNotNullParameter((Object)adminClansCreated, "adminClansCreated");
        Intrinsics.checkNotNullParameter((Object)adminClanChatSpyEnabled, "adminClanChatSpyEnabled");
        Intrinsics.checkNotNullParameter((Object)adminClanChatSpyDisabled, "adminClanChatSpyDisabled");
        Intrinsics.checkNotNullParameter((Object)mutedSender, "mutedSender");
        Intrinsics.checkNotNullParameter((Object)mutedTarget, "mutedTarget");
        Intrinsics.checkNotNullParameter((Object)unmutedSender, "unmutedSender");
        Intrinsics.checkNotNullParameter((Object)unmutedTarget, "unmutedTarget");
        Intrinsics.checkNotNullParameter((Object)exchangeItemSold, "exchangeItemSold");
        Intrinsics.checkNotNullParameter((Object)clanEffectsEnabled, "clanEffectsEnabled");
        Intrinsics.checkNotNullParameter((Object)clanEffectsDisabled, "clanEffectsDisabled");
        Intrinsics.checkNotNullParameter((Object)infoInvite, "infoInvite");
        Intrinsics.checkNotNullParameter((Object)infoClanInfo, "infoClanInfo");
        Intrinsics.checkNotNullParameter((Object)infoPlayer, "infoPlayer");
        Intrinsics.checkNotNullParameter((Object)infoClanChat, "infoClanChat");
        Intrinsics.checkNotNullParameter((Object)infoBroadcast, "infoBroadcast");
        Intrinsics.checkNotNullParameter((Object)infoTransfer, "infoTransfer");
        Intrinsics.checkNotNullParameter((Object)roleSetSender, "roleSetSender");
        Intrinsics.checkNotNullParameter((Object)roleSetTarget, "roleSetTarget");
        Intrinsics.checkNotNullParameter((Object)kickEveryone, "kickEveryone");
        Intrinsics.checkNotNullParameter((Object)kickTarget, "kickTarget");
        Intrinsics.checkNotNullParameter((Object)transferSend, "transferSend");
        Intrinsics.checkNotNullParameter((Object)transferReceive, "transferReceive");
        Intrinsics.checkNotNullParameter((Object)leaveEveryone, "leaveEveryone");
        Intrinsics.checkNotNullParameter((Object)clanMemberBrokeComet, "clanMemberBrokeComet");
        Intrinsics.checkNotNullParameter((Object)friendlyFireProtection, "friendlyFireProtection");
        Intrinsics.checkNotNullParameter((Object)leaveSender, "leaveSender");
        Intrinsics.checkNotNullParameter((Object)clanMemberBoughtLevel, "clanMemberBoughtLevel");
        Intrinsics.checkNotNullParameter((Object)clanMemberBoughtExperienceBoost, "clanMemberBoughtExperienceBoost");
        Intrinsics.checkNotNullParameter((Object)recallSend, "recallSend");
        Intrinsics.checkNotNullParameter((Object)recallReceive, "recallReceive");
        Intrinsics.checkNotNullParameter((Object)factions, "factions");
        Intrinsics.checkNotNullParameter((Object)labelEnabled, "labelEnabled");
        Intrinsics.checkNotNullParameter((Object)labelDisabled, "labelDisabled");
        Intrinsics.checkNotNullParameter((Object)labelYes, "labelYes");
        Intrinsics.checkNotNullParameter((Object)labelNo, "labelNo");
        Intrinsics.checkNotNullParameter((Object)labelWarTeamReady, "labelWarTeamReady");
        Intrinsics.checkNotNullParameter((Object)labelWarTeamNotReady, "labelWarTeamNotReady");
        Intrinsics.checkNotNullParameter((Object)roles, "roles");
        Intrinsics.checkNotNullParameter((Object)errors, "errors");
        Intrinsics.checkNotNullParameter((Object)clanNameInput, "clanNameInput");
        Intrinsics.checkNotNullParameter((Object)numericArgumentValueNotPositive, "numericArgumentValueNotPositive");
        Intrinsics.checkNotNullParameter((Object)depositAmountInput, "depositAmountInput");
        Intrinsics.checkNotNullParameter((Object)withdrawAmountInput, "withdrawAmountInput");
        Intrinsics.checkNotNullParameter((Object)clanInfo, "clanInfo");
        Intrinsics.checkNotNullParameter((Object)playerInfo, "playerInfo");
        Intrinsics.checkNotNullParameter((Object)playerInfoNotInClan, "playerInfoNotInClan");
        Intrinsics.checkNotNullParameter((Object)topClansByExperience, "topClansByExperience");
        Intrinsics.checkNotNullParameter((Object)topClansByRating, "topClansByRating");
        Intrinsics.checkNotNullParameter((Object)warQueryReminderPlayer, "warQueryReminderPlayer");
        Intrinsics.checkNotNullParameter((Object)warQueryReminderWarrior, "warQueryReminderWarrior");
        Intrinsics.checkNotNullParameter((Object)warQuerySent, "warQuerySent");
        Intrinsics.checkNotNullParameter((Object)warQueryRejected, "warQueryRejected");
        Intrinsics.checkNotNullParameter((Object)warBroadcastStarted, "warBroadcastStarted");
        Intrinsics.checkNotNullParameter((Object)warYourTeamToggledReady, "warYourTeamToggledReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamToggledNotReady, "warYourTeamToggledNotReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamAlreadyReady, "warYourTeamAlreadyReady");
        Intrinsics.checkNotNullParameter((Object)warYourTeamAlreadyNotReady, "warYourTeamAlreadyNotReady");
        Intrinsics.checkNotNullParameter((Object)warMatchmakingYouCannotJustInLastSeconds, "warMatchmakingYouCannotJustInLastSeconds");
        Intrinsics.checkNotNullParameter((Object)warRewardGiven, "warRewardGiven");
        Intrinsics.checkNotNullParameter((Object)warRewardNotGiven, "warRewardNotGiven");
        Intrinsics.checkNotNullParameter((Object)warWinTitle, "warWinTitle");
        Intrinsics.checkNotNullParameter((Object)warLoseTitle, "warLoseTitle");
        Intrinsics.checkNotNullParameter((Object)warTimeoutTitle, "warTimeoutTitle");
        Intrinsics.checkNotNullParameter((Object)warTimeoutMessages, "warTimeoutMessages");
        Intrinsics.checkNotNullParameter((Object)warJoinReminder, "warJoinReminder");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStartSender, "warSpectatorStartSender");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStartMembers, "warSpectatorStartMembers");
        Intrinsics.checkNotNullParameter((Object)warSpectatorStop, "warSpectatorStop");
        Intrinsics.checkNotNullParameter((Object)warSpectatorWarEnded, "warSpectatorWarEnded");
        return new MessagesConfiguration(clanCreated, clanRenamed, inviteSent, inviteReceive, inviteAccepted, inviteRejected, bankDepositSuccess, bankWithdrawSuccess, setHomeSuccess, homeTeleportSuccess, clanDisbanded, friendlyFireIsNowEnabled, friendlyFireIsNowDisabled, newMember, adminOperationSuccessful, adminClansCreated, adminClanChatSpyEnabled, adminClanChatSpyDisabled, mutedSender, mutedTarget, unmutedSender, unmutedTarget, exchangeItemSold, clanEffectsEnabled, clanEffectsDisabled, infoInvite, infoClanInfo, infoPlayer, infoClanChat, infoBroadcast, infoTransfer, roleSetSender, roleSetTarget, kickEveryone, kickTarget, transferSend, transferReceive, leaveEveryone, clanMemberBrokeComet, friendlyFireProtection, leaveSender, clanMemberBoughtLevel, clanMemberBoughtExperienceBoost, recallSend, recallReceive, factions, labelEnabled, labelDisabled, labelYes, labelNo, labelWarTeamReady, labelWarTeamNotReady, roles, errors, clanNameInput, numericArgumentValueNotPositive, depositAmountInput, withdrawAmountInput, clanInfo, playerInfo, playerInfoNotInClan, topClansByExperience, topClansByRating, warQueryReminderPlayer, warQueryReminderWarrior, warQuerySent, warQueryRejected, warBroadcastStarted, warYourTeamToggledReady, warYourTeamToggledNotReady, warYourTeamAlreadyReady, warYourTeamAlreadyNotReady, warMatchmakingYouCannotJustInLastSeconds, warRewardGiven, warRewardNotGiven, warWinTitle, warLoseTitle, warTimeoutTitle, warTimeoutMessages, warJoinReminder, warSpectatorStartSender, warSpectatorStartMembers, warSpectatorStop, warSpectatorWarEnded);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MessagesConfiguration(clanCreated=" + this.clanCreated + ", clanRenamed=" + this.clanRenamed + ", inviteSent=" + this.inviteSent + ", inviteReceive=" + this.inviteReceive + ", inviteAccepted=" + this.inviteAccepted + ", inviteRejected=" + this.inviteRejected + ", bankDepositSuccess=" + this.bankDepositSuccess + ", bankWithdrawSuccess=" + this.bankWithdrawSuccess + ", setHomeSuccess=" + this.setHomeSuccess + ", homeTeleportSuccess=" + this.homeTeleportSuccess + ", clanDisbanded=" + this.clanDisbanded + ", friendlyFireIsNowEnabled=" + this.friendlyFireIsNowEnabled + ", friendlyFireIsNowDisabled=" + this.friendlyFireIsNowDisabled + ", newMember=" + this.newMember + ", adminOperationSuccessful=" + this.adminOperationSuccessful + ", adminClansCreated=" + this.adminClansCreated + ", adminClanChatSpyEnabled=" + this.adminClanChatSpyEnabled + ", adminClanChatSpyDisabled=" + this.adminClanChatSpyDisabled + ", mutedSender=" + this.mutedSender + ", mutedTarget=" + this.mutedTarget + ", unmutedSender=" + this.unmutedSender + ", unmutedTarget=" + this.unmutedTarget + ", exchangeItemSold=" + this.exchangeItemSold + ", clanEffectsEnabled=" + this.clanEffectsEnabled + ", clanEffectsDisabled=" + this.clanEffectsDisabled + ", infoInvite=" + this.infoInvite + ", infoClanInfo=" + this.infoClanInfo + ", infoPlayer=" + this.infoPlayer + ", infoClanChat=" + this.infoClanChat + ", infoBroadcast=" + this.infoBroadcast + ", infoTransfer=" + this.infoTransfer + ", roleSetSender=" + this.roleSetSender + ", roleSetTarget=" + this.roleSetTarget + ", kickEveryone=" + this.kickEveryone + ", kickTarget=" + this.kickTarget + ", transferSend=" + this.transferSend + ", transferReceive=" + this.transferReceive + ", leaveEveryone=" + this.leaveEveryone + ", clanMemberBrokeComet=" + this.clanMemberBrokeComet + ", friendlyFireProtection=" + this.friendlyFireProtection + ", leaveSender=" + this.leaveSender + ", clanMemberBoughtLevel=" + this.clanMemberBoughtLevel + ", clanMemberBoughtExperienceBoost=" + this.clanMemberBoughtExperienceBoost + ", recallSend=" + this.recallSend + ", recallReceive=" + this.recallReceive + ", factions=" + this.factions + ", labelEnabled=" + this.labelEnabled + ", labelDisabled=" + this.labelDisabled + ", labelYes=" + this.labelYes + ", labelNo=" + this.labelNo + ", labelWarTeamReady=" + this.labelWarTeamReady + ", labelWarTeamNotReady=" + this.labelWarTeamNotReady + ", roles=" + this.roles + ", errors=" + this.errors + ", clanNameInput=" + this.clanNameInput + ", numericArgumentValueNotPositive=" + this.numericArgumentValueNotPositive + ", depositAmountInput=" + this.depositAmountInput + ", withdrawAmountInput=" + this.withdrawAmountInput + ", clanInfo=" + this.clanInfo + ", playerInfo=" + this.playerInfo + ", playerInfoNotInClan=" + this.playerInfoNotInClan + ", topClansByExperience=" + this.topClansByExperience + ", topClansByRating=" + this.topClansByRating + ", warQueryReminderPlayer=" + this.warQueryReminderPlayer + ", warQueryReminderWarrior=" + this.warQueryReminderWarrior + ", warQuerySent=" + this.warQuerySent + ", warQueryRejected=" + this.warQueryRejected + ", warBroadcastStarted=" + this.warBroadcastStarted + ", warYourTeamToggledReady=" + this.warYourTeamToggledReady + ", warYourTeamToggledNotReady=" + this.warYourTeamToggledNotReady + ", warYourTeamAlreadyReady=" + this.warYourTeamAlreadyReady + ", warYourTeamAlreadyNotReady=" + this.warYourTeamAlreadyNotReady + ", warMatchmakingYouCannotJustInLastSeconds=" + this.warMatchmakingYouCannotJustInLastSeconds + ", warRewardGiven=" + this.warRewardGiven + ", warRewardNotGiven=" + this.warRewardNotGiven + ", warWinTitle=" + this.warWinTitle + ", warLoseTitle=" + this.warLoseTitle + ", warTimeoutTitle=" + this.warTimeoutTitle + ", warTimeoutMessages=" + this.warTimeoutMessages + ", warJoinReminder=" + this.warJoinReminder + ", warSpectatorStartSender=" + this.warSpectatorStartSender + ", warSpectatorStartMembers=" + this.warSpectatorStartMembers + ", warSpectatorStop=" + this.warSpectatorStop + ", warSpectatorWarEnded=" + this.warSpectatorWarEnded;
    }
    
    @Override
    public int hashCode() {
        int result = this.clanCreated.hashCode();
        result = result * 31 + this.clanRenamed.hashCode();
        result = result * 31 + this.inviteSent.hashCode();
        result = result * 31 + this.inviteReceive.hashCode();
        result = result * 31 + this.inviteAccepted.hashCode();
        result = result * 31 + this.inviteRejected.hashCode();
        result = result * 31 + this.bankDepositSuccess.hashCode();
        result = result * 31 + this.bankWithdrawSuccess.hashCode();
        result = result * 31 + this.setHomeSuccess.hashCode();
        result = result * 31 + this.homeTeleportSuccess.hashCode();
        result = result * 31 + this.clanDisbanded.hashCode();
        result = result * 31 + this.friendlyFireIsNowEnabled.hashCode();
        result = result * 31 + this.friendlyFireIsNowDisabled.hashCode();
        result = result * 31 + this.newMember.hashCode();
        result = result * 31 + this.adminOperationSuccessful.hashCode();
        result = result * 31 + this.adminClansCreated.hashCode();
        result = result * 31 + this.adminClanChatSpyEnabled.hashCode();
        result = result * 31 + this.adminClanChatSpyDisabled.hashCode();
        result = result * 31 + this.mutedSender.hashCode();
        result = result * 31 + this.mutedTarget.hashCode();
        result = result * 31 + this.unmutedSender.hashCode();
        result = result * 31 + this.unmutedTarget.hashCode();
        result = result * 31 + this.exchangeItemSold.hashCode();
        result = result * 31 + this.clanEffectsEnabled.hashCode();
        result = result * 31 + this.clanEffectsDisabled.hashCode();
        result = result * 31 + this.infoInvite.hashCode();
        result = result * 31 + this.infoClanInfo.hashCode();
        result = result * 31 + this.infoPlayer.hashCode();
        result = result * 31 + this.infoClanChat.hashCode();
        result = result * 31 + this.infoBroadcast.hashCode();
        result = result * 31 + this.infoTransfer.hashCode();
        result = result * 31 + this.roleSetSender.hashCode();
        result = result * 31 + this.roleSetTarget.hashCode();
        result = result * 31 + this.kickEveryone.hashCode();
        result = result * 31 + this.kickTarget.hashCode();
        result = result * 31 + this.transferSend.hashCode();
        result = result * 31 + this.transferReceive.hashCode();
        result = result * 31 + this.leaveEveryone.hashCode();
        result = result * 31 + this.clanMemberBrokeComet.hashCode();
        result = result * 31 + this.friendlyFireProtection.hashCode();
        result = result * 31 + this.leaveSender.hashCode();
        result = result * 31 + this.clanMemberBoughtLevel.hashCode();
        result = result * 31 + this.clanMemberBoughtExperienceBoost.hashCode();
        result = result * 31 + this.recallSend.hashCode();
        result = result * 31 + this.recallReceive.hashCode();
        result = result * 31 + this.factions.hashCode();
        result = result * 31 + this.labelEnabled.hashCode();
        result = result * 31 + this.labelDisabled.hashCode();
        result = result * 31 + this.labelYes.hashCode();
        result = result * 31 + this.labelNo.hashCode();
        result = result * 31 + this.labelWarTeamReady.hashCode();
        result = result * 31 + this.labelWarTeamNotReady.hashCode();
        result = result * 31 + this.roles.hashCode();
        result = result * 31 + this.errors.hashCode();
        result = result * 31 + this.clanNameInput.hashCode();
        result = result * 31 + this.numericArgumentValueNotPositive.hashCode();
        result = result * 31 + this.depositAmountInput.hashCode();
        result = result * 31 + this.withdrawAmountInput.hashCode();
        result = result * 31 + this.clanInfo.hashCode();
        result = result * 31 + this.playerInfo.hashCode();
        result = result * 31 + this.playerInfoNotInClan.hashCode();
        result = result * 31 + this.topClansByExperience.hashCode();
        result = result * 31 + this.topClansByRating.hashCode();
        result = result * 31 + this.warQueryReminderPlayer.hashCode();
        result = result * 31 + this.warQueryReminderWarrior.hashCode();
        result = result * 31 + this.warQuerySent.hashCode();
        result = result * 31 + this.warQueryRejected.hashCode();
        result = result * 31 + this.warBroadcastStarted.hashCode();
        result = result * 31 + this.warYourTeamToggledReady.hashCode();
        result = result * 31 + this.warYourTeamToggledNotReady.hashCode();
        result = result * 31 + this.warYourTeamAlreadyReady.hashCode();
        result = result * 31 + this.warYourTeamAlreadyNotReady.hashCode();
        result = result * 31 + this.warMatchmakingYouCannotJustInLastSeconds.hashCode();
        result = result * 31 + this.warRewardGiven.hashCode();
        result = result * 31 + this.warRewardNotGiven.hashCode();
        result = result * 31 + this.warWinTitle.hashCode();
        result = result * 31 + this.warLoseTitle.hashCode();
        result = result * 31 + this.warTimeoutTitle.hashCode();
        result = result * 31 + this.warTimeoutMessages.hashCode();
        result = result * 31 + this.warJoinReminder.hashCode();
        result = result * 31 + this.warSpectatorStartSender.hashCode();
        result = result * 31 + this.warSpectatorStartMembers.hashCode();
        result = result * 31 + this.warSpectatorStop.hashCode();
        result = result * 31 + this.warSpectatorWarEnded.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagesConfiguration)) {
            return false;
        }
        final MessagesConfiguration messagesConfiguration = (MessagesConfiguration)other;
        return Intrinsics.areEqual((Object)this.clanCreated, (Object)messagesConfiguration.clanCreated) && Intrinsics.areEqual((Object)this.clanRenamed, (Object)messagesConfiguration.clanRenamed) && Intrinsics.areEqual((Object)this.inviteSent, (Object)messagesConfiguration.inviteSent) && Intrinsics.areEqual((Object)this.inviteReceive, (Object)messagesConfiguration.inviteReceive) && Intrinsics.areEqual((Object)this.inviteAccepted, (Object)messagesConfiguration.inviteAccepted) && Intrinsics.areEqual((Object)this.inviteRejected, (Object)messagesConfiguration.inviteRejected) && Intrinsics.areEqual((Object)this.bankDepositSuccess, (Object)messagesConfiguration.bankDepositSuccess) && Intrinsics.areEqual((Object)this.bankWithdrawSuccess, (Object)messagesConfiguration.bankWithdrawSuccess) && Intrinsics.areEqual((Object)this.setHomeSuccess, (Object)messagesConfiguration.setHomeSuccess) && Intrinsics.areEqual((Object)this.homeTeleportSuccess, (Object)messagesConfiguration.homeTeleportSuccess) && Intrinsics.areEqual((Object)this.clanDisbanded, (Object)messagesConfiguration.clanDisbanded) && Intrinsics.areEqual((Object)this.friendlyFireIsNowEnabled, (Object)messagesConfiguration.friendlyFireIsNowEnabled) && Intrinsics.areEqual((Object)this.friendlyFireIsNowDisabled, (Object)messagesConfiguration.friendlyFireIsNowDisabled) && Intrinsics.areEqual((Object)this.newMember, (Object)messagesConfiguration.newMember) && Intrinsics.areEqual((Object)this.adminOperationSuccessful, (Object)messagesConfiguration.adminOperationSuccessful) && Intrinsics.areEqual((Object)this.adminClansCreated, (Object)messagesConfiguration.adminClansCreated) && Intrinsics.areEqual((Object)this.adminClanChatSpyEnabled, (Object)messagesConfiguration.adminClanChatSpyEnabled) && Intrinsics.areEqual((Object)this.adminClanChatSpyDisabled, (Object)messagesConfiguration.adminClanChatSpyDisabled) && Intrinsics.areEqual((Object)this.mutedSender, (Object)messagesConfiguration.mutedSender) && Intrinsics.areEqual((Object)this.mutedTarget, (Object)messagesConfiguration.mutedTarget) && Intrinsics.areEqual((Object)this.unmutedSender, (Object)messagesConfiguration.unmutedSender) && Intrinsics.areEqual((Object)this.unmutedTarget, (Object)messagesConfiguration.unmutedTarget) && Intrinsics.areEqual((Object)this.exchangeItemSold, (Object)messagesConfiguration.exchangeItemSold) && Intrinsics.areEqual((Object)this.clanEffectsEnabled, (Object)messagesConfiguration.clanEffectsEnabled) && Intrinsics.areEqual((Object)this.clanEffectsDisabled, (Object)messagesConfiguration.clanEffectsDisabled) && Intrinsics.areEqual((Object)this.infoInvite, (Object)messagesConfiguration.infoInvite) && Intrinsics.areEqual((Object)this.infoClanInfo, (Object)messagesConfiguration.infoClanInfo) && Intrinsics.areEqual((Object)this.infoPlayer, (Object)messagesConfiguration.infoPlayer) && Intrinsics.areEqual((Object)this.infoClanChat, (Object)messagesConfiguration.infoClanChat) && Intrinsics.areEqual((Object)this.infoBroadcast, (Object)messagesConfiguration.infoBroadcast) && Intrinsics.areEqual((Object)this.infoTransfer, (Object)messagesConfiguration.infoTransfer) && Intrinsics.areEqual((Object)this.roleSetSender, (Object)messagesConfiguration.roleSetSender) && Intrinsics.areEqual((Object)this.roleSetTarget, (Object)messagesConfiguration.roleSetTarget) && Intrinsics.areEqual((Object)this.kickEveryone, (Object)messagesConfiguration.kickEveryone) && Intrinsics.areEqual((Object)this.kickTarget, (Object)messagesConfiguration.kickTarget) && Intrinsics.areEqual((Object)this.transferSend, (Object)messagesConfiguration.transferSend) && Intrinsics.areEqual((Object)this.transferReceive, (Object)messagesConfiguration.transferReceive) && Intrinsics.areEqual((Object)this.leaveEveryone, (Object)messagesConfiguration.leaveEveryone) && Intrinsics.areEqual((Object)this.clanMemberBrokeComet, (Object)messagesConfiguration.clanMemberBrokeComet) && Intrinsics.areEqual((Object)this.friendlyFireProtection, (Object)messagesConfiguration.friendlyFireProtection) && Intrinsics.areEqual((Object)this.leaveSender, (Object)messagesConfiguration.leaveSender) && Intrinsics.areEqual((Object)this.clanMemberBoughtLevel, (Object)messagesConfiguration.clanMemberBoughtLevel) && Intrinsics.areEqual((Object)this.clanMemberBoughtExperienceBoost, (Object)messagesConfiguration.clanMemberBoughtExperienceBoost) && Intrinsics.areEqual((Object)this.recallSend, (Object)messagesConfiguration.recallSend) && Intrinsics.areEqual((Object)this.recallReceive, (Object)messagesConfiguration.recallReceive) && Intrinsics.areEqual((Object)this.factions, (Object)messagesConfiguration.factions) && Intrinsics.areEqual((Object)this.labelEnabled, (Object)messagesConfiguration.labelEnabled) && Intrinsics.areEqual((Object)this.labelDisabled, (Object)messagesConfiguration.labelDisabled) && Intrinsics.areEqual((Object)this.labelYes, (Object)messagesConfiguration.labelYes) && Intrinsics.areEqual((Object)this.labelNo, (Object)messagesConfiguration.labelNo) && Intrinsics.areEqual((Object)this.labelWarTeamReady, (Object)messagesConfiguration.labelWarTeamReady) && Intrinsics.areEqual((Object)this.labelWarTeamNotReady, (Object)messagesConfiguration.labelWarTeamNotReady) && Intrinsics.areEqual((Object)this.roles, (Object)messagesConfiguration.roles) && Intrinsics.areEqual((Object)this.errors, (Object)messagesConfiguration.errors) && Intrinsics.areEqual((Object)this.clanNameInput, (Object)messagesConfiguration.clanNameInput) && Intrinsics.areEqual((Object)this.numericArgumentValueNotPositive, (Object)messagesConfiguration.numericArgumentValueNotPositive) && Intrinsics.areEqual((Object)this.depositAmountInput, (Object)messagesConfiguration.depositAmountInput) && Intrinsics.areEqual((Object)this.withdrawAmountInput, (Object)messagesConfiguration.withdrawAmountInput) && Intrinsics.areEqual((Object)this.clanInfo, (Object)messagesConfiguration.clanInfo) && Intrinsics.areEqual((Object)this.playerInfo, (Object)messagesConfiguration.playerInfo) && Intrinsics.areEqual((Object)this.playerInfoNotInClan, (Object)messagesConfiguration.playerInfoNotInClan) && Intrinsics.areEqual((Object)this.topClansByExperience, (Object)messagesConfiguration.topClansByExperience) && Intrinsics.areEqual((Object)this.topClansByRating, (Object)messagesConfiguration.topClansByRating) && Intrinsics.areEqual((Object)this.warQueryReminderPlayer, (Object)messagesConfiguration.warQueryReminderPlayer) && Intrinsics.areEqual((Object)this.warQueryReminderWarrior, (Object)messagesConfiguration.warQueryReminderWarrior) && Intrinsics.areEqual((Object)this.warQuerySent, (Object)messagesConfiguration.warQuerySent) && Intrinsics.areEqual((Object)this.warQueryRejected, (Object)messagesConfiguration.warQueryRejected) && Intrinsics.areEqual((Object)this.warBroadcastStarted, (Object)messagesConfiguration.warBroadcastStarted) && Intrinsics.areEqual((Object)this.warYourTeamToggledReady, (Object)messagesConfiguration.warYourTeamToggledReady) && Intrinsics.areEqual((Object)this.warYourTeamToggledNotReady, (Object)messagesConfiguration.warYourTeamToggledNotReady) && Intrinsics.areEqual((Object)this.warYourTeamAlreadyReady, (Object)messagesConfiguration.warYourTeamAlreadyReady) && Intrinsics.areEqual((Object)this.warYourTeamAlreadyNotReady, (Object)messagesConfiguration.warYourTeamAlreadyNotReady) && Intrinsics.areEqual((Object)this.warMatchmakingYouCannotJustInLastSeconds, (Object)messagesConfiguration.warMatchmakingYouCannotJustInLastSeconds) && Intrinsics.areEqual((Object)this.warRewardGiven, (Object)messagesConfiguration.warRewardGiven) && Intrinsics.areEqual((Object)this.warRewardNotGiven, (Object)messagesConfiguration.warRewardNotGiven) && Intrinsics.areEqual((Object)this.warWinTitle, (Object)messagesConfiguration.warWinTitle) && Intrinsics.areEqual((Object)this.warLoseTitle, (Object)messagesConfiguration.warLoseTitle) && Intrinsics.areEqual((Object)this.warTimeoutTitle, (Object)messagesConfiguration.warTimeoutTitle) && Intrinsics.areEqual((Object)this.warTimeoutMessages, (Object)messagesConfiguration.warTimeoutMessages) && Intrinsics.areEqual((Object)this.warJoinReminder, (Object)messagesConfiguration.warJoinReminder) && Intrinsics.areEqual((Object)this.warSpectatorStartSender, (Object)messagesConfiguration.warSpectatorStartSender) && Intrinsics.areEqual((Object)this.warSpectatorStartMembers, (Object)messagesConfiguration.warSpectatorStartMembers) && Intrinsics.areEqual((Object)this.warSpectatorStop, (Object)messagesConfiguration.warSpectatorStop) && Intrinsics.areEqual((Object)this.warSpectatorWarEnded, (Object)messagesConfiguration.warSpectatorWarEnded);
    }
    
    public MessagesConfiguration() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, 1048575, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0007
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0019
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010	\u001a\u00020\u0005\u0012\b\b\u0002\u0010
                                                       \u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J	\u0010 \u001a\u00020\u0005H\u00c6\u0003J	\u0010!\u001a\u00020\u0005H\u00c6\u0003J	\u0010"\u001a\u00020\u0005H\u00c6\u0003J	\u0010#\u001a\u00020\u0005H\u00c6\u0003J	\u0010$\u001a\u00020\u0005H\u00c6\u0003J	\u0010%\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u00c6\u0003Jo\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                       \u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010+\u001a\u00020\u0003H\u00d6\u0001J	\u0010,\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010
                                                       \u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001b\u0010\u0015R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-""" }, d2 = { "Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByExperience;", "", "pageSize", "", "template", "", "line", "noCallerClanLine", "previousPage", "noPreviousPage", "nextPage", "noNextPage", "factions", "", "Lru/elementcraft/clans/model/Faction;", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getPageSize", "()I", "getTemplate", "()Ljava/lang/String;", "getLine", "getNoCallerClanLine", "getPreviousPage", "getNoPreviousPage", "getNextPage", "getNoNextPage", "getFactions", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
    public static final class TopClansByExperience
    {
        private final int pageSize;
        @NotNull
        private final String template;
        @NotNull
        private final String line;
        @NotNull
        private final String noCallerClanLine;
        @NotNull
        private final String previousPage;
        @NotNull
        private final String noPreviousPage;
        @NotNull
        private final String nextPage;
        @NotNull
        private final String noNextPage;
        @NotNull
        private final Map<Faction, ComponentWrapper> factions;
        
        public TopClansByExperience(final int pageSize, @NotNull final String template, @NotNull final String line, @NotNull final String noCallerClanLine, @NotNull final String previousPage, @NotNull final String noPreviousPage, @NotNull final String nextPage, @NotNull final String noNextPage, @NotNull final Map<Faction, ComponentWrapper> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)line, "line");
            Intrinsics.checkNotNullParameter((Object)noCallerClanLine, "noCallerClanLine");
            Intrinsics.checkNotNullParameter((Object)previousPage, "previousPage");
            Intrinsics.checkNotNullParameter((Object)noPreviousPage, "noPreviousPage");
            Intrinsics.checkNotNullParameter((Object)nextPage, "nextPage");
            Intrinsics.checkNotNullParameter((Object)noNextPage, "noNextPage");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            this.pageSize = pageSize;
            this.template = template;
            this.line = line;
            this.noCallerClanLine = noCallerClanLine;
            this.previousPage = previousPage;
            this.noPreviousPage = noPreviousPage;
            this.nextPage = nextPage;
            this.noNextPage = noNextPage;
            this.factions = factions;
        }
        
        public final int getPageSize() {
            return this.pageSize;
        }
        
        @NotNull
        public final String getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final String getLine() {
            return this.line;
        }
        
        @NotNull
        public final String getNoCallerClanLine() {
            return this.noCallerClanLine;
        }
        
        @NotNull
        public final String getPreviousPage() {
            return this.previousPage;
        }
        
        @NotNull
        public final String getNoPreviousPage() {
            return this.noPreviousPage;
        }
        
        @NotNull
        public final String getNextPage() {
            return this.nextPage;
        }
        
        @NotNull
        public final String getNoNextPage() {
            return this.noNextPage;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> getFactions() {
            return this.factions;
        }
        
        public final int component1() {
            return this.pageSize;
        }
        
        @NotNull
        public final String component2() {
            return this.template;
        }
        
        @NotNull
        public final String component3() {
            return this.line;
        }
        
        @NotNull
        public final String component4() {
            return this.noCallerClanLine;
        }
        
        @NotNull
        public final String component5() {
            return this.previousPage;
        }
        
        @NotNull
        public final String component6() {
            return this.noPreviousPage;
        }
        
        @NotNull
        public final String component7() {
            return this.nextPage;
        }
        
        @NotNull
        public final String component8() {
            return this.noNextPage;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> component9() {
            return this.factions;
        }
        
        @NotNull
        public final TopClansByExperience copy(final int pageSize, @NotNull final String template, @NotNull final String line, @NotNull final String noCallerClanLine, @NotNull final String previousPage, @NotNull final String noPreviousPage, @NotNull final String nextPage, @NotNull final String noNextPage, @NotNull final Map<Faction, ComponentWrapper> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)line, "line");
            Intrinsics.checkNotNullParameter((Object)noCallerClanLine, "noCallerClanLine");
            Intrinsics.checkNotNullParameter((Object)previousPage, "previousPage");
            Intrinsics.checkNotNullParameter((Object)noPreviousPage, "noPreviousPage");
            Intrinsics.checkNotNullParameter((Object)nextPage, "nextPage");
            Intrinsics.checkNotNullParameter((Object)noNextPage, "noNextPage");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            return new TopClansByExperience(pageSize, template, line, noCallerClanLine, previousPage, noPreviousPage, nextPage, noNextPage, factions);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "TopClansByExperience(pageSize=" + this.pageSize + ", template=" + this.template + ", line=" + this.line + ", noCallerClanLine=" + this.noCallerClanLine + ", previousPage=" + this.previousPage + ", noPreviousPage=" + this.noPreviousPage + ", nextPage=" + this.nextPage + ", noNextPage=" + this.noNextPage + ", factions=" + this.factions;
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.pageSize);
            result = result * 31 + this.template.hashCode();
            result = result * 31 + this.line.hashCode();
            result = result * 31 + this.noCallerClanLine.hashCode();
            result = result * 31 + this.previousPage.hashCode();
            result = result * 31 + this.noPreviousPage.hashCode();
            result = result * 31 + this.nextPage.hashCode();
            result = result * 31 + this.noNextPage.hashCode();
            result = result * 31 + this.factions.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopClansByExperience)) {
                return false;
            }
            final TopClansByExperience topClansByExperience = (TopClansByExperience)other;
            return this.pageSize == topClansByExperience.pageSize && Intrinsics.areEqual((Object)this.template, (Object)topClansByExperience.template) && Intrinsics.areEqual((Object)this.line, (Object)topClansByExperience.line) && Intrinsics.areEqual((Object)this.noCallerClanLine, (Object)topClansByExperience.noCallerClanLine) && Intrinsics.areEqual((Object)this.previousPage, (Object)topClansByExperience.previousPage) && Intrinsics.areEqual((Object)this.noPreviousPage, (Object)topClansByExperience.noPreviousPage) && Intrinsics.areEqual((Object)this.nextPage, (Object)topClansByExperience.nextPage) && Intrinsics.areEqual((Object)this.noNextPage, (Object)topClansByExperience.noNextPage) && Intrinsics.areEqual((Object)this.factions, (Object)topClansByExperience.factions);
        }
        
        public TopClansByExperience() {
            this(0, null, null, null, null, null, null, null, null, 511, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0007
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0019
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010	\u001a\u00020\u0005\u0012\b\b\u0002\u0010
                                                       \u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011J	\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J	\u0010 \u001a\u00020\u0005H\u00c6\u0003J	\u0010!\u001a\u00020\u0005H\u00c6\u0003J	\u0010"\u001a\u00020\u0005H\u00c6\u0003J	\u0010#\u001a\u00020\u0005H\u00c6\u0003J	\u0010$\u001a\u00020\u0005H\u00c6\u0003J	\u0010%\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u00c6\u0003Jo\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010	\u001a\u00020\u00052\b\b\u0002\u0010
                                                       \u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u00c6\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010+\u001a\u00020\u0003H\u00d6\u0001J	\u0010,\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010	\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010
                                                       \u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001b\u0010\u0015R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b
                                                       \u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-""" }, d2 = { "Lru/elementcraft/clans/configuration/MessagesConfiguration$TopClansByRating;", "", "pageSize", "", "template", "", "line", "noCallerClanLine", "previousPage", "noPreviousPage", "nextPage", "noNextPage", "factions", "", "Lru/elementcraft/clans/model/Faction;", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getPageSize", "()I", "getTemplate", "()Ljava/lang/String;", "getLine", "getNoCallerClanLine", "getPreviousPage", "getNoPreviousPage", "getNextPage", "getNoNextPage", "getFactions", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
    public static final class TopClansByRating
    {
        private final int pageSize;
        @NotNull
        private final String template;
        @NotNull
        private final String line;
        @NotNull
        private final String noCallerClanLine;
        @NotNull
        private final String previousPage;
        @NotNull
        private final String noPreviousPage;
        @NotNull
        private final String nextPage;
        @NotNull
        private final String noNextPage;
        @NotNull
        private final Map<Faction, ComponentWrapper> factions;
        
        public TopClansByRating(final int pageSize, @NotNull final String template, @NotNull final String line, @NotNull final String noCallerClanLine, @NotNull final String previousPage, @NotNull final String noPreviousPage, @NotNull final String nextPage, @NotNull final String noNextPage, @NotNull final Map<Faction, ComponentWrapper> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)line, "line");
            Intrinsics.checkNotNullParameter((Object)noCallerClanLine, "noCallerClanLine");
            Intrinsics.checkNotNullParameter((Object)previousPage, "previousPage");
            Intrinsics.checkNotNullParameter((Object)noPreviousPage, "noPreviousPage");
            Intrinsics.checkNotNullParameter((Object)nextPage, "nextPage");
            Intrinsics.checkNotNullParameter((Object)noNextPage, "noNextPage");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            this.pageSize = pageSize;
            this.template = template;
            this.line = line;
            this.noCallerClanLine = noCallerClanLine;
            this.previousPage = previousPage;
            this.noPreviousPage = noPreviousPage;
            this.nextPage = nextPage;
            this.noNextPage = noNextPage;
            this.factions = factions;
        }
        
        public final int getPageSize() {
            return this.pageSize;
        }
        
        @NotNull
        public final String getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final String getLine() {
            return this.line;
        }
        
        @NotNull
        public final String getNoCallerClanLine() {
            return this.noCallerClanLine;
        }
        
        @NotNull
        public final String getPreviousPage() {
            return this.previousPage;
        }
        
        @NotNull
        public final String getNoPreviousPage() {
            return this.noPreviousPage;
        }
        
        @NotNull
        public final String getNextPage() {
            return this.nextPage;
        }
        
        @NotNull
        public final String getNoNextPage() {
            return this.noNextPage;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> getFactions() {
            return this.factions;
        }
        
        public final int component1() {
            return this.pageSize;
        }
        
        @NotNull
        public final String component2() {
            return this.template;
        }
        
        @NotNull
        public final String component3() {
            return this.line;
        }
        
        @NotNull
        public final String component4() {
            return this.noCallerClanLine;
        }
        
        @NotNull
        public final String component5() {
            return this.previousPage;
        }
        
        @NotNull
        public final String component6() {
            return this.noPreviousPage;
        }
        
        @NotNull
        public final String component7() {
            return this.nextPage;
        }
        
        @NotNull
        public final String component8() {
            return this.noNextPage;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> component9() {
            return this.factions;
        }
        
        @NotNull
        public final TopClansByRating copy(final int pageSize, @NotNull final String template, @NotNull final String line, @NotNull final String noCallerClanLine, @NotNull final String previousPage, @NotNull final String noPreviousPage, @NotNull final String nextPage, @NotNull final String noNextPage, @NotNull final Map<Faction, ComponentWrapper> factions) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)line, "line");
            Intrinsics.checkNotNullParameter((Object)noCallerClanLine, "noCallerClanLine");
            Intrinsics.checkNotNullParameter((Object)previousPage, "previousPage");
            Intrinsics.checkNotNullParameter((Object)noPreviousPage, "noPreviousPage");
            Intrinsics.checkNotNullParameter((Object)nextPage, "nextPage");
            Intrinsics.checkNotNullParameter((Object)noNextPage, "noNextPage");
            Intrinsics.checkNotNullParameter((Object)factions, "factions");
            return new TopClansByRating(pageSize, template, line, noCallerClanLine, previousPage, noPreviousPage, nextPage, noNextPage, factions);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "TopClansByRating(pageSize=" + this.pageSize + ", template=" + this.template + ", line=" + this.line + ", noCallerClanLine=" + this.noCallerClanLine + ", previousPage=" + this.previousPage + ", noPreviousPage=" + this.noPreviousPage + ", nextPage=" + this.nextPage + ", noNextPage=" + this.noNextPage + ", factions=" + this.factions;
        }
        
        @Override
        public int hashCode() {
            int result = Integer.hashCode(this.pageSize);
            result = result * 31 + this.template.hashCode();
            result = result * 31 + this.line.hashCode();
            result = result * 31 + this.noCallerClanLine.hashCode();
            result = result * 31 + this.previousPage.hashCode();
            result = result * 31 + this.noPreviousPage.hashCode();
            result = result * 31 + this.nextPage.hashCode();
            result = result * 31 + this.noNextPage.hashCode();
            result = result * 31 + this.factions.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TopClansByRating)) {
                return false;
            }
            final TopClansByRating topClansByRating = (TopClansByRating)other;
            return this.pageSize == topClansByRating.pageSize && Intrinsics.areEqual((Object)this.template, (Object)topClansByRating.template) && Intrinsics.areEqual((Object)this.line, (Object)topClansByRating.line) && Intrinsics.areEqual((Object)this.noCallerClanLine, (Object)topClansByRating.noCallerClanLine) && Intrinsics.areEqual((Object)this.previousPage, (Object)topClansByRating.previousPage) && Intrinsics.areEqual((Object)this.noPreviousPage, (Object)topClansByRating.noPreviousPage) && Intrinsics.areEqual((Object)this.nextPage, (Object)topClansByRating.nextPage) && Intrinsics.areEqual((Object)this.noNextPage, (Object)topClansByRating.noNextPage) && Intrinsics.areEqual((Object)this.factions, (Object)topClansByRating.factions);
        }
        
        public TopClansByRating() {
            this(0, null, null, null, null, null, null, null, null, 511, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00005
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0017
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0003\b\u0086\u0001
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\b\b\u0002\u0010
                                                       \u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u001b\u0012\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\b\b\u0002\u0010"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0003\u0012\b\b\u0002\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0003\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0003\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0003\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u00020\u0003\u0012\b\b\u0002\u00101\u001a\u00020\u0003\u0012\b\b\u0002\u00102\u001a\u00020\u0003\u0012\b\b\u0002\u00103\u001a\u00020\u0003\u0012\b\b\u0002\u00104\u001a\u00020\u0003\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0003\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003¢\u0006\u0004\b9\u0010:J	\u0010p\u001a\u00020\u0003H\u00c6\u0003J	\u0010q\u001a\u00020\u0003H\u00c6\u0003J	\u0010r\u001a\u00020\u0003H\u00c6\u0003J	\u0010s\u001a\u00020\u0003H\u00c6\u0003J	\u0010t\u001a\u00020\u0003H\u00c6\u0003J	\u0010u\u001a\u00020\u0003H\u00c6\u0003J	\u0010v\u001a\u00020\u0003H\u00c6\u0003J	\u0010w\u001a\u00020\u0003H\u00c6\u0003J	\u0010x\u001a\u00020\u0003H\u00c6\u0003J	\u0010y\u001a\u00020\u0003H\u00c6\u0003J	\u0010z\u001a\u00020\u0003H\u00c6\u0003J	\u0010{\u001a\u00020\u0003H\u00c6\u0003J	\u0010|\u001a\u00020\u0003H\u00c6\u0003J	\u0010}\u001a\u00020\u0003H\u00c6\u0003J	\u0010~\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u007f\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0080\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0081\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0082\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0083\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0084\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0085\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0086\u0001\u001a\u00020\u0003H\u00c6\u0003J\u0016\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u001bH\u00c6\u0003J\u0016\u0010\u0088\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001bH\u00c6\u0003J
                                                       \u0010\u0089\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008a\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008b\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008c\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008d\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008e\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u008f\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0090\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0091\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0092\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0093\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0094\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0095\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0096\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0097\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0098\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u0099\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009a\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009b\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009c\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009d\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009e\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010\u009f\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010 \u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010¡\u0001\u001a\u00020\u0003H\u00c6\u0003J
                                                       \u0010¢\u0001\u001a\u00020\u0003H\u00c6\u0003J \u0004\u0010£\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\b\b\u0002\u0010
                                                       \u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u001b2\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u00032\b\b\u0002\u0010/\u001a\u00020\u00032\b\b\u0002\u00100\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u00020\u00032\b\b\u0002\u00102\u001a\u00020\u00032\b\b\u0002\u00103\u001a\u00020\u00032\b\b\u0002\u00104\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u00106\u001a\u00020\u00032\b\b\u0002\u00107\u001a\u00020\u00032\b\b\u0002\u00108\u001a\u00020\u0003H\u00c6\u0001J\u0016\u0010¤\u0001\u001a\u00030¥\u00012	\u0010¦\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010§\u0001\u001a\u00030¨\u0001H\u00d6\u0001J
                                                       \u0010©\u0001\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b=\u0010<R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b>\u0010<R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b?\u0010<R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b@\u0010<R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bA\u0010<R\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bB\u0010<R\u0011\u0010
                                                       \u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bC\u0010<R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bD\u0010<R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bE\u0010<R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bF\u0010<R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bG\u0010<R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bH\u0010<R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bI\u0010<R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bJ\u0010<R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bK\u0010<R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bL\u0010<R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bM\u0010<R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bN\u0010<R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bO\u0010<R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bP\u0010<R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bQ\u0010<R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bR\u0010<R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b
                                                       \u0000\u001a\u0004\bS\u0010TR\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b
                                                       \u0000\u001a\u0004\bU\u0010TR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bV\u0010<R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bW\u0010<R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bX\u0010<R\u0011\u0010"\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bY\u0010<R\u0011\u0010#\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bZ\u0010<R\u0011\u0010$\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b[\u0010<R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\\u0010<R\u0011\u0010&\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b]\u0010<R\u0011\u0010'\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b^\u0010<R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b_\u0010<R\u0011\u0010)\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b`\u0010<R\u0011\u0010*\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\ba\u0010<R\u0011\u0010+\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bb\u0010<R\u0011\u0010,\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bc\u0010<R\u0011\u0010-\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bd\u0010<R\u0011\u0010.\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\be\u0010<R\u0011\u0010/\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bf\u0010<R\u0011\u00100\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bg\u0010<R\u0011\u00101\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bh\u0010<R\u0011\u00102\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bi\u0010<R\u0011\u00103\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bj\u0010<R\u0011\u00104\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bk\u0010<R\u0011\u00105\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bl\u0010<R\u0011\u00106\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bm\u0010<R\u0011\u00107\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bn\u0010<R\u0011\u00108\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\bo\u0010<¨\u0006ª\u0001""" }, d2 = { "Lru/elementcraft/clans/configuration/MessagesConfiguration$Errors;", "", "callerCannotRunThisCommandNow", "", "callerInClan", "unknownError", "leaderCannotLeaveClan", "clanHomeForbiddenInThisWorld", "callerIsTargetHimself", "callerIsTargetSelfClan", "callerNotInClan", "clanBankLimitExceeded", "inviteCooldown", "clanChatCooldown", "broadcastCooldown", "recallCooldown", "noClanHome", "noSuchClan", "noSuchInvitation", "notEnoughClanBankVaultBalance", "notEnoughVaultBalance", "notEnoughPlayerPointsBalance", "targetInClan", "targetNotInCallerClan", "vaultEconomyError", "callerClanIsOnMaxLevel", "noPermission", "", "Lru/elementcraft/clans/model/MemberPermission;", "noClanFeature", "Lru/elementcraft/clans/model/ClanFeature;", "teleportationAborted", "callerIsMuted", "callerNotHasItem", "targetAlreadyMuted", "targetNotMuted", "targetRoleIsTooHigh", "functionNotImplemented", "callerInDuel", "callerInCombat", "callerAlreadyUsedRecall", "noClanWithSuchId", "warNotActive", "noSuchClanWarQuery", "warAlreadyActive", "callerNotWarMember", "callerIsWarMember", "warArenaNotReady", "callerClanWarTeamIsTooSmall", "callerClanNotWarMember", "warOperationUnsupportedNow", "callerClanAlreadySentQuery", "clanWarTargetClanHasTooFewOnlineWarriors", "clanWarQueryCooldown", "noRecallPresent", "recallCallerIsOffline", "noBukkitPermission", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallerCannotRunThisCommandNow", "()Ljava/lang/String;", "getCallerInClan", "getUnknownError", "getLeaderCannotLeaveClan", "getClanHomeForbiddenInThisWorld", "getCallerIsTargetHimself", "getCallerIsTargetSelfClan", "getCallerNotInClan", "getClanBankLimitExceeded", "getInviteCooldown", "getClanChatCooldown", "getBroadcastCooldown", "getRecallCooldown", "getNoClanHome", "getNoSuchClan", "getNoSuchInvitation", "getNotEnoughClanBankVaultBalance", "getNotEnoughVaultBalance", "getNotEnoughPlayerPointsBalance", "getTargetInClan", "getTargetNotInCallerClan", "getVaultEconomyError", "getCallerClanIsOnMaxLevel", "getNoPermission", "()Ljava/util/Map;", "getNoClanFeature", "getTeleportationAborted", "getCallerIsMuted", "getCallerNotHasItem", "getTargetAlreadyMuted", "getTargetNotMuted", "getTargetRoleIsTooHigh", "getFunctionNotImplemented", "getCallerInDuel", "getCallerInCombat", "getCallerAlreadyUsedRecall", "getNoClanWithSuchId", "getWarNotActive", "getNoSuchClanWarQuery", "getWarAlreadyActive", "getCallerNotWarMember", "getCallerIsWarMember", "getWarArenaNotReady", "getCallerClanWarTeamIsTooSmall", "getCallerClanNotWarMember", "getWarOperationUnsupportedNow", "getCallerClanAlreadySentQuery", "getClanWarTargetClanHasTooFewOnlineWarriors", "getClanWarQueryCooldown", "getNoRecallPresent", "getRecallCallerIsOffline", "getNoBukkitPermission", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "copy", "equals", "", "other", "hashCode", "", "toString", "element-clans" })
    public static final class Errors
    {
        @NotNull
        private final String callerCannotRunThisCommandNow;
        @NotNull
        private final String callerInClan;
        @NotNull
        private final String unknownError;
        @NotNull
        private final String leaderCannotLeaveClan;
        @NotNull
        private final String clanHomeForbiddenInThisWorld;
        @NotNull
        private final String callerIsTargetHimself;
        @NotNull
        private final String callerIsTargetSelfClan;
        @NotNull
        private final String callerNotInClan;
        @NotNull
        private final String clanBankLimitExceeded;
        @NotNull
        private final String inviteCooldown;
        @NotNull
        private final String clanChatCooldown;
        @NotNull
        private final String broadcastCooldown;
        @NotNull
        private final String recallCooldown;
        @NotNull
        private final String noClanHome;
        @NotNull
        private final String noSuchClan;
        @NotNull
        private final String noSuchInvitation;
        @NotNull
        private final String notEnoughClanBankVaultBalance;
        @NotNull
        private final String notEnoughVaultBalance;
        @NotNull
        private final String notEnoughPlayerPointsBalance;
        @NotNull
        private final String targetInClan;
        @NotNull
        private final String targetNotInCallerClan;
        @NotNull
        private final String vaultEconomyError;
        @NotNull
        private final String callerClanIsOnMaxLevel;
        @NotNull
        private final Map<MemberPermission, String> noPermission;
        @NotNull
        private final Map<ClanFeature, String> noClanFeature;
        @NotNull
        private final String teleportationAborted;
        @NotNull
        private final String callerIsMuted;
        @NotNull
        private final String callerNotHasItem;
        @NotNull
        private final String targetAlreadyMuted;
        @NotNull
        private final String targetNotMuted;
        @NotNull
        private final String targetRoleIsTooHigh;
        @NotNull
        private final String functionNotImplemented;
        @NotNull
        private final String callerInDuel;
        @NotNull
        private final String callerInCombat;
        @NotNull
        private final String callerAlreadyUsedRecall;
        @NotNull
        private final String noClanWithSuchId;
        @NotNull
        private final String warNotActive;
        @NotNull
        private final String noSuchClanWarQuery;
        @NotNull
        private final String warAlreadyActive;
        @NotNull
        private final String callerNotWarMember;
        @NotNull
        private final String callerIsWarMember;
        @NotNull
        private final String warArenaNotReady;
        @NotNull
        private final String callerClanWarTeamIsTooSmall;
        @NotNull
        private final String callerClanNotWarMember;
        @NotNull
        private final String warOperationUnsupportedNow;
        @NotNull
        private final String callerClanAlreadySentQuery;
        @NotNull
        private final String clanWarTargetClanHasTooFewOnlineWarriors;
        @NotNull
        private final String clanWarQueryCooldown;
        @NotNull
        private final String noRecallPresent;
        @NotNull
        private final String recallCallerIsOffline;
        @NotNull
        private final String noBukkitPermission;
        
        public Errors(@NotNull final String callerCannotRunThisCommandNow, @NotNull final String callerInClan, @NotNull final String unknownError, @NotNull final String leaderCannotLeaveClan, @NotNull final String clanHomeForbiddenInThisWorld, @NotNull final String callerIsTargetHimself, @NotNull final String callerIsTargetSelfClan, @NotNull final String callerNotInClan, @NotNull final String clanBankLimitExceeded, @NotNull final String inviteCooldown, @NotNull final String clanChatCooldown, @NotNull final String broadcastCooldown, @NotNull final String recallCooldown, @NotNull final String noClanHome, @NotNull final String noSuchClan, @NotNull final String noSuchInvitation, @NotNull final String notEnoughClanBankVaultBalance, @NotNull final String notEnoughVaultBalance, @NotNull final String notEnoughPlayerPointsBalance, @NotNull final String targetInClan, @NotNull final String targetNotInCallerClan, @NotNull final String vaultEconomyError, @NotNull final String callerClanIsOnMaxLevel, @NotNull final Map<MemberPermission, String> noPermission, @NotNull final Map<ClanFeature, String> noClanFeature, @NotNull final String teleportationAborted, @NotNull final String callerIsMuted, @NotNull final String callerNotHasItem, @NotNull final String targetAlreadyMuted, @NotNull final String targetNotMuted, @NotNull final String targetRoleIsTooHigh, @NotNull final String functionNotImplemented, @NotNull final String callerInDuel, @NotNull final String callerInCombat, @NotNull final String callerAlreadyUsedRecall, @NotNull final String noClanWithSuchId, @NotNull final String warNotActive, @NotNull final String noSuchClanWarQuery, @NotNull final String warAlreadyActive, @NotNull final String callerNotWarMember, @NotNull final String callerIsWarMember, @NotNull final String warArenaNotReady, @NotNull final String callerClanWarTeamIsTooSmall, @NotNull final String callerClanNotWarMember, @NotNull final String warOperationUnsupportedNow, @NotNull final String callerClanAlreadySentQuery, @NotNull final String clanWarTargetClanHasTooFewOnlineWarriors, @NotNull final String clanWarQueryCooldown, @NotNull final String noRecallPresent, @NotNull final String recallCallerIsOffline, @NotNull final String noBukkitPermission) {
            Intrinsics.checkNotNullParameter((Object)callerCannotRunThisCommandNow, "callerCannotRunThisCommandNow");
            Intrinsics.checkNotNullParameter((Object)callerInClan, "callerInClan");
            Intrinsics.checkNotNullParameter((Object)unknownError, "unknownError");
            Intrinsics.checkNotNullParameter((Object)leaderCannotLeaveClan, "leaderCannotLeaveClan");
            Intrinsics.checkNotNullParameter((Object)clanHomeForbiddenInThisWorld, "clanHomeForbiddenInThisWorld");
            Intrinsics.checkNotNullParameter((Object)callerIsTargetHimself, "callerIsTargetHimself");
            Intrinsics.checkNotNullParameter((Object)callerIsTargetSelfClan, "callerIsTargetSelfClan");
            Intrinsics.checkNotNullParameter((Object)callerNotInClan, "callerNotInClan");
            Intrinsics.checkNotNullParameter((Object)clanBankLimitExceeded, "clanBankLimitExceeded");
            Intrinsics.checkNotNullParameter((Object)inviteCooldown, "inviteCooldown");
            Intrinsics.checkNotNullParameter((Object)clanChatCooldown, "clanChatCooldown");
            Intrinsics.checkNotNullParameter((Object)broadcastCooldown, "broadcastCooldown");
            Intrinsics.checkNotNullParameter((Object)recallCooldown, "recallCooldown");
            Intrinsics.checkNotNullParameter((Object)noClanHome, "noClanHome");
            Intrinsics.checkNotNullParameter((Object)noSuchClan, "noSuchClan");
            Intrinsics.checkNotNullParameter((Object)noSuchInvitation, "noSuchInvitation");
            Intrinsics.checkNotNullParameter((Object)notEnoughClanBankVaultBalance, "notEnoughClanBankVaultBalance");
            Intrinsics.checkNotNullParameter((Object)notEnoughVaultBalance, "notEnoughVaultBalance");
            Intrinsics.checkNotNullParameter((Object)notEnoughPlayerPointsBalance, "notEnoughPlayerPointsBalance");
            Intrinsics.checkNotNullParameter((Object)targetInClan, "targetInClan");
            Intrinsics.checkNotNullParameter((Object)targetNotInCallerClan, "targetNotInCallerClan");
            Intrinsics.checkNotNullParameter((Object)vaultEconomyError, "vaultEconomyError");
            Intrinsics.checkNotNullParameter((Object)callerClanIsOnMaxLevel, "callerClanIsOnMaxLevel");
            Intrinsics.checkNotNullParameter((Object)noPermission, "noPermission");
            Intrinsics.checkNotNullParameter((Object)noClanFeature, "noClanFeature");
            Intrinsics.checkNotNullParameter((Object)teleportationAborted, "teleportationAborted");
            Intrinsics.checkNotNullParameter((Object)callerIsMuted, "callerIsMuted");
            Intrinsics.checkNotNullParameter((Object)callerNotHasItem, "callerNotHasItem");
            Intrinsics.checkNotNullParameter((Object)targetAlreadyMuted, "targetAlreadyMuted");
            Intrinsics.checkNotNullParameter((Object)targetNotMuted, "targetNotMuted");
            Intrinsics.checkNotNullParameter((Object)targetRoleIsTooHigh, "targetRoleIsTooHigh");
            Intrinsics.checkNotNullParameter((Object)functionNotImplemented, "functionNotImplemented");
            Intrinsics.checkNotNullParameter((Object)callerInDuel, "callerInDuel");
            Intrinsics.checkNotNullParameter((Object)callerInCombat, "callerInCombat");
            Intrinsics.checkNotNullParameter((Object)callerAlreadyUsedRecall, "callerAlreadyUsedRecall");
            Intrinsics.checkNotNullParameter((Object)noClanWithSuchId, "noClanWithSuchId");
            Intrinsics.checkNotNullParameter((Object)warNotActive, "warNotActive");
            Intrinsics.checkNotNullParameter((Object)noSuchClanWarQuery, "noSuchClanWarQuery");
            Intrinsics.checkNotNullParameter((Object)warAlreadyActive, "warAlreadyActive");
            Intrinsics.checkNotNullParameter((Object)callerNotWarMember, "callerNotWarMember");
            Intrinsics.checkNotNullParameter((Object)callerIsWarMember, "callerIsWarMember");
            Intrinsics.checkNotNullParameter((Object)warArenaNotReady, "warArenaNotReady");
            Intrinsics.checkNotNullParameter((Object)callerClanWarTeamIsTooSmall, "callerClanWarTeamIsTooSmall");
            Intrinsics.checkNotNullParameter((Object)callerClanNotWarMember, "callerClanNotWarMember");
            Intrinsics.checkNotNullParameter((Object)warOperationUnsupportedNow, "warOperationUnsupportedNow");
            Intrinsics.checkNotNullParameter((Object)callerClanAlreadySentQuery, "callerClanAlreadySentQuery");
            Intrinsics.checkNotNullParameter((Object)clanWarTargetClanHasTooFewOnlineWarriors, "clanWarTargetClanHasTooFewOnlineWarriors");
            Intrinsics.checkNotNullParameter((Object)clanWarQueryCooldown, "clanWarQueryCooldown");
            Intrinsics.checkNotNullParameter((Object)noRecallPresent, "noRecallPresent");
            Intrinsics.checkNotNullParameter((Object)recallCallerIsOffline, "recallCallerIsOffline");
            Intrinsics.checkNotNullParameter((Object)noBukkitPermission, "noBukkitPermission");
            this.callerCannotRunThisCommandNow = callerCannotRunThisCommandNow;
            this.callerInClan = callerInClan;
            this.unknownError = unknownError;
            this.leaderCannotLeaveClan = leaderCannotLeaveClan;
            this.clanHomeForbiddenInThisWorld = clanHomeForbiddenInThisWorld;
            this.callerIsTargetHimself = callerIsTargetHimself;
            this.callerIsTargetSelfClan = callerIsTargetSelfClan;
            this.callerNotInClan = callerNotInClan;
            this.clanBankLimitExceeded = clanBankLimitExceeded;
            this.inviteCooldown = inviteCooldown;
            this.clanChatCooldown = clanChatCooldown;
            this.broadcastCooldown = broadcastCooldown;
            this.recallCooldown = recallCooldown;
            this.noClanHome = noClanHome;
            this.noSuchClan = noSuchClan;
            this.noSuchInvitation = noSuchInvitation;
            this.notEnoughClanBankVaultBalance = notEnoughClanBankVaultBalance;
            this.notEnoughVaultBalance = notEnoughVaultBalance;
            this.notEnoughPlayerPointsBalance = notEnoughPlayerPointsBalance;
            this.targetInClan = targetInClan;
            this.targetNotInCallerClan = targetNotInCallerClan;
            this.vaultEconomyError = vaultEconomyError;
            this.callerClanIsOnMaxLevel = callerClanIsOnMaxLevel;
            this.noPermission = noPermission;
            this.noClanFeature = noClanFeature;
            this.teleportationAborted = teleportationAborted;
            this.callerIsMuted = callerIsMuted;
            this.callerNotHasItem = callerNotHasItem;
            this.targetAlreadyMuted = targetAlreadyMuted;
            this.targetNotMuted = targetNotMuted;
            this.targetRoleIsTooHigh = targetRoleIsTooHigh;
            this.functionNotImplemented = functionNotImplemented;
            this.callerInDuel = callerInDuel;
            this.callerInCombat = callerInCombat;
            this.callerAlreadyUsedRecall = callerAlreadyUsedRecall;
            this.noClanWithSuchId = noClanWithSuchId;
            this.warNotActive = warNotActive;
            this.noSuchClanWarQuery = noSuchClanWarQuery;
            this.warAlreadyActive = warAlreadyActive;
            this.callerNotWarMember = callerNotWarMember;
            this.callerIsWarMember = callerIsWarMember;
            this.warArenaNotReady = warArenaNotReady;
            this.callerClanWarTeamIsTooSmall = callerClanWarTeamIsTooSmall;
            this.callerClanNotWarMember = callerClanNotWarMember;
            this.warOperationUnsupportedNow = warOperationUnsupportedNow;
            this.callerClanAlreadySentQuery = callerClanAlreadySentQuery;
            this.clanWarTargetClanHasTooFewOnlineWarriors = clanWarTargetClanHasTooFewOnlineWarriors;
            this.clanWarQueryCooldown = clanWarQueryCooldown;
            this.noRecallPresent = noRecallPresent;
            this.recallCallerIsOffline = recallCallerIsOffline;
            this.noBukkitPermission = noBukkitPermission;
        }
        
        @NotNull
        public final String getCallerCannotRunThisCommandNow() {
            return this.callerCannotRunThisCommandNow;
        }
        
        @NotNull
        public final String getCallerInClan() {
            return this.callerInClan;
        }
        
        @NotNull
        public final String getUnknownError() {
            return this.unknownError;
        }
        
        @NotNull
        public final String getLeaderCannotLeaveClan() {
            return this.leaderCannotLeaveClan;
        }
        
        @NotNull
        public final String getClanHomeForbiddenInThisWorld() {
            return this.clanHomeForbiddenInThisWorld;
        }
        
        @NotNull
        public final String getCallerIsTargetHimself() {
            return this.callerIsTargetHimself;
        }
        
        @NotNull
        public final String getCallerIsTargetSelfClan() {
            return this.callerIsTargetSelfClan;
        }
        
        @NotNull
        public final String getCallerNotInClan() {
            return this.callerNotInClan;
        }
        
        @NotNull
        public final String getClanBankLimitExceeded() {
            return this.clanBankLimitExceeded;
        }
        
        @NotNull
        public final String getInviteCooldown() {
            return this.inviteCooldown;
        }
        
        @NotNull
        public final String getClanChatCooldown() {
            return this.clanChatCooldown;
        }
        
        @NotNull
        public final String getBroadcastCooldown() {
            return this.broadcastCooldown;
        }
        
        @NotNull
        public final String getRecallCooldown() {
            return this.recallCooldown;
        }
        
        @NotNull
        public final String getNoClanHome() {
            return this.noClanHome;
        }
        
        @NotNull
        public final String getNoSuchClan() {
            return this.noSuchClan;
        }
        
        @NotNull
        public final String getNoSuchInvitation() {
            return this.noSuchInvitation;
        }
        
        @NotNull
        public final String getNotEnoughClanBankVaultBalance() {
            return this.notEnoughClanBankVaultBalance;
        }
        
        @NotNull
        public final String getNotEnoughVaultBalance() {
            return this.notEnoughVaultBalance;
        }
        
        @NotNull
        public final String getNotEnoughPlayerPointsBalance() {
            return this.notEnoughPlayerPointsBalance;
        }
        
        @NotNull
        public final String getTargetInClan() {
            return this.targetInClan;
        }
        
        @NotNull
        public final String getTargetNotInCallerClan() {
            return this.targetNotInCallerClan;
        }
        
        @NotNull
        public final String getVaultEconomyError() {
            return this.vaultEconomyError;
        }
        
        @NotNull
        public final String getCallerClanIsOnMaxLevel() {
            return this.callerClanIsOnMaxLevel;
        }
        
        @NotNull
        public final Map<MemberPermission, String> getNoPermission() {
            return this.noPermission;
        }
        
        @NotNull
        public final Map<ClanFeature, String> getNoClanFeature() {
            return this.noClanFeature;
        }
        
        @NotNull
        public final String getTeleportationAborted() {
            return this.teleportationAborted;
        }
        
        @NotNull
        public final String getCallerIsMuted() {
            return this.callerIsMuted;
        }
        
        @NotNull
        public final String getCallerNotHasItem() {
            return this.callerNotHasItem;
        }
        
        @NotNull
        public final String getTargetAlreadyMuted() {
            return this.targetAlreadyMuted;
        }
        
        @NotNull
        public final String getTargetNotMuted() {
            return this.targetNotMuted;
        }
        
        @NotNull
        public final String getTargetRoleIsTooHigh() {
            return this.targetRoleIsTooHigh;
        }
        
        @NotNull
        public final String getFunctionNotImplemented() {
            return this.functionNotImplemented;
        }
        
        @NotNull
        public final String getCallerInDuel() {
            return this.callerInDuel;
        }
        
        @NotNull
        public final String getCallerInCombat() {
            return this.callerInCombat;
        }
        
        @NotNull
        public final String getCallerAlreadyUsedRecall() {
            return this.callerAlreadyUsedRecall;
        }
        
        @NotNull
        public final String getNoClanWithSuchId() {
            return this.noClanWithSuchId;
        }
        
        @NotNull
        public final String getWarNotActive() {
            return this.warNotActive;
        }
        
        @NotNull
        public final String getNoSuchClanWarQuery() {
            return this.noSuchClanWarQuery;
        }
        
        @NotNull
        public final String getWarAlreadyActive() {
            return this.warAlreadyActive;
        }
        
        @NotNull
        public final String getCallerNotWarMember() {
            return this.callerNotWarMember;
        }
        
        @NotNull
        public final String getCallerIsWarMember() {
            return this.callerIsWarMember;
        }
        
        @NotNull
        public final String getWarArenaNotReady() {
            return this.warArenaNotReady;
        }
        
        @NotNull
        public final String getCallerClanWarTeamIsTooSmall() {
            return this.callerClanWarTeamIsTooSmall;
        }
        
        @NotNull
        public final String getCallerClanNotWarMember() {
            return this.callerClanNotWarMember;
        }
        
        @NotNull
        public final String getWarOperationUnsupportedNow() {
            return this.warOperationUnsupportedNow;
        }
        
        @NotNull
        public final String getCallerClanAlreadySentQuery() {
            return this.callerClanAlreadySentQuery;
        }
        
        @NotNull
        public final String getClanWarTargetClanHasTooFewOnlineWarriors() {
            return this.clanWarTargetClanHasTooFewOnlineWarriors;
        }
        
        @NotNull
        public final String getClanWarQueryCooldown() {
            return this.clanWarQueryCooldown;
        }
        
        @NotNull
        public final String getNoRecallPresent() {
            return this.noRecallPresent;
        }
        
        @NotNull
        public final String getRecallCallerIsOffline() {
            return this.recallCallerIsOffline;
        }
        
        @NotNull
        public final String getNoBukkitPermission() {
            return this.noBukkitPermission;
        }
        
        @NotNull
        public final String component1() {
            return this.callerCannotRunThisCommandNow;
        }
        
        @NotNull
        public final String component2() {
            return this.callerInClan;
        }
        
        @NotNull
        public final String component3() {
            return this.unknownError;
        }
        
        @NotNull
        public final String component4() {
            return this.leaderCannotLeaveClan;
        }
        
        @NotNull
        public final String component5() {
            return this.clanHomeForbiddenInThisWorld;
        }
        
        @NotNull
        public final String component6() {
            return this.callerIsTargetHimself;
        }
        
        @NotNull
        public final String component7() {
            return this.callerIsTargetSelfClan;
        }
        
        @NotNull
        public final String component8() {
            return this.callerNotInClan;
        }
        
        @NotNull
        public final String component9() {
            return this.clanBankLimitExceeded;
        }
        
        @NotNull
        public final String component10() {
            return this.inviteCooldown;
        }
        
        @NotNull
        public final String component11() {
            return this.clanChatCooldown;
        }
        
        @NotNull
        public final String component12() {
            return this.broadcastCooldown;
        }
        
        @NotNull
        public final String component13() {
            return this.recallCooldown;
        }
        
        @NotNull
        public final String component14() {
            return this.noClanHome;
        }
        
        @NotNull
        public final String component15() {
            return this.noSuchClan;
        }
        
        @NotNull
        public final String component16() {
            return this.noSuchInvitation;
        }
        
        @NotNull
        public final String component17() {
            return this.notEnoughClanBankVaultBalance;
        }
        
        @NotNull
        public final String component18() {
            return this.notEnoughVaultBalance;
        }
        
        @NotNull
        public final String component19() {
            return this.notEnoughPlayerPointsBalance;
        }
        
        @NotNull
        public final String component20() {
            return this.targetInClan;
        }
        
        @NotNull
        public final String component21() {
            return this.targetNotInCallerClan;
        }
        
        @NotNull
        public final String component22() {
            return this.vaultEconomyError;
        }
        
        @NotNull
        public final String component23() {
            return this.callerClanIsOnMaxLevel;
        }
        
        @NotNull
        public final Map<MemberPermission, String> component24() {
            return this.noPermission;
        }
        
        @NotNull
        public final Map<ClanFeature, String> component25() {
            return this.noClanFeature;
        }
        
        @NotNull
        public final String component26() {
            return this.teleportationAborted;
        }
        
        @NotNull
        public final String component27() {
            return this.callerIsMuted;
        }
        
        @NotNull
        public final String component28() {
            return this.callerNotHasItem;
        }
        
        @NotNull
        public final String component29() {
            return this.targetAlreadyMuted;
        }
        
        @NotNull
        public final String component30() {
            return this.targetNotMuted;
        }
        
        @NotNull
        public final String component31() {
            return this.targetRoleIsTooHigh;
        }
        
        @NotNull
        public final String component32() {
            return this.functionNotImplemented;
        }
        
        @NotNull
        public final String component33() {
            return this.callerInDuel;
        }
        
        @NotNull
        public final String component34() {
            return this.callerInCombat;
        }
        
        @NotNull
        public final String component35() {
            return this.callerAlreadyUsedRecall;
        }
        
        @NotNull
        public final String component36() {
            return this.noClanWithSuchId;
        }
        
        @NotNull
        public final String component37() {
            return this.warNotActive;
        }
        
        @NotNull
        public final String component38() {
            return this.noSuchClanWarQuery;
        }
        
        @NotNull
        public final String component39() {
            return this.warAlreadyActive;
        }
        
        @NotNull
        public final String component40() {
            return this.callerNotWarMember;
        }
        
        @NotNull
        public final String component41() {
            return this.callerIsWarMember;
        }
        
        @NotNull
        public final String component42() {
            return this.warArenaNotReady;
        }
        
        @NotNull
        public final String component43() {
            return this.callerClanWarTeamIsTooSmall;
        }
        
        @NotNull
        public final String component44() {
            return this.callerClanNotWarMember;
        }
        
        @NotNull
        public final String component45() {
            return this.warOperationUnsupportedNow;
        }
        
        @NotNull
        public final String component46() {
            return this.callerClanAlreadySentQuery;
        }
        
        @NotNull
        public final String component47() {
            return this.clanWarTargetClanHasTooFewOnlineWarriors;
        }
        
        @NotNull
        public final String component48() {
            return this.clanWarQueryCooldown;
        }
        
        @NotNull
        public final String component49() {
            return this.noRecallPresent;
        }
        
        @NotNull
        public final String component50() {
            return this.recallCallerIsOffline;
        }
        
        @NotNull
        public final String component51() {
            return this.noBukkitPermission;
        }
        
        @NotNull
        public final Errors copy(@NotNull final String callerCannotRunThisCommandNow, @NotNull final String callerInClan, @NotNull final String unknownError, @NotNull final String leaderCannotLeaveClan, @NotNull final String clanHomeForbiddenInThisWorld, @NotNull final String callerIsTargetHimself, @NotNull final String callerIsTargetSelfClan, @NotNull final String callerNotInClan, @NotNull final String clanBankLimitExceeded, @NotNull final String inviteCooldown, @NotNull final String clanChatCooldown, @NotNull final String broadcastCooldown, @NotNull final String recallCooldown, @NotNull final String noClanHome, @NotNull final String noSuchClan, @NotNull final String noSuchInvitation, @NotNull final String notEnoughClanBankVaultBalance, @NotNull final String notEnoughVaultBalance, @NotNull final String notEnoughPlayerPointsBalance, @NotNull final String targetInClan, @NotNull final String targetNotInCallerClan, @NotNull final String vaultEconomyError, @NotNull final String callerClanIsOnMaxLevel, @NotNull final Map<MemberPermission, String> noPermission, @NotNull final Map<ClanFeature, String> noClanFeature, @NotNull final String teleportationAborted, @NotNull final String callerIsMuted, @NotNull final String callerNotHasItem, @NotNull final String targetAlreadyMuted, @NotNull final String targetNotMuted, @NotNull final String targetRoleIsTooHigh, @NotNull final String functionNotImplemented, @NotNull final String callerInDuel, @NotNull final String callerInCombat, @NotNull final String callerAlreadyUsedRecall, @NotNull final String noClanWithSuchId, @NotNull final String warNotActive, @NotNull final String noSuchClanWarQuery, @NotNull final String warAlreadyActive, @NotNull final String callerNotWarMember, @NotNull final String callerIsWarMember, @NotNull final String warArenaNotReady, @NotNull final String callerClanWarTeamIsTooSmall, @NotNull final String callerClanNotWarMember, @NotNull final String warOperationUnsupportedNow, @NotNull final String callerClanAlreadySentQuery, @NotNull final String clanWarTargetClanHasTooFewOnlineWarriors, @NotNull final String clanWarQueryCooldown, @NotNull final String noRecallPresent, @NotNull final String recallCallerIsOffline, @NotNull final String noBukkitPermission) {
            Intrinsics.checkNotNullParameter((Object)callerCannotRunThisCommandNow, "callerCannotRunThisCommandNow");
            Intrinsics.checkNotNullParameter((Object)callerInClan, "callerInClan");
            Intrinsics.checkNotNullParameter((Object)unknownError, "unknownError");
            Intrinsics.checkNotNullParameter((Object)leaderCannotLeaveClan, "leaderCannotLeaveClan");
            Intrinsics.checkNotNullParameter((Object)clanHomeForbiddenInThisWorld, "clanHomeForbiddenInThisWorld");
            Intrinsics.checkNotNullParameter((Object)callerIsTargetHimself, "callerIsTargetHimself");
            Intrinsics.checkNotNullParameter((Object)callerIsTargetSelfClan, "callerIsTargetSelfClan");
            Intrinsics.checkNotNullParameter((Object)callerNotInClan, "callerNotInClan");
            Intrinsics.checkNotNullParameter((Object)clanBankLimitExceeded, "clanBankLimitExceeded");
            Intrinsics.checkNotNullParameter((Object)inviteCooldown, "inviteCooldown");
            Intrinsics.checkNotNullParameter((Object)clanChatCooldown, "clanChatCooldown");
            Intrinsics.checkNotNullParameter((Object)broadcastCooldown, "broadcastCooldown");
            Intrinsics.checkNotNullParameter((Object)recallCooldown, "recallCooldown");
            Intrinsics.checkNotNullParameter((Object)noClanHome, "noClanHome");
            Intrinsics.checkNotNullParameter((Object)noSuchClan, "noSuchClan");
            Intrinsics.checkNotNullParameter((Object)noSuchInvitation, "noSuchInvitation");
            Intrinsics.checkNotNullParameter((Object)notEnoughClanBankVaultBalance, "notEnoughClanBankVaultBalance");
            Intrinsics.checkNotNullParameter((Object)notEnoughVaultBalance, "notEnoughVaultBalance");
            Intrinsics.checkNotNullParameter((Object)notEnoughPlayerPointsBalance, "notEnoughPlayerPointsBalance");
            Intrinsics.checkNotNullParameter((Object)targetInClan, "targetInClan");
            Intrinsics.checkNotNullParameter((Object)targetNotInCallerClan, "targetNotInCallerClan");
            Intrinsics.checkNotNullParameter((Object)vaultEconomyError, "vaultEconomyError");
            Intrinsics.checkNotNullParameter((Object)callerClanIsOnMaxLevel, "callerClanIsOnMaxLevel");
            Intrinsics.checkNotNullParameter((Object)noPermission, "noPermission");
            Intrinsics.checkNotNullParameter((Object)noClanFeature, "noClanFeature");
            Intrinsics.checkNotNullParameter((Object)teleportationAborted, "teleportationAborted");
            Intrinsics.checkNotNullParameter((Object)callerIsMuted, "callerIsMuted");
            Intrinsics.checkNotNullParameter((Object)callerNotHasItem, "callerNotHasItem");
            Intrinsics.checkNotNullParameter((Object)targetAlreadyMuted, "targetAlreadyMuted");
            Intrinsics.checkNotNullParameter((Object)targetNotMuted, "targetNotMuted");
            Intrinsics.checkNotNullParameter((Object)targetRoleIsTooHigh, "targetRoleIsTooHigh");
            Intrinsics.checkNotNullParameter((Object)functionNotImplemented, "functionNotImplemented");
            Intrinsics.checkNotNullParameter((Object)callerInDuel, "callerInDuel");
            Intrinsics.checkNotNullParameter((Object)callerInCombat, "callerInCombat");
            Intrinsics.checkNotNullParameter((Object)callerAlreadyUsedRecall, "callerAlreadyUsedRecall");
            Intrinsics.checkNotNullParameter((Object)noClanWithSuchId, "noClanWithSuchId");
            Intrinsics.checkNotNullParameter((Object)warNotActive, "warNotActive");
            Intrinsics.checkNotNullParameter((Object)noSuchClanWarQuery, "noSuchClanWarQuery");
            Intrinsics.checkNotNullParameter((Object)warAlreadyActive, "warAlreadyActive");
            Intrinsics.checkNotNullParameter((Object)callerNotWarMember, "callerNotWarMember");
            Intrinsics.checkNotNullParameter((Object)callerIsWarMember, "callerIsWarMember");
            Intrinsics.checkNotNullParameter((Object)warArenaNotReady, "warArenaNotReady");
            Intrinsics.checkNotNullParameter((Object)callerClanWarTeamIsTooSmall, "callerClanWarTeamIsTooSmall");
            Intrinsics.checkNotNullParameter((Object)callerClanNotWarMember, "callerClanNotWarMember");
            Intrinsics.checkNotNullParameter((Object)warOperationUnsupportedNow, "warOperationUnsupportedNow");
            Intrinsics.checkNotNullParameter((Object)callerClanAlreadySentQuery, "callerClanAlreadySentQuery");
            Intrinsics.checkNotNullParameter((Object)clanWarTargetClanHasTooFewOnlineWarriors, "clanWarTargetClanHasTooFewOnlineWarriors");
            Intrinsics.checkNotNullParameter((Object)clanWarQueryCooldown, "clanWarQueryCooldown");
            Intrinsics.checkNotNullParameter((Object)noRecallPresent, "noRecallPresent");
            Intrinsics.checkNotNullParameter((Object)recallCallerIsOffline, "recallCallerIsOffline");
            Intrinsics.checkNotNullParameter((Object)noBukkitPermission, "noBukkitPermission");
            return new Errors(callerCannotRunThisCommandNow, callerInClan, unknownError, leaderCannotLeaveClan, clanHomeForbiddenInThisWorld, callerIsTargetHimself, callerIsTargetSelfClan, callerNotInClan, clanBankLimitExceeded, inviteCooldown, clanChatCooldown, broadcastCooldown, recallCooldown, noClanHome, noSuchClan, noSuchInvitation, notEnoughClanBankVaultBalance, notEnoughVaultBalance, notEnoughPlayerPointsBalance, targetInClan, targetNotInCallerClan, vaultEconomyError, callerClanIsOnMaxLevel, noPermission, noClanFeature, teleportationAborted, callerIsMuted, callerNotHasItem, targetAlreadyMuted, targetNotMuted, targetRoleIsTooHigh, functionNotImplemented, callerInDuel, callerInCombat, callerAlreadyUsedRecall, noClanWithSuchId, warNotActive, noSuchClanWarQuery, warAlreadyActive, callerNotWarMember, callerIsWarMember, warArenaNotReady, callerClanWarTeamIsTooSmall, callerClanNotWarMember, warOperationUnsupportedNow, callerClanAlreadySentQuery, clanWarTargetClanHasTooFewOnlineWarriors, clanWarQueryCooldown, noRecallPresent, recallCallerIsOffline, noBukkitPermission);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Errors(callerCannotRunThisCommandNow=" + this.callerCannotRunThisCommandNow + ", callerInClan=" + this.callerInClan + ", unknownError=" + this.unknownError + ", leaderCannotLeaveClan=" + this.leaderCannotLeaveClan + ", clanHomeForbiddenInThisWorld=" + this.clanHomeForbiddenInThisWorld + ", callerIsTargetHimself=" + this.callerIsTargetHimself + ", callerIsTargetSelfClan=" + this.callerIsTargetSelfClan + ", callerNotInClan=" + this.callerNotInClan + ", clanBankLimitExceeded=" + this.clanBankLimitExceeded + ", inviteCooldown=" + this.inviteCooldown + ", clanChatCooldown=" + this.clanChatCooldown + ", broadcastCooldown=" + this.broadcastCooldown + ", recallCooldown=" + this.recallCooldown + ", noClanHome=" + this.noClanHome + ", noSuchClan=" + this.noSuchClan + ", noSuchInvitation=" + this.noSuchInvitation + ", notEnoughClanBankVaultBalance=" + this.notEnoughClanBankVaultBalance + ", notEnoughVaultBalance=" + this.notEnoughVaultBalance + ", notEnoughPlayerPointsBalance=" + this.notEnoughPlayerPointsBalance + ", targetInClan=" + this.targetInClan + ", targetNotInCallerClan=" + this.targetNotInCallerClan + ", vaultEconomyError=" + this.vaultEconomyError + ", callerClanIsOnMaxLevel=" + this.callerClanIsOnMaxLevel + ", noPermission=" + this.noPermission + ", noClanFeature=" + this.noClanFeature + ", teleportationAborted=" + this.teleportationAborted + ", callerIsMuted=" + this.callerIsMuted + ", callerNotHasItem=" + this.callerNotHasItem + ", targetAlreadyMuted=" + this.targetAlreadyMuted + ", targetNotMuted=" + this.targetNotMuted + ", targetRoleIsTooHigh=" + this.targetRoleIsTooHigh + ", functionNotImplemented=" + this.functionNotImplemented + ", callerInDuel=" + this.callerInDuel + ", callerInCombat=" + this.callerInCombat + ", callerAlreadyUsedRecall=" + this.callerAlreadyUsedRecall + ", noClanWithSuchId=" + this.noClanWithSuchId + ", warNotActive=" + this.warNotActive + ", noSuchClanWarQuery=" + this.noSuchClanWarQuery + ", warAlreadyActive=" + this.warAlreadyActive + ", callerNotWarMember=" + this.callerNotWarMember + ", callerIsWarMember=" + this.callerIsWarMember + ", warArenaNotReady=" + this.warArenaNotReady + ", callerClanWarTeamIsTooSmall=" + this.callerClanWarTeamIsTooSmall + ", callerClanNotWarMember=" + this.callerClanNotWarMember + ", warOperationUnsupportedNow=" + this.warOperationUnsupportedNow + ", callerClanAlreadySentQuery=" + this.callerClanAlreadySentQuery + ", clanWarTargetClanHasTooFewOnlineWarriors=" + this.clanWarTargetClanHasTooFewOnlineWarriors + ", clanWarQueryCooldown=" + this.clanWarQueryCooldown + ", noRecallPresent=" + this.noRecallPresent + ", recallCallerIsOffline=" + this.recallCallerIsOffline + ", noBukkitPermission=" + this.noBukkitPermission;
        }
        
        @Override
        public int hashCode() {
            int result = this.callerCannotRunThisCommandNow.hashCode();
            result = result * 31 + this.callerInClan.hashCode();
            result = result * 31 + this.unknownError.hashCode();
            result = result * 31 + this.leaderCannotLeaveClan.hashCode();
            result = result * 31 + this.clanHomeForbiddenInThisWorld.hashCode();
            result = result * 31 + this.callerIsTargetHimself.hashCode();
            result = result * 31 + this.callerIsTargetSelfClan.hashCode();
            result = result * 31 + this.callerNotInClan.hashCode();
            result = result * 31 + this.clanBankLimitExceeded.hashCode();
            result = result * 31 + this.inviteCooldown.hashCode();
            result = result * 31 + this.clanChatCooldown.hashCode();
            result = result * 31 + this.broadcastCooldown.hashCode();
            result = result * 31 + this.recallCooldown.hashCode();
            result = result * 31 + this.noClanHome.hashCode();
            result = result * 31 + this.noSuchClan.hashCode();
            result = result * 31 + this.noSuchInvitation.hashCode();
            result = result * 31 + this.notEnoughClanBankVaultBalance.hashCode();
            result = result * 31 + this.notEnoughVaultBalance.hashCode();
            result = result * 31 + this.notEnoughPlayerPointsBalance.hashCode();
            result = result * 31 + this.targetInClan.hashCode();
            result = result * 31 + this.targetNotInCallerClan.hashCode();
            result = result * 31 + this.vaultEconomyError.hashCode();
            result = result * 31 + this.callerClanIsOnMaxLevel.hashCode();
            result = result * 31 + this.noPermission.hashCode();
            result = result * 31 + this.noClanFeature.hashCode();
            result = result * 31 + this.teleportationAborted.hashCode();
            result = result * 31 + this.callerIsMuted.hashCode();
            result = result * 31 + this.callerNotHasItem.hashCode();
            result = result * 31 + this.targetAlreadyMuted.hashCode();
            result = result * 31 + this.targetNotMuted.hashCode();
            result = result * 31 + this.targetRoleIsTooHigh.hashCode();
            result = result * 31 + this.functionNotImplemented.hashCode();
            result = result * 31 + this.callerInDuel.hashCode();
            result = result * 31 + this.callerInCombat.hashCode();
            result = result * 31 + this.callerAlreadyUsedRecall.hashCode();
            result = result * 31 + this.noClanWithSuchId.hashCode();
            result = result * 31 + this.warNotActive.hashCode();
            result = result * 31 + this.noSuchClanWarQuery.hashCode();
            result = result * 31 + this.warAlreadyActive.hashCode();
            result = result * 31 + this.callerNotWarMember.hashCode();
            result = result * 31 + this.callerIsWarMember.hashCode();
            result = result * 31 + this.warArenaNotReady.hashCode();
            result = result * 31 + this.callerClanWarTeamIsTooSmall.hashCode();
            result = result * 31 + this.callerClanNotWarMember.hashCode();
            result = result * 31 + this.warOperationUnsupportedNow.hashCode();
            result = result * 31 + this.callerClanAlreadySentQuery.hashCode();
            result = result * 31 + this.clanWarTargetClanHasTooFewOnlineWarriors.hashCode();
            result = result * 31 + this.clanWarQueryCooldown.hashCode();
            result = result * 31 + this.noRecallPresent.hashCode();
            result = result * 31 + this.recallCallerIsOffline.hashCode();
            result = result * 31 + this.noBukkitPermission.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Errors)) {
                return false;
            }
            final Errors errors = (Errors)other;
            return Intrinsics.areEqual((Object)this.callerCannotRunThisCommandNow, (Object)errors.callerCannotRunThisCommandNow) && Intrinsics.areEqual((Object)this.callerInClan, (Object)errors.callerInClan) && Intrinsics.areEqual((Object)this.unknownError, (Object)errors.unknownError) && Intrinsics.areEqual((Object)this.leaderCannotLeaveClan, (Object)errors.leaderCannotLeaveClan) && Intrinsics.areEqual((Object)this.clanHomeForbiddenInThisWorld, (Object)errors.clanHomeForbiddenInThisWorld) && Intrinsics.areEqual((Object)this.callerIsTargetHimself, (Object)errors.callerIsTargetHimself) && Intrinsics.areEqual((Object)this.callerIsTargetSelfClan, (Object)errors.callerIsTargetSelfClan) && Intrinsics.areEqual((Object)this.callerNotInClan, (Object)errors.callerNotInClan) && Intrinsics.areEqual((Object)this.clanBankLimitExceeded, (Object)errors.clanBankLimitExceeded) && Intrinsics.areEqual((Object)this.inviteCooldown, (Object)errors.inviteCooldown) && Intrinsics.areEqual((Object)this.clanChatCooldown, (Object)errors.clanChatCooldown) && Intrinsics.areEqual((Object)this.broadcastCooldown, (Object)errors.broadcastCooldown) && Intrinsics.areEqual((Object)this.recallCooldown, (Object)errors.recallCooldown) && Intrinsics.areEqual((Object)this.noClanHome, (Object)errors.noClanHome) && Intrinsics.areEqual((Object)this.noSuchClan, (Object)errors.noSuchClan) && Intrinsics.areEqual((Object)this.noSuchInvitation, (Object)errors.noSuchInvitation) && Intrinsics.areEqual((Object)this.notEnoughClanBankVaultBalance, (Object)errors.notEnoughClanBankVaultBalance) && Intrinsics.areEqual((Object)this.notEnoughVaultBalance, (Object)errors.notEnoughVaultBalance) && Intrinsics.areEqual((Object)this.notEnoughPlayerPointsBalance, (Object)errors.notEnoughPlayerPointsBalance) && Intrinsics.areEqual((Object)this.targetInClan, (Object)errors.targetInClan) && Intrinsics.areEqual((Object)this.targetNotInCallerClan, (Object)errors.targetNotInCallerClan) && Intrinsics.areEqual((Object)this.vaultEconomyError, (Object)errors.vaultEconomyError) && Intrinsics.areEqual((Object)this.callerClanIsOnMaxLevel, (Object)errors.callerClanIsOnMaxLevel) && Intrinsics.areEqual((Object)this.noPermission, (Object)errors.noPermission) && Intrinsics.areEqual((Object)this.noClanFeature, (Object)errors.noClanFeature) && Intrinsics.areEqual((Object)this.teleportationAborted, (Object)errors.teleportationAborted) && Intrinsics.areEqual((Object)this.callerIsMuted, (Object)errors.callerIsMuted) && Intrinsics.areEqual((Object)this.callerNotHasItem, (Object)errors.callerNotHasItem) && Intrinsics.areEqual((Object)this.targetAlreadyMuted, (Object)errors.targetAlreadyMuted) && Intrinsics.areEqual((Object)this.targetNotMuted, (Object)errors.targetNotMuted) && Intrinsics.areEqual((Object)this.targetRoleIsTooHigh, (Object)errors.targetRoleIsTooHigh) && Intrinsics.areEqual((Object)this.functionNotImplemented, (Object)errors.functionNotImplemented) && Intrinsics.areEqual((Object)this.callerInDuel, (Object)errors.callerInDuel) && Intrinsics.areEqual((Object)this.callerInCombat, (Object)errors.callerInCombat) && Intrinsics.areEqual((Object)this.callerAlreadyUsedRecall, (Object)errors.callerAlreadyUsedRecall) && Intrinsics.areEqual((Object)this.noClanWithSuchId, (Object)errors.noClanWithSuchId) && Intrinsics.areEqual((Object)this.warNotActive, (Object)errors.warNotActive) && Intrinsics.areEqual((Object)this.noSuchClanWarQuery, (Object)errors.noSuchClanWarQuery) && Intrinsics.areEqual((Object)this.warAlreadyActive, (Object)errors.warAlreadyActive) && Intrinsics.areEqual((Object)this.callerNotWarMember, (Object)errors.callerNotWarMember) && Intrinsics.areEqual((Object)this.callerIsWarMember, (Object)errors.callerIsWarMember) && Intrinsics.areEqual((Object)this.warArenaNotReady, (Object)errors.warArenaNotReady) && Intrinsics.areEqual((Object)this.callerClanWarTeamIsTooSmall, (Object)errors.callerClanWarTeamIsTooSmall) && Intrinsics.areEqual((Object)this.callerClanNotWarMember, (Object)errors.callerClanNotWarMember) && Intrinsics.areEqual((Object)this.warOperationUnsupportedNow, (Object)errors.warOperationUnsupportedNow) && Intrinsics.areEqual((Object)this.callerClanAlreadySentQuery, (Object)errors.callerClanAlreadySentQuery) && Intrinsics.areEqual((Object)this.clanWarTargetClanHasTooFewOnlineWarriors, (Object)errors.clanWarTargetClanHasTooFewOnlineWarriors) && Intrinsics.areEqual((Object)this.clanWarQueryCooldown, (Object)errors.clanWarQueryCooldown) && Intrinsics.areEqual((Object)this.noRecallPresent, (Object)errors.noRecallPresent) && Intrinsics.areEqual((Object)this.recallCallerIsOffline, (Object)errors.recallCallerIsOffline) && Intrinsics.areEqual((Object)this.noBukkitPermission, (Object)errors.noBukkitPermission);
        }
        
        public Errors() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 524287, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000(
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0010
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J	\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000f\u0010¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/clans/configuration/MessagesConfiguration$ClanNameInput;", "", "template", "Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "errorPattern", "", "errorLength", "errorUniqueness", "<init>", "(Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTemplate", "()Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "getErrorPattern", "()Ljava/lang/String;", "getErrorLength", "getErrorUniqueness", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "element-clans" })
    public static final class ClanNameInput
    {
        @NotNull
        private final ChatInputConfiguration template;
        @NotNull
        private final String errorPattern;
        @NotNull
        private final String errorLength;
        @NotNull
        private final String errorUniqueness;
        
        public ClanNameInput(@NotNull final ChatInputConfiguration template, @NotNull final String errorPattern, @NotNull final String errorLength, @NotNull final String errorUniqueness) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)errorPattern, "errorPattern");
            Intrinsics.checkNotNullParameter((Object)errorLength, "errorLength");
            Intrinsics.checkNotNullParameter((Object)errorUniqueness, "errorUniqueness");
            this.template = template;
            this.errorPattern = errorPattern;
            this.errorLength = errorLength;
            this.errorUniqueness = errorUniqueness;
        }
        
        @NotNull
        public final ChatInputConfiguration getTemplate() {
            return this.template;
        }
        
        @NotNull
        public final String getErrorPattern() {
            return this.errorPattern;
        }
        
        @NotNull
        public final String getErrorLength() {
            return this.errorLength;
        }
        
        @NotNull
        public final String getErrorUniqueness() {
            return this.errorUniqueness;
        }
        
        @NotNull
        public final ChatInputConfiguration component1() {
            return this.template;
        }
        
        @NotNull
        public final String component2() {
            return this.errorPattern;
        }
        
        @NotNull
        public final String component3() {
            return this.errorLength;
        }
        
        @NotNull
        public final String component4() {
            return this.errorUniqueness;
        }
        
        @NotNull
        public final ClanNameInput copy(@NotNull final ChatInputConfiguration template, @NotNull final String errorPattern, @NotNull final String errorLength, @NotNull final String errorUniqueness) {
            Intrinsics.checkNotNullParameter((Object)template, "template");
            Intrinsics.checkNotNullParameter((Object)errorPattern, "errorPattern");
            Intrinsics.checkNotNullParameter((Object)errorLength, "errorLength");
            Intrinsics.checkNotNullParameter((Object)errorUniqueness, "errorUniqueness");
            return new ClanNameInput(template, errorPattern, errorLength, errorUniqueness);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ClanNameInput(template=" + this.template + ", errorPattern=" + this.errorPattern + ", errorLength=" + this.errorLength + ", errorUniqueness=" + this.errorUniqueness;
        }
        
        @Override
        public int hashCode() {
            int result = this.template.hashCode();
            result = result * 31 + this.errorPattern.hashCode();
            result = result * 31 + this.errorLength.hashCode();
            result = result * 31 + this.errorUniqueness.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClanNameInput)) {
                return false;
            }
            final ClanNameInput clanNameInput = (ClanNameInput)other;
            return Intrinsics.areEqual((Object)this.template, (Object)clanNameInput.template) && Intrinsics.areEqual((Object)this.errorPattern, (Object)clanNameInput.errorPattern) && Intrinsics.areEqual((Object)this.errorLength, (Object)clanNameInput.errorLength) && Intrinsics.areEqual((Object)this.errorUniqueness, (Object)clanNameInput.errorUniqueness);
        }
        
        public ClanNameInput() {
            this(null, null, null, null, 15, null);
        }
    }
}
