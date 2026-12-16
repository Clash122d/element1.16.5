// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

public class PassportElementErrorTranslationFiles extends PassportElementError
{
    private static final long serialVersionUID = 0L;
    private String[] file_hashes;
    
    public PassportElementErrorTranslationFiles(final String type, final String[] fileHashes, final String message) {
        super("translation_files", type, message);
        this.file_hashes = fileHashes;
    }
}
