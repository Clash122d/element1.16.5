// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.oauth;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

final class Parameters
{
    private List<Parameter> parameters;
    
    Parameters() {
        this.parameters = new ArrayList<Parameter>();
    }
    
    public Parameters add(final String key, final String value) {
        this.parameters.add(new Parameter(key, value));
        return this;
    }
    
    public void reset() {
        this.parameters.clear();
    }
    
    String sortAndConcat() {
        Collections.sort(this.parameters);
        final StringBuilder encodedParams = StringBuilderPool.DEFAULT.stringBuilder();
        for (final Parameter param : this.parameters) {
            encodedParams.append(param.key).append('=').append(param.value).append('&');
        }
        final int length = encodedParams.length();
        if (length > 0) {
            encodedParams.setLength();
        }
        return encodedParams.toString();
    }
}
