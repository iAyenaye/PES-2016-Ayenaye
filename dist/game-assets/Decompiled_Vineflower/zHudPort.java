import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class zHudPort {
   private static final int[] PARTS = new int[]{1, 2, 3, 4, 5, 7};
   private static final int CAPACITY = 8;
   private static final int[] xs = new int[8];
   private static final int[] ys = new int[8];
   private static final int[] kinds = new int[8];
   private static final int[] rows = new int[8];
   private static final String[] names = new String[8];
   private static final Image[] labels = new Image[60];
   private static final Image[] badges = new Image[12];
   private static Image cornerSource;
   private static Image cornerBlank;
   private static final String[] nameKeys = new String[24];
   private static final Image[] nameImages = new Image[24];
   private static final int[] nameStyles = new int[24];
   private static int nextName;
   private static int count;

   private static Image headName(String var0, int var1, int var2) {
      int var3 = var1 * 10 + var2;

      for (int var4 = 0; var4 < nameKeys.length; var4++) {
         if (nameStyles[var4] == var3 && var0.equals(nameKeys[var4])) {
            return nameImages[var4];
         }
      }

      Image var5 = FontStyles.render(var0, var1, var2, 0);
      nameKeys[nextName] = var0;
      nameStyles[nextName] = var3;
      nameImages[nextName] = var5;
      nextName = (nextName + 1) % nameKeys.length;
      return var5;
   }

   static void clear() {
      while (count > 0) {
         names[--count] = null;
      }
   }

   static void replay(Graphics var0) {
      try {
         for (int var1 = 0; var1 < count; var1++) {
            head(var0, xs[var1], ys[var1], names[var1], kinds[var1], rows[var1]);
         }
      } finally {
         clear();
      }
   }

   static void actor(c var0, int var1, int var2) {
      int var3 = b.zzPlayerMode();
      if (var3 != 1) {
         boolean var4 = g.c && var0 == g.c[b.j];
         boolean var5 = g.d && var0 == g.d[b.k];
         boolean var6 = g.d && var0 == g.e[b.j];
         if (var4 || var5 || var6) {
            int var7 = var3 == 5 ? 0 : (var3 != 3 && var3 != 4 ? 1 : 2);
            int var8 = var7 == 2 ? (var4 ? 2 : (var5 ? 1 : 0)) : (!var4 && var5 ? ((var0.u & 1) != 0 ? 12 : 6) : 0);
            String var9 = zPlayer.namesVisible() ? var0.a : null;
            d var10 = var0.a;
            int var11 = var1;
            int var12 = Integer.MAX_VALUE;

            for (int var13 = 0; var13 < PARTS.length; var13++) {
               int var14 = PARTS[var13];
               int var15 = var10.zzHudFrame(var14);
               int var16 = var10.zzHudAtlas(var15);
               byte[] var17 = var10.a[var14];
               int var18 = var17[var16 + 2] & 255;
               int var19 = var17[var16 + 3] & 255;
               if (var18 != 0 && var19 != 0) {
                  int var20 = var2 + var10.zzHudY(var14);
                  if (var20 < var12) {
                     var12 = var20;
                     int var21 = (var10.zzHudTransform(var15, true) & 4) != 0 ? var19 : var18;
                     var11 = var1 + var10.zzHudX(var14) + (var21 >> 1);
                  }
               }
            }

            if (var12 == Integer.MAX_VALUE) {
               var12 = var2 - 36;
            }

            if (zCamera.active) {
               if (count < 8) {
                  xs[count] = zCamera.mapX(var11, zCamera.vw);
                  ys[count] = zCamera.mapY(var12, zCamera.vh);
                  names[count] = var9;
                  kinds[count] = var7;
                  rows[count++] = var8;
               }
            } else {
               head(b.zzCameraGraphics(), var11, var12, var9, var7, var8);
            }
         }
      }
   }

   private static Image label(int var0, int var1) {
      int var2 = b.zzPlayerSize();
      if (var2 < 0 || var2 > 4) {
         var2 = 0;
      }

      int var3 = var0 * 10 + var2 * 2 + var1 - 1;
      Image var4 = labels[var3];
      if (var4 == null) {
         labels[var3] = var4 = FontStyles.render(var1 == 1 ? "P1" : "P2", var0, var2, var1);
      }

      return var4;
   }

   private static void head(Graphics var0, int var1, int var2, String var3, int var4, int var5) {
      int var6 = var2 - 2;
      int var7 = 0;
      int var8 = FontStyles.style();
      boolean var9 = zArrow.centered;
      zArrow.centered = true;

      try {
         if (var4 == 1 && var8 != 0) {
            Image var16 = label(var8, var5 == 6 ? 2 : 1);
            var7 = var16.getHeight();
            var0.drawImage(var16, var1 - (var16.getWidth() >> 1), var6 - var7, 20);
         } else if (var4 == 1 && g.d != null) {
            zPlayer.region(var0, g.d, 0, var5, 10, 6, 0, var1, var6, 33);
            var7 = zPlayer.dimension(6);
         } else if (var4 == 2) {
            Image var10 = var5 == 2 ? zArrow.controlledSprite() : zArrow.sprite();
            if (var10 != null) {
               zPlayer.region(var0, var10, 0, var5 == 1 ? 6 : 0, 10, 6, 0, var1, var6, 33);
               var7 = zPlayer.dimension(6);
            }
         }

         if (var3 == null || var3.length() == 0) {
            return;
         }

         int var17 = var6 - (var7 == 0 ? 0 : var7 + 2);
         if (var8 == 0) {
            zCamera.smallName(var0, var3, var1, var17, 33);
            return;
         }

         var3 = var3.trim();
         if (var3.length() != 0) {
            if (var3.length() > 48) {
               var3 = var3.substring(0, 48);
            }

            Image var11 = headName(var3, var8, b.zzPlayerSize());
            var0.drawImage(var11, var1 - (var11.getWidth() >> 1), var17 - var11.getHeight(), 20);
            return;
         }
      } finally {
         zArrow.centered = var9;
      }
   }

   static void corner(Graphics var0, Image var1, int var2, int var3, int var4) {
      int var5 = FontStyles.style();
      if (var5 != 0 && var1.getWidth() == 240 && var1.getHeight() == 22) {
         if (cornerSource != var1) {
            int[] var6 = new int[5280];
            var1.getRGB(var6, 0, 240, 0, 0, 240, 22);

            for (int var7 = 7; var7 <= 14; var7++) {
               for (int var8 = 0; var8 < 15; var8++) {
                  var6[var7 * 240 + 3 + var8] = 0;
                  var6[var7 * 240 + 222 + var8] = 0;
               }
            }

            cornerBlank = Image.createRGBImage(var6, 240, 22, true);
            cornerSource = var1;
         }

         var0.drawImage(cornerBlank, var2, var3, var4);

         for (int var10 = 0; var10 < 2; var10++) {
            int var11 = var5 * 2 + var10;
            Image var12 = badges[var11];
            if (var12 == null) {
               String var9 = var10 == 0 ? "P1" : "P2";
               var12 = FontStyles.render(var9, var5, 1, var10 + 1);
               if (var12.getWidth() > 15 || var12.getHeight() > 10) {
                  var12 = FontStyles.render(var9, var5, 0, var10 + 1);
               }

               badges[var11] = var12;
            }

            var0.drawImage(var12, var2 + (var10 == 0 ? 10 : 229) - (var12.getWidth() >> 1), var3 + 11 - (var12.getHeight() >> 1), 20);
         }
      } else {
         var0.drawImage(var1, var2, var3, var4);
      }
   }

   private static boolean styledEdge(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
      if (FontStyles.style() != 0 && zPlayer.visible() && !zArrow.enabled()) {
         if (var2 == 5) {
            var3 = 0;
            var5 = 6;
         } else if (var2 == 6) {
            var3 = 240;
            var5 = 10;
         }

         int var6 = var1 == 0 ? 1 : 2;
         FontStyles.draw(var0, var6 == 1 ? "P1" : "P2", var3, var4, var5, var6);
         return true;
      } else {
         return false;
      }
   }

   static void edgeWorld(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (zCamera.active && var0 == b.zzCameraGraphics() || !styledEdge(var0, var3, var6, var7, var8, var9)) {
         zCamera.playerMarker(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }

   static void edgeReplay(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      if (var10 != 4 || !styledEdge(var0, var3, var6, var7, var8, var9)) {
         zPlayer.region(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }
   }
}
