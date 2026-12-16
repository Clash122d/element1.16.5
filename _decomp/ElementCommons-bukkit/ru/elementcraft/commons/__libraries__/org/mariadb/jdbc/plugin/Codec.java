// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin;

import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import java.sql.SQLDataException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util.MutableInt;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ColumnDecoder;

public interface Codec<T>
{
    String className();
    
    boolean canDecode(final ColumnDecoder p0, final Class<?> p1);
    
    boolean canEncode(final Object p0);
    
    T decodeText(final ReadableByteBuf p0, final MutableInt p1, final ColumnDecoder p2, final Calendar p3, final Context p4) throws SQLDataException;
    
    T decodeBinary(final ReadableByteBuf p0, final MutableInt p1, final ColumnDecoder p2, final Calendar p3, final Context p4) throws SQLDataException;
    
    void encodeText(final Writer p0, final Context p1, final Object p2, final Calendar p3, final Long p4) throws IOException, SQLException;
    
    void encodeBinary(final Writer p0, final Context p1, final Object p2, final Calendar p3, final Long p4) throws IOException, SQLException;
    
    default boolean canEncodeLongData() {
        return false;
    }
    
    default void encodeLongData(final Writer encoder, final T value, final Long length) throws IOException, SQLException {
        throw new SQLException("Data is not supposed to be send in COM_STMT_LONG_DATA");
    }
    
    default byte[] encodeData(final T value, final Long length) throws IOException, SQLException {
        throw new SQLException("Data is not supposed to be send in COM_STMT_LONG_DATA");
    }
    
    int getBinaryEncodeType();
}
