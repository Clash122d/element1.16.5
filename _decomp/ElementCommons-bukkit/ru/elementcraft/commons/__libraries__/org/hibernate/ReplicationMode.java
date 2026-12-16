// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;

@Deprecated(since = "6.2")
public enum ReplicationMode
{
    EXCEPTION {
        @Override
        public boolean shouldOverwriteCurrentVersion(final Object entity, final Object currentVersion, final Object newVersion, final BasicType<Object> versionType) {
            throw new AssertionFailure("should not be called");
        }
    }, 
    IGNORE {
        @Override
        public boolean shouldOverwriteCurrentVersion(final Object entity, final Object currentVersion, final Object newVersion, final BasicType<Object> versionType) {
            return false;
        }
    }, 
    OVERWRITE {
        @Override
        public boolean shouldOverwriteCurrentVersion(final Object entity, final Object currentVersion, final Object newVersion, final BasicType<Object> versionType) {
            return true;
        }
    }, 
    LATEST_VERSION {
        @Override
        public boolean shouldOverwriteCurrentVersion(final Object entity, final Object currentVersion, final Object newVersion, final BasicType<Object> versionType) {
            return versionType == null || versionType.getJavaTypeDescriptor().getComparator().compare(currentVersion, newVersion) <= 0;
        }
    };
    
    public abstract boolean shouldOverwriteCurrentVersion(final Object p0, final Object p1, final Object p2, final BasicType<Object> p3);
}
