package DropBox;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;




// faster file search while syncing - TreeMap
// extendibility of cloud provider - Interface


class User{
    private String name;
}

enum FileExt{
    JPEG,
    MP4
}

class File{
   private String name;
   private FileExt fileExt;
   private String content;
   private int size;
}


class FileMetadata{
    private File file;
    private User user;
    private Instant uploadedAt;
    private int index;
    public void setFile(File file){
         this.file = file;
    }
    public void setUser(User user){
        this.user = user;
    }
    public void setUploadedAt(Instant upInstant){
        this.uploadedAt = upInstant;
    }
    public void setIndex(int index){
        this.index = index;
    }

}

interface CloudStorageService{
     int upload(File file);
     File download(int index);
}

class S3StorageService implements CloudStorageService{

    private List<File>files;

    @Override
    public int upload(File file){

        files.add(file);
        return files.size()-1;
    }
    
    @Override
    public File download(int index){
        if(index>=files.size()) return null;
        return files.get(index);
    }

}



class FileService{
   private CloudStorageService cloudStorageService;

   public FileService(CloudStorageService cloudStorageService){
    this.cloudStorageService = cloudStorageService;
   }

   public FileMetadata upload(File file,User user){
      int index = cloudStorageService.upload(file);
      FileMetadata fileMetadata  = new FileMetadata();
      fileMetadata.setFile(file);
      fileMetadata.setIndex(index);
      fileMetadata.setUploadedAt(Instant.now());
      fileMetadata.setUser(user);
      return fileMetadata;
   }

   public File download(int index){
       File file = cloudStorageService.download(index);
       if(file==null){
        System.out.print("not file found with the index: "+ index);
       } 
       return file;
   }
}


class FileMetadataRepository{
    private Map<Instant,FileMetadata>fileMetadaIndex;

    public FileMetadataRepository(){
     fileMetadaIndex = new TreeMap<>();
    }
    public List<File> getAllByUpderTime(Instant curreInstant){
         // return a list of file where uploaded at is grater then curreInstant
         return new ArrayList<>();
    }
    public void save(FileMetadata fileMetadata){
      //  fileMetadaIndex.sa

      //save
    }
}


// sync ()
class SyncService{
   private FileMetadataRepository fileMetadataRepository;
   private FileService fileService;
   private Instant lastSyncTimeStamp;

   public SyncService(FileMetadataRepository fileMetadataRepository,FileService fileService){
    this.fileMetadataRepository = fileMetadataRepository;
    this.fileService = fileService;
   }

   void sync(User user){
     List<File>files = fileMetadataRepository.getAllByUpderTime(lastSyncTimeStamp);

     for(File file:files){
        FileMetadata fileMetadata = fileService.upload(file,user);
        fileMetadataRepository.save(fileMetadata);
     }
   }
}


class DropBox{
     private FileService fileService;
     private SyncService syncService;
     private User user;
     // upload(File)
     // download(name)
     // schedule sync()

}






