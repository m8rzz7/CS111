import java.awt.Color;
public class MirrorH{
   public static void main(String[] args) {
      Picture pic = new Picture(args[0]);
      
      for (int col = 0; col < pic.width(); col++)
         for (int row = 0; row < pic.height()/2; row++)
         {
            Color color = pic.get(col, row);
            pic.set(col, pic.height() - 1 - row, color);
         }
      
      pic.show();
   }   
}
