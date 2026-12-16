// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.agent;

import java.security.NoSuchAlgorithmException;
import java.net.URISyntaxException;
import java.io.IOException;
import java.lang.instrument.Instrumentation;

public interface InstrumentationFactory
{
    Instrumentation create() throws IOException, ReflectiveOperationException, URISyntaxException, NoSuchAlgorithmException;
}
