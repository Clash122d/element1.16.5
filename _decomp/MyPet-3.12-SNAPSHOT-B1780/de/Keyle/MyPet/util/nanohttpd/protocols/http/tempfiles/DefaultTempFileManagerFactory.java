// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles;

import de.Keyle.MyPet.util.nanohttpd.util.IFactory;

public class DefaultTempFileManagerFactory implements IFactory<ITempFileManager>
{
    @Override
    public ITempFileManager create() {
        return new DefaultTempFileManager();
    }
}
