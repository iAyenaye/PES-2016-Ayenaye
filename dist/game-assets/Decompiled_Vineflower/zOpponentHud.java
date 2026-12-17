import javax.microedition.lcdui.Graphics;

public final class zOpponentHud {
   public static final int RIGHT = 228;
   public static final int TOP = 299;

   private zOpponentHud() {
   }

   public static void draw(Graphics var0) {
      if (var0 != null) {
         String var1 = g.zzOpponentHudName();
         if (var1 != null && var1.length() != 0) {
            int var2 = var0.getClipX();
            int var3 = var0.getClipY();
            int var4 = var0.getClipWidth();
            int var5 = var0.getClipHeight();
            int var6 = var0.getColor();
            Graphics var7 = b.zzCameraGraphics();

            try {
               var0.setClip(4, 295, 224, 20);
               b.zzCameraSetGraphics(var0);
               b.a(var1, 228, 299, 24);
            } finally {
               b.zzCameraSetGraphics(var7);
               var0.setClip(var2, var3, var4, var5);
               var0.setColor(var6);
            }
         }
      }
   }
}
