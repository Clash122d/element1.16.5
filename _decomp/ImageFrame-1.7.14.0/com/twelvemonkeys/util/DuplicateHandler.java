// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

public interface DuplicateHandler<T>
{
    public static final DuplicateHandler<?> USE_FIRST_VALUE = new DuplicateHandler() {
        @Override
        public Object resolve(final Object o, final Object o2) {
            return o;
        }
    };
    public static final DuplicateHandler<?> USE_LAST_VALUE = new DuplicateHandler() {
        @Override
        public Object resolve(final Object o, final Object o2) {
            return o2;
        }
    };
    public static final DuplicateHandler<?> DUPLICATES_AS_ARRAY = new DuplicateHandler() {
        @Override
        public Object resolve(final Object o, final Object o2) {
            Object[] array2;
            if (o instanceof Object[]) {
                final Object[] array = (Object[])o;
                array2 = new Object[array.length + 1];
                System.arraycopy(array, 0, array2, 0, array.length);
                array2[array.length] = o2;
            }
            else {
                array2 = new Object[] { o, o2 };
            }
            return array2;
        }
    };
    public static final DuplicateHandler<String> DUPLICATES_AS_CSV = new DuplicateHandler<String>() {
        @Override
        public String resolve(final String obj, final String str) {
            final StringBuilder sb = new StringBuilder(String.valueOf(obj));
            sb.append(',');
            sb.append(str);
            return sb.toString();
        }
    };
    
    T resolve(final T p0, final T p1);
}
