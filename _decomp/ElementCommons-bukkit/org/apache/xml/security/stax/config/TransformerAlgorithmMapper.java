// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.config;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.List;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.configuration.TransformAlgorithmType;
import java.util.HashMap;
import org.apache.xml.security.configuration.TransformAlgorithmsType;
import java.util.Map;

public final class TransformerAlgorithmMapper
{
    private static Map<String, Class<?>> algorithmsClassMapInOut;
    private static Map<String, Class<?>> algorithmsClassMapIn;
    private static Map<String, Class<?>> algorithmsClassMapOut;
    
    private TransformerAlgorithmMapper() {
    }
    
    protected static synchronized void init(final TransformAlgorithmsType transformAlgorithms, final Class<?> callingClass) throws Exception {
        final List<TransformAlgorithmType> algorithms = transformAlgorithms.getTransformAlgorithm();
        TransformerAlgorithmMapper.algorithmsClassMapInOut = new HashMap<String, Class<?>>();
        TransformerAlgorithmMapper.algorithmsClassMapIn = new HashMap<String, Class<?>>();
        TransformerAlgorithmMapper.algorithmsClassMapOut = new HashMap<String, Class<?>>();
        for (int i = 0; i < algorithms.size(); ++i) {
            final TransformAlgorithmType algorithmType = algorithms.get(i);
            if (algorithmType.getINOUT() == null) {
                TransformerAlgorithmMapper.algorithmsClassMapInOut.put(algorithmType.getURI(), ClassLoaderUtils.loadClass(algorithmType.getJAVACLASS(), callingClass));
            }
            else if ("IN".equals(algorithmType.getINOUT().value())) {
                TransformerAlgorithmMapper.algorithmsClassMapIn.put(algorithmType.getURI(), ClassLoaderUtils.loadClass(algorithmType.getJAVACLASS(), callingClass));
            }
            else {
                if (!"OUT".equals(algorithmType.getINOUT().value())) {
                    throw new IllegalArgumentException("INOUT parameter " + algorithmType.getINOUT().value() + " unsupported");
                }
                TransformerAlgorithmMapper.algorithmsClassMapOut.put(algorithmType.getURI(), ClassLoaderUtils.loadClass(algorithmType.getJAVACLASS(), callingClass));
            }
        }
    }
    
    public static Class<?> getTransformerClass(final String algoURI, final XMLSecurityConstants.DIRECTION direction) throws XMLSecurityException {
        Class<?> clazz = null;
        if (XMLSecurityConstants.DIRECTION.IN == direction) {
            clazz = TransformerAlgorithmMapper.algorithmsClassMapIn.get(algoURI);
        }
        else if (XMLSecurityConstants.DIRECTION.OUT == direction) {
            clazz = TransformerAlgorithmMapper.algorithmsClassMapOut.get(algoURI);
        }
        if (clazz == null) {
            clazz = TransformerAlgorithmMapper.algorithmsClassMapInOut.get(algoURI);
        }
        if (clazz == null) {
            throw new XMLSecurityException("signature.Transform.UnknownTransform", new Object[] { algoURI });
        }
        return clazz;
    }
}
