// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

public interface RelationalValueSource
{
    String getContainingTableName();
    
    Nature getNature();
    
    public enum Nature
    {
        COLUMN((Class<? extends RelationalValueSource>)ColumnSource.class), 
        DERIVED((Class<? extends RelationalValueSource>)DerivedValueSource.class);
        
        private final Class<? extends RelationalValueSource> specificContractClass;
        
        private Nature(final Class<? extends RelationalValueSource> specificContractClass) {
            this.specificContractClass = specificContractClass;
        }
        
        public Class<? extends RelationalValueSource> getSpecificContractClass() {
            return this.specificContractClass;
        }
    }
}
