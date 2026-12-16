// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import java.io.Serializable;
import com.sk89q.worldedit.command.util.annotation.PatternList;

final class AutoAnnotation_Annotations_patternList implements PatternList, Serializable
{
    private static final long serialVersionUID = 0L;
    
    @Override
    public Class<? extends PatternList> annotationType() {
        return PatternList.class;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("@com.sk89q.worldedit.command.util.annotation.PatternList(");
        return sb.append(')').toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof PatternList;
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
}
