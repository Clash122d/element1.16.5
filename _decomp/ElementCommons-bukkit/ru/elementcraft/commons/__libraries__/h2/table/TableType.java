// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

public enum TableType
{
    TABLE_LINK, 
    SYSTEM_TABLE, 
    TABLE, 
    VIEW, 
    EXTERNAL_TABLE_ENGINE;
    
    @Override
    public String toString() {
        if (this == TableType.EXTERNAL_TABLE_ENGINE) {
            return "EXTERNAL";
        }
        if (this == TableType.SYSTEM_TABLE) {
            return "SYSTEM TABLE";
        }
        if (this == TableType.TABLE_LINK) {
            return "TABLE LINK";
        }
        return super.toString();
    }
}
