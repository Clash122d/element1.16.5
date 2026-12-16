// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.reflections.scanners;

import ru.elementcraft.commons.__libraries__.javassist.bytecode.CodeAttribute;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.lang.reflect.Modifier;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.LocalVariableAttribute;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.reflections.util.JavassistHelper;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.MethodInfo;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ClassFile;

public class MethodParameterNamesScanner implements Scanner
{
    @Override
    public List<Map.Entry<String, String>> scan(final ClassFile classFile) {
        final List<Map.Entry<String, String>> entries = new ArrayList<Map.Entry<String, String>>();
        for (final MethodInfo method : classFile.getMethods()) {
            final String key = JavassistHelper.methodName(classFile, method);
            final String value = this.getString(method);
            if (!value.isEmpty()) {
                entries.add(this.entry(key, value));
            }
        }
        return entries;
    }
    
    private String getString(final MethodInfo method) {
        final CodeAttribute codeAttribute = method.getCodeAttribute();
        final LocalVariableAttribute table = (codeAttribute != null) ? ((LocalVariableAttribute)codeAttribute.getAttribute("LocalVariableTable")) : null;
        final int length = JavassistHelper.getParameters(method).size();
        if (length > 0) {
            final int shift = Modifier.isStatic(method.getAccessFlags()) ? 0 : 1;
            return IntStream.range(shift, length + shift).mapToObj(i -> method.getConstPool().getUtf8Info(table.nameIndex(i))).filter(name -> !name.startsWith("this$")).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        }
        return "";
    }
}
