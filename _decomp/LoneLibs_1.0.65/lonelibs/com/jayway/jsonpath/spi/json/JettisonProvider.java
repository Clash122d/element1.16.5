// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.spi.json;

import java.util.NoSuchElementException;
import org.codehaus.jettison.json.JSONTokener;
import java.util.List;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import org.codehaus.jettison.json.JSONArray;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import lonelibs.com.jayway.jsonpath.InvalidJsonException;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

public class JettisonProvider extends AbstractJsonProvider
{
    private static Object jettisonUnwrap(final Object obj) {
        if (obj != null && obj.equals(JSONObject.NULL)) {
            return null;
        }
        return obj;
    }
    
    private static Object jettisonWrap(final Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        return obj;
    }
    
    private Object parse(final JettisonTokener JsonTokener) {
        try {
            final char nextChar = JsonTokener.nextClean();
            JsonTokener.back();
            if (nextChar == '{') {
                return new JettisonObject(JsonTokener);
            }
            if (nextChar == '[') {
                return new JettisonArray(JsonTokener);
            }
            throw new JSONException("Invalid JSON");
        }
        catch (final JSONException jsonException) {
            throw new IllegalStateException((Throwable)jsonException);
        }
    }
    
    @Override
    public Object parse(final String json) throws InvalidJsonException {
        return this.parse(new JettisonTokener(json));
    }
    
    @Override
    public Object parse(final InputStream jsonStream, final String charset) throws InvalidJsonException {
        try {
            final ByteArrayOutputStream stream = new ByteArrayOutputStream();
            final byte[] buffer = new byte[1024];
            int size;
            while ((size = jsonStream.read(buffer)) > 0) {
                stream.write(buffer, 0, size);
            }
            return this.parse(new JettisonTokener(new String(stream.toByteArray(), charset)));
        }
        catch (final IOException ioe) {
            throw new InvalidJsonException(ioe);
        }
    }
    
    @Override
    public String toJson(final Object obj) {
        try {
            if (obj instanceof JSONArray) {
                return ((JSONArray)obj).toString(2);
            }
            if (obj instanceof JSONObject) {
                return ((JSONObject)obj).toString(2);
            }
            return String.valueOf(obj);
        }
        catch (final JSONException jsonException) {
            throw new IllegalStateException((Throwable)jsonException);
        }
    }
    
    @Override
    public Object createMap() {
        return new JettisonObject();
    }
    
    @Override
    public Iterable<?> createArray() {
        return new JettisonArray();
    }
    
    @Override
    public Object unwrap(final Object obj) {
        return jettisonUnwrap(obj);
    }
    
    @Override
    public boolean isArray(final Object obj) {
        return obj instanceof JSONArray;
    }
    
    @Override
    public boolean isMap(final Object obj) {
        return obj instanceof JSONObject;
    }
    
    @Override
    public int length(final Object obj) {
        if (obj instanceof JSONArray) {
            return ((JSONArray)obj).length();
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject)obj).length();
        }
        if (obj instanceof String) {
            return ((String)obj).length();
        }
        return 0;
    }
    
    @Override
    public Iterable<?> toIterable(final Object obj) {
        return new Iterable<Object>() {
            @Override
            public Iterator<Object> iterator() {
                if (obj instanceof JSONArray) {
                    return new JettisonArrayIterator((JSONArray)obj);
                }
                if (obj instanceof JSONObject) {
                    return new JettisonObjectIterator((JSONObject)obj);
                }
                return Collections.emptyList().iterator();
            }
        };
    }
    
    @Override
    public Collection<String> getPropertyKeys(final Object obj) {
        final List<String> keys = new ArrayList<String>(this.length(obj));
        if (obj instanceof JSONArray) {
            for (int i = 0; i < this.length(obj); ++i) {
                keys.add(String.valueOf(i));
            }
        }
        if (obj instanceof JSONObject) {
            final Iterator<?> keysIt = ((JSONObject)obj).keys();
            while (keysIt.hasNext()) {
                keys.add(String.valueOf(keysIt.next()));
            }
        }
        return keys;
    }
    
    @Override
    public Object getArrayIndex(final Object obj, final int index) {
        return jettisonUnwrap(((JSONArray)obj).opt(index));
    }
    
    @Override
    public void setArrayIndex(final Object array, final int index, final Object value) {
        if (!this.isArray(array)) {
            throw new UnsupportedOperationException();
        }
        try {
            ((JSONArray)array).put(index, jettisonWrap(value));
        }
        catch (final JSONException jsonException) {
            throw new IllegalArgumentException((Throwable)jsonException);
        }
    }
    
    @Override
    public Object getMapValue(final Object obj, final String key) {
        final Object value = ((JSONObject)obj).opt(key);
        if (value == null) {
            return JsonProvider.UNDEFINED;
        }
        return jettisonUnwrap(value);
    }
    
    @Override
    public void setProperty(final Object obj, final Object key, final Object value) {
        try {
            if (obj instanceof JSONArray) {
                final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
                ((JSONArray)obj).put(index, jettisonWrap(value));
            }
            if (obj instanceof JSONObject) {
                ((JSONObject)obj).put(String.valueOf(key), jettisonWrap(value));
            }
        }
        catch (final JSONException jsonException) {
            throw new IllegalStateException((Throwable)jsonException);
        }
    }
    
    @Override
    public void removeProperty(final Object obj, final Object key) {
        try {
            if (obj instanceof JSONArray) {
                final int index = (int)((key instanceof Integer) ? key : Integer.parseInt(key.toString()));
                if (index < this.length(obj)) {
                    final Object temp = new Object();
                    ((JSONArray)obj).put(index, temp);
                    ((JSONArray)obj).remove(temp);
                }
            }
            if (obj instanceof JSONObject) {
                ((JSONObject)obj).remove(String.valueOf(key));
            }
        }
        catch (final JSONException jsonException) {
            throw new IllegalStateException((Throwable)jsonException);
        }
    }
    
    private static class JettisonTokener extends JSONTokener
    {
        public JettisonTokener(final String s) {
            super(s);
        }
        
        protected JettisonObject newJSONObject() throws JSONException {
            return new JettisonObject(this);
        }
        
        protected JettisonArray newJSONArray() throws JSONException {
            return new JettisonArray(this);
        }
    }
    
    private static class JettisonObject extends JSONObject implements Iterable<Object>
    {
        private static final long serialVersionUID = 1L;
        
        private JettisonObject(final JettisonTokener tokener) throws JSONException {
            super((JSONTokener)tokener);
        }
        
        private JettisonObject() {
        }
        
        public Iterator<Object> iterator() {
            return new JettisonObjectIterator((JSONObject)this);
        }
    }
    
    private static class JettisonArray extends JSONArray implements Iterable<Object>
    {
        private static final long serialVersionUID = 2L;
        
        private JettisonArray(final JettisonTokener tokener) throws JSONException {
            super((JSONTokener)tokener);
        }
        
        private JettisonArray() {
        }
        
        public Iterator<Object> iterator() {
            return new JettisonArrayIterator((JSONArray)this);
        }
    }
    
    private static class JettisonArrayIterator implements Iterator<Object>
    {
        private final JSONArray jsonArray;
        private int index;
        
        private JettisonArrayIterator(final JSONArray jsonArray) {
            this.index = 0;
            this.jsonArray = jsonArray;
        }
        
        @Override
        public boolean hasNext() {
            return this.index < this.jsonArray.length();
        }
        
        @Override
        public Object next() {
            try {
                return jettisonUnwrap(this.jsonArray.get(this.index++));
            }
            catch (final JSONException jsonException) {
                throw new NoSuchElementException(jsonException.toString());
            }
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
    
    private static class JettisonObjectIterator implements Iterator<Object>
    {
        private final JSONObject jsonObject;
        private final Iterator<?> jsonKeysIt;
        
        private JettisonObjectIterator(final JSONObject jsonObject) {
            this.jsonObject = jsonObject;
            this.jsonKeysIt = jsonObject.keys();
        }
        
        @Override
        public boolean hasNext() {
            return this.jsonKeysIt.hasNext();
        }
        
        @Override
        public Object next() {
            try {
                return jettisonUnwrap(this.jsonObject.get(String.valueOf(this.jsonKeysIt.next())));
            }
            catch (final JSONException jsonException) {
                throw new NoSuchElementException(jsonException.toString());
            }
        }
        
        @Override
        public void remove() {
            this.jsonKeysIt.remove();
        }
    }
}
