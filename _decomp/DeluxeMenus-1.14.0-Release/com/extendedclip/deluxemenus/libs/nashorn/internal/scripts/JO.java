// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.scripts;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.PropertyMap;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;

public class JO extends ScriptObject
{
    private static final PropertyMap map$;
    
    public static PropertyMap getInitialMap() {
        return JO.map$;
    }
    
    public JO(final PropertyMap map) {
        super(map);
    }
    
    public JO(final ScriptObject proto) {
        super(proto, getInitialMap());
    }
    
    public JO(final PropertyMap map, final long[] primitiveSpill, final Object[] objectSpill) {
        super(map, primitiveSpill, objectSpill);
    }
    
    public static ScriptObject allocate(final PropertyMap map) {
        return new JO(map);
    }
    
    static {
        map$ = PropertyMap.newMap(JO.class);
    }
}
