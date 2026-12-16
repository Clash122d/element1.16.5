// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.SunOneJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.SapNetWeaverJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.ResinJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.OrionJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.OC4JJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.AtomikosJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.WebSphereExtendedJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.WebSphereJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.WebSphereLibertyJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.WeblogicJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JRun4JtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JOTMJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JOnASJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JBossStandAloneJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.JBossAppServerJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.BorlandEnterpriseServerJtaPlatform;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.BitronixJtaPlatform;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.spi.JtaPlatform;

public class DefaultJtaPlatformSelector implements LazyServiceResolver<JtaPlatform>
{
    @Override
    public Class<? extends JtaPlatform> resolve(final String name) {
        Objects.requireNonNull(name);
        if (name.isEmpty()) {
            return null;
        }
        final char n = name.charAt(0);
        switch (n) {
            case 'B': {
                return caseB(name);
            }
            case 'J': {
                return caseJ(name);
            }
            case 'W': {
                return caseW(name);
            }
            case 'o': {
                return caseLegacy(name, this);
            }
            default: {
                return caseOthers(name);
            }
        }
    }
    
    private static Class<? extends JtaPlatform> caseB(final String name) {
        if ("Bitronix".equals(name)) {
            return BitronixJtaPlatform.class;
        }
        if ("Borland".equals(name)) {
            return BorlandEnterpriseServerJtaPlatform.class;
        }
        return null;
    }
    
    private static Class<? extends JtaPlatform> caseJ(final String name) {
        if ("JBossAS".equals(name)) {
            return JBossAppServerJtaPlatform.class;
        }
        if ("JBossTS".equals(name)) {
            return JBossStandAloneJtaPlatform.class;
        }
        if ("JOnAS".equals(name)) {
            return JOnASJtaPlatform.class;
        }
        if ("JOTM".equals(name)) {
            return JOTMJtaPlatform.class;
        }
        if ("JRun4".equals(name)) {
            return JRun4JtaPlatform.class;
        }
        return null;
    }
    
    private static Class<? extends JtaPlatform> caseW(final String name) {
        if ("Weblogic".equals(name)) {
            return WeblogicJtaPlatform.class;
        }
        if ("WebSphereLiberty".equals(name)) {
            return WebSphereLibertyJtaPlatform.class;
        }
        if ("WebSphere".equals(name)) {
            return WebSphereJtaPlatform.class;
        }
        if ("WebSphereExtended".equals(name)) {
            return WebSphereExtendedJtaPlatform.class;
        }
        return null;
    }
    
    private static Class<? extends JtaPlatform> caseOthers(final String name) {
        if ("Atomikos".equals(name)) {
            return AtomikosJtaPlatform.class;
        }
        if ("OC4J".equals(name)) {
            return OC4JJtaPlatform.class;
        }
        if ("Orion".equals(name)) {
            return OrionJtaPlatform.class;
        }
        if ("Resin".equals(name)) {
            return ResinJtaPlatform.class;
        }
        if ("SapNetWeaver".equals(name)) {
            return SapNetWeaverJtaPlatform.class;
        }
        if ("SunOne".equals(name)) {
            return SunOneJtaPlatform.class;
        }
        return null;
    }
    
    private static Class<? extends JtaPlatform> caseLegacy(final String name, final DefaultJtaPlatformSelector defaultJtaPlatformSelector) {
        if (name.equals("ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.BorlandEnterpriseServerJtaPlatform")) {
            return BorlandEnterpriseServerJtaPlatform.class;
        }
        if (name.equals("ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.JBossAppServerJtaPlatform")) {
            return JBossAppServerJtaPlatform.class;
        }
        if (name.equals("ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.JBossStandAloneJtaPlatform")) {
            return JBossStandAloneJtaPlatform.class;
        }
        if (name.equals("ru.elementcraft.commons.__libraries__.org.hibernate.engine.transaction.jta.platform.internal.WebSphereLibertyJtaPlatform")) {
            return WebSphereLibertyJtaPlatform.class;
        }
        final String LEGACY_PREFIX = "ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.";
        final String LEGACY_POSTFIX = "JtaPlatform";
        if (name.startsWith("ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.") && name.endsWith("JtaPlatform")) {
            final String cleanName = name.substring("ru.elementcraft.commons.__libraries__.org.hibernate.service.jta.platform.internal.".length(), name.length() - "JtaPlatform".length());
            return defaultJtaPlatformSelector.resolve(cleanName);
        }
        return null;
    }
}
