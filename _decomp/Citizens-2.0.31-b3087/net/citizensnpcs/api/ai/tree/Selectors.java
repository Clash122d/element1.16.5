// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.tree;

import java.util.Collections;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.Comparator;

public class Selectors
{
    private static final Comparator<Behavior> BEHAVIOR_COMPARATOR;
    
    private Selectors() {
    }
    
    public static Function<List<Behavior>, Behavior> prioritySelectionFunction() {
        return new PrioritySelection((Comparator)Selectors.BEHAVIOR_COMPARATOR);
    }
    
    public static Selector.Builder prioritySelector(final Comparator<Behavior> comparator, final Behavior... behaviors) {
        return prioritySelector(comparator, Arrays.asList(behaviors));
    }
    
    public static Selector.Builder prioritySelector(final Comparator<Behavior> comparator, final Collection<Behavior> behaviors) {
        Preconditions.checkArgument(behaviors.size() > 0, (Object)"must have at least one behavior for comparison");
        return Selector.selecting(behaviors).selectionFunction(new PrioritySelection((Comparator)comparator));
    }
    
    static {
        BEHAVIOR_COMPARATOR = ((o1, o2) -> ((Comparable)o1).compareTo(o2));
    }
    
    public static final class PrioritySelection implements Function<List<Behavior>, Behavior>
    {
        private final Comparator<Behavior> comparator;
        
        private PrioritySelection(final Comparator<Behavior> comparator) {
            this.comparator = comparator;
        }
        
        @Override
        public Behavior apply(final List<Behavior> input) {
            Collections.sort(input, this.comparator);
            return input.get(input.size() - 1);
        }
    }
}
