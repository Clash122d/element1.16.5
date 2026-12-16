// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.filter;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonPointer;

public class JsonPointerBasedFilter extends TokenFilter
{
    protected final JsonPointer _pathToMatch;
    protected final boolean _includeAllElements;
    
    public JsonPointerBasedFilter(final String ptrExpr) {
        this(JsonPointer.compile(ptrExpr), false);
    }
    
    public JsonPointerBasedFilter(final JsonPointer pathToMatch) {
        this(pathToMatch, false);
    }
    
    public JsonPointerBasedFilter(final JsonPointer pathToMatch, final boolean includeAllElements) {
        this._pathToMatch = pathToMatch;
        this._includeAllElements = includeAllElements;
    }
    
    protected JsonPointerBasedFilter construct(final JsonPointer pathToMatch, final boolean includeAllElements) {
        return new JsonPointerBasedFilter(pathToMatch, includeAllElements);
    }
    
    @Override
    public TokenFilter includeElement(final int index) {
        JsonPointer next;
        if (this._includeAllElements && !this._pathToMatch.mayMatchElement()) {
            next = this._pathToMatch.tail();
        }
        else {
            next = this._pathToMatch.matchElement(index);
        }
        if (next == null) {
            return null;
        }
        if (next.matches()) {
            return TokenFilter.INCLUDE_ALL;
        }
        return this.construct(next, this._includeAllElements);
    }
    
    @Override
    public TokenFilter includeProperty(final String name) {
        final JsonPointer next = this._pathToMatch.matchProperty(name);
        if (next == null) {
            return null;
        }
        if (next.matches()) {
            return TokenFilter.INCLUDE_ALL;
        }
        return this.construct(next, this._includeAllElements);
    }
    
    @Override
    public TokenFilter filterStartArray() {
        return this;
    }
    
    @Override
    public TokenFilter filterStartObject() {
        return this;
    }
    
    @Override
    protected boolean _includeScalar() {
        return this._pathToMatch.matches();
    }
    
    @Override
    public String toString() {
        return "[JsonPointerFilter at: " + this._pathToMatch + "]";
    }
}
