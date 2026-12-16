// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.by1337.blib.chat.Placeholderable;

public class MultiPlaceholder implements Placeholderable
{
    private final List<Placeholderable> arr;
    
    public MultiPlaceholder(final Placeholderable... placeholderables) {
        this.arr = new ArrayList<Placeholderable>(List.of(placeholderables));
    }
    
    public void add(final Placeholderable placeholderable) {
        this.arr.add(placeholderable);
    }
    
    @Override
    public String replace(final String string) {
        String s = string;
        for (final Placeholderable placeholderable : this.arr) {
            s = placeholderable.replace(s);
        }
        return s;
    }
}
