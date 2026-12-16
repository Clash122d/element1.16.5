// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.InputStream;
import java.util.Arrays;
import org.apache.pdfbox.io.IOUtils;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.io.IOException;
import org.apache.pdfbox.util.DateConverter;
import java.util.Calendar;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.util.Iterator;
import org.apache.pdfbox.util.SmallMap;
import java.util.Map;

public class COSDictionary extends COSBase implements COSUpdateInfo
{
    private static final String PATH_SEPARATOR = "/";
    private boolean needToBeUpdated;
    protected Map<COSName, COSBase> items;
    
    public COSDictionary() {
        this.items = new SmallMap<COSName, COSBase>();
    }
    
    public COSDictionary(final COSDictionary dict) {
        (this.items = new SmallMap<COSName, COSBase>()).putAll(dict.items);
    }
    
    public boolean containsValue(final Object value) {
        boolean contains = this.items.containsValue(value);
        if (!contains && value instanceof COSObject) {
            contains = this.items.containsValue(((COSObject)value).getObject());
        }
        return contains;
    }
    
    public COSName getKeyForValue(final Object value) {
        for (final Map.Entry<COSName, COSBase> entry : this.items.entrySet()) {
            final Object nextValue = entry.getValue();
            if (nextValue.equals(value) || (nextValue instanceof COSObject && ((COSObject)nextValue).getObject().equals(value))) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public int size() {
        return this.items.size();
    }
    
    public void clear() {
        this.items.clear();
    }
    
    public COSBase getDictionaryObject(final String key) {
        return this.getDictionaryObject(COSName.getPDFName(key));
    }
    
    public COSBase getDictionaryObject(final COSName firstKey, final COSName secondKey) {
        COSBase retval = this.getDictionaryObject(firstKey);
        if (retval == null && secondKey != null) {
            retval = this.getDictionaryObject(secondKey);
        }
        return retval;
    }
    
    @Deprecated
    public COSBase getDictionaryObject(final String[] keyList) {
        COSBase retval = null;
        for (int i = 0; i < keyList.length && retval == null; retval = this.getDictionaryObject(COSName.getPDFName(keyList[i])), ++i) {}
        return retval;
    }
    
    public COSBase getDictionaryObject(final COSName key) {
        COSBase retval = this.items.get(key);
        if (retval instanceof COSObject) {
            retval = ((COSObject)retval).getObject();
        }
        if (retval instanceof COSNull) {
            retval = null;
        }
        return retval;
    }
    
    public void setItem(final COSName key, final COSBase value) {
        if (value == null) {
            this.removeItem(key);
        }
        else {
            this.items.put(key, value);
        }
    }
    
    public void setItem(final COSName key, final COSObjectable value) {
        COSBase base = null;
        if (value != null) {
            base = value.getCOSObject();
        }
        this.setItem(key, base);
    }
    
    public void setItem(final String key, final COSObjectable value) {
        this.setItem(COSName.getPDFName(key), value);
    }
    
    public void setBoolean(final String key, final boolean value) {
        this.setItem(COSName.getPDFName(key), COSBoolean.getBoolean(value));
    }
    
    public void setBoolean(final COSName key, final boolean value) {
        this.setItem(key, COSBoolean.getBoolean(value));
    }
    
    public void setItem(final String key, final COSBase value) {
        this.setItem(COSName.getPDFName(key), value);
    }
    
    public void setName(final String key, final String value) {
        this.setName(COSName.getPDFName(key), value);
    }
    
    public void setName(final COSName key, final String value) {
        COSName name = null;
        if (value != null) {
            name = COSName.getPDFName(value);
        }
        this.setItem(key, name);
    }
    
    public void setDate(final String key, final Calendar date) {
        this.setDate(COSName.getPDFName(key), date);
    }
    
    public void setDate(final COSName key, final Calendar date) {
        this.setString(key, DateConverter.toString(date));
    }
    
    public void setEmbeddedDate(final String embedded, final String key, final Calendar date) {
        this.setEmbeddedDate(embedded, COSName.getPDFName(key), date);
    }
    
    public void setEmbeddedDate(final String embedded, final COSName key, final Calendar date) {
        COSDictionary dic = (COSDictionary)this.getDictionaryObject(embedded);
        if (dic == null && date != null) {
            dic = new COSDictionary();
            this.setItem(embedded, dic);
        }
        if (dic != null) {
            dic.setDate(key, date);
        }
    }
    
    public void setString(final String key, final String value) {
        this.setString(COSName.getPDFName(key), value);
    }
    
    public void setString(final COSName key, final String value) {
        COSString name = null;
        if (value != null) {
            name = new COSString(value);
        }
        this.setItem(key, name);
    }
    
    public void setEmbeddedString(final String embedded, final String key, final String value) {
        this.setEmbeddedString(embedded, COSName.getPDFName(key), value);
    }
    
    public void setEmbeddedString(final String embedded, final COSName key, final String value) {
        COSDictionary dic = (COSDictionary)this.getDictionaryObject(embedded);
        if (dic == null && value != null) {
            dic = new COSDictionary();
            this.setItem(embedded, dic);
        }
        if (dic != null) {
            dic.setString(key, value);
        }
    }
    
    public void setInt(final String key, final int value) {
        this.setInt(COSName.getPDFName(key), value);
    }
    
    public void setInt(final COSName key, final int value) {
        this.setItem(key, COSInteger.get(value));
    }
    
    public void setLong(final String key, final long value) {
        this.setLong(COSName.getPDFName(key), value);
    }
    
    public void setLong(final COSName key, final long value) {
        final COSInteger intVal = COSInteger.get(value);
        this.setItem(key, intVal);
    }
    
    public void setEmbeddedInt(final String embeddedDictionary, final String key, final int value) {
        this.setEmbeddedInt(embeddedDictionary, COSName.getPDFName(key), value);
    }
    
    public void setEmbeddedInt(final String embeddedDictionary, final COSName key, final int value) {
        COSDictionary embedded = (COSDictionary)this.getDictionaryObject(embeddedDictionary);
        if (embedded == null) {
            embedded = new COSDictionary();
            this.setItem(embeddedDictionary, embedded);
        }
        embedded.setInt(key, value);
    }
    
    public void setFloat(final String key, final float value) {
        this.setFloat(COSName.getPDFName(key), value);
    }
    
    public void setFloat(final COSName key, final float value) {
        final COSFloat fltVal = new COSFloat(value);
        this.setItem(key, fltVal);
    }
    
    public void setFlag(final COSName field, final int bitFlag, final boolean value) {
        int currentFlags = this.getInt(field, 0);
        if (value) {
            currentFlags |= bitFlag;
        }
        else {
            currentFlags &= ~bitFlag;
        }
        this.setInt(field, currentFlags);
    }
    
    public COSName getCOSName(final COSName key) {
        final COSBase name = this.getDictionaryObject(key);
        if (name instanceof COSName) {
            return (COSName)name;
        }
        return null;
    }
    
    public COSObject getCOSObject(final COSName key) {
        final COSBase object = this.getItem(key);
        if (object instanceof COSObject) {
            return (COSObject)object;
        }
        return null;
    }
    
    public COSDictionary getCOSDictionary(final COSName key) {
        final COSBase dictionary = this.getDictionaryObject(key);
        if (dictionary instanceof COSDictionary) {
            return (COSDictionary)dictionary;
        }
        return null;
    }
    
    public COSStream getCOSStream(final COSName key) {
        final COSBase base = this.getDictionaryObject(key);
        if (base instanceof COSStream) {
            return (COSStream)base;
        }
        return null;
    }
    
    public COSArray getCOSArray(final COSName key) {
        final COSBase array = this.getDictionaryObject(key);
        if (array instanceof COSArray) {
            return (COSArray)array;
        }
        return null;
    }
    
    public COSName getCOSName(final COSName key, final COSName defaultValue) {
        final COSBase name = this.getDictionaryObject(key);
        if (name instanceof COSName) {
            return (COSName)name;
        }
        return defaultValue;
    }
    
    public String getNameAsString(final String key) {
        return this.getNameAsString(COSName.getPDFName(key));
    }
    
    public String getNameAsString(final COSName key) {
        String retval = null;
        final COSBase name = this.getDictionaryObject(key);
        if (name instanceof COSName) {
            retval = ((COSName)name).getName();
        }
        else if (name instanceof COSString) {
            retval = ((COSString)name).getString();
        }
        return retval;
    }
    
    public String getNameAsString(final String key, final String defaultValue) {
        return this.getNameAsString(COSName.getPDFName(key), defaultValue);
    }
    
    public String getNameAsString(final COSName key, final String defaultValue) {
        String retval = this.getNameAsString(key);
        if (retval == null) {
            retval = defaultValue;
        }
        return retval;
    }
    
    public String getString(final String key) {
        return this.getString(COSName.getPDFName(key));
    }
    
    public String getString(final COSName key) {
        String retval = null;
        final COSBase value = this.getDictionaryObject(key);
        if (value instanceof COSString) {
            retval = ((COSString)value).getString();
        }
        return retval;
    }
    
    public String getString(final String key, final String defaultValue) {
        return this.getString(COSName.getPDFName(key), defaultValue);
    }
    
    public String getString(final COSName key, final String defaultValue) {
        String retval = this.getString(key);
        if (retval == null) {
            retval = defaultValue;
        }
        return retval;
    }
    
    public String getEmbeddedString(final String embedded, final String key) {
        return this.getEmbeddedString(embedded, COSName.getPDFName(key), null);
    }
    
    public String getEmbeddedString(final String embedded, final COSName key) {
        return this.getEmbeddedString(embedded, key, null);
    }
    
    public String getEmbeddedString(final String embedded, final String key, final String defaultValue) {
        return this.getEmbeddedString(embedded, COSName.getPDFName(key), defaultValue);
    }
    
    public String getEmbeddedString(final String embedded, final COSName key, final String defaultValue) {
        String retval = defaultValue;
        final COSBase base = this.getDictionaryObject(embedded);
        if (base instanceof COSDictionary) {
            retval = ((COSDictionary)base).getString(key, defaultValue);
        }
        return retval;
    }
    
    public Calendar getDate(final String key) {
        return this.getDate(COSName.getPDFName(key));
    }
    
    public Calendar getDate(final COSName key) {
        final COSBase base = this.getDictionaryObject(key);
        if (base instanceof COSString) {
            return DateConverter.toCalendar((COSString)base);
        }
        return null;
    }
    
    public Calendar getDate(final String key, final Calendar defaultValue) {
        return this.getDate(COSName.getPDFName(key), defaultValue);
    }
    
    public Calendar getDate(final COSName key, final Calendar defaultValue) {
        Calendar retval = this.getDate(key);
        if (retval == null) {
            retval = defaultValue;
        }
        return retval;
    }
    
    public Calendar getEmbeddedDate(final String embedded, final String key) throws IOException {
        return this.getEmbeddedDate(embedded, COSName.getPDFName(key), null);
    }
    
    public Calendar getEmbeddedDate(final String embedded, final COSName key) throws IOException {
        return this.getEmbeddedDate(embedded, key, null);
    }
    
    public Calendar getEmbeddedDate(final String embedded, final String key, final Calendar defaultValue) throws IOException {
        return this.getEmbeddedDate(embedded, COSName.getPDFName(key), defaultValue);
    }
    
    public Calendar getEmbeddedDate(final String embedded, final COSName key, final Calendar defaultValue) throws IOException {
        Calendar retval = defaultValue;
        final COSDictionary eDic = (COSDictionary)this.getDictionaryObject(embedded);
        if (eDic != null) {
            retval = eDic.getDate(key, defaultValue);
        }
        return retval;
    }
    
    public boolean getBoolean(final String key, final boolean defaultValue) {
        return this.getBoolean(COSName.getPDFName(key), defaultValue);
    }
    
    public boolean getBoolean(final COSName key, final boolean defaultValue) {
        return this.getBoolean(key, null, defaultValue);
    }
    
    public boolean getBoolean(final COSName firstKey, final COSName secondKey, final boolean defaultValue) {
        boolean retval = defaultValue;
        final COSBase bool = this.getDictionaryObject(firstKey, secondKey);
        if (bool instanceof COSBoolean) {
            retval = ((COSBoolean)bool).getValue();
        }
        return retval;
    }
    
    public int getEmbeddedInt(final String embeddedDictionary, final String key) {
        return this.getEmbeddedInt(embeddedDictionary, COSName.getPDFName(key));
    }
    
    public int getEmbeddedInt(final String embeddedDictionary, final COSName key) {
        return this.getEmbeddedInt(embeddedDictionary, key, -1);
    }
    
    public int getEmbeddedInt(final String embeddedDictionary, final String key, final int defaultValue) {
        return this.getEmbeddedInt(embeddedDictionary, COSName.getPDFName(key), defaultValue);
    }
    
    public int getEmbeddedInt(final String embeddedDictionary, final COSName key, final int defaultValue) {
        int retval = defaultValue;
        final COSDictionary embedded = (COSDictionary)this.getDictionaryObject(embeddedDictionary);
        if (embedded != null) {
            retval = embedded.getInt(key, defaultValue);
        }
        return retval;
    }
    
    public int getInt(final String key) {
        return this.getInt(COSName.getPDFName(key), -1);
    }
    
    public int getInt(final COSName key) {
        return this.getInt(key, -1);
    }
    
    @Deprecated
    public int getInt(final String[] keyList, final int defaultValue) {
        int retval = defaultValue;
        final COSBase obj = this.getDictionaryObject(keyList);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber)obj).intValue();
        }
        return retval;
    }
    
    public int getInt(final String key, final int defaultValue) {
        return this.getInt(COSName.getPDFName(key), defaultValue);
    }
    
    public int getInt(final COSName key, final int defaultValue) {
        return this.getInt(key, null, defaultValue);
    }
    
    public int getInt(final COSName firstKey, final COSName secondKey) {
        return this.getInt(firstKey, secondKey, -1);
    }
    
    public int getInt(final COSName firstKey, final COSName secondKey, final int defaultValue) {
        int retval = defaultValue;
        final COSBase obj = this.getDictionaryObject(firstKey, secondKey);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber)obj).intValue();
        }
        return retval;
    }
    
    public long getLong(final String key) {
        return this.getLong(COSName.getPDFName(key), -1L);
    }
    
    public long getLong(final COSName key) {
        return this.getLong(key, -1L);
    }
    
    @Deprecated
    public long getLong(final String[] keyList, final long defaultValue) {
        long retval = defaultValue;
        final COSBase obj = this.getDictionaryObject(keyList);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber)obj).longValue();
        }
        return retval;
    }
    
    public long getLong(final String key, final long defaultValue) {
        return this.getLong(COSName.getPDFName(key), defaultValue);
    }
    
    public long getLong(final COSName key, final long defaultValue) {
        long retval = defaultValue;
        final COSBase obj = this.getDictionaryObject(key);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber)obj).longValue();
        }
        return retval;
    }
    
    public float getFloat(final String key) {
        return this.getFloat(COSName.getPDFName(key), -1.0f);
    }
    
    public float getFloat(final COSName key) {
        return this.getFloat(key, -1.0f);
    }
    
    public float getFloat(final String key, final float defaultValue) {
        return this.getFloat(COSName.getPDFName(key), defaultValue);
    }
    
    public float getFloat(final COSName key, final float defaultValue) {
        float retval = defaultValue;
        final COSBase obj = this.getDictionaryObject(key);
        if (obj instanceof COSNumber) {
            retval = ((COSNumber)obj).floatValue();
        }
        return retval;
    }
    
    public boolean getFlag(final COSName field, final int bitFlag) {
        final int ff = this.getInt(field, 0);
        return (ff & bitFlag) == bitFlag;
    }
    
    public void removeItem(final COSName key) {
        this.items.remove(key);
    }
    
    public COSBase getItem(final COSName key) {
        return this.items.get(key);
    }
    
    public COSBase getItem(final String key) {
        return this.getItem(COSName.getPDFName(key));
    }
    
    public COSBase getItem(final COSName firstKey, final COSName secondKey) {
        COSBase retval = this.getItem(firstKey);
        if (retval == null && secondKey != null) {
            retval = this.getItem(secondKey);
        }
        return retval;
    }
    
    public Set<COSName> keySet() {
        return this.items.keySet();
    }
    
    public Set<Map.Entry<COSName, COSBase>> entrySet() {
        return this.items.entrySet();
    }
    
    public Collection<COSBase> getValues() {
        return this.items.values();
    }
    
    @Override
    public Object accept(final ICOSVisitor visitor) throws IOException {
        return visitor.visitFromDictionary(this);
    }
    
    @Override
    public boolean isNeedToBeUpdated() {
        return this.needToBeUpdated;
    }
    
    @Override
    public void setNeedToBeUpdated(final boolean flag) {
        this.needToBeUpdated = flag;
    }
    
    public void addAll(final COSDictionary dic) {
        for (final Map.Entry<COSName, COSBase> entry : dic.entrySet()) {
            this.setItem(entry.getKey(), entry.getValue());
        }
    }
    
    public boolean containsKey(final COSName name) {
        return this.items.containsKey(name);
    }
    
    public boolean containsKey(final String name) {
        return this.containsKey(COSName.getPDFName(name));
    }
    
    @Deprecated
    public void mergeInto(final COSDictionary dic) {
        for (final Map.Entry<COSName, COSBase> entry : dic.entrySet()) {
            if (this.getItem(entry.getKey()) == null) {
                this.setItem(entry.getKey(), entry.getValue());
            }
        }
    }
    
    public COSBase getObjectFromPath(final String objPath) {
        final String[] path = objPath.split("/");
        COSBase retval = this;
        for (final String pathString : path) {
            if (retval instanceof COSArray) {
                final int idx = Integer.parseInt(pathString.replaceAll("\\[", "").replaceAll("\\]", ""));
                retval = ((COSArray)retval).getObject(idx);
            }
            else if (retval instanceof COSDictionary) {
                retval = ((COSDictionary)retval).getDictionaryObject(pathString);
            }
        }
        return retval;
    }
    
    public COSDictionary asUnmodifiableDictionary() {
        return new UnmodifiableCOSDictionary(this);
    }
    
    @Override
    public String toString() {
        try {
            return getDictionaryString(this, new ArrayList<COSBase>());
        }
        catch (final IOException e) {
            return "COSDictionary{" + e.getMessage() + "}";
        }
    }
    
    private static String getDictionaryString(final COSBase base, final List<COSBase> objs) throws IOException {
        if (base == null) {
            return "null";
        }
        if (objs.contains(base)) {
            return String.valueOf(base.hashCode());
        }
        objs.add(base);
        if (base instanceof COSDictionary) {
            final StringBuilder sb = new StringBuilder();
            sb.append("COSDictionary{");
            for (final Map.Entry<COSName, COSBase> x : ((COSDictionary)base).entrySet()) {
                sb.append(x.getKey());
                sb.append(":");
                sb.append(getDictionaryString(x.getValue(), objs));
                sb.append(";");
            }
            sb.append("}");
            if (base instanceof COSStream) {
                final InputStream stream = ((COSStream)base).createRawInputStream();
                final byte[] b = IOUtils.toByteArray(stream);
                sb.append("COSStream{").append(Arrays.hashCode(b)).append("}");
                stream.close();
            }
            return sb.toString();
        }
        if (base instanceof COSArray) {
            final StringBuilder sb = new StringBuilder();
            sb.append("COSArray{");
            for (final COSBase x2 : ((COSArray)base).toList()) {
                sb.append(getDictionaryString(x2, objs));
                sb.append(";");
            }
            sb.append("}");
            return sb.toString();
        }
        if (base instanceof COSObject) {
            final COSObject obj = (COSObject)base;
            return "COSObject{" + getDictionaryString(obj.getObject(), objs) + "}";
        }
        return base.toString();
    }
}
