// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import java.util.Collection;
import java.util.Iterator;
import java.util.Optional;
import java.util.List;
import com.froobworld.saml.data.NerfedEntityData;
import java.util.ArrayList;
import java.util.HashSet;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.Saml;
import java.util.Set;

public class GoalSkippingSetWrapper implements Set
{
    private static final long TICKS_PER_UPDATE = 6000L;
    private Saml saml;
    private Set original;
    private LivingEntity entity;
    private Set trimmedOriginal;
    private long cyclesSinceLastUpdate;
    
    public GoalSkippingSetWrapper(final Saml saml, final Set original, final LivingEntity entity) {
        this.saml = saml;
        this.original = original;
        this.entity = entity;
        this.trimmedOriginal = new HashSet();
        this.updateTrimmedOriginal();
    }
    
    public Set getOriginal() {
        return this.original;
    }
    
    private void updateTrimmedOriginal() {
        this.trimmedOriginal.clear();
        final List<String> identifiers = new ArrayList<String>();
        identifiers.add("default");
        identifiers.add(this.entity.getType().name());
        final Optional<NerfedEntityData> nerfedEntityData = NerfedEntityData.getNerfedEntityData(this.saml, this.entity);
        nerfedEntityData.ifPresent(d -> d.getGroups().forEach(g -> identifiers.add("group." + g)));
        boolean includeDefault = true;
        for (final String key : this.saml.getNerferGoals().getSection("unspecified").keySet()) {
            if (identifiers.contains(key)) {
                includeDefault = this.saml.getNerferGoals().getBoolean("unspecified." + key);
                break;
            }
        }
        for (final Object goal : this.original) {
            final String goalName = EntityNerfer.getPathfinderGoalName(goal);
            boolean include = includeDefault;
            for (final String key2 : this.saml.getNerferGoals().getSection(goalName).keySet()) {
                if (identifiers.contains(key2)) {
                    include = this.saml.getNerferGoals().getBoolean(goalName + "." + key2);
                    break;
                }
            }
            if (include) {
                this.trimmedOriginal.add(goal);
            }
        }
    }
    
    @Override
    public int size() {
        return this.original.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.original.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.original.contains(o);
    }
    
    @Override
    public Iterator iterator() {
        ++this.cyclesSinceLastUpdate;
        if (this.cyclesSinceLastUpdate > 6000L) {
            this.updateTrimmedOriginal();
            this.cyclesSinceLastUpdate = 0L;
        }
        return this.trimmedOriginal.iterator();
    }
    
    @Override
    public Object[] toArray() {
        return this.original.toArray();
    }
    
    @Override
    public boolean add(final Object o) {
        return this.original.add(o);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.original.remove(o);
    }
    
    @Override
    public boolean addAll(final Collection c) {
        return this.original.addAll(c);
    }
    
    @Override
    public void clear() {
        this.original.clear();
    }
    
    @Override
    public boolean removeAll(final Collection c) {
        return this.original.removeAll(c);
    }
    
    @Override
    public boolean retainAll(final Collection c) {
        return this.original.retainAll(c);
    }
    
    @Override
    public boolean containsAll(final Collection c) {
        return this.original.containsAll(c);
    }
    
    @Override
    public Object[] toArray(final Object[] a) {
        return this.original.toArray(a);
    }
}
