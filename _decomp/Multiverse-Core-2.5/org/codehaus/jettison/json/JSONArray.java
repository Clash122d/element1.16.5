// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.jettison.json;

import java.io.IOException;
import java.io.Writer;
import java.util.ListIterator;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;
import java.io.Serializable;

public class JSONArray implements Serializable
{
    private ArrayList myArrayList;
    
    public JSONArray() {
        this.myArrayList = new ArrayList();
    }
    
    public JSONArray(final int capacity) {
        this.myArrayList = new ArrayList(capacity);
    }
    
    public JSONArray(final JSONTokener x) throws JSONException {
        this();
        if (x.nextClean() != '[') {
            throw x.syntaxError("A JSONArray text must start with '['");
        }
        final char c = x.nextClean();
        if (c == '\0') {
            throw x.syntaxError("JSONArray text must end with ']'");
        }
        if (c == ',') {
            throw x.syntaxError("JSONArray text has a trailing ','");
        }
        if (c == ']') {
            return;
        }
        x.back();
        while (true) {
            if (x.nextClean() == ',') {
                if (c == '[') {
                    throw x.syntaxError("JSONArray text has a trailing ','");
                }
                x.back();
                this.myArrayList.add(null);
            }
            else {
                x.back();
                this.myArrayList.add(x.nextValue());
            }
            switch (x.nextClean()) {
                case ',':
                case ';': {
                    final char nextClean = x.nextClean();
                    if (nextClean == '\0') {
                        throw x.syntaxError("JSONArray text has a trailing ','");
                    }
                    if (nextClean == ']') {
                        return;
                    }
                    x.back();
                    continue;
                }
                case ']': {
                    return;
                }
                default: {
                    throw x.syntaxError("Expected a ',' or ']'");
                }
            }
        }
    }
    
    public JSONArray(final String string) throws JSONException {
        this(new JSONTokener(string));
    }
    
    public JSONArray(final Collection collection) {
        this.myArrayList = ((collection == null) ? new ArrayList() : new ArrayList(collection));
        final ListIterator iter = this.myArrayList.listIterator();
        while (iter.hasNext()) {
            final Object e = iter.next();
            if (e instanceof Collection) {
                iter.set(new JSONArray((Collection)e));
            }
            if (e instanceof Map) {
                iter.set(new JSONObject((Map)e));
            }
        }
    }
    
    public Object get(final int index) throws JSONException {
        final Object o = this.opt(index);
        if (o == null) {
            throw new JSONException("JSONArray[" + index + "] not found.");
        }
        return o;
    }
    
    public boolean getBoolean(final int index) throws JSONException {
        final Object o = this.get(index);
        if (o.equals(Boolean.FALSE) || (o instanceof String && ((String)o).equalsIgnoreCase("false"))) {
            return false;
        }
        if (o.equals(Boolean.TRUE) || (o instanceof String && ((String)o).equalsIgnoreCase("true"))) {
            return true;
        }
        throw new JSONException("JSONArray[" + index + "] is not a Boolean.");
    }
    
    public double getDouble(final int index) throws JSONException {
        final Object o = this.get(index);
        try {
            return (o instanceof Number) ? ((Number)o).doubleValue() : Double.valueOf((String)o);
        }
        catch (final Exception e) {
            throw new JSONException("JSONArray[" + index + "] is not a number.");
        }
    }
    
    public int getInt(final int index) throws JSONException {
        final Object o = this.get(index);
        return (o instanceof Number) ? ((Number)o).intValue() : ((int)this.getDouble(index));
    }
    
    public JSONArray getJSONArray(final int index) throws JSONException {
        final Object o = this.get(index);
        if (o instanceof JSONArray) {
            return (JSONArray)o;
        }
        throw new JSONException("JSONArray[" + index + "] is not a JSONArray.");
    }
    
    public JSONObject getJSONObject(final int index) throws JSONException {
        final Object o = this.get(index);
        if (o instanceof JSONObject) {
            return (JSONObject)o;
        }
        throw new JSONException("JSONArray[" + index + "] is not a JSONObject.");
    }
    
    public long getLong(final int index) throws JSONException {
        final Object o = this.get(index);
        return (o instanceof Number) ? ((Number)o).longValue() : ((long)this.getDouble(index));
    }
    
    public String getString(final int index) throws JSONException {
        return this.get(index).toString();
    }
    
    public boolean isNull(final int index) {
        return JSONObject.NULL.equals(this.opt(index));
    }
    
    public String join(final String separator) throws JSONException {
        final int len = this.length();
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; ++i) {
            if (i > 0) {
                sb.append(separator);
            }
            sb.append(JSONObject.valueToString(this.myArrayList.get(i), true));
        }
        return sb.toString();
    }
    
    public int length() {
        return this.myArrayList.size();
    }
    
    public Object opt(final int index) {
        return (index < 0 || index >= this.length()) ? null : this.myArrayList.get(index);
    }
    
    public boolean optBoolean(final int index) {
        return this.optBoolean(index, false);
    }
    
    public boolean optBoolean(final int index, final boolean defaultValue) {
        try {
            return this.getBoolean(index);
        }
        catch (final Exception e) {
            return defaultValue;
        }
    }
    
    public double optDouble(final int index) {
        return this.optDouble(index, Double.NaN);
    }
    
    public double optDouble(final int index, final double defaultValue) {
        try {
            return this.getDouble(index);
        }
        catch (final Exception e) {
            return defaultValue;
        }
    }
    
    public int optInt(final int index) {
        return this.optInt(index, 0);
    }
    
    public int optInt(final int index, final int defaultValue) {
        try {
            return this.getInt(index);
        }
        catch (final Exception e) {
            return defaultValue;
        }
    }
    
    public JSONArray optJSONArray(final int index) {
        final Object o = this.opt(index);
        return (o instanceof JSONArray) ? ((JSONArray)o) : null;
    }
    
    public JSONObject optJSONObject(final int index) {
        final Object o = this.opt(index);
        return (o instanceof JSONObject) ? ((JSONObject)o) : null;
    }
    
    public long optLong(final int index) {
        return this.optLong(index, 0L);
    }
    
    public long optLong(final int index, final long defaultValue) {
        try {
            return this.getLong(index);
        }
        catch (final Exception e) {
            return defaultValue;
        }
    }
    
    public String optString(final int index) {
        return this.optString(index, "");
    }
    
    public String optString(final int index, final String defaultValue) {
        final Object o = this.opt(index);
        return (o != null) ? o.toString() : defaultValue;
    }
    
    public JSONArray put(final boolean value) {
        this.put(value ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }
    
    public JSONArray put(final Collection value) {
        this.put(new JSONArray(value));
        return this;
    }
    
    public JSONArray put(final double value) throws JSONException {
        final Double d = new Double(value);
        JSONObject.testValidity(d);
        this.put(d);
        return this;
    }
    
    public JSONArray put(final int value) {
        this.put((Object)value);
        return this;
    }
    
    public JSONArray put(final long value) {
        this.put(new Long(value));
        return this;
    }
    
    public JSONArray put(final Map value) {
        this.put(new JSONObject(value));
        return this;
    }
    
    public JSONArray put(final Object value) {
        this.myArrayList.add(value);
        return this;
    }
    
    public JSONArray remove(final Object value) {
        this.myArrayList.remove(value);
        return this;
    }
    
    public JSONArray put(final int index, final boolean value) throws JSONException {
        this.put(index, value ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }
    
    public JSONArray put(final int index, final Collection value) throws JSONException {
        this.put(index, new JSONArray(value));
        return this;
    }
    
    public JSONArray put(final int index, final double value) throws JSONException {
        this.put(index, new Double(value));
        return this;
    }
    
    public JSONArray put(final int index, final int value) throws JSONException {
        this.put(index, (Object)value);
        return this;
    }
    
    public JSONArray put(final int index, final long value) throws JSONException {
        this.put(index, new Long(value));
        return this;
    }
    
    public JSONArray put(final int index, final Map value) throws JSONException {
        this.put(index, new JSONObject(value));
        return this;
    }
    
    public JSONArray put(final int index, final Object value) throws JSONException {
        JSONObject.testValidity(value);
        if (index < 0) {
            throw new JSONException("JSONArray[" + index + "] not found.");
        }
        if (index < this.length()) {
            this.myArrayList.set(index, value);
        }
        else {
            while (index != this.length()) {
                this.put(JSONObject.NULL);
            }
            this.put(value);
        }
        return this;
    }
    
    public JSONObject toJSONObject(final JSONArray names) throws JSONException {
        if (names == null || names.length() == 0 || this.length() == 0) {
            return null;
        }
        final JSONObject jo = new JSONObject();
        for (int i = 0; i < names.length(); ++i) {
            jo.put(names.getString(i), this.opt(i));
        }
        return jo;
    }
    
    @Override
    public String toString() {
        try {
            return String.valueOf('[') + this.join(",") + ']';
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    public String toString(final int indentFactor) throws JSONException {
        return this.toString(indentFactor, 0);
    }
    
    String toString(final int indentFactor, final int indent) throws JSONException {
        final int len = this.length();
        if (len == 0) {
            return "[]";
        }
        final StringBuilder sb = new StringBuilder("[");
        if (len == 1) {
            sb.append(JSONObject.valueToString(this.myArrayList.get(0), indentFactor, indent, true));
        }
        else {
            final int newindent = indent + indentFactor;
            sb.append('\n');
            for (int i = 0; i < len; ++i) {
                if (i > 0) {
                    sb.append(",\n");
                }
                for (int j = 0; j < newindent; ++j) {
                    sb.append(' ');
                }
                sb.append(JSONObject.valueToString(this.myArrayList.get(i), indentFactor, newindent, true));
            }
            sb.append('\n');
            for (int i = 0; i < indent; ++i) {
                sb.append(' ');
            }
        }
        sb.append(']');
        return sb.toString();
    }
    
    @Override
    public int hashCode() {
        return this.myArrayList.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof JSONArray && this.myArrayList.equals(((JSONArray)obj).myArrayList);
    }
    
    public Writer write(final Writer writer) throws JSONException {
        try {
            boolean b = false;
            final int len = this.length();
            writer.write(91);
            for (int i = 0; i < len; ++i) {
                if (b) {
                    writer.write(44);
                }
                final Object v = this.myArrayList.get(i);
                if (v instanceof JSONObject) {
                    ((JSONObject)v).write(writer);
                }
                else if (v instanceof JSONArray) {
                    ((JSONArray)v).write(writer);
                }
                else {
                    writer.write(JSONObject.valueToString(v, true));
                }
                b = true;
            }
            writer.write(93);
            return writer;
        }
        catch (final IOException e) {
            throw new JSONException(e);
        }
    }
}
