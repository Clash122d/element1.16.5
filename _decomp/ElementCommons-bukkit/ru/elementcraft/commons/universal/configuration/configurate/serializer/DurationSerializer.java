// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.serializer;

import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.Metadata;
import java.time.Duration;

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
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016J"\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/serializer/DurationSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Ljava/time/Duration;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "universal" })
public final class DurationSerializer extends ConfigurateSerializer<Duration>
{
    @Inject
    public DurationSerializer() {
        super(Reflection.getOrCreateKotlinClass(Duration.class));
    }
    
    @NotNull
    @Override
    public Duration deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final Duration deserialize = ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer.deserialize(node.getString(""));
        Intrinsics.checkNotNullExpressionValue(deserialize, "deserialize(...)");
        return deserialize;
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Duration obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.set(String.class, ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer.serialize(obj, DurationFormats.mediumLengthRussian()));
    }
}
