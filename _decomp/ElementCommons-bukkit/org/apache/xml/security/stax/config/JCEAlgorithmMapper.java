// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import java.util.List;
import org.apache.xml.security.configuration.AlgorithmType;
import org.apache.xml.security.configuration.JCEAlgorithmMappingsType;
import org.apache.xml.security.algorithms.JCEMapper;

public final class JCEAlgorithmMapper extends JCEMapper
{
    private JCEAlgorithmMapper() {
    }
    
    protected static synchronized void init(final JCEAlgorithmMappingsType jceAlgorithmMappingsType) throws Exception {
        final List<AlgorithmType> algorithms = jceAlgorithmMappingsType.getAlgorithm();
        for (int i = 0; i < algorithms.size(); ++i) {
            final AlgorithmType algorithmType = algorithms.get(i);
            int keyLength = 0;
            if (algorithmType.getKeyLength() != null) {
                keyLength = algorithmType.getKeyLength();
            }
            int ivLength = 0;
            if (algorithmType.getIVLength() != null) {
                ivLength = algorithmType.getIVLength();
            }
            final Algorithm algorithm = new Algorithm(algorithmType.getRequiredKey(), algorithmType.getJCEName(), algorithmType.getAlgorithmClass(), keyLength, ivLength, algorithmType.getJCEProvider());
            JCEMapper.register(algorithmType.getURI(), algorithm);
        }
    }
}
