// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class KeyedPage<R>
{
    private final List<Order<? super R>> keyDefinition;
    private final Page page;
    private final List<Comparable<?>> key;
    private final KeyInterpretation keyInterpretation;
    
    KeyedPage(final List<Order<? super R>> keyDefinition, final Page page) {
        this(keyDefinition, page, null, KeyInterpretation.NO_KEY);
    }
    
    KeyedPage(final List<Order<? super R>> keyDefinition, final Page page, final List<Comparable<?>> key, final KeyInterpretation interpretation) {
        this.keyDefinition = Collections.unmodifiableList((List<? extends Order<? super R>>)keyDefinition);
        this.page = page;
        this.key = key;
        this.keyInterpretation = interpretation;
    }
    
    public List<Order<? super R>> getKeyDefinition() {
        return this.keyDefinition;
    }
    
    public Page getPage() {
        return this.page;
    }
    
    public List<Comparable<?>> getKey() {
        return this.key;
    }
    
    public KeyInterpretation getKeyInterpretation() {
        return this.keyInterpretation;
    }
    
    @Internal
    public KeyedPage<R> nextPage(final List<Comparable<?>> keyOfLastResultOnThisPage) {
        return new KeyedPage<R>(this.keyDefinition, this.page.next(), keyOfLastResultOnThisPage, KeyInterpretation.KEY_OF_LAST_ON_PREVIOUS_PAGE);
    }
    
    @Internal
    public KeyedPage<R> previousPage(final List<Comparable<?>> keyOfFirstResultOnThisPage) {
        if (this.page.isFirst()) {
            return null;
        }
        return new KeyedPage<R>(this.keyDefinition, this.page.previous(), keyOfFirstResultOnThisPage, KeyInterpretation.KEY_OF_FIRST_ON_NEXT_PAGE);
    }
    
    @Internal
    public KeyedPage<R> withKey(final List<Comparable<?>> key, final KeyInterpretation interpretation) {
        return new KeyedPage<R>(this.keyDefinition, this.page, key, interpretation);
    }
    
    public enum KeyInterpretation
    {
        KEY_OF_LAST_ON_PREVIOUS_PAGE, 
        KEY_OF_FIRST_ON_NEXT_PAGE, 
        NO_KEY;
    }
}
