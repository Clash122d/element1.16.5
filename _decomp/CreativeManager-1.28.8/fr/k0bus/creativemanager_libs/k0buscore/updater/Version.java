// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.updater;

import java.util.Iterator;
import fr.k0bus.creativemanager_libs.k0buscore.utils.MathUtils;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Version implements Comparable<Version>, Serializable
{
    List<Integer> num;
    VersionType type;
    String version;
    
    public Version(String version) {
        this.num = new ArrayList<Integer>();
        this.version = version;
        for (final VersionType vType : VersionType.values()) {
            final String v = version.toLowerCase();
            if (v.contains(vType.getName())) {
                this.type = vType;
                break;
            }
        }
        if (this.type == null) {
            this.type = VersionType.RELEASE;
        }
        version = version.replaceAll("[^\\d.]", "");
        final String[] split;
        final String[] args = split = version.split("\\.");
        for (int length2 = split.length, j = 0; j < length2; ++j) {
            final String v = split[j];
            if (MathUtils.isInteger(v)) {
                this.num.add(Integer.parseInt(v));
            }
        }
    }
    
    @Override
    public String toString() {
        return this.version;
    }
    
    @Override
    public int compareTo(final Version toCompare) {
        if (toCompare == null) {
            return 1;
        }
        int i = 0;
        for (final int n : this.num) {
            int compare = 0;
            if (toCompare.num.size() > i) {
                compare = toCompare.num.get(i);
            }
            if (n > compare) {
                return 1;
            }
            if (n < compare) {
                return -1;
            }
            ++i;
        }
        if (this.type.level < toCompare.type.level) {
            return -1;
        }
        if (this.type.level > toCompare.type.level) {
            return 1;
        }
        return 0;
    }
}
