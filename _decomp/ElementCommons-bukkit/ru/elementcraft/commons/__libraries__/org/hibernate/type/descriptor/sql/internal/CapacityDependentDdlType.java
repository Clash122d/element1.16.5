// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.util.Comparator;

public class CapacityDependentDdlType extends DdlTypeImpl
{
    private final LobKind lobKind;
    private final TypeEntry[] typeEntries;
    
    private CapacityDependentDdlType(final Builder builder) {
        super(builder.sqlTypeCode, builder.typeNamePattern, builder.castTypeNamePattern, builder.castTypeName, builder.dialect);
        this.lobKind = builder.lobKind;
        builder.typeEntries.sort(Comparator.naturalOrder());
        this.typeEntries = builder.typeEntries.toArray(new TypeEntry[0]);
    }
    
    @Deprecated
    @Override
    public String[] getRawTypeNames() {
        final String[] rawTypeNames = new String[this.typeEntries.length + 1];
        for (int i = 0; i < this.typeEntries.length; ++i) {
            final String typeNamePattern = this.typeEntries[i].typeNamePattern;
            final int paren = typeNamePattern.indexOf(40);
            if (paren > 0) {
                final int parenEnd = typeNamePattern.lastIndexOf(41);
                rawTypeNames[i] = ((parenEnd + 1 == typeNamePattern.length()) ? typeNamePattern.substring(0, paren) : (typeNamePattern.substring(0, paren) + typeNamePattern.substring(parenEnd + 1)));
            }
            else {
                rawTypeNames[i] = typeNamePattern;
            }
        }
        rawTypeNames[this.typeEntries.length] = this.getRawTypeName();
        return rawTypeNames;
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        if (size != null && size > 0L) {
            for (final TypeEntry typeEntry : this.typeEntries) {
                if (size <= typeEntry.capacity) {
                    return DdlTypeImpl.replace(typeEntry.typeNamePattern, size, precision, scale);
                }
            }
        }
        else if (precision != null && precision > 0) {
            for (final TypeEntry typeEntry : this.typeEntries) {
                if (precision <= typeEntry.capacity) {
                    return DdlTypeImpl.replace(typeEntry.typeNamePattern, size, precision, scale);
                }
            }
        }
        return super.getTypeName(size, precision, scale);
    }
    
    @Override
    public boolean isLob(final Size size) {
        if (this.lobKind == LobKind.ALL_LOB) {
            return true;
        }
        final Long length = size.getLength();
        if (length != null && length > 0L) {
            for (final TypeEntry typeEntry : this.typeEntries) {
                if (length <= typeEntry.capacity) {
                    return false;
                }
            }
        }
        return this.lobKind == LobKind.BIGGEST_LOB;
    }
    
    public static Builder builder(final int sqlTypeCode, final String typeNamePattern, final Dialect dialect) {
        return builder(sqlTypeCode, JdbcType.isLob(sqlTypeCode) ? LobKind.ALL_LOB : LobKind.NONE, typeNamePattern, typeNamePattern, dialect);
    }
    
    public static Builder builder(final int sqlTypeCode, final LobKind lobKind, final String typeNamePattern, final Dialect dialect) {
        return builder(sqlTypeCode, lobKind, typeNamePattern, typeNamePattern, dialect);
    }
    
    public static Builder builder(final int sqlTypeCode, final String typeNamePattern, final String castTypeName, final Dialect dialect) {
        return builder(sqlTypeCode, JdbcType.isLob(sqlTypeCode) ? LobKind.ALL_LOB : LobKind.NONE, typeNamePattern, castTypeName, dialect);
    }
    
    public static Builder builder(final int sqlTypeCode, final LobKind lobKind, final String typeNamePattern, final String castTypeName, final Dialect dialect) {
        return builder(sqlTypeCode, lobKind, typeNamePattern, null, castTypeName, dialect);
    }
    
    public static Builder builder(final int sqlTypeCode, final String typeNamePattern, final String castTypeNamePattern, final String castTypeName, final Dialect dialect) {
        return builder(sqlTypeCode, JdbcType.isLob(sqlTypeCode) ? LobKind.ALL_LOB : LobKind.NONE, typeNamePattern, castTypeNamePattern, castTypeName, dialect);
    }
    
    public static Builder builder(final int sqlTypeCode, final LobKind lobKind, final String typeNamePattern, final String castTypeNamePattern, final String castTypeName, final Dialect dialect) {
        return new Builder(sqlTypeCode, lobKind, typeNamePattern, castTypeNamePattern, castTypeName, dialect);
    }
    
    public static class Builder
    {
        private final int sqlTypeCode;
        private final LobKind lobKind;
        private final String typeNamePattern;
        private final String castTypeNamePattern;
        private final String castTypeName;
        private final Dialect dialect;
        private final List<TypeEntry> typeEntries;
        
        private Builder(final int sqlTypeCode, final LobKind lobKind, final String typeNamePattern, final String castTypeNamePattern, final String castTypeName, final Dialect dialect) {
            this.sqlTypeCode = sqlTypeCode;
            this.lobKind = lobKind;
            this.typeNamePattern = typeNamePattern;
            this.castTypeNamePattern = castTypeNamePattern;
            this.castTypeName = castTypeName;
            this.dialect = dialect;
            this.typeEntries = new ArrayList<TypeEntry>();
        }
        
        public Builder withTypeCapacity(final long capacity, final String typeNamePattern) {
            this.typeEntries.add(new TypeEntry(capacity, typeNamePattern));
            return this;
        }
        
        public CapacityDependentDdlType build() {
            return new CapacityDependentDdlType(this);
        }
    }
    
    private static class TypeEntry implements Comparable<TypeEntry>
    {
        private final long capacity;
        private final String typeNamePattern;
        
        public TypeEntry(final long capacity, final String typeNamePattern) {
            this.capacity = capacity;
            this.typeNamePattern = typeNamePattern;
        }
        
        @Override
        public int compareTo(final TypeEntry o) {
            return Long.compare(this.capacity, o.capacity);
        }
    }
    
    public enum LobKind
    {
        BIGGEST_LOB, 
        ALL_LOB, 
        NONE;
    }
}
