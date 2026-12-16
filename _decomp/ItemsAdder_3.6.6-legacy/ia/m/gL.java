// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.util.ArrayList;
import java.util.List;

public class gl
{
    static List<gk> yX;
    
    public static void b(final String[] array) {
        for (int i = 0; i < array.length; ++i) {
            final String[] split = array[i].split("");
            if (split.length == 2) {
                array[i] = "x" + array[i];
            }
            else if (split.length == 1) {
                array[i] = "xx" + array[i];
            }
        }
    }
    
    public static String[] c(final String[] array) {
        if (array.length > 2) {
            return null;
        }
        final String[] array2 = array.clone();
        b(array2);
        final String[] array3 = { "", "" };
    Label_0365:
        for (int i = 0; i < gl.yX.size(); ++i) {
            final gk gk = gl.yX.get(i);
            if (gk.yW.length == array2.length) {
                for (int j = 0; j < gk.yW.length; ++j) {
                    if (gk.yW[j].length() == array2[j].length()) {
                        final String[] split = gk.yW[j].split("");
                        final String[] split2 = array2[j].split("");
                        for (int k = 0; k < split2.length; ++k) {
                            if (!split[k].equals("x") || !split2[k].equals("x")) {
                                if (!split[k].equals("x") && split2[k].equals("x")) {
                                    continue Label_0365;
                                }
                                if (!split2[k].equals("x") && split[k].equals("x")) {
                                    continue Label_0365;
                                }
                            }
                        }
                    }
                }
                final gk gk2 = gl.yX.get(i);
                int n = 0;
                for (int l = 0; l < 2; ++l) {
                    final String[] split3 = array2[l].split("");
                    for (int n2 = 0; n2 < split3.length; ++n2) {
                        if (!gk2.yV || n2 != 0) {
                            if (gk2.yV || n2 != 2) {
                                final String[] array4 = array3;
                                final int n3 = n;
                                array4[n3] += split3[n2];
                            }
                        }
                    }
                    ++n;
                }
                return array3;
            }
        }
        return null;
    }
    
    public static gk d(final String[] array) {
        if (array.length > 2) {
            return null;
        }
        final String[] array2 = array.clone();
        b(array2);
    Label_0244:
        for (int i = 0; i < gl.yX.size(); ++i) {
            final gk gk = gl.yX.get(i);
            if (gk.yW.length == array2.length) {
                for (int j = 0; j < gk.yW.length; ++j) {
                    if (gk.yW[j].length() == array2[j].length()) {
                        final String[] split = gk.yW[j].split("");
                        final String[] split2 = array2[j].split("");
                        for (int k = 0; k < split2.length; ++k) {
                            if (!split[k].equals("x") || !split2[k].equals("x")) {
                                if (!split[k].equals("x") && split2[k].equals("x")) {
                                    continue Label_0244;
                                }
                                if (!split2[k].equals("x") && split[k].equals("x")) {
                                    continue Label_0244;
                                }
                            }
                        }
                    }
                }
                return gl.yX.get(i);
            }
        }
        return null;
    }
    
    static {
        (gl.yX = new ArrayList<gk>()).add(new gk(false, new String[] { "xox", "oxx" }));
        gl.yX.add(new gk(true, new String[] { "xxo", "xox" }));
        gl.yX.add(new gk(false, new String[] { "oxx", "xox" }));
        gl.yX.add(new gk(true, new String[] { "xox", "xxo" }));
        gl.yX.add(new gk(false, new String[] { "oxx", "oxx" }));
        gl.yX.add(new gk(true, new String[] { "xox", "xox" }));
        gl.yX.add(new gk(true, new String[] { "xxo", "xxo" }));
        gl.yX.add(new gk(false, new String[] { "oxx", "xxx" }));
        gl.yX.add(new gk(true, new String[] { "xox", "xxx" }));
        gl.yX.add(new gk(true, new String[] { "xxo", "xxx" }));
        gl.yX.add(new gk(false, new String[] { "xxx", "oxx" }));
        gl.yX.add(new gk(true, new String[] { "xxx", "xox" }));
        gl.yX.add(new gk(true, new String[] { "xxx", "xxo" }));
        gl.yX.add(new gk(false, new String[] { "oox", "xxx" }));
        gl.yX.add(new gk(true, new String[] { "xoo", "xxx" }));
        gl.yX.add(new gk(false, new String[] { "xxx", "oox" }));
        gl.yX.add(new gk(true, new String[] { "xxx", "xoo" }));
        gl.yX.add(new gk(false, new String[] { "oox", "oox" }));
        gl.yX.add(new gk(true, new String[] { "xoo", "xoo" }));
    }
}
