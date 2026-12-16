// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatformException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class WebSphereJtaPlatform extends AbstractJtaPlatform
{
    private static final Logger log;
    private final Class transactionManagerAccessClass;
    private final WebSphereEnvironment webSphereEnvironment;
    
    public WebSphereJtaPlatform() {
        Class tmAccessClass = null;
        WebSphereEnvironment webSphereEnvironment = null;
        final WebSphereEnvironment[] values = WebSphereEnvironment.values();
        final int length = values.length;
        int i = 0;
        while (i < length) {
            final WebSphereEnvironment check = values[i];
            try {
                tmAccessClass = Class.forName(check.getTmAccessClassName());
                webSphereEnvironment = check;
                WebSphereJtaPlatform.log.debugf("WebSphere version : %s", webSphereEnvironment.getWebSphereVersion());
            }
            catch (final Exception ex) {
                ++i;
                continue;
            }
            break;
        }
        if (webSphereEnvironment == null) {
            throw new JtaPlatformException("Could not locate WebSphere TransactionManager access class");
        }
        this.transactionManagerAccessClass = NullnessUtil.castNonNull(tmAccessClass);
        this.webSphereEnvironment = webSphereEnvironment;
    }
    
    public WebSphereJtaPlatform(final Class transactionManagerAccessClass, final WebSphereEnvironment webSphereEnvironment) {
        this.transactionManagerAccessClass = transactionManagerAccessClass;
        this.webSphereEnvironment = webSphereEnvironment;
    }
    
    @Override
    protected TransactionManager locateTransactionManager() {
        try {
            final Method method = this.transactionManagerAccessClass.getMethod("getTransactionManager", (Class[])new Class[0]);
            return (TransactionManager)method.invoke(null, new Object[0]);
        }
        catch (final Exception e) {
            throw new JtaPlatformException("Could not obtain WebSphere TransactionManager", e);
        }
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        final String utName = this.webSphereEnvironment.getUtName();
        return (UserTransaction)this.jndiService().locate(utName);
    }
    
    static {
        log = Logger.getLogger(WebSphereJtaPlatform.class);
    }
    
    public enum WebSphereEnvironment
    {
        WS_4_0("4.x", "com.ibm.ejs.jts.jta.JTSXA", "jta/usertransaction"), 
        WS_5_0("5.0", "com.ibm.ejs.jts.jta.TransactionManagerFactory", "java:comp/UserTransaction"), 
        WS_5_1("5.1", "com.ibm.ws.Transaction.TransactionManagerFactory", "java:comp/UserTransaction");
        
        private final String webSphereVersion;
        private final String tmAccessClassName;
        private final String utName;
        
        private WebSphereEnvironment(final String webSphereVersion, final String tmAccessClassName, final String utName) {
            this.webSphereVersion = webSphereVersion;
            this.tmAccessClassName = tmAccessClassName;
            this.utName = utName;
        }
        
        public String getWebSphereVersion() {
            return this.webSphereVersion;
        }
        
        public String getTmAccessClassName() {
            return this.tmAccessClassName;
        }
        
        public String getUtName() {
            return this.utName;
        }
    }
}
