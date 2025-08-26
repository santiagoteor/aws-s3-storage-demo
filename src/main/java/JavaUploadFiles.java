import org.jclouds.ContextBuilder;
import org.jclouds.blobstore.BlobStore;
import org.jclouds.blobstore.BlobStoreContext;
import org.jclouds.blobstore.domain.Blob;
import org.jclouds.io.Payload;
import org.jclouds.io.Payloads;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JavaUploadFiles {

    // Upload a single file
    public static boolean uploadFile(String accessKey, String secretKey, String fileName, String bucket, String objectName) {
        try (BlobStoreContext context = ContextBuilder.newBuilder("aws-s3")
                .credentials(accessKey, secretKey)
                .buildView(BlobStoreContext.class)) {

            BlobStore blobStore = context.getBlobStore();

            // Create the blob
            File file = new File(fileName);
            if (!file.exists()) {
                System.err.println("File does not exist: " + fileName);
                return false;
            }

            Payload payload = Payloads.newFilePayload(file);
            Blob blob = blobStore.blobBuilder(objectName != null ? objectName : file.getName())
                    .payload(payload)
                    .contentLength(file.length())
                    .build();

            // Upload the blob to the bucket
            blobStore.putBlob(bucket, blob);

            System.out.println("Successfully uploaded " + fileName + " to " + bucket);
            return true;

        } catch (Exception e) {
            System.err.println("Failed to upload " + fileName + " to " + bucket);
            e.printStackTrace();
            return false;
        }
    }

    // Upload multiple files
    public static Map<String, Boolean> uploadFiles(String accessKey, String secretKey, List<String> fileNames, String bucket) {
        Map<String, Boolean> results = new HashMap<>();
        for (String fileName : fileNames) {
            boolean success = uploadFile(accessKey, secretKey, fileName, bucket, null);
            results.put(fileName, success);
        }
        return results;
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java FileUploader <accessKey> <secretKey>");
            System.exit(1);
        }

        String accessKey = args[0];
        String secretKey = args[1];
        String bucketName = "jbucket-santej-nicgar-3";

        List<String> filesToUpload = List.of(
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\Index.html",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\region.jpg",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar1.png",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar2.png",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar3.png",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar4.png",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar5.png",
                "C:\\Users\\nicol\\OneDrive\\Documentos\\LTU\\Cloud Services\\web_page\\web_page\\avatar6.png"
        );

        Map<String, Boolean> uploadResults = uploadFiles(accessKey, secretKey, filesToUpload, bucketName);
        System.out.println(uploadResults);
    }
}
