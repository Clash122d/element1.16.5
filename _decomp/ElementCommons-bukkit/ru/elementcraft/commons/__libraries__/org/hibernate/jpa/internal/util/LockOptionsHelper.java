// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.PersistenceException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.PessimisticLockScope;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import java.util.function.Supplier;
import java.util.Map;

public final class LockOptionsHelper
{
    private LockOptionsHelper() {
    }
    
    public static void applyPropertiesToLockOptions(final Map<String, Object> props, final Supplier<LockOptions> lockOptionsSupplier) {
        String lockScopeHint = "javax.persistence.lock.scope";
        Object lockScope = props.get(lockScopeHint);
        if (lockScope == null) {
            lockScopeHint = "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.scope";
            lockScope = props.get(lockScopeHint);
        }
        if (lockScope instanceof String && PessimisticLockScope.valueOf((String)lockScope) == PessimisticLockScope.EXTENDED) {
            lockOptionsSupplier.get().setScope(true);
        }
        else if (lockScope instanceof PessimisticLockScope) {
            final boolean extended = PessimisticLockScope.EXTENDED.equals(lockScope);
            lockOptionsSupplier.get().setScope(extended);
        }
        else if (lockScope != null) {
            throw new PersistenceException("Unable to parse " + lockScopeHint + ": " + lockScope);
        }
        String timeoutHint = "javax.persistence.lock.timeout";
        Object lockTimeout = props.get(timeoutHint);
        if (lockTimeout == null) {
            timeoutHint = "ru.elementcraft.commons.__libraries__.jakarta.persistence.lock.timeout";
            lockTimeout = props.get(timeoutHint);
        }
        int timeout = 0;
        boolean timeoutSet = false;
        if (lockTimeout instanceof String) {
            timeout = Integer.parseInt((String)lockTimeout);
            timeoutSet = true;
        }
        else if (lockTimeout instanceof Number) {
            timeout = ((Number)lockTimeout).intValue();
            timeoutSet = true;
        }
        else if (lockTimeout != null) {
            throw new PersistenceException("Unable to parse " + timeoutHint + ": " + lockTimeout);
        }
        if (timeoutSet) {
            if (timeout == -2) {
                lockOptionsSupplier.get().setTimeOut(-2);
            }
            else if (timeout < 0) {
                lockOptionsSupplier.get().setTimeOut(-1);
            }
            else if (timeout == 0) {
                lockOptionsSupplier.get().setTimeOut(0);
            }
            else {
                lockOptionsSupplier.get().setTimeOut(timeout);
            }
        }
    }
}
