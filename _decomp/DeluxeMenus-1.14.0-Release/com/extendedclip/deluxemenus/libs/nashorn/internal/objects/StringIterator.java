// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Undefined;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ECMAErrors;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;

public class StringIterator extends AbstractIterator
{
    private static PropertyMap $nasgenmap$;
    private String iteratedString;
    private int nextIndex;
    private final Global global;
    
    StringIterator(final String iteratedString, final Global global) {
        super(global.getStringIteratorPrototype(), StringIterator.$nasgenmap$);
        this.nextIndex = 0;
        this.iteratedString = iteratedString;
        this.global = global;
    }
    
    public static Object next(final Object self, final Object arg) {
        if (!(self instanceof StringIterator)) {
            throw ECMAErrors.typeError("not.a.string.iterator", ScriptRuntime.safeToString(self));
        }
        return ((StringIterator)self).next(arg);
    }
    
    @Override
    public String getClassName() {
        return "String Iterator";
    }
    
    @Override
    protected IteratorResult next(final Object arg) {
        final int index = this.nextIndex;
        final String string = this.iteratedString;
        if (string == null || index >= string.length()) {
            this.iteratedString = null;
            return this.makeResult(Undefined.getUndefined(), Boolean.TRUE, this.global);
        }
        final char first = string.charAt(index);
        if (first >= '\ud800' && first <= '\udbff' && index < string.length() - 1) {
            final char second = string.charAt(index + 1);
            if (second >= '\udc00' && second <= '\udfff') {
                this.nextIndex += 2;
                return this.makeResult(String.valueOf(new char[] { first, second }), Boolean.FALSE, this.global);
            }
        }
        ++this.nextIndex;
        return this.makeResult(String.valueOf(first), Boolean.FALSE, this.global);
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        StringIterator.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
