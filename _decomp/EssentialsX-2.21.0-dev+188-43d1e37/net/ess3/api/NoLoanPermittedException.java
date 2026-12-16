// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.api;

@Deprecated
public class NoLoanPermittedException extends TranslatableException
{
    public NoLoanPermittedException() {
        super("negativeBalanceError", new Object[0]);
    }
}
