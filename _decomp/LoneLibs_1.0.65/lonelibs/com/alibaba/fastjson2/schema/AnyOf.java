// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.schema;

import lonelibs.com.alibaba.fastjson2.JSONArray;
import lonelibs.com.alibaba.fastjson2.JSONException;
import lonelibs.com.alibaba.fastjson2.JSONObject;

final class AnyOf extends JSONSchema
{
    final JSONSchema[] items;
    
    public AnyOf(final JSONSchema[] items) {
        super(null, null);
        this.items = items;
    }
    
    public AnyOf(final JSONObject input, final JSONSchema parent) {
        super(input);
        final JSONArray items = input.getJSONArray("anyOf");
        if (items == null || items.isEmpty()) {
            throw new JSONException("anyOf not found");
        }
        this.items = new JSONSchema[items.size()];
        for (int i = 0; i < this.items.length; ++i) {
            final Object item = items.get(i);
            if (item instanceof Boolean) {
                this.items[i] = (((boolean)item) ? Any.INSTANCE : Any.NOT_ANY);
            }
            else {
                this.items[i] = JSONSchema.of((JSONObject)item, parent);
            }
        }
    }
    
    @Override
    public Type getType() {
        return Type.AnyOf;
    }
    
    @Override
    public ValidateResult validate(final Object value) {
        for (final JSONSchema item : this.items) {
            final ValidateResult result = item.validate(value);
            if (result == AnyOf.SUCCESS) {
                return AnyOf.SUCCESS;
            }
        }
        return AnyOf.FAIL_ANY_OF;
    }
}
