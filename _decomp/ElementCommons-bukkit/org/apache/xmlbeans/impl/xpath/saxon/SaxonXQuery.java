// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath.saxon;

import org.apache.xmlbeans.impl.store.Cursor;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlDate;
import java.util.Date;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.impl.store.Locale;
import net.sf.saxon.value.ObjectValue;
import net.sf.saxon.value.AtomicValue;
import net.sf.saxon.ma.map.HashTrieMap;
import net.sf.saxon.value.AnyURIValue;
import java.net.URI;
import net.sf.saxon.value.QNameValue;
import javax.xml.namespace.QName;
import net.sf.saxon.value.GDayValue;
import net.sf.saxon.value.GMonthDayValue;
import net.sf.saxon.value.GMonthValue;
import net.sf.saxon.value.GYearMonthValue;
import net.sf.saxon.value.GYearValue;
import net.sf.saxon.value.TimeValue;
import net.sf.saxon.value.DateValue;
import net.sf.saxon.value.DateTimeValue;
import javax.xml.datatype.DatatypeConstants;
import javax.xml.datatype.XMLGregorianCalendar;
import net.sf.saxon.value.SaxonXMLGregorianCalendar;
import net.sf.saxon.value.DurationValue;
import javax.xml.datatype.Duration;
import net.sf.saxon.value.SaxonDuration;
import net.sf.saxon.value.BigIntegerValue;
import java.math.BigInteger;
import net.sf.saxon.value.BigDecimalValue;
import java.math.BigDecimal;
import net.sf.saxon.value.StringValue;
import net.sf.saxon.value.DoubleValue;
import net.sf.saxon.value.FloatValue;
import net.sf.saxon.value.Int64Value;
import net.sf.saxon.type.BuiltInAtomicType;
import net.sf.saxon.value.HexBinaryValue;
import net.sf.saxon.value.BooleanValue;
import java.util.ListIterator;
import java.util.Iterator;
import net.sf.saxon.dom.NodeOverNodeInfo;
import net.sf.saxon.om.NodeInfo;
import javax.xml.xpath.XPathException;
import org.apache.xmlbeans.XmlTokenSource;
import net.sf.saxon.om.GroundedValue;
import net.sf.saxon.om.StructuredQName;
import net.sf.saxon.om.Item;
import net.sf.saxon.query.DynamicQueryContext;
import net.sf.saxon.dom.DocumentWrapper;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import java.util.List;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import java.util.Map;
import net.sf.saxon.query.StaticQueryContext;
import javax.xml.transform.TransformerException;
import org.apache.xmlbeans.XmlRuntimeException;
import java.util.function.BiConsumer;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.Cur;
import net.sf.saxon.Configuration;
import net.sf.saxon.query.XQueryExpression;
import org.apache.xmlbeans.impl.xpath.XQuery;

public class SaxonXQuery implements XQuery
{
    private final XQueryExpression xquery;
    private final String contextVar;
    private final Configuration config;
    private Cur _cur;
    private long _version;
    private XmlOptions _options;
    
    public SaxonXQuery(final String query, final String contextVar, final Integer boundary, final XmlOptions xmlOptions) {
        assert !contextVar.startsWith(".") && !contextVar.startsWith("..");
        this._options = xmlOptions;
        this.config = new Configuration();
        final StaticQueryContext sc = this.config.newStaticQueryContext();
        final Map<String, String> nsMap = xmlOptions.getLoadAdditionalNamespaces();
        if (nsMap != null) {
            nsMap.forEach(sc::declareNamespace);
        }
        this.contextVar = contextVar;
        try {
            this.xquery = sc.compileQuery(query.substring(0, boundary) + " declare variable $" + contextVar + " external;" + query.substring(boundary));
        }
        catch (final TransformerException e) {
            throw new XmlRuntimeException(e);
        }
    }
    
    @Override
    public XmlObject[] objectExecute(final Cur c, final XmlOptions options) {
        this._version = c.getLocale().version();
        this._cur = c.weakCur(this);
        this._options = options;
        return this.objectExecute();
    }
    
    @Override
    public XmlCursor cursorExecute(final Cur c, final XmlOptions options) {
        this._version = c.getLocale().version();
        this._cur = c.weakCur(this);
        this._options = options;
        return this.cursorExecute();
    }
    
    public List execQuery(final Object node, final Map variableBindings) {
        try {
            final Node contextNode = (Node)node;
            final Document dom = (Document)((contextNode.getNodeType() == 9) ? contextNode : contextNode.getOwnerDocument());
            final DocumentWrapper docWrapper = new DocumentWrapper((Node)dom, (String)null, this.config);
            final NodeInfo root = (NodeInfo)docWrapper.wrap(contextNode);
            final DynamicQueryContext dc = new DynamicQueryContext(this.config);
            dc.setContextItem((Item)root);
            dc.setParameter(new StructuredQName("", (String)null, this.contextVar), (GroundedValue)root);
            if (variableBindings != null) {
                for (final Map.Entry<String, Object> me : variableBindings.entrySet()) {
                    final StructuredQName key = new StructuredQName("", (String)null, (String)me.getKey());
                    final Object value = me.getValue();
                    if (value instanceof XmlTokenSource) {
                        final Node paramObject = ((XmlTokenSource)value).getDomNode();
                        dc.setParameter(key, (GroundedValue)docWrapper.wrap(paramObject));
                    }
                    else {
                        try {
                            dc.setParameter(key, (GroundedValue)objectToItem(value, this.config));
                        }
                        catch (final XPathException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
            final List<Object> saxonNodes = this.xquery.evaluate(dc);
            final ListIterator<Object> it = saxonNodes.listIterator();
            while (it.hasNext()) {
                final Object o = it.next();
                if (o instanceof NodeInfo) {
                    final Node n = (Node)NodeOverNodeInfo.wrap((NodeInfo)o);
                    it.set(n);
                }
            }
            return saxonNodes;
        }
        catch (final TransformerException e2) {
            throw new RuntimeException("Error binding " + this.contextVar, e2);
        }
    }
    
    private static Item objectToItem(final Object value, final Configuration config) throws XPathException, net.sf.saxon.trans.XPathException {
        if (value == null) {
            return null;
        }
        if (value instanceof Boolean) {
            return (Item)BooleanValue.get((boolean)value);
        }
        if (value instanceof byte[]) {
            return (Item)new HexBinaryValue((byte[])value);
        }
        if (value instanceof Byte) {
            return (Item)new Int64Value((long)(byte)value, BuiltInAtomicType.BYTE, false);
        }
        if (value instanceof Float) {
            return (Item)new FloatValue((float)value);
        }
        if (value instanceof Double) {
            return (Item)new DoubleValue((double)value);
        }
        if (value instanceof Integer) {
            return (Item)new Int64Value((long)(int)value, BuiltInAtomicType.INT, false);
        }
        if (value instanceof Long) {
            return (Item)new Int64Value((long)value, BuiltInAtomicType.LONG, false);
        }
        if (value instanceof Short) {
            return (Item)new Int64Value((long)(short)value, BuiltInAtomicType.SHORT, false);
        }
        if (value instanceof String) {
            return (Item)new StringValue((CharSequence)value);
        }
        if (value instanceof BigDecimal) {
            return (Item)new BigDecimalValue((BigDecimal)value);
        }
        if (value instanceof BigInteger) {
            return (Item)new BigIntegerValue((BigInteger)value);
        }
        if (value instanceof SaxonDuration) {
            return (Item)((SaxonDuration)value).getDurationValue();
        }
        if (value instanceof Duration) {
            final Duration dv = (Duration)value;
            return (Item)new DurationValue(dv.getSign() >= 0, dv.getYears(), dv.getMonths(), dv.getDays(), dv.getHours(), dv.getMinutes(), (long)dv.getSeconds(), 0);
        }
        if (value instanceof SaxonXMLGregorianCalendar) {
            return (Item)((SaxonXMLGregorianCalendar)value).toCalendarValue();
        }
        if (value instanceof XMLGregorianCalendar) {
            final XMLGregorianCalendar g = (XMLGregorianCalendar)value;
            final QName gtype = g.getXMLSchemaType();
            if (gtype.equals(DatatypeConstants.DATETIME)) {
                return (Item)DateTimeValue.makeDateTimeValue((CharSequence)value.toString(), config.getConversionRules()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.DATE)) {
                return (Item)DateValue.makeDateValue((CharSequence)value.toString(), config.getConversionRules()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.TIME)) {
                return (Item)TimeValue.makeTimeValue((CharSequence)value.toString()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.GYEAR)) {
                return (Item)GYearValue.makeGYearValue((CharSequence)value.toString(), config.getConversionRules()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.GYEARMONTH)) {
                return (Item)GYearMonthValue.makeGYearMonthValue((CharSequence)value.toString(), config.getConversionRules()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.GMONTH)) {
                String val = value.toString();
                if (val.endsWith("--")) {
                    val = val.substring(0, val.length() - 2);
                }
                return (Item)GMonthValue.makeGMonthValue((CharSequence)val).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.GMONTHDAY)) {
                return (Item)GMonthDayValue.makeGMonthDayValue((CharSequence)value.toString()).asAtomic();
            }
            if (gtype.equals(DatatypeConstants.GDAY)) {
                return (Item)GDayValue.makeGDayValue((CharSequence)value.toString()).asAtomic();
            }
            throw new AssertionError((Object)"Unknown Gregorian date type");
        }
        else {
            if (value instanceof QName) {
                final QName q = (QName)value;
                return (Item)new QNameValue(q.getPrefix(), q.getNamespaceURI(), q.getLocalPart());
            }
            if (value instanceof URI) {
                return (Item)new AnyURIValue((CharSequence)value.toString());
            }
            if (value instanceof Map) {
                final HashTrieMap htm = new HashTrieMap();
                for (final Map.Entry<?, ?> me : ((Map)value).entrySet()) {
                    htm.initialPut((AtomicValue)objectToItem(me.getKey(), config), (GroundedValue)objectToItem(me.getValue(), config));
                }
                return (Item)htm;
            }
            return (Item)new ObjectValue(value);
        }
    }
    
    public XmlObject[] objectExecute() {
        if (this._cur == null || this._version != this._cur.getLocale().version()) {}
        final Map<String, Object> bindings = XmlOptions.maskNull(this._options).getXqueryVariables();
        final List resultsList = this.execQuery(this._cur.getDom(), bindings);
        final XmlObject[] result = new XmlObject[resultsList.size()];
        for (int i = 0; i < resultsList.size(); ++i) {
            final Locale l = Locale.getLocale(this._cur.getLocale().getSchemaTypeLoader(), this._options);
            l.enter();
            final Object node = resultsList.get(i);
            Cur res = null;
            try {
                if (!(node instanceof Node)) {
                    res = l.load("<xml-fragment/>").tempCur();
                    res.setValue(node.toString());
                    final SchemaType type = this.getType(node);
                    Locale.autoTypeDocument(res, type, null);
                    result[i] = res.getObject();
                }
                else {
                    res = this.loadNode(l, (Node)node);
                }
                result[i] = res.getObject();
            }
            catch (final XmlException e) {
                throw new RuntimeException(e);
            }
            finally {
                l.exit();
            }
            res.release();
        }
        this.release();
        return result;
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
    
    public XmlCursor cursorExecute() {
        if (this._cur == null || this._version != this._cur.getLocale().version()) {}
        final Map<String, Object> bindings = XmlOptions.maskNull(this._options).getXqueryVariables();
        final List resultsList = this.execQuery(this._cur.getDom(), bindings);
        final Locale locale = Locale.getLocale(this._cur.getLocale().getSchemaTypeLoader(), this._options);
        locale.enter();
        final Locale.LoadContext _context = new Cur.CurLoadContext(locale, this._options);
        Cursor resultCur = null;
        try {
            for (int i = 0; i < resultsList.size(); ++i) {
                this.loadNodeHelper(locale, resultsList.get(i), _context);
            }
            final Cur c = _context.finish();
            Locale.associateSourceName(c, this._options);
            Locale.autoTypeDocument(c, null, this._options);
            resultCur = new Cursor(c);
        }
        catch (final Exception ex) {}
        finally {
            locale.exit();
        }
        this.release();
        return resultCur;
    }
    
    public void release() {
        if (this._cur != null) {
            this._cur.release();
            this._cur = null;
        }
    }
    
    private Cur loadNode(final Locale locale, final Node node) {
        final Locale.LoadContext context = new Cur.CurLoadContext(locale, this._options);
        try {
            this.loadNodeHelper(locale, node, context);
            final Cur c = context.finish();
            Locale.associateSourceName(c, this._options);
            Locale.autoTypeDocument(c, null, this._options);
            return c;
        }
        catch (final Exception e) {
            throw new XmlRuntimeException(e.getMessage(), e);
        }
    }
    
    private void loadNodeHelper(final Locale locale, final Node node, final Locale.LoadContext context) {
        if (node.getNodeType() == 2) {
            final QName attName = new QName(node.getNamespaceURI(), node.getLocalName(), node.getPrefix());
            context.attr(attName, node.getNodeValue());
        }
        else {
            locale.loadNode(node, context);
        }
    }
}
