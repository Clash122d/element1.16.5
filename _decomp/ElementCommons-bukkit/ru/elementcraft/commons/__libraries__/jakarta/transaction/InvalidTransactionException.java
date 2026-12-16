// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.transaction;

import java.rmi.RemoteException;

public class InvalidTransactionException extends RemoteException
{
    private static final long serialVersionUID = 3597320220337691496L;
    
    public InvalidTransactionException() {
    }
    
    public InvalidTransactionException(final String msg) {
        super(msg);
    }
}
