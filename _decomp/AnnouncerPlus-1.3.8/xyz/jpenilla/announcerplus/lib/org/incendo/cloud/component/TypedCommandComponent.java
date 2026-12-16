// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor.ComponentPreprocessor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKeyHolder;

@API(status = API.Status.STABLE)
public final class TypedCommandComponent<C, T> extends CommandComponent<C> implements CloudKeyHolder<T>
{
    TypedCommandComponent(final String name, final ArgumentParser<C, ?> parser, final TypeToken<?> valueType, final Description description, final ComponentType componentType, final DefaultValue<C, ?> defaultValue, final SuggestionProvider<C> suggestionProvider, final Collection<ComponentPreprocessor<C>> componentPreprocessors) {
        super(name, parser, valueType, description, componentType, defaultValue, suggestionProvider, componentPreprocessors);
    }
    
    @Override
    public TypeToken<T> valueType() {
        return (TypeToken<T>)super.valueType();
    }
    
    @Override
    public ArgumentParser<C, T> parser() {
        return (ArgumentParser<C, T>)super.parser();
    }
    
    @Override
    public DefaultValue<C, T> defaultValue() {
        return (DefaultValue<C, T>)super.defaultValue();
    }
    
    @Override
    public CloudKey<T> key() {
        return CloudKey.of(this.name(), this.valueType());
    }
}
