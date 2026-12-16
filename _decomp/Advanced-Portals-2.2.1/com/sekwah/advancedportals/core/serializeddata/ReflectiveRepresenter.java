// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.serializeddata;

import com.sekwah.advancedportals.shadowed.snakeyaml.introspector.BeanAccess;
import com.sekwah.advancedportals.shadowed.snakeyaml.DumperOptions;
import com.sekwah.advancedportals.shadowed.snakeyaml.representer.Representer;

public class ReflectiveRepresenter extends Representer
{
    public ReflectiveRepresenter(final DumperOptions options) {
        super(options);
        this.getPropertyUtils().setBeanAccess(BeanAccess.FIELD);
    }
}
