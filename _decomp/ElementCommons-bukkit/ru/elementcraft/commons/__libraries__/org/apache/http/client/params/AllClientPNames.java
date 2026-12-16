// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client.params;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.params.ConnRoutePNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.params.ConnManagerPNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.params.ConnConnectionPNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.cookie.params.CookieSpecPNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.params.AuthPNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.CoreProtocolPNames;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.CoreConnectionPNames;

@Deprecated
public interface AllClientPNames extends CoreConnectionPNames, CoreProtocolPNames, ClientPNames, AuthPNames, CookieSpecPNames, ConnConnectionPNames, ConnManagerPNames, ConnRoutePNames
{
}
