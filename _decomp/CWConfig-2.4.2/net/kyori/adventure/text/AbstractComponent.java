// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import net.kyori.examination.Examiner;
import net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.kyori.examination.string.StringExaminer;
import net.kyori.adventure.util.Buildable;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import net.kyori.adventure.text.format.Style;
import java.util.List;
import org.jetbrains.annotations.Debug;

@Debug.Renderer(text = "this.debuggerString()", childrenArray = "this.children().toArray()", hasChildren = "!this.children().isEmpty()")
public abstract class AbstractComponent implements Component
{
    protected final List<Component> children;
    protected final Style style;
    
    static List<Component> asComponents(final List<? extends ComponentLike> list) {
        return asComponents(list, false);
    }
    
    static List<Component> asComponents(final List<? extends ComponentLike> list, final boolean allowEmpty) {
        if (list.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Component> components = new ArrayList<Component>(list.size());
        for (int i = 0, size = list.size(); i < size; ++i) {
            final ComponentLike like = (ComponentLike)list.get(i);
            final Component component = like.asComponent();
            if (allowEmpty || component != Component.empty()) {
                components.add(component);
            }
        }
        return Collections.unmodifiableList((List<? extends Component>)components);
    }
    
    static <T> List<T> addOne(final List<T> oldList, final T newElement) {
        if (oldList.isEmpty()) {
            return Collections.singletonList(newElement);
        }
        final List<T> newList = new ArrayList<T>(oldList.size() + 1);
        newList.addAll((Collection<? extends T>)oldList);
        newList.add(newElement);
        return newList;
    }
    
    protected AbstractComponent(final List<? extends ComponentLike> children, final Style style) {
        this.children = asComponents(children);
        this.style = style;
    }
    
    @Override
    public final List<Component> children() {
        return this.children;
    }
    
    @Override
    public final Style style() {
        return this.style;
    }
    
    @Override
    public Component replaceText(final Consumer<TextReplacementConfig.Builder> configurer) {
        Objects.requireNonNull(configurer, "configurer");
        return this.replaceText(Buildable.configureAndBuild(TextReplacementConfig.builder(), configurer));
    }
    
    @Override
    public Component replaceText(final TextReplacementConfig config) {
        Objects.requireNonNull(config, "replacement");
        if (!(config instanceof TextReplacementConfigImpl)) {
            throw new IllegalArgumentException("Provided replacement was a custom TextReplacementConfig implementation, which is not supported.");
        }
        return TextReplacementRenderer.INSTANCE.render((Component)this, ((TextReplacementConfigImpl)config).createState());
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AbstractComponent)) {
            return false;
        }
        final AbstractComponent that = (AbstractComponent)other;
        return Objects.equals(this.children, that.children) && Objects.equals(this.style, that.style);
    }
    
    @Override
    public int hashCode() {
        int result = this.children.hashCode();
        result = 31 * result + this.style.hashCode();
        return result;
    }
    
    private String debuggerString() {
        return StringExaminer.simpleEscaping().examine(this.examinableName(), this.examinablePropertiesWithoutChildren());
    }
    
    protected Stream<? extends ExaminableProperty> examinablePropertiesWithoutChildren() {
        return Stream.of(ExaminableProperty.of("style", this.style));
    }
    
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(this.examinablePropertiesWithoutChildren(), (Stream<? extends ExaminableProperty>)Stream.of(ExaminableProperty.of("children", this.children)));
    }
    
    @Override
    public String toString() {
        return this.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
}
