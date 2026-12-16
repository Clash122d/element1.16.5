// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.psd;

import java.lang.reflect.Field;
import com.twelvemonkeys.lang.StringUtil;
import com.twelvemonkeys.imageio.metadata.AbstractEntry;

class PSDEntry extends AbstractEntry
{
    private final String name;
    
    public PSDEntry(final int i, final String s, final Object o) {
        super(i, o);
        this.name = (StringUtil.isEmpty(s) ? null : s);
    }
    
    @Override
    protected String getNativeIdentifier() {
        return String.format("0x%04x", this.getIdentifier());
    }
    
    @Override
    public String getFieldName() {
        final Class[] array = { this.getPSDClass() };
        for (int length = array.length, i = 0; i < length; ++i) {
            for (final Field field : array[i].getDeclaredFields()) {
                try {
                    if (field.getType() == Integer.TYPE && field.getName().startsWith("RES_")) {
                        field.setAccessible(true);
                        if (field.get(null).equals(this.getIdentifier())) {
                            final String lispToCamel = StringUtil.lispToCamel(field.getName().substring(4).replace("_", "-").toLowerCase(), true);
                            return (this.name != null) ? (lispToCamel + ": " + this.name) : lispToCamel;
                        }
                    }
                }
                catch (final IllegalAccessException ex) {
                    break;
                }
            }
        }
        return this.name;
    }
    
    private Class<?> getPSDClass() {
        try {
            return Class.forName("com.twelvemonkeys.imageio.plugins.psd.PSD");
        }
        catch (final ClassNotFoundException ex) {
            return PSD.class;
        }
    }
}
