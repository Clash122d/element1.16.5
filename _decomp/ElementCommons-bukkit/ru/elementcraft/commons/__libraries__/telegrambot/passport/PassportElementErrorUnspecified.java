// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

public class PassportElementErrorUnspecified extends PassportElementError
{
    private static final long serialVersionUID = 0L;
    private String element_hash;
    
    public PassportElementErrorUnspecified(final String type, final String elementHash, final String message) {
        super("unspecified", type, message);
        this.element_hash = elementHash;
    }
}
