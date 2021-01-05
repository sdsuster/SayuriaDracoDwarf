package com.startdown.base.utils;

import android.app.Activity;
import android.view.View;
import android.widget.ProgressBar;

import androidx.appcompat.app.AlertDialog;

import com.github.ybq.android.spinkit.sprite.Sprite;
import com.github.ybq.android.spinkit.style.CubeGrid;
import com.startdown.base.R;

public class ProgressDialogAlert {
    private ProgressDialogAlert(){

    }
    public static AlertDialog create(Activity activity){
        Sprite doubleBounce = new CubeGrid();
        AlertDialog.Builder al = new AlertDialog.Builder(activity, R.style.ProgressDialogAlert);

        View dialogView = activity.getLayoutInflater().inflate(R.layout.progress_dialog_alert, null);
        al.setView(dialogView);
        al.setCancelable(false);

        ProgressBar progressBar = dialogView.findViewById(R.id.spin_kit);

        progressBar.setIndeterminateDrawable(doubleBounce);

        return al.create();
    }
}
