// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.repository;

public class RepositoryInitException extends Exception
{
    public final Exception exception;
    
    public RepositoryInitException(final Exception e) {
        this.exception = e;
    }
    
    @Override
    public String toString() {
        return "RepositoryInitException{exception=" + this.exception + '}';
    }
}
