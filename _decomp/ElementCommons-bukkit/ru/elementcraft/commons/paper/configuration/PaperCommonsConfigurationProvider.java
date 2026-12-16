// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.configuration;

import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import java.util.Locale;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.functions.Function0;
import java.nio.file.Path;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function1;
import ru.elementcraft.commons.paper.configuration.configurate.serializer.ComponentWrapperSerializer;
import java.util.Collection;
import net.kyori.adventure.text.minimessage.MiniMessage;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.plugin.java.JavaPlugin;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurateConfigurationProvider;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfigurationProvider;", "", "<init>", "()V", "Companion", "paper" })
public final class PaperCommonsConfigurationProvider
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Lazy<ConfigurateConfigurationProvider<PaperCommonsConfiguration>> instance$delegate;
    
    private PaperCommonsConfigurationProvider() {
    }
    
    private static final ConfigurateConfigurationProvider instance_delegate$lambda$0() {
        final Class<PaperCommonsConfiguration> clazz = PaperCommonsConfiguration.class;
        final Path resolve = JavaPlugin.getProvidingPlugin((Class)PaperCommonsConfigurationProvider.class).getDataFolder().toPath().resolve("settings.yml");
        Intrinsics.checkNotNullExpressionValue(resolve, "resolve(...)");
        final MiniMessage miniMessage = MiniMessage.miniMessage();
        Intrinsics.checkNotNullExpressionValue(miniMessage, "miniMessage(...)");
        return new ConfigurateConfigurationProvider(clazz, resolve, CollectionsKt__CollectionsJVMKt.listOf(new ComponentWrapperSerializer(miniMessage)), null, 8, null);
    }
    
    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        return PaperCommonsConfigurationProvider.instance$delegate;
    }
    
    static {
        Companion = new Companion(null);
        instance$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends ConfigurateConfigurationProvider<PaperCommonsConfiguration>>)PaperCommonsConfigurationProvider::instance_delegate$lambda$0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000$
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f
                                                       \u0004\b	\u0010
                                                       \u001a\u0004\b\u0007\u0010\b¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfigurationProvider$Companion;", "", "<init>", "()V", "instance", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/commons/paper/configuration/PaperCommonsConfiguration;", "getInstance", "()Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "instance$delegate", "Lkotlin/Lazy;", "formatItem", "Lnet/kyori/adventure/text/Component;", "itemStack", "Lorg/bukkit/inventory/ItemStack;", "paper" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ConfigurationProvider<PaperCommonsConfiguration> getInstance() {
            return PaperCommonsConfigurationProvider.access$getInstance$delegate$cp().getValue();
        }
        
        @NotNull
        public final Component formatItem(@NotNull final ItemStack itemStack) {
            Intrinsics.checkNotNullParameter(itemStack, "itemStack");
            final String itemFormat = this.getInstance().get().getItemFormat();
            final TagResolver[] array = { Formatter.number("amount", itemStack.getAmount()), null };
            final int n = 1;
            final String key = "material";
            final ComponentWrapper componentWrapper = this.getInstance().get().getMaterialTranslations().get(itemStack.getType());
            ComponentLike value;
            if (componentWrapper != null) {
                value = componentWrapper;
            }
            else {
                final String upperCase = itemStack.getType().name().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                final TextComponent text = Component.text(upperCase);
                Intrinsics.checkNotNullExpressionValue(text, "text(...)");
                value = text;
            }
            array[n] = Placeholder.component(key, value);
            return ExtensionsKt.parseMiniMessage$default(itemFormat, array, null, 2, null);
        }
    }
}
