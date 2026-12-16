// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

public interface VirtualTableGroup extends TableGroup
{
    TableGroup getUnderlyingTableGroup();
    
    default boolean isVirtual() {
        return true;
    }
}
