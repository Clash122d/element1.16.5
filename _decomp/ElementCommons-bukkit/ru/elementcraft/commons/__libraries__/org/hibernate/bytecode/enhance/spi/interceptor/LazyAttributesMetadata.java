// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import java.util.HashMap;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Set;
import java.util.Map;
import java.io.Serializable;

public class LazyAttributesMetadata implements Serializable
{
    private final String entityName;
    private final Map<String, LazyAttributeDescriptor> lazyAttributeDescriptorMap;
    private final Map<String, Set<String>> fetchGroupToAttributeMap;
    private final Set<String> fetchGroupNames;
    private final Set<String> lazyAttributeNames;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public static LazyAttributesMetadata from(final PersistentClass mappedEntity, final boolean isEnhanced, final boolean collectionsInDefaultFetchGroupEnabled, final Metadata metadata) {
        final Map<String, LazyAttributeDescriptor> lazyAttributeDescriptorMap = new LinkedHashMap<String, LazyAttributeDescriptor>();
        final Map<String, Set<String>> fetchGroupToAttributesMap = new HashMap<String, Set<String>>();
        int x = 0;
        final List<Property> properties = mappedEntity.getPropertyClosure();
        for (int i = 0; i < properties.size(); ++i) {
            final Property property = properties.get(i);
            final boolean lazy = !EnhancementHelper.includeInBaseFetchGroup(property, isEnhanced, entityName -> {
                final PersistentClass entityBinding = metadata.getEntityBinding(entityName);
                if (!LazyAttributesMetadata.$assertionsDisabled && entityBinding == null) {
                    throw new AssertionError();
                }
                else {
                    return entityBinding.hasSubclasses();
                }
            }, collectionsInDefaultFetchGroupEnabled);
            if (lazy) {
                final LazyAttributeDescriptor lazyAttributeDescriptor = LazyAttributeDescriptor.from(property, i, x++);
                lazyAttributeDescriptorMap.put(lazyAttributeDescriptor.getName(), lazyAttributeDescriptor);
                final Set<String> attributeSet = fetchGroupToAttributesMap.computeIfAbsent(lazyAttributeDescriptor.getFetchGroupName(), k -> new LinkedHashSet());
                attributeSet.add(lazyAttributeDescriptor.getName());
            }
        }
        if (lazyAttributeDescriptorMap.isEmpty()) {
            return new LazyAttributesMetadata(mappedEntity.getEntityName());
        }
        for (final Map.Entry<String, Set<String>> entry : fetchGroupToAttributesMap.entrySet()) {
            entry.setValue(Collections.unmodifiableSet((Set<? extends String>)entry.getValue()));
        }
        return new LazyAttributesMetadata(mappedEntity.getEntityName(), Collections.unmodifiableMap((Map<? extends String, ? extends LazyAttributeDescriptor>)lazyAttributeDescriptorMap), Collections.unmodifiableMap((Map<? extends String, ? extends Set<String>>)fetchGroupToAttributesMap));
    }
    
    public static LazyAttributesMetadata nonEnhanced(final String entityName) {
        return new LazyAttributesMetadata(entityName);
    }
    
    public LazyAttributesMetadata(final String entityName) {
        this(entityName, Collections.emptyMap(), Collections.emptyMap());
    }
    
    public LazyAttributesMetadata(final String entityName, final Map<String, LazyAttributeDescriptor> lazyAttributeDescriptorMap, final Map<String, Set<String>> fetchGroupToAttributeMap) {
        this.entityName = entityName;
        this.lazyAttributeDescriptorMap = lazyAttributeDescriptorMap;
        this.fetchGroupToAttributeMap = fetchGroupToAttributeMap;
        this.fetchGroupNames = Collections.unmodifiableSet((Set<? extends String>)fetchGroupToAttributeMap.keySet());
        this.lazyAttributeNames = Collections.unmodifiableSet((Set<? extends String>)lazyAttributeDescriptorMap.keySet());
    }
    
    public String getEntityName() {
        return this.entityName;
    }
    
    public boolean hasLazyAttributes() {
        return !this.lazyAttributeDescriptorMap.isEmpty();
    }
    
    public int lazyAttributeCount() {
        return this.lazyAttributeDescriptorMap.size();
    }
    
    public Set<String> getLazyAttributeNames() {
        return this.lazyAttributeNames;
    }
    
    public Set<String> getFetchGroupNames() {
        return this.fetchGroupNames;
    }
    
    public boolean isLazyAttribute(final String attributeName) {
        return this.lazyAttributeDescriptorMap.containsKey(attributeName);
    }
    
    public String getFetchGroupName(final String attributeName) {
        return this.lazyAttributeDescriptorMap.get(attributeName).getFetchGroupName();
    }
    
    public Set<String> getAttributesInFetchGroup(final String fetchGroupName) {
        return this.fetchGroupToAttributeMap.get(fetchGroupName);
    }
    
    public List<LazyAttributeDescriptor> getFetchGroupAttributeDescriptors(final String groupName) {
        final List<LazyAttributeDescriptor> list = new ArrayList<LazyAttributeDescriptor>();
        for (final String attributeName : this.fetchGroupToAttributeMap.get(groupName)) {
            list.add(this.lazyAttributeDescriptorMap.get(attributeName));
        }
        return list;
    }
}
