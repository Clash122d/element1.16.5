// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.HashMap;
import java.util.Map;

class NameTable
{
    private StrongInternPool<String> stringPool;
    private StrongInternPool<Type> typePool;
    private StrongInternPool<Type[]> typeListPool;
    private StrongInternPool<byte[]> bytePool;
    private StrongInternPool<MethodInternal> methodPool;
    private StrongInternPool<FieldInternal> fieldPool;
    private StrongInternPool<RecordComponentInternal> recordComponentPool;
    private Map<String, DotName> names;
    
    NameTable() {
        this.stringPool = StrongInternPool.forStrings();
        this.typePool = StrongInternPool.forTypes();
        this.typeListPool = StrongInternPool.forTypeArrays();
        this.bytePool = StrongInternPool.forByteArrays();
        this.methodPool = StrongInternPool.forMethods();
        this.fieldPool = StrongInternPool.forFields();
        this.recordComponentPool = StrongInternPool.forRecordComponents();
        this.names = new HashMap<String, DotName>();
    }
    
    DotName convertToName(final String name) {
        return this.convertToName(name, '.');
    }
    
    DotName convertToName(final String name, final char delim) {
        DotName result = this.names.get(name);
        if (result != null) {
            return result;
        }
        final int loc = this.lastIndexOf(name, delim);
        final String local = this.intern(name.substring(loc + 1));
        final DotName prefix = (loc < 1) ? null : this.convertToName(this.intern(name.substring(0, loc)), delim);
        result = new DotName(prefix, local, true, loc > 0 && name.charAt(loc) == '$');
        this.names.put(name, result);
        return result;
    }
    
    private int lastIndexOf(final String name, final char delim) {
        int pos = name.length() - 1;
        while (--pos >= 0) {
            final char c = name.charAt(pos);
            if (c == delim) {
                break;
            }
            if (c == '$') {
                break;
            }
        }
        if (pos >= 0 && name.charAt(pos) == '$' && (pos == 0 || name.charAt(pos - 1) == delim)) {
            --pos;
        }
        return pos;
    }
    
    DotName wrap(final DotName prefix, final String local, final boolean inner) {
        final DotName name = new DotName(prefix, this.intern(local), true, true);
        return this.intern(name, '.');
    }
    
    String intern(final String string) {
        return this.stringPool.intern(string);
    }
    
    int positionOf(final String string) {
        return this.stringPool.index().positionOf(string);
    }
    
    Type intern(final Type type) {
        return this.typePool.intern(type);
    }
    
    Type[] intern(final Type[] types) {
        return this.typeListPool.intern(types);
    }
    
    byte[] intern(final byte[] bytes) {
        return this.bytePool.intern(bytes);
    }
    
    int positionOf(final byte[] bytes) {
        return this.bytePool.index().positionOf(bytes);
    }
    
    MethodInternal intern(final MethodInternal methodInternal) {
        return this.methodPool.intern(methodInternal);
    }
    
    int positionOf(final MethodInternal methodInternal) {
        return this.methodPool.index().positionOf(methodInternal);
    }
    
    FieldInternal intern(final FieldInternal fieldInternal) {
        return this.fieldPool.intern(fieldInternal);
    }
    
    int positionOf(final FieldInternal fieldInternal) {
        return this.fieldPool.index().positionOf(fieldInternal);
    }
    
    RecordComponentInternal intern(final RecordComponentInternal recordComponentInternal) {
        return this.recordComponentPool.intern(recordComponentInternal);
    }
    
    int positionOf(final RecordComponentInternal recordComponentInternal) {
        return this.recordComponentPool.index().positionOf(recordComponentInternal);
    }
    
    StrongInternPool<String> stringPool() {
        return this.stringPool;
    }
    
    StrongInternPool<byte[]> bytePool() {
        return this.bytePool;
    }
    
    StrongInternPool<MethodInternal> methodPool() {
        return this.methodPool;
    }
    
    StrongInternPool<FieldInternal> fieldPool() {
        return this.fieldPool;
    }
    
    StrongInternPool<RecordComponentInternal> recordComponentPool() {
        return this.recordComponentPool;
    }
    
    DotName intern(final DotName dotName, final char delim) {
        final String name = dotName.toString(delim);
        DotName old = this.names.get(name);
        if (old == null) {
            old = dotName;
            this.names.put(name, dotName);
        }
        return old;
    }
}
