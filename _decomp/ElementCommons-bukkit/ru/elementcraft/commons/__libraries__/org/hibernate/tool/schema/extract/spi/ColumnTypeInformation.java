// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface ColumnTypeInformation
{
    public static final ColumnTypeInformation EMPTY = new ColumnTypeInformation() {
        @Override
        public TruthValue getNullable() {
            return TruthValue.UNKNOWN;
        }
        
        @Override
        public int getTypeCode() {
            return 1111;
        }
        
        @Override
        public String getTypeName() {
            return null;
        }
        
        @Override
        public int getColumnSize() {
            return 0;
        }
        
        @Override
        public int getDecimalDigits() {
            return 0;
        }
    };
    
    TruthValue getNullable();
    
    int getTypeCode();
    
    String getTypeName();
    
    int getColumnSize();
    
    int getDecimalDigits();
}
