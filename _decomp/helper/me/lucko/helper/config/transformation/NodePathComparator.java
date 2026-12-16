// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import java.util.Comparator;

class NodePathComparator implements Comparator<Object[]>
{
    @Override
    public int compare(final Object[] a, final Object[] b) {
        for (int i = 0; i < Math.min(a.length, b.length); ++i) {
            if (a[i] == ConfigurationTransformation.WILDCARD_OBJECT || b[i] == ConfigurationTransformation.WILDCARD_OBJECT) {
                if (a[i] != ConfigurationTransformation.WILDCARD_OBJECT || b[i] != ConfigurationTransformation.WILDCARD_OBJECT) {
                    return (a[i] == ConfigurationTransformation.WILDCARD_OBJECT) ? 1 : -1;
                }
            }
            else {
                if (!(a[i] instanceof Comparable)) {
                    return a[i].equals(b[i]) ? 0 : Integer.compare(a[i].hashCode(), b[i].hashCode());
                }
                final int comp = ((Comparable)a[i]).compareTo(b[i]);
                switch (comp) {
                    case 0: {
                        break;
                    }
                    default: {
                        return comp;
                    }
                }
            }
        }
        return Integer.compare(b.length, a.length);
    }
}
