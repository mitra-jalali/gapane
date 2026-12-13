
package ir.farawebyar.gapane;

import android.content.Context;
import android.graphics.Typeface;

public class AppFont {

    public static Typeface regular(Context context) {
        return Typeface.create(
            "sans-serif",
            Typeface.NORMAL
        );
    }

    public static Typeface bold(Context context) {
        return Typeface.create(
            "sans-serif",
            Typeface.BOLD
        );
    }
}
