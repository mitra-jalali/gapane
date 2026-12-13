package ir.farawebyar.gapane;

import android.content.Context;
import android.graphics.Typeface;

public class AppFont {

    private static Typeface regular;
    private static Typeface bold;

    public static Typeface regular(Context context) {
        if (regular == null) {
            regular = Typeface.createFromAsset(
                context.getAssets(),
                "fonts/vazirmatn_regular.ttf"
            );
        }
        return regular;
    }

    public static Typeface bold(Context context) {
        if (bold == null) {
            bold = Typeface.createFromAsset(
                context.getAssets(),
                "fonts/vazirmatn_bold.ttf"
            );
        }
        return bold;
    }
}
