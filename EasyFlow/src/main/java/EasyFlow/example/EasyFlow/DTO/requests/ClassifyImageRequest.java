package EasyFlow.example.EasyFlow.DTO.requests;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;

public class ClassifyImageRequest {
   private MultipartFile image_file ; 

   public void setImage_file(MultipartFile image_file){
      this.image_file = image_file ;
   }
   public MultipartFile getImage_file(){
      return image_file ; 
   }
}
