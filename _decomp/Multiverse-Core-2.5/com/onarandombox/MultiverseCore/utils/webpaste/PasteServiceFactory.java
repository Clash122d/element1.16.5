// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils.webpaste;

public class PasteServiceFactory
{
    private PasteServiceFactory() {
    }
    
    public static PasteService getService(final PasteServiceType type, final boolean isPrivate) {
        switch (type) {
            case PASTEBIN: {
                return new PastebinPasteService(isPrivate);
            }
            case PASTIE: {
                return new PastiePasteService(isPrivate);
            }
            case GITHUB: {
                return new GithubPasteService(isPrivate);
            }
            default: {
                return null;
            }
        }
    }
}
