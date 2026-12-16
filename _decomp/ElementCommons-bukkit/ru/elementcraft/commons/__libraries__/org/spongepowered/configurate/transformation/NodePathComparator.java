// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;
import java.util.Comparator;

final class NodePathComparator implements Comparator<NodePath>
{
    static final NodePathComparator INSTANCE;
    
    private NodePathComparator() {
    }
    
    @Override
    public int compare(final NodePath pathA, final NodePath pathB) {
        for (int i = 0; i < Math.min(pathA.size(), pathB.size()); ++i) {
            final Object a = pathA.get(i);
            final Object b = pathB.get(i);
            if (a == ConfigurationTransformation.WILDCARD_OBJECT || b == ConfigurationTransformation.WILDCARD_OBJECT) {
                if (a != ConfigurationTransformation.WILDCARD_OBJECT || b != ConfigurationTransformation.WILDCARD_OBJECT) {
                    return (a == ConfigurationTransformation.WILDCARD_OBJECT) ? 1 : -1;
                }
            }
            else {
                if (!(a instanceof Comparable)) {
                    return a.equals(b) ? 0 : Integer.compare(a.hashCode(), b.hashCode());
                }
                final int comp = ((Comparable)a).compareTo(b);
                if (comp != 0) {
                    return comp;
                }
            }
        }
        return Integer.compare(pathB.size(), pathA.size());
    }
    
    static {
        INSTANCE = new NodePathComparator();
    }
}
