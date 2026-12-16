// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.nbt;

import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.LongArrayTag;
import com.viaversion.nbt.tag.IntArrayTag;
import com.viaversion.nbt.tag.ByteArrayTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.DoubleTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.LongTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ShortTag;
import com.viaversion.nbt.tag.ByteTag;
import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.StorageNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.BlockNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.nbt.EntityNbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.NbtComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.SelectorComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.ScoreComponent;
import com.viaversion.viaversion.libs.mcstructs.text.components.KeybindComponent;
import java.util.ArrayList;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.libs.mcstructs.text.components.StringComponent;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.util.function.Function;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.IStyleSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.v1_20_3.CodecUtils_v1_20_3;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.subtypes.ITextComponentSerializer;

public class NbtTextSerializer_v1_20_3 implements ITextComponentSerializer<Tag>, CodecUtils_v1_20_3
{
    private final IStyleSerializer<Tag> styleSerializer;
    
    public NbtTextSerializer_v1_20_3(final Function<NbtTextSerializer_v1_20_3, IStyleSerializer<Tag>> styleSerializer) {
        this.styleSerializer = styleSerializer.apply(this);
    }
    
    @Override
    public IStyleSerializer<Tag> getStyleSerializer() {
        return this.styleSerializer;
    }
    
    @Override
    public Tag serialize(final ATextComponent object) {
        final CompoundTag out = new CompoundTag();
        if (object instanceof StringComponent) {
            final StringComponent component = (StringComponent)object;
            if (component.getSiblings().isEmpty() && component.getStyle().isEmpty()) {
                return new StringTag(component.getText());
            }
            out.putString("text", component.getText());
        }
        else if (object instanceof TranslationComponent) {
            final TranslationComponent component2 = (TranslationComponent)object;
            out.putString("translate", component2.getKey());
            if (component2.getFallback() != null) {
                out.putString("fallback", component2.getFallback());
            }
            if (component2.getArgs().length > 0) {
                final List<Tag> args = new ArrayList<Tag>();
                for (final Object arg : component2.getArgs()) {
                    args.add(this.convert(arg));
                }
                out.put("with", this.optimizeAndConvert(args));
            }
        }
        else if (object instanceof KeybindComponent) {
            final KeybindComponent component3 = (KeybindComponent)object;
            out.putString("keybind", component3.getKeybind());
        }
        else if (object instanceof ScoreComponent) {
            final ScoreComponent component4 = (ScoreComponent)object;
            final CompoundTag score = new CompoundTag();
            score.putString("name", component4.getName());
            score.putString("objective", component4.getObjective());
            out.put("score", score);
        }
        else if (object instanceof SelectorComponent) {
            final SelectorComponent component5 = (SelectorComponent)object;
            out.putString("selector", component5.getSelector());
            if (component5.getSeparator() != null) {
                out.put("separator", this.serialize(component5.getSeparator()));
            }
        }
        else {
            if (!(object instanceof NbtComponent)) {
                throw new IllegalArgumentException("Unknown component type: " + object.getClass().getName());
            }
            final NbtComponent component6 = (NbtComponent)object;
            out.putString("nbt", component6.getComponent());
            if (component6.isResolve()) {
                out.putBoolean("interpret", true);
            }
            if (component6 instanceof EntityNbtComponent) {
                final EntityNbtComponent entityComponent = (EntityNbtComponent)component6;
                out.putString("entity", entityComponent.getSelector());
            }
            else if (component6 instanceof BlockNbtComponent) {
                final BlockNbtComponent blockNbtComponent = (BlockNbtComponent)component6;
                out.putString("block", blockNbtComponent.getPos());
            }
            else {
                if (!(component6 instanceof StorageNbtComponent)) {
                    throw new IllegalArgumentException("Unknown Nbt component type: " + component6.getClass().getName());
                }
                final StorageNbtComponent storageNbtComponent = (StorageNbtComponent)component6;
                out.putString("storage", storageNbtComponent.getId().get());
            }
        }
        final CompoundTag style = this.styleSerializer.serialize(object.getStyle());
        if (!style.isEmpty()) {
            out.putAll(style);
        }
        if (!object.getSiblings().isEmpty()) {
            final List<Tag> siblings = new ArrayList<Tag>();
            for (final ATextComponent sibling : object.getSiblings()) {
                siblings.add(this.serialize(sibling));
            }
            out.put("extra", this.optimizeAndConvert(siblings));
        }
        return out;
    }
    
    protected Tag convert(final Object object) {
        if (object instanceof Boolean) {
            return new ByteTag((byte)(((boolean)object) ? 1 : 0));
        }
        if (object instanceof Byte) {
            return new ByteTag((byte)object);
        }
        if (object instanceof Short) {
            return new ShortTag((short)object);
        }
        if (object instanceof Integer) {
            return new IntTag((int)object);
        }
        if (object instanceof Long) {
            return new LongTag((long)object);
        }
        if (object instanceof Float) {
            return new FloatTag((float)object);
        }
        if (object instanceof Double) {
            return new DoubleTag((double)object);
        }
        if (object instanceof String) {
            return new StringTag((String)object);
        }
        if (object instanceof ATextComponent) {
            return this.serialize((ATextComponent)object);
        }
        throw new IllegalArgumentException("Unknown object type: " + object.getClass().getName());
    }
    
    protected Tag optimizeAndConvert(final List<Tag> tags) {
        final Tag commonType = this.getCommonType(tags);
        if (commonType == null) {
            final ListTag<CompoundTag> out = new ListTag<CompoundTag>();
            for (final Tag tag : tags) {
                if (tag instanceof CompoundTag) {
                    out.add((CompoundTag)tag);
                }
                else {
                    final CompoundTag marker = new CompoundTag();
                    marker.put("", tag);
                    out.add(marker);
                }
            }
            return out;
        }
        if (commonType instanceof ByteTag) {
            final byte[] bytes = new byte[tags.size()];
            for (int i = 0; i < tags.size(); ++i) {
                bytes[i] = tags.get(i).getValue();
            }
            return new ByteArrayTag(bytes);
        }
        if (commonType instanceof IntTag) {
            final int[] ints = new int[tags.size()];
            for (int i = 0; i < tags.size(); ++i) {
                ints[i] = tags.get(i).getValue();
            }
            return new IntArrayTag(ints);
        }
        if (commonType instanceof LongTag) {
            final long[] longs = new long[tags.size()];
            for (int i = 0; i < tags.size(); ++i) {
                longs[i] = tags.get(i).getValue();
            }
            return new LongArrayTag(longs);
        }
        final ListTag<Tag> out2 = new ListTag<Tag>();
        for (final Tag tag : tags) {
            out2.add(tag);
        }
        return out2;
    }
    
    protected Tag getCommonType(final List<Tag> tags) {
        if (tags.size() == 1) {
            return tags.get(0);
        }
        final Tag type = tags.get(0);
        for (int i = 1; i < tags.size(); ++i) {
            if (type.getClass() != tags.get(i).getClass()) {
                return null;
            }
        }
        return type;
    }
    
    @Override
    public ATextComponent deserialize(final Tag object) {
        if (object instanceof StringTag) {
            return new StringComponent(((StringTag)object).getValue());
        }
        if (object instanceof ListTag) {
            if (((ListTag)object).isEmpty()) {
                throw new IllegalArgumentException("Empty list tag");
            }
            final ListTag<Tag> listTag = (ListTag<Tag>)object;
            final ATextComponent[] components = new ATextComponent[listTag.size()];
            for (int i = 0; i < listTag.size(); ++i) {
                components[i] = this.deserialize(listTag.get(i));
            }
            if (components.length == 1) {
                return components[0];
            }
            final ATextComponent parent = components[0];
            for (int j = 1; j < components.length; ++j) {
                parent.append(components[j]);
            }
            return parent;
        }
        else {
            if (!(object instanceof CompoundTag)) {
                throw new IllegalArgumentException("Unknown component type: " + object.getClass());
            }
            ATextComponent component = null;
            final CompoundTag tag = (CompoundTag)object;
            final String type = (tag.get("type") instanceof StringTag) ? ((StringTag)tag.get("type")).getValue() : null;
            if (tag.get("text") instanceof StringTag && (type == null || type.equals("text"))) {
                component = new StringComponent((tag.get("text") instanceof StringTag) ? ((StringTag)tag.get("text")).getValue() : "");
            }
            else if (tag.get("translate") instanceof StringTag && (type == null || type.equals("translatable"))) {
                final String key = (tag.get("translate") instanceof StringTag) ? ((StringTag)tag.get("translate")).getValue() : "";
                final String fallback = (tag.get("fallback") instanceof StringTag) ? ((StringTag)tag.get("fallback")).getValue() : null;
                if (tag.contains("with")) {
                    final List<Tag> with = this.unwrapMarkers(this.getArrayOrList(tag, "with"));
                    final Object[] args = new Object[with.size()];
                    for (int k = 0; k < with.size(); ++k) {
                        final Tag arg = with.get(k);
                        if (arg instanceof NumberTag) {
                            args[k] = ((NumberTag)arg).getValue();
                        }
                        else if (arg instanceof StringTag) {
                            args[k] = ((StringTag)arg).getValue();
                        }
                        else {
                            args[k] = this.deserialize(arg);
                        }
                    }
                    component = new TranslationComponent(key, args).setFallback(fallback);
                }
                else {
                    component = new TranslationComponent(key, new Object[0]).setFallback(fallback);
                }
            }
            else if (tag.get("keybind") instanceof StringTag && (type == null || type.equals("keybind"))) {
                component = new KeybindComponent((tag.get("keybind") instanceof StringTag) ? ((StringTag)tag.get("keybind")).getValue() : "");
            }
            else if (tag.get("score") instanceof CompoundTag && ((CompoundTag)((tag.get("score") instanceof CompoundTag) ? tag.get("score") : new CompoundTag())).get("name") instanceof StringTag && ((CompoundTag)((tag.get("score") instanceof CompoundTag) ? tag.get("score") : new CompoundTag())).get("objective") instanceof StringTag && (type == null || type.equals("score"))) {
                final CompoundTag score = (CompoundTag)((tag.get("score") instanceof CompoundTag) ? tag.get("score") : new CompoundTag());
                final String name = (score.get("name") instanceof StringTag) ? ((StringTag)score.get("name")).getValue() : "";
                final String objective = (score.get("objective") instanceof StringTag) ? ((StringTag)score.get("objective")).getValue() : "";
                component = new ScoreComponent(name, objective);
            }
            else if (tag.get("selector") instanceof StringTag && (type == null || type.equals("selector"))) {
                final String selector = (tag.get("selector") instanceof StringTag) ? ((StringTag)tag.get("selector")).getValue() : "";
                ATextComponent separator = null;
                if (tag.contains("separator")) {
                    separator = this.deserialize(tag.get("separator"));
                }
                component = new SelectorComponent(selector, separator);
            }
            else {
                if (!(tag.get("nbt") instanceof StringTag) || (type != null && !type.equals("nbt"))) {
                    throw new IllegalArgumentException("Unknown component type: " + tag.getClass());
                }
                final String nbt = (tag.get("nbt") instanceof StringTag) ? ((StringTag)tag.get("nbt")).getValue() : "";
                final boolean interpret = tag.get("interpret") instanceof ByteTag && ((ByteTag)tag.get("interpret")).asBoolean();
                ATextComponent separator2 = null;
                if (tag.contains("separator")) {
                    try {
                        separator2 = this.deserialize(tag.get("separator"));
                    }
                    catch (final Throwable t) {}
                }
                final String source = (tag.get("source") instanceof StringTag) ? ((StringTag)tag.get("source")).getValue() : null;
                boolean typeFound = false;
                Label_1327: {
                    if (tag.get("entity") instanceof StringTag && (source == null || source.equals("entity"))) {
                        component = new EntityNbtComponent(nbt, interpret, separator2, (tag.get("entity") instanceof StringTag) ? ((StringTag)tag.get("entity")).getValue() : "");
                        typeFound = true;
                    }
                    else if (tag.get("block") instanceof StringTag && (source == null || source.equals("block"))) {
                        component = new BlockNbtComponent(nbt, interpret, separator2, (tag.get("block") instanceof StringTag) ? ((StringTag)tag.get("block")).getValue() : "");
                        typeFound = true;
                    }
                    else if (tag.get("storage") instanceof StringTag) {
                        if (source != null) {
                            if (!source.equals("storage")) {
                                break Label_1327;
                            }
                        }
                        try {
                            component = new StorageNbtComponent(nbt, interpret, separator2, Identifier.of((tag.get("storage") instanceof StringTag) ? ((StringTag)tag.get("storage")).getValue() : ""));
                            typeFound = true;
                        }
                        catch (final Throwable t2) {}
                    }
                }
                if (!typeFound) {
                    throw new IllegalArgumentException("Unknown Nbt component type: " + tag.getClass());
                }
            }
            final Style style = this.styleSerializer.deserialize(tag);
            if (!style.isEmpty()) {
                component.setStyle(style);
            }
            if (tag.contains("extra")) {
                if (!(tag.get("extra") instanceof ListTag)) {
                    throw new IllegalArgumentException("Expected list tag for 'extra' tag");
                }
                final ListTag<Tag> extraTag = (tag.get("extra") instanceof ListTag) ? ((ListTag)tag.get("extra")) : new ListTag<Tag>();
                if (extraTag.isEmpty()) {
                    throw new IllegalArgumentException("Empty extra list tag");
                }
                final List<Tag> unwrapped = this.unwrapMarkers(extraTag);
                final ATextComponent[] extra = new ATextComponent[unwrapped.size()];
                for (int k = 0; k < unwrapped.size(); ++k) {
                    extra[k] = this.deserialize((Tag)unwrapped.get(k));
                }
                component.append(extra);
            }
            return component;
        }
    }
    
    protected ListTag<?> getArrayOrList(final CompoundTag tag, final String key) {
        if (tag.get(key) instanceof ListTag) {
            return (tag.get(key) instanceof ListTag) ? ((ListTag)tag.get(key)) : new ListTag<Object>();
        }
        if (tag.get(key) instanceof ByteArrayTag) {
            return ((ByteArrayTag)tag.get(key)).toListTag();
        }
        if (tag.get(key) instanceof IntArrayTag) {
            return ((IntArrayTag)tag.get(key)).toListTag();
        }
        if (tag.get(key) instanceof LongArrayTag) {
            return ((LongArrayTag)tag.get(key)).toListTag();
        }
        throw new IllegalArgumentException("Expected array or list tag for '" + key + "' tag");
    }
}
