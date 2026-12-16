// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.schema;

import java.util.Map;

public class UnresolvedReference extends JSONSchema
{
    final String refName;
    
    UnresolvedReference(final String refName) {
        super(null, null);
        this.refName = refName;
    }
    
    @Override
    public Type getType() {
        return Type.UnresolvedReference;
    }
    
    @Override
    public ValidateResult validate(final Object value) {
        return JSONSchema.SUCCESS;
    }
    
    abstract static class ResolveTask
    {
        abstract void resolve(final JSONSchema p0);
    }
    
    static class PropertyResolveTask extends ResolveTask
    {
        final Map<String, JSONSchema> properties;
        final String entryKey;
        final String refName;
        
        PropertyResolveTask(final Map<String, JSONSchema> properties, final String entryKey, final String refName) {
            this.properties = properties;
            this.entryKey = entryKey;
            this.refName = refName;
        }
        
        @Override
        void resolve(final JSONSchema root) {
            Map<String, JSONSchema> defs = null;
            if (root instanceof ObjectSchema) {
                defs = ((ObjectSchema)root).defs;
            }
            else if (root instanceof ArraySchema) {
                defs = ((ArraySchema)root).defs;
            }
            if (defs == null) {
                return;
            }
            final JSONSchema refSchema = defs.get(this.refName);
            if (refSchema != null) {
                this.properties.put(this.entryKey, refSchema);
            }
        }
    }
}
