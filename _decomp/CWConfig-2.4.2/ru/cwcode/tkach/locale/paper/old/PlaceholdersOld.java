// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.old;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Map;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import ru.cwcode.tkach.locale.placeholders.UnparsedString;
import net.kyori.adventure.text.minimessage.Template;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Placeholders;

public class PlaceholdersOld implements Placeholders
{
    private final HashMap<String, Object> resolvers;
    
    public PlaceholdersOld() {
        this.resolvers = new HashMap<String, Object>();
    }
    
    public PlaceholdersOld(final String key, final String value) {
        this.resolvers = new HashMap<String, Object>();
        this.add(key, value);
    }
    
    public PlaceholdersOld(final Template resolver) {
        this.resolvers = new HashMap<String, Object>();
        this.add((Object)resolver);
    }
    
    @Override
    public PlaceholdersOld add(final String key, final String value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public Placeholders unparsed(final String key, final String value) {
        this.resolvers.put(key.toLowerCase(), new UnparsedString(value));
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final Object template) {
        if (template instanceof final Template t) {
            this.resolvers.put(NanoID.randomNanoId(), t);
        }
        else {
            this.add(NanoID.randomNanoId(), template.toString());
        }
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final Message message) {
        this.resolvers.put(key.toLowerCase(), message.serialize());
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final Component value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public Template[] getResolvers() {
        final Object[] resolvers = MiniLocale.getInstance().placeholderTypesRegistry().convert(this.resolvers);
        return Arrays.copyOf(resolvers, resolvers.length, (Class<? extends Template[]>)Template[].class);
    }
    
    @Override
    public Map<String, Object> getRaw() {
        return this.resolvers;
    }
    
    @Override
    public Placeholders merge(final Placeholders other) {
        for (final Map.Entry<String, Object> entry : other.getRaw().entrySet()) {
            this.resolvers.putIfAbsent(entry.getKey().toLowerCase(), entry.getValue());
        }
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final double value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final int value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final float value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final long value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public PlaceholdersOld add(final String key, final boolean value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
    
    @Override
    public Placeholders add(final String key, final Object value) {
        this.resolvers.put(key.toLowerCase(), value);
        return this;
    }
}
