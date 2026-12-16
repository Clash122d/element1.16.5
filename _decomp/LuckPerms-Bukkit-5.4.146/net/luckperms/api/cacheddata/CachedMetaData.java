// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.cacheddata;

import net.luckperms.api.metastacking.MetaStackDefinition;
import java.util.SortedMap;
import java.util.List;
import java.util.Map;
import net.luckperms.api.node.types.WeightNode;
import net.luckperms.api.node.types.SuffixNode;
import net.luckperms.api.node.types.PrefixNode;
import java.util.Optional;
import java.util.function.Function;
import net.luckperms.api.node.types.MetaNode;

public interface CachedMetaData extends CachedData
{
    Result<String, MetaNode> queryMetaValue(final String p0);
    
    default String getMetaValue(final String key) {
        return this.queryMetaValue(key).result();
    }
    
    default <T> Optional<T> getMetaValue(final String key, final Function<String, ? extends T> valueTransformer) {
        return Optional.ofNullable(this.getMetaValue(key)).map(value -> {
            try {
                return valueTransformer.apply(value);
            }
            catch (final IllegalArgumentException e) {
                return null;
            }
        });
    }
    
    Result<String, PrefixNode> queryPrefix();
    
    default String getPrefix() {
        return this.queryPrefix().result();
    }
    
    Result<String, SuffixNode> querySuffix();
    
    default String getSuffix() {
        return this.querySuffix().result();
    }
    
    Result<Integer, WeightNode> queryWeight();
    
    default int getWeight() {
        return this.queryWeight().result();
    }
    
    Map<String, List<String>> getMeta();
    
    SortedMap<Integer, String> getPrefixes();
    
    SortedMap<Integer, String> getSuffixes();
    
    String getPrimaryGroup();
    
    MetaStackDefinition getPrefixStackDefinition();
    
    MetaStackDefinition getSuffixStackDefinition();
}
