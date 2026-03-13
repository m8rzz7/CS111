import java.awt.Color;
public class MirrorV{
   public static void main(String[] args) {
      Picture pic = new Picture(args[0]);
      
      for (int col = 0; col < pic.width()/2; col++)
         for (int row = 0; row < pic.height(); row++)
         {
            Color color = pic.get(col, row);
            pic.set(pic.width() - 1 -col, row, color);
         }
      
      pic.show();
   }   
}
