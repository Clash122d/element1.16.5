// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.NBTComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.NBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.KeybindComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.SelectorComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ScoreComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslatableComponent;
import java.util.Map;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentBuilder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.Style;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.key.Key;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.StorageNBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.EntityNBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.BlockNBTComponent;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TranslationArgument;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.BuildableComponent;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Type;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.TypeSerializer;

final class ComponentTypeSerializer implements TypeSerializer<Component>
{
    static final TypeToken<List<Component>> LIST_TYPE;
    static final String TEXT = "text";
    static final String TRANSLATE = "translate";
    static final String TRANSLATE_WITH = "with";
    static final String TRANSLATE_FALLBACK = "fallback";
    static final String SCORE = "score";
    static final String SCORE_NAME = "name";
    static final String SCORE_OBJECTIVE = "objective";
    static final String SCORE_VALUE = "value";
    static final String SELECTOR = "selector";
    static final String KEYBIND = "keybind";
    static final String EXTRA = "extra";
    static final String NBT = "nbt";
    static final String NBT_INTERPRET = "interpret";
    static final String NBT_BLOCK = "block";
    static final String NBT_ENTITY = "entity";
    static final String NBT_STORAGE = "storage";
    @Nullable
    private final ComponentSerializer<Component, ? extends Component, String> stringSerial;
    private final boolean preferString;
    
    ComponentTypeSerializer(@Nullable final ComponentSerializer<Component, ? extends Component, String> stringSerial, final boolean preferString) {
        this.stringSerial = stringSerial;
        this.preferString = preferString;
    }
    
    @NotNull
    @Override
    public Component deserialize(@NotNull final Type type, @NotNull final ConfigurationNode value) throws SerializationException {
        return this.deserialize0(value);
    }
    
    @NotNull
    private BuildableComponent<?, ?> deserialize0(@NotNull final ConfigurationNode value) throws SerializationException {
        if (!value.isList() && !value.isMap()) {
            final String str = value.getString();
            if (str != null) {
                if (this.stringSerial == null) {
                    return Component.text(str);
                }
                final Component ret = (Component)this.stringSerial.deserialize(str);
                if (!(ret instanceof BuildableComponent)) {
                    throw new SerializationException("Result " + ret + " is not builable");
                }
                return (BuildableComponent)ret;
            }
        }
        else if (value.isList()) {
            ComponentBuilder<?, ?> parent = null;
            for (final ConfigurationNode childElement : value.childrenList()) {
                final BuildableComponent<?, ?> child = this.deserialize0(childElement);
                if (parent == null) {
                    parent = (ComponentBuilder<?, ?>)child.toBuilder();
                }
                else {
                    parent.append(child);
                }
            }
            if (parent == null) {
                throw notSureHowToDeserialize(value);
            }
            return (BuildableComponent<?, ?>)parent.build();
        }
        else if (!value.isMap()) {
            throw notSureHowToDeserialize(value);
        }
        final Map<Object, ? extends ConfigurationNode> children = value.childrenMap();
        ComponentBuilder<?, ?> component;
        if (children.containsKey("text")) {
            component = Component.text().content(((ConfigurationNode)children.get("text")).getString());
        }
        else if (children.containsKey("translate")) {
            final TranslatableComponent.Builder builder = Component.translatable().key(((ConfigurationNode)children.get("translate")).getString());
            if (children.containsKey("with")) {
                final ConfigurationNode with = (ConfigurationNode)children.get("with");
                if (!with.isList()) {
                    throw new SerializationException("Expected with to be a list");
                }
                final List<TranslationArgument> args = with.getList(TranslationArgument.class);
                builder.arguments(args);
            }
            if (children.containsKey("fallback")) {
                builder.fallback(((ConfigurationNode)children.get("fallback")).getString());
            }
            component = builder;
        }
        else if (children.containsKey("score")) {
            final ConfigurationNode score = (ConfigurationNode)children.get("score");
            final ConfigurationNode name = score.node("name");
            final ConfigurationNode objective = score.node("objective");
            if (name.virtual() || objective.virtual()) {
                throw new SerializationException("A score component requires a name and objective");
            }
            final ScoreComponent.Builder builder2 = Component.score().name(name.getString()).objective(objective.getString());
            final ConfigurationNode scoreValue = score.node("value");
            if (!scoreValue.virtual()) {
                component = builder2.value(scoreValue.getString());
            }
            else {
                component = builder2;
            }
        }
        else if (children.containsKey("selector")) {
            component = Component.selector().pattern(((ConfigurationNode)children.get("selector")).getString());
        }
        else if (children.containsKey("keybind")) {
            component = Component.keybind().keybind(((ConfigurationNode)children.get("keybind")).getString());
        }
        else {
            if (!children.containsKey("nbt")) {
                throw notSureHowToDeserialize(value);
            }
            final String nbt = ((ConfigurationNode)children.get("nbt")).getString();
            final boolean interpret = children.containsKey("interpret") && ((ConfigurationNode)children.get("interpret")).getBoolean();
            if (children.containsKey("block")) {
                final BlockNBTComponent.Pos pos = ((ConfigurationNode)children.get("block")).get(BlockNBTPosSerializer.INSTANCE.type());
                component = nbt(Component.blockNBT(), nbt, interpret).pos(pos);
            }
            else if (children.containsKey("entity")) {
                component = nbt(Component.entityNBT(), nbt, interpret).selector(((ConfigurationNode)children.get("entity")).getString());
            }
            else {
                if (!children.containsKey("storage")) {
                    throw notSureHowToDeserialize(value);
                }
                component = nbt(Component.storageNBT(), nbt, interpret).storage(((ConfigurationNode)children.get("storage")).get(KeySerializer.INSTANCE.type()));
            }
        }
        if (children.containsKey("extra")) {
            final ConfigurationNode extra = (ConfigurationNode)children.get("extra");
            for (final ConfigurationNode child2 : extra.childrenList()) {
                component.append(this.deserialize0(child2));
            }
        }
        final Style style = value.get(Style.class, Style.empty());
        if (!style.isEmpty()) {
            component.style(style);
        }
        return (BuildableComponent<?, ?>)component.build();
    }
    
    @Override
    public void serialize(@NotNull final Type type, @Nullable final Component src, @NotNull final ConfigurationNode value) throws SerializationException {
        value.set(null);
        if (src == null) {
            return;
        }
        if (this.stringSerial != null && this.preferString) {
            try {
                value.set(this.stringSerial.serialize(src));
                return;
            }
            catch (final Exception ex) {
                throw new SerializationException(ex);
            }
        }
        if (src instanceof TextComponent) {
            value.node("text").set(((TextComponent)src).content());
        }
        else if (src instanceof TranslatableComponent) {
            final TranslatableComponent tc = (TranslatableComponent)src;
            value.node("translate").set(tc.key());
            if (!tc.arguments().isEmpty()) {
                final ConfigurationNode with = value.node("with");
                for (final TranslationArgument arg : tc.arguments()) {
                    with.appendListNode().set(TranslationArgument.class, arg);
                }
            }
            value.node("fallback").set(tc.fallback());
        }
        else if (src instanceof ScoreComponent) {
            final ScoreComponent sc = (ScoreComponent)src;
            final ConfigurationNode score = value.node("score");
            score.node("name").set(sc.name());
            score.node("objective").set(sc.objective());
            final String scoreValue = sc.value();
            if (scoreValue != null) {
                score.node("value").set(scoreValue);
            }
        }
        else if (src instanceof SelectorComponent) {
            value.node("selector").set(((SelectorComponent)src).pattern());
        }
        else if (src instanceof KeybindComponent) {
            value.node("keybind").set(((KeybindComponent)src).keybind());
        }
        else {
            if (!(src instanceof NBTComponent)) {
                throw notSureHowToSerialize(src);
            }
            final NBTComponent<?, ?> nc = (NBTComponent<?, ?>)src;
            value.node("nbt").set(nc.nbtPath());
            value.node("interpret").set(nc.interpret());
            if (src instanceof BlockNBTComponent) {
                value.node("block").set(BlockNBTPosSerializer.INSTANCE.type(), ((BlockNBTComponent)nc).pos());
            }
            else if (src instanceof EntityNBTComponent) {
                value.node("entity").set(((EntityNBTComponent)nc).selector());
            }
            else {
                if (!(src instanceof StorageNBTComponent)) {
                    throw notSureHowToSerialize(src);
                }
                value.node("storage").set(KeySerializer.INSTANCE.type(), ((StorageNBTComponent)nc).storage());
            }
        }
        final List<Component> children = src.children();
        if (!children.isEmpty()) {
            value.node("extra").set(ComponentTypeSerializer.LIST_TYPE, children);
        }
        if (src.hasStyling()) {
            value.set(Style.class, src.style());
        }
    }
    
    private static <C extends NBTComponent<C, B>, B extends NBTComponentBuilder<C, B>> B nbt(final B builder, final String nbt, final boolean interpret) {
        return ((NBTComponentBuilder<C, NBTComponentBuilder<NBTComponent, B>>)builder).nbtPath(nbt).interpret(interpret);
    }
    
    private static SerializationException notSureHowToDeserialize(final ConfigurationNode element) {
        return new SerializationException("Don't know how to turn " + element + " into a Component");
    }
    
    private static SerializationException notSureHowToSerialize(final Component component) {
        return new SerializationException("Don't know how to serialize " + component + " as a Component");
    }
    
    static {
        LIST_TYPE = new TypeToken<List<Component>>() {};
    }
}
