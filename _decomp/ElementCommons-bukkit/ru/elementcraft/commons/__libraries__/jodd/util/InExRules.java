// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.util;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;

public class InExRules<V, P>
{
    public static final Function<String, Predicate<String>> WILDCARD_STRING_MATCHER;
    private final InExType inExType;
    private final Function<P, Predicate<V>> factory;
    private final List<Predicate<V>> includePatterns;
    private final List<Predicate<V>> excludePatterns;
    
    public static InExRules<String, String> blacklist() {
        return new InExRules<String, String>(InExType.BLACKLIST, InExRules.WILDCARD_STRING_MATCHER);
    }
    
    public static InExRules<String, String> whitelist() {
        return new InExRules<String, String>(InExType.WHITELIST, InExRules.WILDCARD_STRING_MATCHER);
    }
    
    public InExRules(final InExType inExType, final Function<P, Predicate<V>> factory) {
        this.includePatterns = new ArrayList<Predicate<V>>();
        this.excludePatterns = new ArrayList<Predicate<V>>();
        this.inExType = inExType;
        this.factory = factory;
    }
    
    public void include(final P pattern) {
        final Predicate<V> matcher = this.factory.apply(pattern);
        this.includePatterns.add(matcher);
    }
    
    public void exclude(final P pattern) {
        final Predicate<V> matcher = this.factory.apply(pattern);
        this.excludePatterns.add(matcher);
    }
    
    public boolean match(final V value) {
        boolean flag = this.inExType == InExType.BLACKLIST;
        if (this.inExType == InExType.BLACKLIST) {
            flag = this.processExcludes(value, flag);
            flag = this.processIncludes(value, flag);
        }
        else {
            flag = this.processIncludes(value, flag);
            flag = this.processExcludes(value, flag);
        }
        return flag;
    }
    
    public boolean apply(final V value, boolean flag) {
        if (this.inExType == InExType.BLACKLIST) {
            flag = this.processExcludes(value, flag);
            flag = this.processIncludes(value, flag);
        }
        else {
            flag = this.processIncludes(value, flag);
            flag = this.processExcludes(value, flag);
        }
        return flag;
    }
    
    protected boolean processIncludes(final V value, boolean include) {
        if (this.includePatterns.isEmpty()) {
            return include;
        }
        if (include) {
            return include;
        }
        for (final Predicate<V> includePredicate : this.includePatterns) {
            if (includePredicate.test(value)) {
                include = true;
                break;
            }
        }
        return include;
    }
    
    protected boolean processExcludes(final V value, boolean include) {
        if (this.excludePatterns.isEmpty()) {
            return include;
        }
        if (!include) {
            return include;
        }
        for (final Predicate<V> excludePredicate : this.excludePatterns) {
            if (excludePredicate.test(value)) {
                include = false;
                break;
            }
        }
        return include;
    }
    
    static {
        WILDCARD_STRING_MATCHER = (pattern -> new Predicate<String>() {
            final String p = pattern;
            final /* synthetic */ String val$pattern;
            
            @Override
            public boolean test(final String value) {
                return Wildcard.match(value, this.p);
            }
        });
    }
    
    public enum InExType
    {
        WHITELIST, 
        BLACKLIST;
    }
}
