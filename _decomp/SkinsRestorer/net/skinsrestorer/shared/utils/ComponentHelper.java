// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.utils;

import net.skinsrestorer.shadow.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.Objects;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shared.exception.TranslatableException;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import net.skinsrestorer.shadow.kyori.adventure.text.JoinConfiguration;
import java.util.List;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.MiniMessage;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson.GsonComponentSerializer;

public class ComponentHelper
{
    private static final GsonComponentSerializer GSON_COMPONENT_SERIALIZER;
    private static final LegacyComponentSerializer LEGACY_COMPONENT_SERIALIZER;
    private static final MiniMessage MINI_MESSAGE_COMPONENT_SERIALIZER;
    private static final PlainTextComponentSerializer PLAIN_COMPONENT_SERIALIZER;
    
    public static ComponentString parseMiniMessageToJsonString(final String miniMessage) {
        return new ComponentString(((ComponentSerializer<Component, O, String>)ComponentHelper.GSON_COMPONENT_SERIALIZER).serialize(((ComponentSerializer<I, Component, String>)ComponentHelper.MINI_MESSAGE_COMPONENT_SERIALIZER).deserialize(miniMessage)));
    }
    
    public static String convertJsonToLegacy(final ComponentString messageJson) {
        return ComponentHelper.LEGACY_COMPONENT_SERIALIZER.serialize(((ComponentSerializer<I, Component, String>)ComponentHelper.GSON_COMPONENT_SERIALIZER).deserialize(messageJson.jsonString()));
    }
    
    public static ComponentString convertToJsonString(final Component component) {
        return new ComponentString(((ComponentSerializer<Component, O, String>)ComponentHelper.GSON_COMPONENT_SERIALIZER).serialize(component));
    }
    
    public static Component convertJsonToComponent(final ComponentString messageJson) {
        return ((ComponentSerializer<I, Component, String>)ComponentHelper.GSON_COMPONENT_SERIALIZER).deserialize(messageJson.jsonString());
    }
    
    public static String convertToPlain(final Component component) {
        return ComponentHelper.PLAIN_COMPONENT_SERIALIZER.serialize(component);
    }
    
    public static ComponentString joinNewline(final List<ComponentString> components) {
        return convertToJsonString(Component.join(JoinConfiguration.newlines(), (Iterable<? extends ComponentLike>)Collections.unmodifiableList((List<?>)components.stream().map((Function<? super Object, ?>)ComponentHelper::convertJsonToComponent).collect((Collector<? super Object, ?, List<? extends T>>)Collectors.toList()))));
    }
    
    public static void sendException(final Throwable t, final SRCommandSender sender, final SkinsRestorerLocale locale, final SRLogger logger) {
        Optional<ComponentString> message;
        if (t instanceof TranslatableException) {
            final TranslatableException exception = (TranslatableException)t;
            message = exception.getMessageOptional(sender, locale);
        }
        else {
            logger.warning("An unexpected error occurred while executing a command", t);
            message = locale.getMessageOptional(sender, Message.ERROR_GENERIC, Placeholder.unparsed("message", SRHelpers.getRootCause(t).getMessage()));
        }
        final Optional<ComponentString> optional = message;
        Objects.requireNonNull(sender);
        optional.ifPresent(sender::sendMessage);
    }
    
    static {
        GSON_COMPONENT_SERIALIZER = GsonComponentSerializer.gson();
        LEGACY_COMPONENT_SERIALIZER = LegacyComponentSerializer.legacySection();
        MINI_MESSAGE_COMPONENT_SERIALIZER = MiniMessage.miniMessage();
        PLAIN_COMPONENT_SERIALIZER = PlainTextComponentSerializer.plainText();
    }
}
