// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra;

import ru.cwcode.commands.extra.command.argument.KeyArgument;
import ru.cwcode.commands.Argument;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.BiFunction;
import ru.cwcode.commands.api.Sender;

public class RepositoryAccessor<E, K, S extends Sender>
{
    private final BiFunction<E, S, K> elementToKey;
    private final BiFunction<K, S, E> keyToElement;
    private final Function<K, String> keyToString;
    private final Function<String, K> stringToKey;
    private final Function<S, Collection<K>> keys;
    
    public RepositoryAccessor(final BiFunction<E, S, K> elementToKey, final BiFunction<K, S, E> keyToElement, final Function<K, String> keyToString, final Function<String, K> stringToKey, final Function<S, Collection<K>> keys) {
        this.elementToKey = elementToKey;
        this.keyToElement = keyToElement;
        this.keyToString = keyToString;
        this.stringToKey = stringToKey;
        this.keys = keys;
    }
    
    public Collection<K> keys(final S sender) {
        return this.keys.apply(sender);
    }
    
    public K elementToKey(final E element, final S sender) {
        return this.elementToKey.apply(element, sender);
    }
    
    public E keyToElement(final S sender, final K key) {
        return this.keyToElement.apply(key, sender);
    }
    
    public String keyToString(final K key) {
        return this.keyToString.apply(key);
    }
    
    public K stringToKey(final String string) {
        return this.stringToKey.apply(string);
    }
    
    public Argument keyArgument() {
        return new KeyArgument<Object, Object, Object>(this);
    }
}
