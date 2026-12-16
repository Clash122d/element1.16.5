// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.util;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

public class SLF4JLogger implements POILogger
{
    private Logger log;
    
    @Override
    public void initialize(final String cat) {
        this.log = LoggerFactory.getLogger(cat);
    }
    
    @Override
    public void _log(final int level, final Object obj1) {
        switch (level) {
            case 7:
            case 9: {
                if (this.log.isErrorEnabled()) {
                    this.log.error(obj1.toString());
                    break;
                }
                break;
            }
            case 5: {
                if (this.log.isWarnEnabled()) {
                    this.log.warn(obj1.toString());
                    break;
                }
                break;
            }
            case 3: {
                if (this.log.isInfoEnabled()) {
                    this.log.info(obj1.toString());
                    break;
                }
                break;
            }
            case 1: {
                if (this.log.isDebugEnabled()) {
                    this.log.debug(obj1.toString());
                    break;
                }
                break;
            }
            default: {
                if (this.log.isTraceEnabled()) {
                    this.log.trace(obj1.toString());
                    break;
                }
                break;
            }
        }
    }
    
    @Override
    public void _log(final int level, final Object obj1, final Throwable exception) {
        switch (level) {
            case 7:
            case 9: {
                if (!this.log.isErrorEnabled()) {
                    break;
                }
                if (obj1 != null) {
                    this.log.error(obj1.toString(), exception);
                    break;
                }
                this.log.error(exception.toString(), exception);
                break;
            }
            case 5: {
                if (!this.log.isWarnEnabled()) {
                    break;
                }
                if (obj1 != null) {
                    this.log.warn(obj1.toString(), exception);
                    break;
                }
                this.log.warn(exception.toString(), exception);
                break;
            }
            case 3: {
                if (!this.log.isInfoEnabled()) {
                    break;
                }
                if (obj1 != null) {
                    this.log.info(obj1.toString(), exception);
                    break;
                }
                this.log.info(exception.toString(), exception);
                break;
            }
            case 1: {
                if (!this.log.isDebugEnabled()) {
                    break;
                }
                if (obj1 != null) {
                    this.log.debug(obj1.toString(), exception);
                    break;
                }
                this.log.debug(exception.toString(), exception);
                break;
            }
            default: {
                if (!this.log.isTraceEnabled()) {
                    break;
                }
                if (obj1 != null) {
                    this.log.trace(obj1.toString(), exception);
                    break;
                }
                this.log.trace(exception.toString(), exception);
                break;
            }
        }
    }
    
    @Override
    public boolean check(final int level) {
        switch (level) {
            case 7:
            case 9: {
                return this.log.isErrorEnabled();
            }
            case 5: {
                return this.log.isWarnEnabled();
            }
            case 3: {
                return this.log.isInfoEnabled();
            }
            case 1: {
                return this.log.isDebugEnabled();
            }
            default: {
                return false;
            }
        }
    }
}
