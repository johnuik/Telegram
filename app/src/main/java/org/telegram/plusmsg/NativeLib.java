package org.telegram.plusmsg;

public class NativeLib {
    static {
        System.loadLibrary("plus");
    }
    public native String stringFromJNI();
}
