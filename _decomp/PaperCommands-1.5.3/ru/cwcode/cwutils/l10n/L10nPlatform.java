// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.l10n;

import java.io.InputStream;
import ru.cwcode.cwutils.logger.Logger;
import java.nio.file.Path;
import java.io.File;

public interface L10nPlatform
{
    File getFile();
    
    Path getDataDirectory();
    
    Logger getLogger();
    
    InputStream getResource(final String p0);
}
