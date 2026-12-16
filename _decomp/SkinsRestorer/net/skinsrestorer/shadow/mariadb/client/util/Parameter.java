// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.util;

import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;

public interface Parameter
{
    void encodeText(final Writer p0, final Context p1) throws IOException, SQLException;
    
    void encodeBinary(final Writer p0) throws IOException, SQLException;
    
    void encodeLongData(final Writer p0) throws IOException, SQLException;
    
    byte[] encodeData() throws IOException, SQLException;
    
    boolean canEncodeLongData();
    
    int getBinaryEncodeType();
    
    boolean isNull();
    
    String bestEffortStringValue(final Context p0);
}
