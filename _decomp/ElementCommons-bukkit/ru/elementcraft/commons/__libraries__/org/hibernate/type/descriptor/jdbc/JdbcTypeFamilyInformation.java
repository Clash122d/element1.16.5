// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.util.concurrent.ConcurrentHashMap;

public class JdbcTypeFamilyInformation
{
    public static final JdbcTypeFamilyInformation INSTANCE;
    private final ConcurrentHashMap<Integer, Family> typeCodeToFamilyMap;
    
    public JdbcTypeFamilyInformation() {
        this.typeCodeToFamilyMap = new ConcurrentHashMap<Integer, Family>();
        for (final Family family : Family.values()) {
            for (final int typeCode : family.getTypeCodes()) {
                this.typeCodeToFamilyMap.put(typeCode, family);
            }
        }
    }
    
    public Family locateJdbcTypeFamilyByTypeCode(final int typeCode) {
        return this.typeCodeToFamilyMap.get(typeCode);
    }
    
    static {
        INSTANCE = new JdbcTypeFamilyInformation();
    }
    
    public enum Family
    {
        BINARY(new int[] { -2, -3, -4 }), 
        NUMERIC(new int[] { -5, 3, 8, 6, 4, 2, 7, 5, -6 }), 
        CHARACTER(new int[] { 1, -16, -1, -15, -9, 12 }), 
        DATETIME(new int[] { 91, 92, 2013, 93, 2014 }), 
        CLOB(new int[] { 2005, 2011 });
        
        private final int[] typeCodes;
        
        private Family(final int[] typeCodes) {
            this.typeCodes = typeCodes;
        }
        
        public int[] getTypeCodes() {
            return this.typeCodes;
        }
    }
}
