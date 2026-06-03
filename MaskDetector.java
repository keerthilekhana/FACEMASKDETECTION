public class MaskDetector {

    public static String detectMask(boolean wearingMask) {

        if (wearingMask) {
            return "Mask Detected";
        } else {
            return "No Mask Detected";
        }
    }
}