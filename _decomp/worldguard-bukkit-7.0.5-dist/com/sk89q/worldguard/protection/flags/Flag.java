// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import com.google.common.collect.Iterators;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.regex.Pattern;

public abstract class Flag<T>
{
    private static final Pattern VALID_NAME;
    private final String name;
    private final RegionGroupFlag regionGroup;
    
    protected Flag(final String name, @Nullable final RegionGroup defaultGroup) {
        if (name != null && !isValidName(name)) {
            throw new IllegalArgumentException("Invalid flag name used");
        }
        this.name = name;
        this.regionGroup = ((defaultGroup != null) ? new RegionGroupFlag(name + "-group", defaultGroup) : null);
    }
    
    protected Flag(final String name) {
        this(name, RegionGroup.ALL);
    }
    
    public final String getName() {
        return this.name;
    }
    
    @Nullable
    public T getDefault() {
        return null;
    }
    
    @Nullable
    public T chooseValue(final Collection<T> values) {
        return (T)Iterators.getNext((Iterator)values.iterator(), (Object)null);
    }
    
    public boolean hasConflictStrategy() {
        return false;
    }
    
    public boolean implicitlySetWithMembership() {
        return false;
    }
    
    public boolean usesMembershipAsDefault() {
        return false;
    }
    
    public boolean requiresSubject() {
        return false;
    }
    
    public final RegionGroupFlag getRegionGroupFlag() {
        return this.regionGroup;
    }
    
    public abstract T parseInput(final FlagContext p0) throws InvalidFlagFormat;
    
    public abstract T unmarshal(@Nullable final Object p0);
    
    public abstract Object marshal(final T p0);
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{name='" + this.name + '\'' + '}';
    }
    
    public static boolean isValidName(final String name) {
        Preconditions.checkNotNull((Object)name, (Object)"name");
        return Flag.VALID_NAME.matcher(name).matches();
    }
    
    static {
        VALID_NAME = Pattern.compile("^[:A-Za-z0-9\\-]{1,40}$");
    }
}
