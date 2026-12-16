// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.lang.reflect.Field;
import java.util.Collection;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.lang.Lang;
import java.util.Locale;
import org.by1337.blib.command.StringReader;
import java.util.function.Supplier;
import java.util.List;
import org.bukkit.Sound;
import java.util.Map;

public class ArgumentSound<T> extends Argument<T>
{
    private static final Map<String, Sound> LOOKUP_BY_NAME;
    private static final List<String> KEYS_LIST;
    private static final List<String> FIRST_TWENTY_ITEMS;
    
    public ArgumentSound(final String name) {
        super(name, List::of);
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        final String str = reader.hasNext() ? ArgumentUtils.readString(reader) : "";
        if (str.isEmpty()) {
            return;
        }
        final Sound sound = ArgumentSound.LOOKUP_BY_NAME.get(str.toLowerCase(Locale.ENGLISH));
        if (sound == null) {
            throw new CommandSyntaxError(Lang.getMessage("constant-not-found-more"), new Object[] { str, ArgumentSound.KEYS_LIST.subList(0, 5), ArgumentSound.KEYS_LIST.size() - 10 });
        }
        argumentMap.put(this.name, sound);
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        final String str = reader.hasNext() ? ArgumentUtils.readString(reader) : "";
        if (str.isEmpty()) {
            this.addSuggestions(builder, ArgumentSound.FIRST_TWENTY_ITEMS);
        }
        else {
            final List<String> result = new ArrayList<String>();
            final String input = str.toLowerCase(Locale.ENGLISH);
            int x = 0;
            for (final String s : ArgumentSound.KEYS_LIST) {
                if (s.startsWith(input)) {
                    result.add(s);
                    if (x++ > 30) {
                        break;
                    }
                    continue;
                }
            }
            this.addSuggestions(builder, result);
        }
    }
    
    static {
        LOOKUP_BY_NAME = new HashMap<String, Sound>();
        if (Sound.class.isEnum()) {
            for (final Sound value : Sound.values()) {
                ArgumentSound.LOOKUP_BY_NAME.put(value.name().toLowerCase(Locale.ENGLISH), value);
                ArgumentSound.LOOKUP_BY_NAME.put(value.getKey().toString(), value);
                ArgumentSound.LOOKUP_BY_NAME.put(value.getKey().getKey(), value);
            }
        }
        else {
            try {
                for (final Field field : Sound.class.getFields()) {
                    field.setAccessible(true);
                    if (Modifier.isStatic(field.getModifiers())) {
                        if (field.getType() == Sound.class) {
                            final Sound sound = (Sound)field.get(null);
                            ArgumentSound.LOOKUP_BY_NAME.put(field.getName().toLowerCase(Locale.ENGLISH), sound);
                            ArgumentSound.LOOKUP_BY_NAME.put(sound.getKey().toString(), sound);
                            ArgumentSound.LOOKUP_BY_NAME.put(sound.getKey().getKey(), sound);
                        }
                    }
                }
            }
            catch (final Throwable t) {
                throw new ExceptionInInitializerError(t);
            }
        }
        KEYS_LIST = List.copyOf((Collection<? extends String>)ArgumentSound.LOOKUP_BY_NAME.keySet());
        FIRST_TWENTY_ITEMS = ArgumentSound.KEYS_LIST.subList(0, 20);
    }
}
