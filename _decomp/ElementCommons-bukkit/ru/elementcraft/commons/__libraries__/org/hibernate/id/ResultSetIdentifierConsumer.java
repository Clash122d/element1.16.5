// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import java.sql.ResultSet;

@Deprecated(since = "6.2", forRemoval = true)
public interface ResultSetIdentifierConsumer
{
    Object consumeIdentifier(final ResultSet p0);
}
