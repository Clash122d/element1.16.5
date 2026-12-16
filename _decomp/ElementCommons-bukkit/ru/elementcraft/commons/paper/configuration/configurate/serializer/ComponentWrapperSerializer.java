// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration.configurate.serializer;

import net.kyori.adventure.text.serializer.ComponentSerializer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.universal.configuration.configurate.serializer.ConfigurateSerializer;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00008
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J"\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020	2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010
                                                   \u001a\u00020\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/ComponentWrapperSerializer;", "Lru/elementcraft/commons/universal/configuration/configurate/serializer/ConfigurateSerializer;", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "miniMessage", "Lnet/kyori/adventure/text/minimessage/MiniMessage;", "<init>", "(Lnet/kyori/adventure/text/minimessage/MiniMessage;)V", "deserialize", "type", "Ljava/lang/reflect/Type;", "node", "Lru/elementcraft/commons/__libraries__/org/spongepowered/configurate/ConfigurationNode;", "serialize", "", "obj", "parseComponent", "Lnet/kyori/adventure/text/Component;", "text", "", "Companion", "paper" })
public final class ComponentWrapperSerializer extends ConfigurateSerializer<ComponentWrapper>
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final MiniMessage miniMessage;
    @NotNull
    private static final LegacyComponentSerializer legacyComponentHexSerializer;
    
    @Inject
    public ComponentWrapperSerializer(@NotNull final MiniMessage miniMessage) {
        Intrinsics.checkNotNullParameter(miniMessage, "miniMessage");
        super(Reflection.getOrCreateKotlinClass(ComponentWrapper.class));
        this.miniMessage = miniMessage;
    }
    
    @NotNull
    @Override
    public ComponentWrapper deserialize(@NotNull final Type type, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        return new ComponentWrapper(this.parseComponent(node.getString("")));
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final ComponentWrapper obj, @NotNull final ConfigurationNode node) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(node, "node");
        if (obj == null) {
            node.raw(null);
            return;
        }
        node.set(String.class, ((ComponentSerializer<Component, O, String>)this.miniMessage).serialize(obj.getComponent()));
    }
    
    private final Component parseComponent(final String text) {
        String cText = text;
        final CharSequence charSequence = cText;
        if (charSequence == null || charSequence.length() == 0) {
            final TextComponent empty = Component.empty();
            Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
            return empty;
        }
        if (StringsKt__StringsKt.indexOf$default(cText, '§', 0, false, 6, null) != -1) {
            cText = StringsKt__StringsJVMKt.replace$default(cText, '§', '&', false, 4, null);
        }
        if (StringsKt__StringsKt.indexOf$default(cText, '&', 0, false, 6, null) == -1) {
            final Component deserialize = ((ComponentSerializer<I, Component, String>)this.miniMessage).deserialize(cText);
            Intrinsics.checkNotNullExpressionValue(deserialize, "deserialize(...)");
            return deserialize;
        }
        final MiniMessage miniMessage = this.miniMessage;
        final String serialize = ((ComponentSerializer<Component, O, String>)this.miniMessage).serialize(ComponentWrapperSerializer.legacyComponentHexSerializer.deserialize(cText));
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        final Component deserialize2 = ((ComponentSerializer<I, Component, String>)miniMessage).deserialize(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(serialize, "\\<", "<", false, 4, null), "\\>", ">", false, 4, null));
        Intrinsics.checkNotNullExpressionValue(deserialize2, "deserialize(...)");
        return deserialize2;
    }
    
    static {
        Companion = new Companion(null);
        final LegacyComponentSerializer build = LegacyComponentSerializer.builder().character('&').hexColors().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        legacyComponentHexSerializer = build;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0016
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00070\u0005¢\u0006\u0002\b\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u0006\u0007""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/configurate/serializer/ComponentWrapperSerializer$Companion;", "", "<init>", "()V", "legacyComponentHexSerializer", "Lnet/kyori/adventure/text/serializer/legacy/LegacyComponentSerializer;", "Lorg/jetbrains/annotations/NotNull;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
