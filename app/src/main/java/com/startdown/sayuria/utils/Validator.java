package com.startdown.sayuria.utils;

import android.text.TextUtils;

public class Validator {
    private Validator(){}
    public final static boolean isValidEmail(CharSequence target) {
        return !TextUtils.isEmpty(target) && android.util.Patterns.EMAIL_ADDRESS.matcher(target).matches();
    }
    public final static boolean notEmpty(CharSequence target) {
        return TextUtils.isEmpty(target);
    }
}
