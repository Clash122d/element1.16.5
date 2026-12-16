// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

@Deprecated(since = "6")
public class UUIDHexGenerator extends AbstractUUIDGenerator
{
    private static final CoreMessageLogger LOG;
    public static final String SEPARATOR = "separator";
    private static boolean WARNED;
    private String sep;
    
    public UUIDHexGenerator() {
        this.sep = "";
        if (!UUIDHexGenerator.WARNED) {
            UUIDHexGenerator.WARNED = true;
            UUIDHexGenerator.LOG.usingUuidHexGenerator(this.getClass().getName(), UUIDGenerator.class.getName());
        }
    }
    
    @Override
    public void configure(final Type type, final Properties parameters, final ServiceRegistry serviceRegistry) throws MappingException {
        this.sep = ConfigurationHelper.getString("separator", parameters, "");
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object obj) {
        return this.format(this.getIP()) + this.sep + this.format(this.getJVM()) + this.sep + this.format(this.getHiTime()) + this.sep + this.format(this.getLoTime()) + this.sep + this.format(this.getCount());
    }
    
    protected String format(final int intValue) {
        final String formatted = Integer.toHexString(intValue);
        final StringBuilder buf = new StringBuilder("00000000");
        buf.replace(8 - formatted.length(), 8, formatted);
        return buf.toString();
    }
    
    protected String format(final short shortValue) {
        final String formatted = Integer.toHexString(shortValue);
        final StringBuilder buf = new StringBuilder("0000");
        buf.replace(4 - formatted.length(), 4, formatted);
        return buf.toString();
    }
    
    static {
        LOG = CoreLogging.messageLogger(UUIDHexGenerator.class);
    }
}
