// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist;

import com.google.common.collect.HashBasedTable;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.worldguard.blacklist.target.Target;
import com.google.common.base.Preconditions;
import com.sk89q.worldguard.blacklist.target.TargetMatcher;
import com.google.common.collect.Table;

class MatcherIndex
{
    private static final MatcherIndex EMPTY_INSTANCE;
    private final Table<String, TargetMatcher, BlacklistEntry> entries;
    
    private MatcherIndex(final Table<String, TargetMatcher, BlacklistEntry> entries) {
        Preconditions.checkNotNull((Object)entries);
        this.entries = entries;
    }
    
    public List<BlacklistEntry> getEntries(final Target target) {
        final List<BlacklistEntry> found = new ArrayList<BlacklistEntry>();
        for (final Map.Entry<TargetMatcher, BlacklistEntry> entry : this.entries.row((Object)target.getTypeId()).entrySet()) {
            if (entry.getKey().test(target)) {
                found.add(entry.getValue());
            }
        }
        return found;
    }
    
    public int size() {
        return this.entries.size();
    }
    
    public boolean isEmpty() {
        return this.entries.isEmpty();
    }
    
    public static MatcherIndex getEmptyInstance() {
        return MatcherIndex.EMPTY_INSTANCE;
    }
    
    static {
        EMPTY_INSTANCE = new MatcherIndex((Table<String, TargetMatcher, BlacklistEntry>)HashBasedTable.create());
    }
    
    public static class Builder
    {
        private final Table<String, TargetMatcher, BlacklistEntry> entries;
        
        public Builder() {
            this.entries = (Table<String, TargetMatcher, BlacklistEntry>)HashBasedTable.create();
        }
        
        public Builder add(final TargetMatcher matcher, final BlacklistEntry entry) {
            Preconditions.checkNotNull((Object)matcher);
            Preconditions.checkNotNull((Object)this.entries);
            this.entries.put((Object)matcher.getMatchedTypeId(), (Object)matcher, (Object)entry);
            return this;
        }
        
        public MatcherIndex build() {
            return new MatcherIndex(this.entries, null);
        }
    }
}
