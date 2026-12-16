// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility;

import java.lang.reflect.Method;
import java.util.Comparator;

public enum MethodComparator implements Comparator<Method>
{
    INSTANCE;
    
    public int compare(final Method left, final Method right) {
        if (left == right) {
            return 0;
        }
        final int comparison = left.getName().compareTo(right.getName());
        if (comparison != 0) {
            return comparison;
        }
        final Class<?>[] leftParameterType = left.getParameterTypes();
        final Class<?>[] rightParameterType = right.getParameterTypes();
        if (leftParameterType.length < rightParameterType.length) {
            return -1;
        }
        if (leftParameterType.length > rightParameterType.length) {
            return 1;
        }
        for (int index = 0; index < leftParameterType.length; ++index) {
            final int comparisonParameterType = leftParameterType[index].getName().compareTo(rightParameterType[index].getName());
            if (comparisonParameterType != 0) {
                return comparisonParameterType;
            }
        }
        return left.getReturnType().getName().compareTo(right.getReturnType().getName());
    }
}
