// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.server.web;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;

public class ConnectionInfo implements Comparable<ConnectionInfo>
{
    public String driver;
    public String url;
    public String user;
    String name;
    int lastAccess;
    
    ConnectionInfo() {
    }
    
    public ConnectionInfo(final String s) {
        final String[] arraySplit = StringUtils.arraySplit(s, '|', false);
        this.name = get(arraySplit, 0);
        this.driver = get(arraySplit, 1);
        this.url = get(arraySplit, 2);
        this.user = get(arraySplit, 3);
    }
    
    private static String get(final String[] array, final int n) {
        return (array != null && array.length > n) ? array[n] : "";
    }
    
    String getString() {
        return StringUtils.arrayCombine(new String[] { this.name, this.driver, this.url, this.user }, '|');
    }
    
    @Override
    public int compareTo(final ConnectionInfo connectionInfo) {
        return Integer.compare(connectionInfo.lastAccess, this.lastAccess);
    }
}
