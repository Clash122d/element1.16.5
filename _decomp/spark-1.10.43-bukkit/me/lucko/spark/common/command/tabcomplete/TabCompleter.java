// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.command.tabcomplete;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class TabCompleter
{
    private final Map<Integer, CompletionSupplier> suppliers;
    private int from;
    
    public static TabCompleter create() {
        return new TabCompleter();
    }
    
    public static List<String> completeForOpts(final List<String> args, final String... options) {
        final List<String> opts = new ArrayList<String>(Arrays.asList(options));
        opts.removeAll(args);
        return create().from(0, CompletionSupplier.startsWith(opts)).complete(args);
    }
    
    private TabCompleter() {
        this.suppliers = new HashMap<Integer, CompletionSupplier>();
        this.from = Integer.MAX_VALUE;
    }
    
    public TabCompleter at(final int position, final CompletionSupplier supplier) {
        Preconditions.checkState(position < this.from);
        this.suppliers.put(position, supplier);
        return this;
    }
    
    public TabCompleter from(final int position, final CompletionSupplier supplier) {
        Preconditions.checkState(this.from == Integer.MAX_VALUE);
        this.suppliers.put(position, supplier);
        this.from = position;
        return this;
    }
    
    public List<String> complete(final List<String> args) {
        int lastIndex = 0;
        final String partial;
        if (args.isEmpty() || (partial = args.get(lastIndex = args.size() - 1)).trim().isEmpty()) {
            return this.getCompletions(lastIndex, "");
        }
        return this.getCompletions(lastIndex, partial);
    }
    
    private List<String> getCompletions(final int position, final String partial) {
        if (position >= this.from) {
            return this.suppliers.get(this.from).supplyCompletions(partial);
        }
        return this.suppliers.getOrDefault(position, CompletionSupplier.EMPTY).supplyCompletions(partial);
    }
}
