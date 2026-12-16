// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class StrategySelectionException extends HibernateException
{
    public StrategySelectionException(final String message) {
        super(message);
    }
    
    public StrategySelectionException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
