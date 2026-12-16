// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.exceptions;

public class MyPetTypeNotFoundException extends MyPetException
{
    public MyPetTypeNotFoundException(final String type) {
        super(type + " is not a valid MyPet type");
    }
}
