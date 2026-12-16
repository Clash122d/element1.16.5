// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.xmp;

import org.apache.xmlgraphics.util.DateFormatUtil;
import java.util.TimeZone;
import java.util.Date;
import org.apache.xmlgraphics.util.QName;

public class XMPSchemaAdapter
{
    protected Metadata meta;
    private XMPSchema schema;
    private boolean compact;
    
    public XMPSchemaAdapter(final Metadata meta, final XMPSchema schema) {
        this.compact = true;
        if (meta == null) {
            throw new NullPointerException("Parameter meta must not be null");
        }
        if (schema == null) {
            throw new NullPointerException("Parameter schema must not be null");
        }
        this.meta = meta;
        this.schema = schema;
    }
    
    public XMPSchema getSchema() {
        return this.schema;
    }
    
    protected QName getQName(final String propName) {
        return new QName(this.getSchema().getNamespace(), this.getSchema().getPreferredPrefix(), propName);
    }
    
    private void addStringToArray(final String propName, final String value, final XMPArrayType arrayType) {
        if (value == null || value.length() == 0) {
            throw new IllegalArgumentException("'" + propName + "' value must not be empty");
        }
        this.addObjectToArray(propName, value, arrayType);
    }
    
    protected void addObjectToArray(final String propName, final Object value, final XMPArrayType arrayType) {
        if (value == null) {
            throw new IllegalArgumentException("'" + propName + "' value must not be null");
        }
        final QName name = this.getQName(propName);
        XMPProperty prop = this.meta.getProperty(name);
        if (prop == null) {
            prop = new XMPProperty(name, value);
            this.meta.setProperty(prop);
            if (!this.compact) {
                prop.convertSimpleValueToArray(arrayType);
            }
        }
        else {
            prop.convertSimpleValueToArray(arrayType);
            prop.getArrayValue().add(value);
        }
    }
    
    protected boolean removeStringFromArray(final String propName, final String value) {
        if (value == null) {
            return false;
        }
        final QName name = this.getQName(propName);
        final XMPProperty prop = this.meta.getProperty(name);
        if (prop != null) {
            if (prop.isArray()) {
                final XMPArray arr = prop.getArrayValue();
                final boolean removed = arr.remove(value);
                if (arr.isEmpty()) {
                    this.meta.removeProperty(name);
                }
                return removed;
            }
            final Object currentValue = prop.getValue();
            if (value.equals(currentValue)) {
                this.meta.removeProperty(name);
                return true;
            }
        }
        return false;
    }
    
    protected void addStringToSeq(final String propName, final String value) {
        this.addStringToArray(propName, value, XMPArrayType.SEQ);
    }
    
    protected void addStringToBag(final String propName, final String value) {
        this.addStringToArray(propName, value, XMPArrayType.BAG);
    }
    
    public static String formatISO8601Date(final Date dt) {
        return formatISO8601Date(dt, TimeZone.getDefault());
    }
    
    public static String formatISO8601Date(final Date dt, final TimeZone tz) {
        return DateFormatUtil.formatISO8601(dt, tz);
    }
    
    protected void addDateToSeq(final String propName, final Date value) {
        final String dt = formatISO8601Date(value);
        this.addStringToSeq(propName, dt);
    }
    
    protected void setDateValue(final String propName, final Date value) {
        final String dt = formatISO8601Date(value);
        this.setValue(propName, dt);
    }
    
    protected Date getDateValue(final String propName) {
        final String dt = this.getValue(propName);
        if (dt == null) {
            return null;
        }
        return DateFormatUtil.parseISO8601Date(dt);
    }
    
    protected void setLangAlt(final String propName, String lang, final String value) {
        if (lang == null) {
            lang = "x-default";
        }
        final QName name = this.getQName(propName);
        XMPProperty prop = this.meta.getProperty(name);
        if (prop == null) {
            if (value != null && value.length() > 0) {
                prop = new XMPProperty(name, value);
                prop.setXMLLang(lang);
                this.meta.setProperty(prop);
            }
        }
        else {
            prop.convertSimpleValueToArray(XMPArrayType.ALT);
            final XMPArray array = prop.getArrayValue();
            array.removeLangValue(lang);
            if (value != null && value.length() > 0) {
                array.add(value, lang);
            }
            else if (array.isEmpty()) {
                this.meta.removeProperty(name);
            }
        }
    }
    
    protected void setValue(final String propName, final String value) {
        final QName name = this.getQName(propName);
        XMPProperty prop = this.meta.getProperty(name);
        if (value != null && value.length() > 0) {
            if (prop != null) {
                prop.setValue(value);
            }
            else {
                prop = new XMPProperty(name, value);
                this.meta.setProperty(prop);
            }
        }
        else if (prop != null) {
            this.meta.removeProperty(name);
        }
    }
    
    protected String getValue(final String propName) {
        final QName name = this.getQName(propName);
        final XMPProperty prop = this.meta.getProperty(name);
        if (prop == null) {
            return null;
        }
        return prop.getValue().toString();
    }
    
    protected String removeLangAlt(final String lang, final String propName) {
        final QName name = this.getQName(propName);
        final XMPProperty prop = this.meta.getProperty(name);
        if (prop == null || lang == null) {
            return null;
        }
        final XMPArray array = prop.getArrayValue();
        if (array != null) {
            final String removed = array.removeLangValue(lang);
            if (array.isEmpty()) {
                this.meta.removeProperty(name);
            }
            return removed;
        }
        final String removed = prop.getValue().toString();
        if (lang.equals(prop.getXMLLang())) {
            this.meta.removeProperty(name);
        }
        return removed;
    }
    
    protected String getLangAlt(final String lang, final String propName) {
        final XMPProperty prop = this.meta.getProperty(this.getQName(propName));
        if (prop == null) {
            return null;
        }
        final XMPArray array = prop.getArrayValue();
        if (array != null) {
            return array.getLangValue(lang);
        }
        return prop.getValue().toString();
    }
    
    protected PropertyAccess findQualifiedStructure(final String propName, final QName qualifier, final String qualifierValue) {
        final XMPProperty prop = this.meta.getProperty(this.getQName(propName));
        if (prop != null) {
            final XMPArray array = prop.getArrayValue();
            if (array != null) {
                for (int i = 0, c = array.getSize(); i < c; ++i) {
                    final Object value = array.getValue(i);
                    if (value instanceof PropertyAccess) {
                        final PropertyAccess pa = (PropertyAccess)value;
                        final XMPProperty q = pa.getProperty(qualifier);
                        if (q != null && q.getValue().equals(qualifierValue)) {
                            return pa;
                        }
                    }
                }
            }
            else if (prop.getStructureValue() != null) {
                final PropertyAccess pa2 = prop.getStructureValue();
                final XMPProperty q2 = pa2.getProperty(qualifier);
                if (q2 != null && q2.getValue().equals(qualifierValue)) {
                    return pa2;
                }
            }
        }
        return null;
    }
    
    protected Object findQualifiedValue(final String propName, final QName qualifier, final String qualifierValue) {
        final PropertyAccess pa = this.findQualifiedStructure(propName, qualifier, qualifierValue);
        if (pa != null) {
            final XMPProperty rdfValue = pa.getValueProperty();
            if (rdfValue != null) {
                return rdfValue.getValue();
            }
        }
        return null;
    }
    
    protected Object[] getObjectArray(final String propName) {
        final XMPProperty prop = this.meta.getProperty(this.getQName(propName));
        if (prop == null) {
            return null;
        }
        final XMPArray array = prop.getArrayValue();
        if (array != null) {
            return array.toObjectArray();
        }
        return new Object[] { prop.getValue() };
    }
    
    protected String[] getStringArray(final String propName) {
        final Object[] arr = this.getObjectArray(propName);
        if (arr == null) {
            return null;
        }
        final String[] res = new String[arr.length];
        for (int i = 0, c = res.length; i < c; ++i) {
            final Object o = arr[i];
            if (o instanceof PropertyAccess) {
                final XMPProperty prop = ((PropertyAccess)o).getValueProperty();
                res[i] = prop.getValue().toString();
            }
            else {
                res[i] = o.toString();
            }
        }
        return res;
    }
    
    protected Date[] getDateArray(final String propName) {
        final Object[] arr = this.getObjectArray(propName);
        if (arr == null) {
            return null;
        }
        final Date[] res = new Date[arr.length];
        for (int i = 0, c = res.length; i < c; ++i) {
            final Object obj = arr[i];
            if (obj instanceof Date) {
                res[i] = (Date)((Date)obj).clone();
            }
            else {
                res[i] = DateFormatUtil.parseISO8601Date(obj.toString());
            }
        }
        return res;
    }
    
    public void setCompact(final boolean c) {
        this.compact = c;
    }
}
