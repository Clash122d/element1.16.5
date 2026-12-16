// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

@Deprecated
public class MariaDB106Dialect extends MariaDBDialect
{
    public MariaDB106Dialect() {
        super(DatabaseVersion.make(10, 6));
    }
    
    @Override
    public boolean supportsSkipLocked() {
        return true;
    }
}
