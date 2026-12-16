// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate;

import java.util.Set;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.DirectionSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.PositionSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.BossBarConfigurationSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.BlockRegionSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.BlockPositionSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.PointSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.MaterialSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.EnchantmentSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.ComponentWrapperSerializer;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.BlockLocationSerializer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.universal.configuration.configurate.CustomSerializers;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000X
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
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
                                                   \u0000\u0018\u00002\u00020\u0001Ba\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001d""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/CustomPaperSerializers;", "", "customSerializers", "Lru/elementcraft/commons/universal/configuration/configurate/CustomSerializers;", "blockLocationSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockLocationSerializer;", "componentWrapperSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/ComponentWrapperSerializer;", "enchantmentSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/EnchantmentSerializer;", "materialSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/MaterialSerializer;", "pointSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/PointSerializer;", "blockPositionSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockPositionSerializer;", "blockRegionSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockRegionSerializer;", "bossBarConfigurationSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/BossBarConfigurationSerializer;", "positionSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/PositionSerializer;", "directionSerializer", "Lru/elementcraft/commons/paper/configuration/configurate/serializer/DirectionSerializer;", "<init>", "(Lru/elementcraft/commons/universal/configuration/configurate/CustomSerializers;Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockLocationSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/ComponentWrapperSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/EnchantmentSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/MaterialSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/PointSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockPositionSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/BlockRegionSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/BossBarConfigurationSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/PositionSerializer;Lru/elementcraft/commons/paper/configuration/configurate/serializer/DirectionSerializer;)V", "allSerializers", "", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        CustomPaperSerializers.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CustomPaperSerializers.kt
                        ru/elementcraft/commons/paper/configuration/configurate/CustomPaperSerializers
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,37:1
                        1#2:38
                        *E
                        """ })
public final class CustomPaperSerializers
{
    @NotNull
    private final CustomSerializers customSerializers;
    @NotNull
    private final BlockLocationSerializer blockLocationSerializer;
    @NotNull
    private final ComponentWrapperSerializer componentWrapperSerializer;
    @NotNull
    private final EnchantmentSerializer enchantmentSerializer;
    @NotNull
    private final MaterialSerializer materialSerializer;
    @NotNull
    private final PointSerializer pointSerializer;
    @NotNull
    private final BlockPositionSerializer blockPositionSerializer;
    @NotNull
    private final BlockRegionSerializer blockRegionSerializer;
    @NotNull
    private final BossBarConfigurationSerializer bossBarConfigurationSerializer;
    @NotNull
    private final PositionSerializer positionSerializer;
    @NotNull
    private final DirectionSerializer directionSerializer;
    
    @Inject
    public CustomPaperSerializers(@NotNull final CustomSerializers customSerializers, @NotNull final BlockLocationSerializer blockLocationSerializer, @NotNull final ComponentWrapperSerializer componentWrapperSerializer, @NotNull final EnchantmentSerializer enchantmentSerializer, @NotNull final MaterialSerializer materialSerializer, @NotNull final PointSerializer pointSerializer, @NotNull final BlockPositionSerializer blockPositionSerializer, @NotNull final BlockRegionSerializer blockRegionSerializer, @NotNull final BossBarConfigurationSerializer bossBarConfigurationSerializer, @NotNull final PositionSerializer positionSerializer, @NotNull final DirectionSerializer directionSerializer) {
        Intrinsics.checkNotNullParameter(customSerializers, "customSerializers");
        Intrinsics.checkNotNullParameter(blockLocationSerializer, "blockLocationSerializer");
        Intrinsics.checkNotNullParameter(componentWrapperSerializer, "componentWrapperSerializer");
        Intrinsics.checkNotNullParameter(enchantmentSerializer, "enchantmentSerializer");
        Intrinsics.checkNotNullParameter(materialSerializer, "materialSerializer");
        Intrinsics.checkNotNullParameter(pointSerializer, "pointSerializer");
        Intrinsics.checkNotNullParameter(blockPositionSerializer, "blockPositionSerializer");
        Intrinsics.checkNotNullParameter(blockRegionSerializer, "blockRegionSerializer");
        Intrinsics.checkNotNullParameter(bossBarConfigurationSerializer, "bossBarConfigurationSerializer");
        Intrinsics.checkNotNullParameter(positionSerializer, "positionSerializer");
        Intrinsics.checkNotNullParameter(directionSerializer, "directionSerializer");
        this.customSerializers = customSerializers;
        this.blockLocationSerializer = blockLocationSerializer;
        this.componentWrapperSerializer = componentWrapperSerializer;
        this.enchantmentSerializer = enchantmentSerializer;
        this.materialSerializer = materialSerializer;
        this.pointSerializer = pointSerializer;
        this.blockPositionSerializer = blockPositionSerializer;
        this.blockRegionSerializer = blockRegionSerializer;
        this.bossBarConfigurationSerializer = bossBarConfigurationSerializer;
        this.positionSerializer = positionSerializer;
        this.directionSerializer = directionSerializer;
    }
    
    @NotNull
    public final Collection<ConfigurateSerializer<?>> allSerializers() {
        final Set $this$allSerializers_u24lambda_u240;
        final Set<ConfigurateSerializer> set = $this$allSerializers_u24lambda_u240 = SetsKt__SetsKt.mutableSetOf(this.blockLocationSerializer, this.componentWrapperSerializer, this.enchantmentSerializer, this.materialSerializer, this.pointSerializer, this.blockPositionSerializer, this.blockRegionSerializer, this.bossBarConfigurationSerializer, this.positionSerializer, this.directionSerializer);
        final int n = 0;
        $this$allSerializers_u24lambda_u240.addAll(this.customSerializers.allSerializers());
        return (Collection<ConfigurateSerializer<?>>)set;
    }
}
