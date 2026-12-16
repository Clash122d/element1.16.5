// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

@Deprecated(since = "6.0")
public interface Queryable extends Loadable, PropertyMapping, Joinable
{
    boolean isAbstract();
    
    boolean isExplicitPolymorphism();
    
    String getMappedSuperclass();
    
    String getDiscriminatorSQLValue();
    
    String[] getIdentifierColumnNames();
    
    @Deprecated(since = "6.0")
    default boolean isMultiTable() {
        return false;
    }
    
    String[] getConstraintOrderedTableNameClosure();
    
    String[][] getContraintOrderedTableKeyColumnClosure();
    
    int getSubclassPropertyTableNumber(final String p0);
    
    Declarer getSubclassPropertyDeclarer(final String p0);
    
    String getSubclassTableName(final int p0);
    
    boolean isVersionPropertyInsertable();
    
    String generateFilterConditionAlias(final String p0);
    
    DiscriminatorMetadata getTypeDiscriminatorMetadata();
    
    String[][] getSubclassPropertyFormulaTemplateClosure();
    
    public static class Declarer
    {
        public static final Declarer CLASS;
        public static final Declarer SUBCLASS;
        public static final Declarer SUPERCLASS;
        private final String name;
        
        public Declarer(final String name) {
            this.name = name;
        }
        
        @Override
        public String toString() {
            return this.name;
        }
        
        static {
            CLASS = new Declarer("class");
            SUBCLASS = new Declarer("subclass");
            SUPERCLASS = new Declarer("superclass");
        }
    }
}
