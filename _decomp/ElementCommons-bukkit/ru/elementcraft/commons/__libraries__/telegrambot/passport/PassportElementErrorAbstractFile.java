// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

abstract class PassportElementErrorAbstractFile extends PassportElementError
{
    private static final long serialVersionUID = 0L;
    private final String file_hash;
    
    public PassportElementErrorAbstractFile(final String source, final String type, final String fileHash, final String message) {
        super(source, type, message);
        this.file_hash = fileHash;
    }
}
