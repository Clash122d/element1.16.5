// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.path;

import lonelibs.com.jayway.jsonpath.PathNotFoundException;
import lonelibs.com.jayway.jsonpath.Option;

public abstract class ArrayPathToken extends PathToken
{
    protected boolean checkArrayModel(final String currentPath, final Object model, final EvaluationContextImpl ctx) {
        if (model == null) {
            if (!this.isUpstreamDefinite() || ctx.options().contains(Option.SUPPRESS_EXCEPTIONS)) {
                return false;
            }
            throw new PathNotFoundException("The path " + currentPath + " is null");
        }
        else {
            if (ctx.jsonProvider().isArray(model)) {
                return true;
            }
            if (!this.isUpstreamDefinite() || ctx.options().contains(Option.SUPPRESS_EXCEPTIONS)) {
                return false;
            }
            throw new PathNotFoundException(String.format("Filter: %s can only be applied to arrays. Current context is: %s", this.toString(), model));
        }
    }
}
