package br.edu.ufam.copadomundo;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public final class UiHelper {
    public static final int YELLOW = Color.rgb(255, 255, 0);
    public static final int GREEN = Color.rgb(69, 185, 69);
    public static final int BLUE = Color.rgb(70, 70, 184);
    public static final int DARK_TEXT = Color.rgb(48, 48, 48);

    private UiHelper() {
    }

    public static LinearLayout createRoot(Activity activity, int backgroundColor) {
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(backgroundColor);
        root.setPadding(dp(activity, 20), dp(activity, 18), dp(activity, 20), dp(activity, 18));
        activity.setContentView(root);
        return root;
    }

    public static LinearLayout createScrollRoot(Activity activity, int backgroundColor) {
        ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(backgroundColor);
        LinearLayout root = new LinearLayout(activity);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(activity, 20), dp(activity, 18), dp(activity, 20), dp(activity, 18));
        scrollView.addView(root, new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT
        ));
        activity.setContentView(scrollView);
        return root;
    }

    public static TextView title(Activity activity, String text, int sp) {
        TextView textView = new TextView(activity);
        textView.setText(text);
        textView.setTextColor(DARK_TEXT);
        textView.setTextSize(sp);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(Gravity.CENTER);
        textView.setPadding(0, dp(activity, 16), 0, dp(activity, 24));
        textView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        return textView;
    }

    public static TextView label(Activity activity, String text) {
        TextView textView = new TextView(activity);
        textView.setText(text);
        textView.setTextColor(DARK_TEXT);
        textView.setTextSize(15);
        textView.setGravity(Gravity.START);
        textView.setPadding(0, dp(activity, 8), 0, dp(activity, 4));
        textView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        return textView;
    }

    public static EditText input(Activity activity, String hint) {
        EditText editText = new EditText(activity);
        editText.setSingleLine(true);
        editText.setHint(hint);
        editText.setTextColor(Color.BLACK);
        editText.setHintTextColor(Color.DKGRAY);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, dp(activity, 8));
        editText.setLayoutParams(params);
        return editText;
    }

    public static Button button(Activity activity, String text) {
        Button button = new Button(activity);
        button.setText(text);
        button.setAllCaps(false);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(activity, 52)
        );
        params.setMargins(0, dp(activity, 8), 0, dp(activity, 8));
        button.setLayoutParams(params);
        return button;
    }

    public static Button rowButton(Activity activity, String text) {
        Button button = new Button(activity);
        button.setText(text);
        button.setAllCaps(false);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, dp(activity, 50), 1);
        params.setMargins(dp(activity, 4), dp(activity, 6), dp(activity, 4), dp(activity, 6));
        button.setLayoutParams(params);
        return button;
    }

    public static LinearLayout row(Activity activity) {
        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER);
        row.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        return row;
    }

    public static int dp(Activity activity, int value) {
        return (int) (value * activity.getResources().getDisplayMetrics().density + 0.5f);
    }
}
