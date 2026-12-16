// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.message;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class TraceWriterAdapter implements TraceWriter
{
    private String name;
    private final Logger logger;
    
    public TraceWriterAdapter() {
        this.logger = LoggerFactory.getLogger("h2database");
    }
    
    @Override
    public void setName(final String name) {
        this.name = name;
    }
    
    @Override
    public boolean isEnabled(final int n) {
        switch (n) {
            case 3: {
                return this.logger.isDebugEnabled();
            }
            case 2: {
                return this.logger.isInfoEnabled();
            }
            case 1: {
                return this.logger.isErrorEnabled();
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public void write(final int n, final int n2, final String s, final Throwable t) {
        this.write(n, Trace.MODULE_NAMES[n2], s, t);
    }
    
    @Override
    public void write(final int n, final String s, String s2, final Throwable t) {
        if (this.isEnabled(n)) {
            if (this.name != null) {
                s2 = this.name + ":" + s + " " + s2;
            }
            else {
                s2 = s + " " + s2;
            }
            switch (n) {
                case 3: {
                    this.logger.debug(s2, t);
                    break;
                }
                case 2: {
                    this.logger.info(s2, t);
                    break;
                }
                case 1: {
                    this.logger.error(s2, t);
                    break;
                }
            }
        }
    }
}
