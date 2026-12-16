// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.resolver;

import java.util.regex.Pattern;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes.Tag;

final class ResolverTuple
{
    private final Tag tag;
    private final Pattern regexp;
    private final int limit;
    
    public ResolverTuple(final Tag tag, final Pattern regexp, final int limit) {
        this.tag = tag;
        this.regexp = regexp;
        this.limit = limit;
    }
    
    public Tag getTag() {
        return this.tag;
    }
    
    public Pattern getRegexp() {
        return this.regexp;
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    @Override
    public String toString() {
        return "Tuple tag=" + this.tag + " regexp=" + this.regexp + " limit=" + this.limit;
    }
}
