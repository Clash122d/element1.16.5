// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.event;

import net.kyori.adventure.util.Index;
import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.adventure.text.format.Style;
import java.util.function.UnaryOperator;
import net.kyori.adventure.text.renderer.ComponentRenderer;
import java.util.Objects;
import java.util.UUID;
import net.kyori.adventure.key.Keyed;
import net.kyori.adventure.nbt.api.BinaryTagHolder;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.format.StyleBuilderApplicable;
import net.kyori.examination.Examinable;

public final class HoverEvent<V> implements Examinable, HoverEventSource<V>, StyleBuilderApplicable
{
    private final Action<V> action;
    private final V value;
    
    public static HoverEvent<Component> showText(final ComponentLike text) {
        return showText(text.asComponent());
    }
    
    public static HoverEvent<Component> showText(final Component text) {
        return new HoverEvent<Component>(Action.SHOW_TEXT, text);
    }
    
    public static HoverEvent<ShowItem> showItem(final Key item, final int count) {
        return showItem(item, count, null);
    }
    
    public static HoverEvent<ShowItem> showItem(final Keyed item, final int count) {
        return showItem(item, count, null);
    }
    
    public static HoverEvent<ShowItem> showItem(final Key item, final int count, final BinaryTagHolder nbt) {
        return showItem(ShowItem.of(item, count, nbt));
    }
    
    public static HoverEvent<ShowItem> showItem(final Keyed item, final int count, final BinaryTagHolder nbt) {
        return showItem(ShowItem.of(item, count, nbt));
    }
    
    public static HoverEvent<ShowItem> showItem(final ShowItem item) {
        return new HoverEvent<ShowItem>(Action.SHOW_ITEM, item);
    }
    
    public static HoverEvent<ShowEntity> showEntity(final Key type, final UUID id) {
        return showEntity(type, id, null);
    }
    
    public static HoverEvent<ShowEntity> showEntity(final Keyed type, final UUID id) {
        return showEntity(type, id, null);
    }
    
    public static HoverEvent<ShowEntity> showEntity(final Key type, final UUID id, final Component name) {
        return showEntity(ShowEntity.of(type, id, name));
    }
    
    public static HoverEvent<ShowEntity> showEntity(final Keyed type, final UUID id, final Component name) {
        return showEntity(ShowEntity.of(type, id, name));
    }
    
    public static HoverEvent<ShowEntity> showEntity(final ShowEntity entity) {
        return new HoverEvent<ShowEntity>(Action.SHOW_ENTITY, entity);
    }
    
    public static <V> HoverEvent<V> hoverEvent(final Action<V> action, final V value) {
        return new HoverEvent<V>(action, value);
    }
    
    private HoverEvent(final Action<V> action, final V value) {
        this.action = Objects.requireNonNull(action, "action");
        this.value = Objects.requireNonNull(value, "value");
    }
    
    public Action<V> action() {
        return this.action;
    }
    
    public V value() {
        return this.value;
    }
    
    public HoverEvent<V> value(final V value) {
        return new HoverEvent<V>(this.action, value);
    }
    
    public <C> HoverEvent<V> withRenderedValue(final ComponentRenderer<C> renderer, final C context) {
        final V oldValue = this.value;
        final V newValue = ((Action<Object>)this.action).renderer.render(renderer, context, oldValue);
        if (newValue != oldValue) {
            return new HoverEvent<V>(this.action, newValue);
        }
        return this;
    }
    
    @Override
    public HoverEvent<V> asHoverEvent() {
        return this;
    }
    
    @Override
    public HoverEvent<V> asHoverEvent(final UnaryOperator<V> op) {
        if (op == UnaryOperator.identity()) {
            return this;
        }
        return new HoverEvent<V>(this.action, op.apply(this.value));
    }
    
    @Override
    public void styleApply(final Style.Builder style) {
        style.hoverEvent(this);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final HoverEvent<?> that = (HoverEvent<?>)other;
        return this.action == that.action && this.value.equals(that.value);
    }
    
    @Override
    public int hashCode() {
        int result = this.action.hashCode();
        result = 31 * result + this.value.hashCode();
        return result;
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("action", this.action), ExaminableProperty.of("value", this.value) });
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
    
    public static final class ShowItem implements Examinable
    {
        private final Key item;
        private final int count;
        private final BinaryTagHolder nbt;
        
        public static ShowItem of(final Key item, final int count) {
            return of(item, count, null);
        }
        
        public static ShowItem of(final Keyed item, final int count) {
            return of(item, count, null);
        }
        
        public static ShowItem of(final Key item, final int count, final BinaryTagHolder nbt) {
            return new ShowItem(Objects.requireNonNull(item, "item"), count, nbt);
        }
        
        public static ShowItem of(final Keyed item, final int count, final BinaryTagHolder nbt) {
            return new ShowItem(Objects.requireNonNull(item, "item").key(), count, nbt);
        }
        
        private ShowItem(final Key item, final int count, final BinaryTagHolder nbt) {
            this.item = item;
            this.count = count;
            this.nbt = nbt;
        }
        
        public Key item() {
            return this.item;
        }
        
        public ShowItem item(final Key item) {
            if (Objects.requireNonNull(item, "item").equals(this.item)) {
                return this;
            }
            return new ShowItem(item, this.count, this.nbt);
        }
        
        public int count() {
            return this.count;
        }
        
        public ShowItem count(final int count) {
            if (count == this.count) {
                return this;
            }
            return new ShowItem(this.item, count, this.nbt);
        }
        
        public BinaryTagHolder nbt() {
            return this.nbt;
        }
        
        public ShowItem nbt(final BinaryTagHolder nbt) {
            if (Objects.equals(nbt, this.nbt)) {
                return this;
            }
            return new ShowItem(this.item, this.count, nbt);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final ShowItem that = (ShowItem)other;
            return this.item.equals(that.item) && this.count == that.count && Objects.equals(this.nbt, that.nbt);
        }
        
        @Override
        public int hashCode() {
            int result = this.item.hashCode();
            result = 31 * result + Integer.hashCode(this.count);
            result = 31 * result + Objects.hashCode(this.nbt);
            return result;
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("item", this.item), ExaminableProperty.of("count", this.count), ExaminableProperty.of("nbt", this.nbt) });
        }
        
        @Override
        public String toString() {
            return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
        }
    }
    
    public static final class ShowEntity implements Examinable
    {
        private final Key type;
        private final UUID id;
        private final Component name;
        
        public static ShowEntity of(final Key type, final UUID id) {
            return of(type, id, null);
        }
        
        public static ShowEntity of(final Keyed type, final UUID id) {
            return of(type, id, null);
        }
        
        public static ShowEntity of(final Key type, final UUID id, final Component name) {
            return new ShowEntity(Objects.requireNonNull(type, "type"), Objects.requireNonNull(id, "id"), name);
        }
        
        public static ShowEntity of(final Keyed type, final UUID id, final Component name) {
            return new ShowEntity(Objects.requireNonNull(type, "type").key(), Objects.requireNonNull(id, "id"), name);
        }
        
        private ShowEntity(final Key type, final UUID id, final Component name) {
            this.type = type;
            this.id = id;
            this.name = name;
        }
        
        public Key type() {
            return this.type;
        }
        
        public ShowEntity type(final Key type) {
            if (Objects.requireNonNull(type, "type").equals(this.type)) {
                return this;
            }
            return new ShowEntity(type, this.id, this.name);
        }
        
        public ShowEntity type(final Keyed type) {
            return this.type(Objects.requireNonNull(type, "type").key());
        }
        
        public UUID id() {
            return this.id;
        }
        
        public ShowEntity id(final UUID id) {
            if (Objects.requireNonNull(id).equals(this.id)) {
                return this;
            }
            return new ShowEntity(this.type, id, this.name);
        }
        
        public Component name() {
            return this.name;
        }
        
        public ShowEntity name(final Component name) {
            if (Objects.equals(name, this.name)) {
                return this;
            }
            return new ShowEntity(this.type, this.id, name);
        }
        
        @Override
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || this.getClass() != other.getClass()) {
                return false;
            }
            final ShowEntity that = (ShowEntity)other;
            return this.type.equals(that.type) && this.id.equals(that.id) && Objects.equals(this.name, that.name);
        }
        
        @Override
        public int hashCode() {
            int result = this.type.hashCode();
            result = 31 * result + this.id.hashCode();
            result = 31 * result + Objects.hashCode(this.name);
            return result;
        }
        
        @Override
        public Stream<? extends ExaminableProperty> examinableProperties() {
            return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("type", this.type), ExaminableProperty.of("id", this.id), ExaminableProperty.of("name", this.name) });
        }
        
        @Override
        public String toString() {
            return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
        }
    }
    
    public static final class Action<V>
    {
        public static final Action<Component> SHOW_TEXT;
        public static final Action<ShowItem> SHOW_ITEM;
        public static final Action<ShowEntity> SHOW_ENTITY;
        public static final Index<String, Action<?>> NAMES;
        private final String name;
        private final Class<V> type;
        private final boolean readable;
        private final Renderer<V> renderer;
        
        Action(final String name, final Class<V> type, final boolean readable, final Renderer<V> renderer) {
            this.name = name;
            this.type = type;
            this.readable = readable;
            this.renderer = renderer;
        }
        
        public Class<V> type() {
            return this.type;
        }
        
        public boolean readable() {
            return this.readable;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        static {
            SHOW_TEXT = new Action<Component>("show_text", Component.class, true, new Renderer<Component>() {
                @Override
                public <C> Component render(final ComponentRenderer<C> renderer, final C context, final Component value) {
                    return renderer.render(value, context);
                }
            });
            SHOW_ITEM = new Action<ShowItem>("show_item", ShowItem.class, true, new Renderer<ShowItem>() {
                @Override
                public <C> ShowItem render(final ComponentRenderer<C> renderer, final C context, final ShowItem value) {
                    return value;
                }
            });
            SHOW_ENTITY = new Action<ShowEntity>("show_entity", ShowEntity.class, true, new Renderer<ShowEntity>() {
                @Override
                public <C> ShowEntity render(final ComponentRenderer<C> renderer, final C context, final ShowEntity value) {
                    if (value.name == null) {
                        return value;
                    }
                    return value.name(renderer.render(value.name, context));
                }
            });
            NAMES = Index.create(constant -> constant.name, (Action[])new Action[] { Action.SHOW_TEXT, Action.SHOW_ITEM, Action.SHOW_ENTITY });
        }
        
        @FunctionalInterface
        interface Renderer<V>
        {
             <C> V render(final ComponentRenderer<C> renderer, final C context, final V value);
        }
    }
}
