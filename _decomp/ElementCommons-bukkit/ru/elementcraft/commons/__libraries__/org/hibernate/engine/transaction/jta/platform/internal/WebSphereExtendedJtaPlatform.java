// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal;

import javax.transaction.xa.XAResource;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.RollbackException;
import java.lang.reflect.Proxy;
import java.lang.reflect.InvocationHandler;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Synchronization;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.SystemException;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.NotSupportedException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.Transaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.UserTransaction;
import ru.elementcraft.commons.__libraries__.jakarta.transaction.TransactionManager;

public class WebSphereExtendedJtaPlatform extends AbstractJtaPlatform
{
    public static final String UT_NAME = "java:comp/UserTransaction";
    
    @Override
    protected boolean canCacheTransactionManager() {
        return true;
    }
    
    @Override
    protected TransactionManager locateTransactionManager() {
        return new TransactionManagerAdapter();
    }
    
    @Override
    protected UserTransaction locateUserTransaction() {
        return (UserTransaction)this.jndiService().locate("java:comp/UserTransaction");
    }
    
    @Override
    public Object getTransactionIdentifier(final Transaction transaction) {
        return transaction.hashCode();
    }
    
    public class TransactionManagerAdapter implements TransactionManager
    {
        private final Class synchronizationCallbackClass;
        private final Method registerSynchronizationMethod;
        private final Method getLocalIdMethod;
        private Object extendedJTATransaction;
        final /* synthetic */ WebSphereExtendedJtaPlatform this$0;
        
        private TransactionManagerAdapter() throws HibernateException {
            try {
                this.synchronizationCallbackClass = Class.forName("com.ibm.websphere.jtaextensions.SynchronizationCallback");
                final Class extendedJTATransactionClass = Class.forName("com.ibm.websphere.jtaextensions.ExtendedJTATransaction");
                this.registerSynchronizationMethod = extendedJTATransactionClass.getMethod("registerSynchronizationCallbackForCurrentTran", this.synchronizationCallbackClass);
                this.getLocalIdMethod = extendedJTATransactionClass.getMethod("getLocalId", (Class[])null);
            }
            catch (final ClassNotFoundException cnfe) {
                throw new HibernateException(cnfe);
            }
            catch (final NoSuchMethodException nsme) {
                throw new HibernateException(nsme);
            }
        }
        
        @Override
        public void begin() throws NotSupportedException, SystemException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void commit() throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int getStatus() throws SystemException {
            return (this.getTransaction() == null) ? 6 : this.getTransaction().getStatus();
        }
        
        @Override
        public Transaction getTransaction() throws SystemException {
            return new TransactionAdapter();
        }
        
        @Override
        public void resume(final Transaction txn) throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void rollback() throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setRollbackOnly() throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void setTransactionTimeout(final int i) throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public Transaction suspend() throws UnsupportedOperationException {
            throw new UnsupportedOperationException();
        }
        
        public class TransactionAdapter implements Transaction
        {
            private TransactionAdapter() {
                if (TransactionManagerAdapter.this.extendedJTATransaction == null) {
                    TransactionManagerAdapter.this.extendedJTATransaction = TransactionManagerAdapter.this.this$0.jndiService().locate("java:comp/websphere/ExtendedJTATransaction");
                }
            }
            
            @Override
            public void registerSynchronization(final Synchronization synchronization) throws RollbackException, IllegalStateException, SystemException {
                final InvocationHandler ih = new InvocationHandler() {
                    @Override
                    public Object invoke(final Object proxy, final Method method, final Object[] args) throws Throwable {
                        if ("afterCompletion".equals(method.getName())) {
                            final int status = args[2].equals(Boolean.TRUE) ? 3 : 5;
                            synchronization.afterCompletion(status);
                        }
                        else if ("beforeCompletion".equals(method.getName())) {
                            synchronization.beforeCompletion();
                        }
                        else if ("toString".equals(method.getName())) {
                            return synchronization.toString();
                        }
                        return null;
                    }
                };
                final Object synchronizationCallback = Proxy.newProxyInstance(this.getClass().getClassLoader(), new Class[] { TransactionManagerAdapter.this.synchronizationCallbackClass }, ih);
                try {
                    TransactionManagerAdapter.this.registerSynchronizationMethod.invoke(TransactionManagerAdapter.this.extendedJTATransaction, synchronizationCallback);
                }
                catch (final Exception e) {
                    throw new HibernateException(e);
                }
            }
            
            @Pure
            @Override
            public int hashCode() {
                return this.getLocalId().hashCode();
            }
            
            @EnsuresNonNullIf(expression = { "#1" }, result = true)
            @Pure
            @Override
            public boolean equals(final Object other) {
                if (!(other instanceof TransactionAdapter)) {
                    return false;
                }
                final TransactionAdapter that = (TransactionAdapter)other;
                return this.getLocalId().equals(that.getLocalId());
            }
            
            private Object getLocalId() throws HibernateException {
                try {
                    return TransactionManagerAdapter.this.getLocalIdMethod.invoke(TransactionManagerAdapter.this.extendedJTATransaction, (Object[])null);
                }
                catch (final Exception e) {
                    throw new HibernateException(e);
                }
            }
            
            @Override
            public void commit() throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public boolean delistResource(final XAResource resource, final int i) throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public boolean enlistResource(final XAResource resource) throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public int getStatus() {
                return Integer.valueOf(0).equals(this.getLocalId()) ? 6 : 0;
            }
            
            @Override
            public void rollback() throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }
            
            @Override
            public void setRollbackOnly() throws UnsupportedOperationException {
                throw new UnsupportedOperationException();
            }
        }
    }
}
