// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.configuration.configurate;

import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ZoneIdSerializer;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.DoubleRangeSerializer;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.IntRangeSerializer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.DurationSerializer;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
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
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                   \u0010\u000bJ\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/universal/configuration/configurate/CustomSerializers;", "", "durationSerializer", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/DurationSerializer;", "intRangeSerializer", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/IntRangeSerializer;", "doubleRangeSerializer", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/DoubleRangeSerializer;", "zoneIdSerializer", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ZoneIdSerializer;", "<init>", "(Lru/elementcraft/commons/universal/configuration/configurate/serializer/DurationSerializer;Lru/elementcraft/commons/universal/configuration/configurate/serializer/IntRangeSerializer;Lru/elementcraft/commons/universal/configuration/configurate/serializer/DoubleRangeSerializer;Lru/elementcraft/commons/universal/configuration/configurate/serializer/ZoneIdSerializer;)V", "allSerializers", "", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "universal" })
public final class CustomSerializers
{
    @NotNull
    private final DurationSerializer durationSerializer;
    @NotNull
    private final IntRangeSerializer intRangeSerializer;
    @NotNull
    private final DoubleRangeSerializer doubleRangeSerializer;
    @NotNull
    private final ZoneIdSerializer zoneIdSerializer;
    
    @Inject
    public CustomSerializers(@NotNull final DurationSerializer durationSerializer, @NotNull final IntRangeSerializer intRangeSerializer, @NotNull final DoubleRangeSerializer doubleRangeSerializer, @NotNull final ZoneIdSerializer zoneIdSerializer) {
        Intrinsics.checkNotNullParameter(durationSerializer, "durationSerializer");
        Intrinsics.checkNotNullParameter(intRangeSerializer, "intRangeSerializer");
        Intrinsics.checkNotNullParameter(doubleRangeSerializer, "doubleRangeSerializer");
        Intrinsics.checkNotNullParameter(zoneIdSerializer, "zoneIdSerializer");
        this.durationSerializer = durationSerializer;
        this.intRangeSerializer = intRangeSerializer;
        this.doubleRangeSerializer = doubleRangeSerializer;
        this.zoneIdSerializer = zoneIdSerializer;
    }
    
    @NotNull
    public final Collection<ConfigurateSerializer<?>> allSerializers() {
        return (Collection)SetsKt__SetsKt.setOf((ConfigurateSerializer[])new ConfigurateSerializer[] { this.durationSerializer, this.intRangeSerializer, this.doubleRangeSerializer, this.zoneIdSerializer });
    }
}
