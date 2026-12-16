// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.activation;

import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;

class DataHandlerDataSource implements DataSource
{
    DataHandler dataHandler;
    
    public DataHandlerDataSource(final DataHandler dh) {
        this.dataHandler = null;
        this.dataHandler = dh;
    }
    
    @Override
    public InputStream getInputStream() throws IOException {
        return this.dataHandler.getInputStream();
    }
    
    @Override
    public OutputStream getOutputStream() throws IOException {
        return this.dataHandler.getOutputStream();
    }
    
    @Override
    public String getContentType() {
        return this.dataHandler.getContentType();
    }
    
    @Override
    public String getName() {
        return this.dataHandler.getName();
    }
}
