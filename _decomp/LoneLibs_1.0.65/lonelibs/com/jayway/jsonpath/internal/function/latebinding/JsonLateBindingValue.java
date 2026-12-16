// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.function.latebinding;

import lonelibs.com.jayway.jsonpath.internal.function.Parameter;
import lonelibs.com.jayway.jsonpath.spi.json.JsonProvider;

public class JsonLateBindingValue implements ILateBindingValue
{
    private final JsonProvider jsonProvider;
    private final Parameter jsonParameter;
    
    public JsonLateBindingValue(final JsonProvider jsonProvider, final Parameter jsonParameter) {
        this.jsonProvider = jsonProvider;
        this.jsonParameter = jsonParameter;
    }
    
    @Override
    public Object get() {
        return this.jsonProvider.parse(this.jsonParameter.getJson());
    }
}
