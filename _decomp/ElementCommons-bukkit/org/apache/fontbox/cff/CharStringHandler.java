// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public abstract class CharStringHandler
{
    public List<Number> handleSequence(final List<Object> sequence) {
        final List<Number> numbers = new ArrayList<Number>();
        for (final Object obj : sequence) {
            if (obj instanceof CharStringCommand) {
                final List<Number> results = this.handleCommand(numbers, (CharStringCommand)obj);
                numbers.clear();
                if (results == null) {
                    continue;
                }
                numbers.addAll(results);
            }
            else {
                numbers.add((Number)obj);
            }
        }
        return numbers;
    }
    
    public abstract List<Number> handleCommand(final List<Number> p0, final CharStringCommand p1);
}
