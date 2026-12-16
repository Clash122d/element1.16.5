// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public final class DotName implements Comparable<DotName>
{
    static final DotName JAVA_NAME;
    static final DotName JAVA_LANG_NAME;
    static final DotName JAVA_LANG_ANNOTATION_NAME;
    public static final DotName OBJECT_NAME;
    public static final DotName ENUM_NAME;
    public static final DotName RECORD_NAME;
    public static final DotName STRING_NAME;
    public static final DotName INHERITED_NAME;
    public static final DotName REPEATABLE_NAME;
    public static final DotName RETENTION_NAME;
    private final DotName prefix;
    private final String local;
    private int hash;
    private final boolean componentized;
    private final boolean innerClass;
    
    public static DotName createSimple(final String name) {
        return new DotName(null, name, false, false);
    }
    
    public static DotName createSimple(final Class<?> clazz) {
        return createSimple(clazz.getName());
    }
    
    public static DotName createComponentized(final DotName prefix, final String localName) {
        if (localName.indexOf(46) != -1) {
            throw new IllegalArgumentException("A componentized DotName must not contain '.' characters in a local name");
        }
        return new DotName(prefix, localName, true, false);
    }
    
    public static DotName createComponentized(final DotName prefix, final String localName, final boolean innerClass) {
        if (localName.indexOf(46) != -1) {
            throw new IllegalArgumentException("A componentized DotName must not contain '.' characters in a local name");
        }
        return new DotName(prefix, localName, true, innerClass);
    }
    
    DotName(final DotName prefix, final String local, final boolean noDots, final boolean innerClass) {
        if (local == null) {
            throw new IllegalArgumentException("Local name must not be null");
        }
        if (prefix != null && !prefix.componentized) {
            throw new IllegalArgumentException("A componentized DotName must not have a non-componentized prefix");
        }
        this.prefix = prefix;
        this.local = local;
        this.componentized = noDots;
        this.innerClass = innerClass;
    }
    
    public DotName prefix() {
        return this.prefix;
    }
    
    public String local() {
        return this.local;
    }
    
    public String withoutPackagePrefix() {
        if (this.componentized) {
            final StringBuilder builder = new StringBuilder();
            this.stripPackage(builder);
            return builder.toString();
        }
        final int index = this.local.lastIndexOf(46);
        return (index == -1) ? this.local : ((index < this.local.length() - 1) ? this.local.substring(index + 1) : "");
    }
    
    private void stripPackage(final StringBuilder builder) {
        if (this.innerClass) {
            this.prefix.stripPackage(builder);
            builder.append('$');
        }
        builder.append(this.local);
    }
    
    public String packagePrefix() {
        if (!this.componentized) {
            final int index = this.local.lastIndexOf(46);
            return (index == -1) ? null : this.local.substring(0, index);
        }
        if (this.prefix == null) {
            return null;
        }
        if (this.innerClass) {
            return this.prefix.packagePrefix();
        }
        return this.prefix.toString();
    }
    
    public DotName packagePrefixName() {
        if (!this.componentized) {
            final int index = this.local.lastIndexOf(46);
            return (index == -1) ? null : createSimple(this.local.substring(0, index));
        }
        if (this.prefix == null) {
            return null;
        }
        if (this.innerClass) {
            return this.prefix.packagePrefixName();
        }
        return this.prefix;
    }
    
    public boolean isComponentized() {
        return this.componentized;
    }
    
    public boolean isInner() {
        return this.innerClass;
    }
    
    @Override
    public String toString() {
        return this.toString('.');
    }
    
    public String toString(final char delim) {
        if (this.componentized) {
            final StringBuilder builder = new StringBuilder();
            this.buildString(delim, builder);
            return builder.toString();
        }
        return (delim == '.') ? this.local : this.local.replace('.', delim);
    }
    
    private void buildString(final char delim, final StringBuilder builder) {
        if (this.prefix != null) {
            this.prefix.buildString(delim, builder);
            builder.append(this.innerClass ? '$' : delim);
        }
        builder.append(this.local);
    }
    
    @Override
    public int hashCode() {
        int hash = this.hash;
        if (hash != 0) {
            return hash;
        }
        if (this.prefix != null) {
            hash = this.prefix.hashCode() * 31 + (this.innerClass ? 36 : 46);
            for (int i = 0; i < this.local.length(); ++i) {
                hash = 31 * hash + this.local.charAt(i);
            }
        }
        else {
            hash = this.local.hashCode();
        }
        return this.hash = hash;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DotName)) {
            return false;
        }
        final DotName other = (DotName)o;
        if (this.prefix == null && other.prefix == null) {
            return this.local.equals(other.local) && this.innerClass == other.innerClass;
        }
        return (this.hash == 0 || other.hash == 0 || this.hash == other.hash) && componentizedEquals(this, other);
    }
    
    private static boolean componentizedEquals(DotName a, DotName b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null) {
            return false;
        }
        if (a.innerClass == b.innerClass && a.local.equals(b.local)) {
            return componentizedEquals(a.prefix, b.prefix);
        }
        String aLocal = a.local;
        String bLocal = b.local;
        int aPos = aLocal.length() - 1;
        int bPos = bLocal.length() - 1;
        while (a != null && b != null) {
            final char aChar = (aPos >= 0) ? aLocal.charAt(aPos) : (a.innerClass ? '$' : '.');
            final char bChar = (bPos >= 0) ? bLocal.charAt(bPos) : (b.innerClass ? '$' : '.');
            if (aChar != bChar) {
                return false;
            }
            if (--aPos < -1) {
                a = a.prefix;
                if (a != null) {
                    aLocal = a.local;
                    aPos = aLocal.length() - 1;
                }
            }
            if (--bPos >= -1) {
                continue;
            }
            b = b.prefix;
            if (b == null) {
                continue;
            }
            bLocal = b.local;
            bPos = bLocal.length() - 1;
        }
        return a == null && b == null;
    }
    
    @Override
    public int compareTo(final DotName other) {
        if (this == other) {
            return 0;
        }
        if (this.prefix != null || other.prefix != null) {
            return componentizedCompare(flatten(this), flatten(other));
        }
        if (this.innerClass != other.innerClass) {
            return this.innerClass ? -1 : 1;
        }
        return this.local.compareTo(other.local);
    }
    
    private static int componentizedCompare(final DotName[] a, final DotName[] b) {
        int aPos;
        DotName aCur;
        int bPos;
        DotName bCur;
        for (aPos = 0, aCur = a[aPos], bPos = 0, bCur = b[bPos]; aCur == bCur; aCur = a[aPos], ++bPos, bCur = b[bPos]) {
            ++aPos;
        }
        String aCurLocal = null;
        int aCurLocalLength = 0;
        int aCharPos = -1;
        if (aCur != null) {
            aCurLocal = aCur.local;
            aCurLocalLength = aCurLocal.length();
        }
        String bCurLocal = null;
        int bCurLocalLength = 0;
        int bCharPos = -1;
        if (bCur != null) {
            bCurLocal = bCur.local;
            bCurLocalLength = bCurLocal.length();
        }
        while (aCur != null && bCur != null) {
            final char aChar = (aCharPos >= 0) ? aCurLocal.charAt(aCharPos) : (aCur.innerClass ? '$' : '.');
            final char bChar = (bCharPos >= 0) ? bCurLocal.charAt(bCharPos) : (bCur.innerClass ? '$' : '.');
            if (aChar != bChar) {
                return aChar - bChar;
            }
            if (++aCharPos == aCurLocalLength) {
                ++aPos;
                aCharPos = -1;
                aCur = a[aPos];
                if (aCur != null) {
                    aCurLocal = aCur.local;
                    aCurLocalLength = aCurLocal.length();
                }
            }
            if (++bCharPos != bCurLocalLength) {
                continue;
            }
            ++bPos;
            bCharPos = -1;
            bCur = b[bPos];
            if (bCur == null) {
                continue;
            }
            bCurLocal = bCur.local;
            bCurLocalLength = bCurLocal.length();
        }
        if (aCur == null && bCur == null) {
            return 0;
        }
        if (aCur != null) {
            return 1;
        }
        return -1;
    }
    
    private static DotName[] flatten(final DotName name) {
        int count = 0;
        for (DotName tmp = name; tmp != null; tmp = tmp.prefix) {
            ++count;
        }
        final DotName[] result = new DotName[count + 1];
        result[count] = null;
        DotName tmp2 = name;
        int index = count - 1;
        while (tmp2 != null) {
            result[index] = tmp2;
            --index;
            tmp2 = tmp2.prefix;
        }
        return result;
    }
    
    static {
        JAVA_NAME = new DotName(null, "java", true, false);
        JAVA_LANG_NAME = new DotName(DotName.JAVA_NAME, "lang", true, false);
        JAVA_LANG_ANNOTATION_NAME = new DotName(DotName.JAVA_LANG_NAME, "annotation", true, false);
        OBJECT_NAME = new DotName(DotName.JAVA_LANG_NAME, "Object", true, false);
        ENUM_NAME = new DotName(DotName.JAVA_LANG_NAME, "Enum", true, false);
        RECORD_NAME = new DotName(DotName.JAVA_LANG_NAME, "Record", true, false);
        STRING_NAME = new DotName(DotName.JAVA_LANG_NAME, "String", true, false);
        INHERITED_NAME = new DotName(DotName.JAVA_LANG_ANNOTATION_NAME, "Inherited", true, false);
        REPEATABLE_NAME = new DotName(DotName.JAVA_LANG_ANNOTATION_NAME, "Repeatable", true, false);
        RETENTION_NAME = new DotName(DotName.JAVA_LANG_ANNOTATION_NAME, "Retention", true, false);
    }
}
