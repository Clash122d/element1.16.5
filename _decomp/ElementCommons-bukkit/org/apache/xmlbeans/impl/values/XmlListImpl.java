// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.values;

import java.util.Iterator;
import org.apache.xmlbeans.XmlObject;
import java.util.stream.Stream;
import org.apache.xmlbeans.impl.common.ValidationContext;
import org.apache.xmlbeans.impl.common.XMLChar;
import java.util.ArrayList;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.SimpleValue;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.List;
import org.apache.xmlbeans.XmlSimpleList;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public class XmlListImpl extends XmlObjectBase implements XmlAnySimpleType
{
    private final SchemaType _schemaType;
    private XmlSimpleList<? extends XmlAnySimpleType> _value;
    private XmlSimpleList<?> _jvalue;
    private static final String[] EMPTY_STRINGARRAY;
    
    public XmlListImpl(final SchemaType type, final boolean complex) {
        this._schemaType = type;
        this.initComplexType(complex, false);
    }
    
    @Override
    public SchemaType schemaType() {
        return this._schemaType;
    }
    
    private static String compute_list_text(final List<? extends XmlAnySimpleType> xList) {
        return xList.isEmpty() ? "" : xList.stream().map((Function<? super Object, ?>)XmlListImpl::object2String).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    private static String object2String(final Object o) {
        final String s = (o instanceof SimpleValue) ? ((SimpleValue)o).getStringValue() : o.toString();
        return (s == null) ? "" : s;
    }
    
    @Override
    protected String compute_text(final NamespaceManager nsm) {
        return compute_list_text(this._value);
    }
    
    @Override
    protected boolean is_defaultable_ws(final String v) {
        try {
            final XmlSimpleList<? extends XmlAnySimpleType> savedValue = this._value;
            this.set_text(v);
            this._value = savedValue;
            return false;
        }
        catch (final XmlValueOutOfRangeException e) {
            return true;
        }
    }
    
    @Override
    protected void set_text(final String s) {
        if (this._validateOnSet() && !this._schemaType.matchPatternFacet(s)) {
            throw new XmlValueOutOfRangeException("cvc-datatype-valid.1.1", new Object[] { "list", s, QNameHelper.readable(this._schemaType) });
        }
        final SchemaType itemType = this._schemaType.getListItemType();
        final XmlSimpleList<? extends XmlAnySimpleType> newval = lex(s, itemType, XmlListImpl._voorVc, this.has_store() ? this.get_store() : null);
        if (this._validateOnSet()) {
            validateValue(newval, this._schemaType, XmlListImpl._voorVc);
        }
        this._value = newval;
        this._jvalue = null;
    }
    
    public static String[] split_list(final String s) {
        if (s.length() == 0) {
            return XmlListImpl.EMPTY_STRINGARRAY;
        }
        final List<String> result = new ArrayList<String>();
        int i = 0;
        while (true) {
            if (i < s.length() && XMLChar.isSpace(s.charAt(i))) {
                ++i;
            }
            else {
                if (i >= s.length()) {
                    break;
                }
                final int start = i;
                while (i < s.length() && !XMLChar.isSpace(s.charAt(i))) {
                    ++i;
                }
                result.add(s.substring(start, i));
            }
        }
        return result.toArray(XmlListImpl.EMPTY_STRINGARRAY);
    }
    
    public static XmlSimpleList<? extends XmlAnySimpleType> lex(final String s, final SchemaType itemType, final ValidationContext ctx, final PrefixResolver resolver) {
        final String[] parts = split_list(s);
        final Function<String, XmlAnySimpleType> fun = (Function<String, XmlAnySimpleType>)(str -> {
            try {
                return itemType.newValue(str);
            }
            catch (final XmlValueOutOfRangeException e) {
                final Object[] obj = { "item '" + str + "' is not a valid value of " + QNameHelper.readable(itemType) };
                ctx.invalid("list", obj);
                return null;
            }
        });
        boolean pushed = false;
        if (resolver != null) {
            NamespaceContext.push(new NamespaceContext(resolver));
            pushed = true;
        }
        try {
            final List<? extends XmlAnySimpleType> list = Stream.of(parts).map((Function<? super String, ?>)fun).collect((Collector<? super Object, ?, List<? extends XmlAnySimpleType>>)Collectors.toList());
            return new XmlSimpleList<XmlAnySimpleType>(list);
        }
        finally {
            if (pushed) {
                NamespaceContext.pop();
            }
        }
    }
    
    @Override
    protected void set_nil() {
        this._value = null;
    }
    
    @Override
    public XmlSimpleList<? extends XmlAnySimpleType> xgetListValue() {
        this.check_dated();
        return this._value;
    }
    
    @Override
    public List<?> getListValue() {
        this.check_dated();
        if (this._value == null) {
            return null;
        }
        if (this._jvalue != null) {
            return this._jvalue;
        }
        final List<Object> javaResult = new ArrayList<Object>();
        for (final Object o : this._value) {
            javaResult.add(XmlObjectBase.java_value((XmlObject)o));
        }
        return this._jvalue = new XmlSimpleList<Object>(javaResult);
    }
    
    private static boolean permits_inner_space(final XmlObject obj) {
        switch (((SimpleValue)obj).instanceType().getPrimitiveType().getBuiltinTypeCode()) {
            case 1:
            case 2:
            case 6:
            case 12: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private static boolean contains_white_space(final String s) {
        return s.indexOf(32) >= 0 || s.indexOf(9) >= 0 || s.indexOf(10) >= 0 || s.indexOf(13) >= 0;
    }
    
    public void set_list(final List<?> list) {
        final SchemaType itemType = this._schemaType.getListItemType();
        boolean pushed = false;
        if (this.has_store()) {
            NamespaceContext.push(new NamespaceContext(this.get_store()));
            pushed = true;
        }
        final Function<Object, XmlAnySimpleType> fun = entry -> {
            if (entry instanceof XmlObject && permits_inner_space((XmlObject)entry)) {
                final String stringrep = entry.toString();
                if (contains_white_space(stringrep)) {
                    throw new XmlValueOutOfRangeException();
                }
            }
            return itemType.newValue(entry);
        };
        XmlSimpleList<? extends XmlAnySimpleType> xList;
        try {
            xList = new XmlSimpleList<XmlAnySimpleType>((List<? extends XmlAnySimpleType>)list.stream().map((Function<? super Object, ?>)fun).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        finally {
            if (pushed) {
                NamespaceContext.pop();
            }
        }
        if (this._validateOnSet()) {
            validateValue(xList, this._schemaType, XmlListImpl._voorVc);
        }
        this._value = xList;
        this._jvalue = null;
    }
    
    public static void validateValue(final XmlSimpleList<? extends XmlAnySimpleType> items, final SchemaType sType, final ValidationContext context) {
        final XmlObject[] enumvals = sType.getEnumerationValues();
        Label_0089: {
            if (enumvals != null) {
                for (final XmlObject enumval : enumvals) {
                    if (equal_xmlLists(items, ((XmlObjectBase)enumval).xgetListValue())) {
                        break Label_0089;
                    }
                }
                context.invalid("cvc-enumeration-valid", new Object[] { "list", items, QNameHelper.readable(sType) });
            }
        }
        XmlObject o;
        int i;
        if ((o = sType.getFacet(0)) != null && (i = ((SimpleValue)o).getIntValue()) != items.size()) {
            context.invalid("cvc-length-valid.2", new Object[] { items, items.size(), i, QNameHelper.readable(sType) });
        }
        if ((o = sType.getFacet(1)) != null && (i = ((SimpleValue)o).getIntValue()) > items.size()) {
            context.invalid("cvc-minLength-valid.2", new Object[] { items, items.size(), i, QNameHelper.readable(sType) });
        }
        if ((o = sType.getFacet(2)) != null && (i = ((SimpleValue)o).getIntValue()) < items.size()) {
            context.invalid("cvc-maxLength-valid.2", new Object[] { items, items.size(), i, QNameHelper.readable(sType) });
        }
    }
    
    @Override
    protected boolean equal_to(final XmlObject obj) {
        return equal_xmlLists(this._value, ((XmlObjectBase)obj).xgetListValue());
    }
    
    private static boolean equal_xmlLists(final List<?> a, final List<?> b) {
        if (a.size() != b.size()) {
            return false;
        }
        for (int i = 0; i < a.size(); ++i) {
            if (!a.get(i).equals(b.get(i))) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    protected int value_hash_code() {
        if (this._value == null) {
            return 0;
        }
        int hash = this._value.size();
        int incr = this._value.size() / 9;
        if (incr < 1) {
            incr = 1;
        }
        for (int i = 0; i < this._value.size(); i += incr) {
            hash *= 19;
            hash += ((XmlAnySimpleType)this._value.get(i)).hashCode();
        }
        return hash;
    }
    
    @Override
    protected void validate_simpleval(final String lexical, final ValidationContext ctx) {
        validateValue(this.xgetListValue(), this.schemaType(), ctx);
    }
    
    static {
        EMPTY_STRINGARRAY = new String[0];
    }
}
