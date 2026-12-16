// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.utils;

import java.util.Iterator;
import java.util.Set;

public class SetUtils
{
    public static boolean disjoint(final Set set1, final Set set2) {
        if (set1.size() < set2.size()) {
            for (final Object o : set1) {
                if (set2.contains(o)) {
                    return false;
                }
            }
        }
        else {
            for (final Object o : set2) {
                if (set1.contains(o)) {
                    return false;
                }
            }
        }
        return true;
    }
}
