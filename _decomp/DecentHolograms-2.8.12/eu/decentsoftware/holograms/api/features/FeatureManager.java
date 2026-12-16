// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.features;

import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public class FeatureManager
{
    private final Map<String, AbstractFeature> featureMap;
    
    public FeatureManager() {
        this.featureMap = new HashMap<String, AbstractFeature>();
    }
    
    public void reload() {
        for (final AbstractFeature value : this.featureMap.values()) {
            value.reload();
        }
    }
    
    public void destroy() {
        for (final AbstractFeature value : this.featureMap.values()) {
            value.destroy();
        }
        this.featureMap.clear();
    }
    
    public AbstractFeature getFeature(final String name) {
        return this.featureMap.get(name);
    }
    
    public void registerFeature(final AbstractFeature feature) {
        this.featureMap.put(feature.getName(), feature);
    }
    
    public Set<String> getFeatureNames() {
        return this.featureMap.keySet();
    }
    
    public Collection<AbstractFeature> getFeatures() {
        return this.featureMap.values();
    }
}
