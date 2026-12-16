// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.serializer;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import java.time.ZoneId;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016J"\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ZoneIdSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Ljava/time/ZoneId;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        ZoneIdSerializer.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ZoneIdSerializer.kt
                        ru/elementcraft/commons/universal/configuration/configurate/serializer/ZoneIdSerializer
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,17:1
                        1#2:18
                        *E
                        """ })
public final class ZoneIdSerializer extends ConfigurateSerializer<ZoneId>
{
    public ZoneIdSerializer() {
        super(Reflection.getOrCreateKotlinClass(ZoneId.class));
    }
    
    @Nullable
    @Override
    public ZoneId deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final String string = node.getString();
        ZoneId of;
        if (string != null) {
            final String it = string;
            final int n = 0;
            of = ZoneId.of(it);
        }
        else {
            of = null;
        }
        return of;
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final ZoneId obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        node.set((obj != null) ? obj.getId() : null);
    }
}
