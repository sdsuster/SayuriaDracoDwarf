package com.startdown.base.utils;

import android.text.TextUtils;

@Deprecated
public class ValidatorJV {
    private ValidatorJV(){}
    public final static boolean isValidEmail(CharSequence target) {
        return !TextUtils.isEmpty(target) && android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
    }
    public final static boolean notEmpty(CharSequence target) {
        return TextUtils.isEmpty(target);
    }
}
