// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.objects;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Property;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Context;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.NativeJavaPackage;
import jdk.dynalink.beans.StaticClass;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.FindProperty;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public final class NativeJavaImporter extends ScriptObject
{
    private final Object[] args;
    private static PropertyMap $nasgenmap$;
    
    private NativeJavaImporter(final Object[] args, final ScriptObject proto, final PropertyMap map) {
        super(proto, map);
        this.args = args;
    }
    
    private NativeJavaImporter(final Object[] args, final Global global) {
        this(args, global.getJavaImporterPrototype(), NativeJavaImporter.$nasgenmap$);
    }
    
    private NativeJavaImporter(final Object[] args) {
        this(args, Global.instance());
    }
    
    @Override
    public String getClassName() {
        return "JavaImporter";
    }
    
    public static NativeJavaImporter constructor(final boolean isNew, final Object self, final Object... args) {
        return new NativeJavaImporter(args);
    }
    
    @Override
    protected FindProperty findProperty(final Object key, final boolean deep, final boolean isScope, final ScriptObject start) {
        final FindProperty find = super.findProperty(key, deep, isScope, start);
        if (find == null && key instanceof String) {
            final String name = (String)key;
            final Object value = this.createProperty(name);
            if (value != null) {
                this.setObject(null, 0, key, value);
                return super.findProperty(key, deep, isScope, start);
            }
        }
        return find;
    }
    
    private Object createProperty(final String name) {
        final int len = this.args.length;
        for (int i = len - 1; i > -1; --i) {
            final Object obj = this.args[i];
            if (obj instanceof StaticClass) {
                if (((StaticClass)obj).getRepresentedClass().getSimpleName().equals(name)) {
                    return obj;
                }
            }
            else if (obj instanceof NativeJavaPackage) {
                final String pkgName = ((NativeJavaPackage)obj).getName();
                final String fullName = pkgName.isEmpty() ? name : (pkgName + "." + name);
                final Context context = Global.instance().getContext();
                try {
                    return StaticClass.forClass(context.findClass(fullName));
                }
                catch (final ClassNotFoundException ex) {}
            }
        }
        return null;
    }
    
    static {
        $clinit$();
    }
    
    public static void $clinit$() {
        NativeJavaImporter.$nasgenmap$ = PropertyMap.newMap(Collections.EMPTY_LIST);
    }
}
