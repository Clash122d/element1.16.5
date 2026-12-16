// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.velocity;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Map;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import ru.cwcode.tkach.locale.Message;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import ru.cwcode.tkach.locale.placeholders.UnparsedString;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Placeholders;

public class PlaceholdersVelocity implements Placeholders
{
    private final HashMap<String, Object> resolvers;
    
    public PlaceholdersVelocity() {
        this.resolvers = new HashMap<String, Object>();
    }
    
    public PlaceholdersVelocity(final String key, final String value) {
        this.resolvers = new HashMap<String, Object>();
        this.add(key, value);
    }
    
    public PlaceholdersVelocity(final TagResolver resolver) {
        this.resolvers = new HashMap<String, Object>();
        this.add(resolver);
    }
    
    @Override
    public Placeholders add(final String key, final String value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public Placeholders unparsed(final String key, final String value) {
        this.resolvers.put(key.toLowerCase(), new UnparsedString(value));
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final double value) {
        return this.add(key, String.valueOf(value));
    }
    
    @Override
    public Placeholders add(final String key, final int value) {
        return this.add(key, String.valueOf(value));
    }
    
    @Override
    public Placeholders add(final String key, final float value) {
        return this.add(key, String.valueOf(value));
    }
    
    @Override
    public Placeholders add(final String key, final long value) {
        return this.add(key, String.valueOf(value));
    }
    
    @Override
    public Placeholders add(final String key, final boolean value) {
        return this.add(key, String.valueOf(value));
    }
    
    @Override
    public Placeholders add(final Object tagResolver) {
        this.resolvers.put(NanoID.randomNanoId(), tagResolver);
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final Component value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final Message message) {
        this.resolvers.put(key, message.serialize());
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final Object value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public TagResolver[] getResolvers() {
        final Object[] resolvers = MiniLocale.getInstance().placeholderTypesRegistry().convert(this.resolvers);
        return Arrays.copyOf(resolvers, resolvers.length, (Class<? extends TagResolver[]>)TagResolver[].class);
    }
    
    @Override
    public Map<String, Object> getRaw() {
        return this.resolvers;
    }
    
    @Override
    public Placeholders merge(final Placeholders other) {
        for (final Map.Entry<String, Object> entry : other.getRaw().entrySet()) {
            this.resolvers.putIfAbsent(entry.getKey(), entry.getValue());
        }
        return this;
    }
}
