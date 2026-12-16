// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.tls;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public class MariaDbX509TrustingManager implements X509TrustManager
{
    @Override
    public void checkClientTrusted(final X509Certificate[] x509Certificates, final String string) {
    }
    
    @Override
    public void checkServerTrusted(final X509Certificate[] x509Certificates, final String string) {
    }
    
    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
