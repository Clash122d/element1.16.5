// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.exception.util;

import java.util.Iterator;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.io.Serializable;

public class ExceptionContext implements Serializable
{
    private static final long serialVersionUID = -6024911025449780478L;
    private Throwable throwable;
    private List<Localizable> msgPatterns;
    private List<Object[]> msgArguments;
    private Map<String, Object> context;
    
    public ExceptionContext(final Throwable throwable) {
        this.throwable = throwable;
        this.msgPatterns = new ArrayList<Localizable>();
        this.msgArguments = new ArrayList<Object[]>();
        this.context = new HashMap<String, Object>();
    }
    
    public Throwable getThrowable() {
        return this.throwable;
    }
    
    public void addMessage(final Localizable localizable, final Object... array) {
        this.msgPatterns.add(localizable);
        this.msgArguments.add(ArgUtils.flatten(array));
    }
    
    public void setValue(final String s, final Object o) {
        this.context.put(s, o);
    }
    
    public Object getValue(final String s) {
        return this.context.get(s);
    }
    
    public Set<String> getKeys() {
        return this.context.keySet();
    }
    
    public String getMessage() {
        return this.getMessage(Locale.US);
    }
    
    public String getLocalizedMessage() {
        return this.getMessage(Locale.getDefault());
    }
    
    public String getMessage(final Locale locale) {
        return this.buildMessage(locale, ": ");
    }
    
    public String getMessage(final Locale locale, final String s) {
        return this.buildMessage(locale, s);
    }
    
    private String buildMessage(final Locale locale, final String str) {
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        for (int size = this.msgPatterns.size(), i = 0; i < size; ++i) {
            sb.append(new MessageFormat(this.msgPatterns.get(i).getLocalizedString(locale), locale).format(this.msgArguments.get(i)));
            if (++n < size) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
    
    private void writeObject(final ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeObject(this.throwable);
        this.serializeMessages(objectOutputStream);
        this.serializeContext(objectOutputStream);
    }
    
    private void readObject(final ObjectInputStream objectInputStream) {
        this.throwable = (Throwable)objectInputStream.readObject();
        this.deSerializeMessages(objectInputStream);
        this.deSerializeContext(objectInputStream);
    }
    
    private void serializeMessages(final ObjectOutputStream objectOutputStream) {
        final int size = this.msgPatterns.size();
        objectOutputStream.writeInt(size);
        for (int i = 0; i < size; ++i) {
            objectOutputStream.writeObject(this.msgPatterns.get(i));
            final Object[] array = this.msgArguments.get(i);
            final int length = array.length;
            objectOutputStream.writeInt(length);
            for (int j = 0; j < length; ++j) {
                if (array[j] instanceof Serializable) {
                    objectOutputStream.writeObject(array[j]);
                }
                else {
                    objectOutputStream.writeObject(this.nonSerializableReplacement(array[j]));
                }
            }
        }
    }
    
    private void deSerializeMessages(final ObjectInputStream objectInputStream) {
        final int int1 = objectInputStream.readInt();
        this.msgPatterns = new ArrayList<Localizable>(int1);
        this.msgArguments = new ArrayList<Object[]>(int1);
        for (int i = 0; i < int1; ++i) {
            this.msgPatterns.add((Localizable)objectInputStream.readObject());
            final int int2 = objectInputStream.readInt();
            final Object[] array = new Object[int2];
            for (int j = 0; j < int2; ++j) {
                array[j] = objectInputStream.readObject();
            }
            this.msgArguments.add(array);
        }
    }
    
    private void serializeContext(final ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeInt(this.context.size());
        for (final Map.Entry<Object, V> entry : this.context.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            final V value = entry.getValue();
            if (value instanceof Serializable) {
                objectOutputStream.writeObject(value);
            }
            else {
                objectOutputStream.writeObject(this.nonSerializableReplacement(value));
            }
        }
    }
    
    private void deSerializeContext(final ObjectInputStream objectInputStream) {
        final int int1 = objectInputStream.readInt();
        this.context = new HashMap<String, Object>();
        for (int i = 0; i < int1; ++i) {
            this.context.put((String)objectInputStream.readObject(), objectInputStream.readObject());
        }
    }
    
    private String nonSerializableReplacement(final Object o) {
        return "[Object could not be serialized: " + o.getClass().getName() + "]";
    }
}
