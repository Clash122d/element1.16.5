// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.NonIdentifierAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
class DirtyHelper
{
    public static int[] findDirty(final NonIdentifierAttribute[] properties, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final SharedSessionContractImplementor session) {
        int[] results = null;
        int count = 0;
        for (int span = properties.length, i = 0; i < span; ++i) {
            if (isDirty(properties, currentState, previousState, includeColumns, session, i)) {
                if (results == null) {
                    results = new int[span];
                }
                results[count++] = i;
            }
        }
        return (int[])((count == 0) ? null : ArrayHelper.trim(results, count));
    }
    
    private static boolean isDirty(final NonIdentifierAttribute[] properties, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final SharedSessionContractImplementor session, final int i) {
        return currentState[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY && (previousState[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || (properties[i].isDirtyCheckable() && properties[i].getType().isDirty(previousState[i], currentState[i], includeColumns[i], session)));
    }
    
    public static int[] findDirty(final Type[] propertyTypes, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final SharedSessionContractImplementor session) {
        int[] results = null;
        int count = 0;
        for (int span = propertyTypes.length, i = 0; i < span; ++i) {
            if (isDirty(propertyTypes, currentState, previousState, includeColumns, session, i)) {
                if (results == null) {
                    results = new int[span];
                }
                results[count++] = i;
            }
        }
        return (int[])((count == 0) ? null : ArrayHelper.trim(results, count));
    }
    
    private static boolean isDirty(final Type[] propertyTypes, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final SharedSessionContractImplementor session, final int i) {
        final Type propertyType;
        return currentState[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY && (propertyType = propertyTypes[i]) != null && (previousState[i] == LazyPropertyInitializer.UNFETCHED_PROPERTY || propertyType.isDirty(previousState[i], currentState[i], includeColumns[i], session));
    }
    
    public static int[] findModified(final NonIdentifierAttribute[] properties, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final boolean[] includeProperties, final SharedSessionContractImplementor session) {
        int[] results = null;
        int count = 0;
        for (int span = properties.length, i = 0; i < span; ++i) {
            if (isModified(properties, currentState, previousState, includeColumns, includeProperties, session, i)) {
                if (results == null) {
                    results = new int[span];
                }
                results[count++] = i;
            }
        }
        if (count == 0) {
            return null;
        }
        final int[] trimmed = new int[count];
        System.arraycopy(results, 0, trimmed, 0, count);
        return trimmed;
    }
    
    private static boolean isModified(final NonIdentifierAttribute[] properties, final Object[] currentState, final Object[] previousState, final boolean[][] includeColumns, final boolean[] includeProperties, final SharedSessionContractImplementor session, final int i) {
        return currentState[i] != LazyPropertyInitializer.UNFETCHED_PROPERTY && includeProperties[i] && properties[i].isDirtyCheckable() && properties[i].getType().isModified(previousState[i], currentState[i], includeColumns[i], session);
    }
}
