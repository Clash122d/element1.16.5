// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

import java.rmi.RemoteException;

public class TransactionRolledbackException extends RemoteException
{
    private static final long serialVersionUID = -3142798139623020577L;
    
    public TransactionRolledbackException() {
    }
    
    public TransactionRolledbackException(final String msg) {
        super(msg);
    }
}
