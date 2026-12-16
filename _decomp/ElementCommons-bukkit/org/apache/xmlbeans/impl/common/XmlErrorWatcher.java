// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.common;

import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import org.apache.xmlbeans.XmlError;
import java.util.AbstractCollection;

public class XmlErrorWatcher extends AbstractCollection<XmlError>
{
    private final Collection<XmlError> _underlying;
    private XmlError _firstError;
    
    public XmlErrorWatcher(final Collection<XmlError> underlying) {
        this._underlying = underlying;
    }
    
    @Override
    public boolean add(final XmlError o) {
        if (this._firstError == null && o != null && o.getSeverity() == 0) {
            this._firstError = o;
        }
        return this._underlying != null && this._underlying.add(o);
    }
    
    @Override
    public Iterator<XmlError> iterator() {
        if (this._underlying == null) {
            return Collections.emptyIterator();
        }
        return this._underlying.iterator();
    }
    
    @Override
    public int size() {
        if (this._underlying == null) {
            return 0;
        }
        return this._underlying.size();
    }
    
    public boolean hasError() {
        return this._firstError != null;
    }
    
    public XmlError firstError() {
        return this._firstError;
    }
}
