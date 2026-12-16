// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate.serializer;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.Metadata;
import ru.elementcraft.commons.universal.util.DoubleRange;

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
                                                   \u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B	\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H\u0016J"\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020	H\u0016¨\u0006""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/serializer/DoubleRangeSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lru/elementcraft/commons/universal/util/DoubleRange;", "<init>", "()V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "universal" })
public final class DoubleRangeSerializer extends ConfigurateSerializer<DoubleRange>
{
    @Inject
    public DoubleRangeSerializer() {
        super(Reflection.getOrCreateKotlinClass(DoubleRange.class));
    }
    
    @Nullable
    @Override
    public DoubleRange deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        final String string2 = node.getString();
        if (string2 == null) {
            return null;
        }
        final String string = string2;
        final List split = StringsKt__StringsKt.split$default(string, new String[] { ":" }, false, 0, 6, null);
        return new DoubleRange(Double.parseDouble(split.get(0)), Double.parseDouble(split.get(1)));
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final DoubleRange obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.set(String.class, obj.getMin() + ":" + obj.getMax());
    }
}
