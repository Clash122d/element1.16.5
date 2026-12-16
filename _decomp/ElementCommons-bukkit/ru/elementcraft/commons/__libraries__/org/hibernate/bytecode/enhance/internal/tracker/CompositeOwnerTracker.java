// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.tracker;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CompositeOwner;

public final class CompositeOwnerTracker
{
    private String[] names;
    private CompositeOwner[] owners;
    
    public CompositeOwnerTracker() {
        this.names = new String[0];
        this.owners = new CompositeOwner[0];
    }
    
    public void add(final String name, final CompositeOwner owner) {
        for (int i = 0; i < this.names.length; ++i) {
            if (this.names[i].equals(name)) {
                this.owners[i] = owner;
                return;
            }
        }
        (this.names = Arrays.copyOf(this.names, this.names.length + 1))[this.names.length - 1] = name;
        (this.owners = Arrays.copyOf(this.owners, this.owners.length + 1))[this.owners.length - 1] = owner;
    }
    
    public void callOwner(final String fieldName) {
        for (int i = 0; i < this.owners.length; ++i) {
            if (this.owners[i] != null) {
                this.owners[i].$$_hibernate_trackChange(this.names[i] + fieldName);
            }
        }
    }
    
    public void removeOwner(final String name) {
        for (int i = 0; i < this.names.length; ++i) {
            if (name.equals(this.names[i])) {
                final String[] newNames = Arrays.copyOf(this.names, this.names.length - 1);
                System.arraycopy(this.names, i + 1, newNames, i, newNames.length - i);
                this.names = newNames;
                final CompositeOwner[] newOwners = Arrays.copyOf(this.owners, this.owners.length - 1);
                System.arraycopy(this.owners, i + 1, newOwners, i, newOwners.length - i);
                this.owners = newOwners;
                return;
            }
        }
    }
}
