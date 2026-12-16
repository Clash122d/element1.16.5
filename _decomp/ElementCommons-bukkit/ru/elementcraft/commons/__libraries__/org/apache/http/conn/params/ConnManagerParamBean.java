// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.conn.params;

import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpParams;
import ru.elementcraft.commons.__libraries__.org.apache.http.params.HttpAbstractParamBean;

@Deprecated
public class ConnManagerParamBean extends HttpAbstractParamBean
{
    public ConnManagerParamBean(final HttpParams params) {
        super(params);
    }
    
    public void setTimeout(final long timeout) {
        this.params.setLongParameter("http.conn-manager.timeout", timeout);
    }
    
    public void setMaxTotalConnections(final int maxConnections) {
        this.params.setIntParameter("http.conn-manager.max-total", maxConnections);
    }
    
    public void setConnectionsPerRoute(final ConnPerRouteBean connPerRoute) {
        this.params.setParameter("http.conn-manager.max-per-route", connPerRoute);
    }
}
