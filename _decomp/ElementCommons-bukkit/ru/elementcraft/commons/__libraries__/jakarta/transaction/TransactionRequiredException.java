// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

import java.rmi.RemoteException;

public class TransactionRequiredException extends RemoteException
{
    private static final long serialVersionUID = -1898806419937446439L;
    
    public TransactionRequiredException() {
    }
    
    public TransactionRequiredException(final String msg) {
        super(msg);
    }
}
