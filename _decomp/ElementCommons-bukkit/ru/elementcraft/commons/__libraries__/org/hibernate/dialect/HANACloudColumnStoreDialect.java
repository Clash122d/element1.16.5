// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

@Deprecated(forRemoval = true)
public class HANACloudColumnStoreDialect extends HANAColumnStoreDialect
{
    public HANACloudColumnStoreDialect() {
        super(new HANAServerConfiguration(DatabaseVersion.make(4)));
    }
}
