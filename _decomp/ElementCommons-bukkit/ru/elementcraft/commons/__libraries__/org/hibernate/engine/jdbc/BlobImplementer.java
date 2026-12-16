// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.sql.SQLException;

public interface BlobImplementer
{
    BinaryStream getUnderlyingStream() throws SQLException;
}
