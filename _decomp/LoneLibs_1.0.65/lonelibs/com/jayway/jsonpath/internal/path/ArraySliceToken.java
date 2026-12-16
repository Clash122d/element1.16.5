// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal.path;

import org.slf4j.LoggerFactory;
import lonelibs.com.jayway.jsonpath.internal.PathRef;
import org.slf4j.Logger;

public class ArraySliceToken extends ArrayPathToken
{
    private static final Logger logger;
    private final ArraySliceOperation operation;
    
    ArraySliceToken(final ArraySliceOperation operation) {
        this.operation = operation;
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        if (!this.checkArrayModel(currentPath, model, ctx)) {
            return;
        }
        switch (this.operation.operation()) {
            case SLICE_FROM: {
                this.sliceFrom(currentPath, parent, model, ctx);
                break;
            }
            case SLICE_BETWEEN: {
                this.sliceBetween(currentPath, parent, model, ctx);
                break;
            }
            case SLICE_TO: {
                this.sliceTo(currentPath, parent, model, ctx);
                break;
            }
        }
    }
    
    private void sliceFrom(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        int from = this.operation.from();
        if (from < 0) {
            from += length;
        }
        from = Math.max(0, from);
        ArraySliceToken.logger.debug("Slice from index on array with length: {}. From index: {} to: {}. Input: {}", length, from, length - 1, this.toString());
        if (length == 0 || from >= length) {
            return;
        }
        for (int i = from; i < length; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    private void sliceBetween(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        final int from = this.operation.from();
        int to = this.operation.to();
        to = Math.min(length, to);
        if (from >= to || length == 0) {
            return;
        }
        ArraySliceToken.logger.debug("Slice between indexes on array with length: {}. From index: {} to: {}. Input: {}", length, from, to, this.toString());
        for (int i = from; i < to; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    private void sliceTo(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        final int length = ctx.jsonProvider().length(model);
        if (length == 0) {
            return;
        }
        int to = this.operation.to();
        if (to < 0) {
            to += length;
        }
        to = Math.min(length, to);
        ArraySliceToken.logger.debug("Slice to index on array with length: {}. From index: 0 to: {}. Input: {}", length, to, this.toString());
        for (int i = 0; i < to; ++i) {
            this.handleArrayIndex(i, currentPath, model, ctx);
        }
    }
    
    public String getPathFragment() {
        return this.operation.toString();
    }
    
    @Override
    public boolean isTokenDefinite() {
        return false;
    }
    
    static {
        logger = LoggerFactory.getLogger(ArraySliceToken.class);
    }
}
