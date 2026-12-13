package ir.farawebyar.gapane;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;

public class AppFont {

    public static Typeface regular(Context context) {
        return ResourcesCompat.getFont(context, R.font.vazirmatn_regular);
    }

    public static Typeface bold(Context context) {
        return ResourcesCompat.getFont(context, R.font.vazirmatn_bold);
    }
}
