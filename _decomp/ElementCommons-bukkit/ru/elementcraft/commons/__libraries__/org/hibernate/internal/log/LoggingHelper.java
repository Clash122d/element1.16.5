// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.log;

import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CollectionKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;

public class LoggingHelper
{
    public static final String NULL = "<null>";
    public static final String UNREFERENCED = "<unreferenced>";
    
    public static String toLoggableString(final NavigableRole role) {
        if (role == null) {
            return "<unreferenced>";
        }
        return role.getFullPath();
    }
    
    public static String toLoggableString(final NavigablePath path) {
        assert path != null;
        return path.getFullPath();
    }
    
    public static String toLoggableString(final NavigableRole role, final Object key) {
        if (role == null) {
            return "<unreferenced>";
        }
        return toLoggableString(toLoggableString(role), key);
    }
    
    public static String toLoggableString(final NavigablePath path, final Object key) {
        assert path != null;
        return toLoggableString(toLoggableString(path), key);
    }
    
    public static String toLoggableString(final CollectionKey collectionKey) {
        return toLoggableString(collectionKey.getRole(), collectionKey.getKey());
    }
    
    public static String toLoggableString(final EntityKey entityKey) {
        return toLoggableString(StringHelper.collapse(entityKey.getEntityName()), entityKey.getIdentifierValue());
    }
    
    private static String toLoggableString(final String roleOrPath, final Object key) {
        assert roleOrPath != null;
        final StringBuilder buffer = new StringBuilder();
        buffer.append(roleOrPath);
        buffer.append('#');
        if (key == null) {
            buffer.append("<null>");
        }
        else {
            buffer.append(key);
        }
        return buffer.toString();
    }
    
    public static String toLoggableString(final PersistentCollection<?> collectionInstance) {
        if (collectionInstance == null) {
            return "<null>";
        }
        return toLoggableString(collectionInstance.getRole(), collectionInstance.getKey());
    }
}
