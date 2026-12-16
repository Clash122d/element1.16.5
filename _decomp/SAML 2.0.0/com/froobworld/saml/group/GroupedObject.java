// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group;

import java.util.HashSet;
import java.util.Set;

public class GroupedObject<T>
{
    private T object;
    private Set<Group<? super T>> groups;
    
    public GroupedObject(final T object) {
        this(object, new HashSet<Group<? super Object>>());
    }
    
    public GroupedObject(final T object, final Set<Group<? super T>> groups) {
        this.object = object;
        this.groups = groups;
    }
    
    public T getObject() {
        return this.object;
    }
    
    public Set<Group<? super T>> getGroups() {
        return this.groups;
    }
}
