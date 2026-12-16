// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.json;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonLocation;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.ContentReference;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonStreamContext;

public final class JsonReadContext extends JsonStreamContext
{
    protected final JsonReadContext _parent;
    protected DupDetector _dups;
    protected JsonReadContext _child;
    protected String _currentName;
    protected Object _currentValue;
    protected int _lineNr;
    protected int _columnNr;
    
    public JsonReadContext(final JsonReadContext parent, final int nestingDepth, final DupDetector dups, final int type, final int lineNr, final int colNr) {
        this._parent = parent;
        this._dups = dups;
        this._type = type;
        this._lineNr = lineNr;
        this._columnNr = colNr;
        this._index = -1;
        this._nestingDepth = nestingDepth;
    }
    
    @Deprecated
    public JsonReadContext(final JsonReadContext parent, final DupDetector dups, final int type, final int lineNr, final int colNr) {
        this._parent = parent;
        this._dups = dups;
        this._type = type;
        this._lineNr = lineNr;
        this._columnNr = colNr;
        this._index = -1;
        this._nestingDepth = ((parent == null) ? 0 : (parent._nestingDepth + 1));
    }
    
    public void reset(final int type, final int lineNr, final int colNr) {
        this._type = type;
        this._index = -1;
        this._lineNr = lineNr;
        this._columnNr = colNr;
        this._currentName = null;
        this._currentValue = null;
        if (this._dups != null) {
            this._dups.reset();
        }
    }
    
    public JsonReadContext withDupDetector(final DupDetector dups) {
        this._dups = dups;
        return this;
    }
    
    @Override
    public Object getCurrentValue() {
        return this._currentValue;
    }
    
    @Override
    public void setCurrentValue(final Object v) {
        this._currentValue = v;
    }
    
    public static JsonReadContext createRootContext(final int lineNr, final int colNr, final DupDetector dups) {
        return new JsonReadContext(null, 0, dups, 0, lineNr, colNr);
    }
    
    public static JsonReadContext createRootContext(final DupDetector dups) {
        return new JsonReadContext(null, 0, dups, 0, 1, 0);
    }
    
    public JsonReadContext createChildArrayContext(final int lineNr, final int colNr) {
        JsonReadContext ctxt = this._child;
        if (ctxt == null) {
            ctxt = (this._child = new JsonReadContext(this, this._nestingDepth + 1, (this._dups == null) ? null : this._dups.child(), 1, lineNr, colNr));
        }
        else {
            ctxt.reset(1, lineNr, colNr);
        }
        return ctxt;
    }
    
    public JsonReadContext createChildObjectContext(final int lineNr, final int colNr) {
        JsonReadContext ctxt = this._child;
        if (ctxt == null) {
            ctxt = (this._child = new JsonReadContext(this, this._nestingDepth + 1, (this._dups == null) ? null : this._dups.child(), 2, lineNr, colNr));
            return ctxt;
        }
        ctxt.reset(2, lineNr, colNr);
        return ctxt;
    }
    
    @Override
    public String getCurrentName() {
        return this._currentName;
    }
    
    @Override
    public boolean hasCurrentName() {
        return this._currentName != null;
    }
    
    @Override
    public JsonReadContext getParent() {
        return this._parent;
    }
    
    @Override
    public JsonLocation startLocation(final ContentReference srcRef) {
        final long totalChars = -1L;
        return new JsonLocation(srcRef, totalChars, this._lineNr, this._columnNr);
    }
    
    @Deprecated
    @Override
    public JsonLocation getStartLocation(final Object rawSrc) {
        return this.startLocation(ContentReference.rawReference(rawSrc));
    }
    
    public JsonReadContext clearAndGetParent() {
        this._currentValue = null;
        return this._parent;
    }
    
    public DupDetector getDupDetector() {
        return this._dups;
    }
    
    public boolean expectComma() {
        final int ix = ++this._index;
        return this._type != 0 && ix > 0;
    }
    
    public void setCurrentName(final String name) throws JsonProcessingException {
        this._currentName = name;
        if (this._dups != null) {
            this._checkDup(this._dups, name);
        }
    }
    
    private void _checkDup(final DupDetector dd, final String name) throws JsonProcessingException {
        if (dd.isDup(name)) {
            final Object src = dd.getSource();
            throw new JsonParseException((src instanceof JsonParser) ? ((JsonParser)src) : null, "Duplicate field '" + name + "'");
        }
    }
}
