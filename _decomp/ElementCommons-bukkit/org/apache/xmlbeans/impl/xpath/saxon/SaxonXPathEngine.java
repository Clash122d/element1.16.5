// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath.saxon;

import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.SchemaType;
import java.util.List;
import org.apache.xmlbeans.impl.store.DomImpl;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.Locale;
import java.math.BigDecimal;
import java.util.Date;
import org.w3c.dom.Node;
import java.util.ConcurrentModificationException;
import java.text.SimpleDateFormat;
import org.apache.xmlbeans.impl.store.Cur;
import java.text.DateFormat;
import org.apache.xmlbeans.impl.xpath.XPathEngine;
import org.apache.xmlbeans.impl.xpath.XPathExecutionContext;

public class SaxonXPathEngine extends XPathExecutionContext implements XPathEngine
{
    private final DateFormat xmlDateFormat;
    private Cur _cur;
    private SaxonXPath _engine;
    private boolean _firstCall;
    private final long _version;
    
    SaxonXPathEngine(final SaxonXPath xpathImpl, final Cur c) {
        this.xmlDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        this._firstCall = true;
        this._engine = xpathImpl;
        this._version = c.getLocale().version();
        this._cur = c.weakCur(this);
    }
    
    @Override
    public boolean next(final Cur c) {
        if (!this._firstCall) {
            return false;
        }
        this._firstCall = false;
        if (this._cur != null && this._version != this._cur.getLocale().version()) {
            throw new ConcurrentModificationException("Document changed during select");
        }
        final List resultsList = this._engine.selectPath(this._cur.getDom());
        for (int i = 0; i < resultsList.size(); ++i) {
            final Object node = resultsList.get(i);
            Cur pos = null;
            if (!(node instanceof Node)) {
                final Object obj = resultsList.get(i);
                String value;
                if (obj instanceof Date) {
                    value = this.xmlDateFormat.format((Date)obj);
                }
                else if (obj instanceof BigDecimal) {
                    value = ((BigDecimal)obj).toPlainString();
                }
                else {
                    value = obj.toString();
                }
                final Locale l = c.getLocale();
                try {
                    pos = l.load("<xml-fragment/>").tempCur();
                    pos.setValue(value);
                    final SchemaType type = this.getType(node);
                    Locale.autoTypeDocument(pos, type, null);
                    pos.next();
                }
                catch (final Exception e) {
                    throw new RuntimeException(e);
                }
            }
            else {
                assert node instanceof DomImpl.Dom : "New object created in XPATH!";
                pos = ((DomImpl.Dom)node).tempCur();
            }
            c.addToSelection(pos);
            pos.release();
        }
        this.release();
        this._engine = null;
        return true;
    }
    
    private SchemaType getType(final Object node) {
        SchemaType type;
        if (node instanceof Integer) {
            type = XmlInteger.type;
        }
        else if (node instanceof Double) {
            type = XmlDouble.type;
        }
        else if (node instanceof Long) {
            type = XmlLong.type;
        }
        else if (node instanceof Float) {
            type = XmlFloat.type;
        }
        else if (node instanceof BigDecimal) {
            type = XmlDecimal.type;
        }
        else if (node instanceof Boolean) {
            type = XmlBoolean.type;
        }
        else if (node instanceof String) {
            type = XmlString.type;
        }
        else if (node instanceof Date) {
            type = XmlDate.type;
        }
        else {
            type = XmlAnySimpleType.type;
        }
        return type;
    }
    
    @Override
    public void release() {
        if (this._cur != null) {
            this._cur.release();
            this._cur = null;
        }
    }
}
